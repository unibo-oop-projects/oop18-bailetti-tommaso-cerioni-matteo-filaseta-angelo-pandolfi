package it.unibo.modularcheckers.model.moveset;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import com.google.common.base.Optional;

import it.unibo.modularcheckers.model.Color;
import it.unibo.modularcheckers.model.Coordinate;
import it.unibo.modularcheckers.model.move.Step;
import it.unibo.modularcheckers.model.move.Tree;
import it.unibo.modularcheckers.model.piece.PieceType;

/**
 * Checkers implementation for AbstractStepTreeFilter.
 */
public class CheckersStepTreeFilter extends AbstractStepTreeFilter {

    // Coordinates
    private Map<Coordinate, Color> kings;

    /**
     * Sole constructor. Initialize Kings to HashSet.
     */
    public CheckersStepTreeFilter() {
        super();
        this.kings = new HashMap<>();
    }

    /**
     * {@inheritDoc}. In checkers, only the most convenient move is possible.
     */
    @Override
    protected void applyProperFilters() {
        calculateKingCoordinates(); // Surely works
        filterByHeight(); // Surely works
        filterByEat(); // Surely Works
        leaveOnlyKingEaten();
        trimAllTreesByHeight(); //
        trimAllTreesByEat(); // Works
    }

    /**
     * Removes all the trees that have a height < of the tree with max height. This
     * is the first filter.
     */
    private void filterByHeight() {
        if (getStepTrees().values().isEmpty()) {
            throw new IllegalStateException("No moves are possible anymore.");
        }
        int maxHeight = getStepTrees().values().stream().mapToInt(t -> t.height()).max().getAsInt();
        setStepTrees(getStepTrees().entrySet().stream().filter(e -> e.getValue().height() >= maxHeight)
                .collect(Collectors.toMap(e -> e.getKey(), e -> e.getValue())));
    }

    /**
     * Leave only the steps where a piece can eat another one.
     */
    private void filterByEat() {
        Predicate<Coordinate> predicate = k -> getStepTrees().get(k)
                .levelOfFirstAppearance(tree -> tree.getRoot().getDeadPiece().isPresent()).isPresent();
        if (getStepTrees().keySet().stream().anyMatch(predicate)) {
            setStepTrees(getStepTrees().keySet().stream().filter(predicate)
                    .collect(Collectors.toMap(k -> k, k -> getStepTrees().get(k))));
        }
        // If at least a piece moving is a King execute filterByEatKing
        if (getStepTrees().keySet().stream().filter(c -> getBoard().getBlock(c).pieceExists())
                .anyMatch(c -> getBoard().getBlock(c).getPiece().get().getType().equals(PieceType.KING))) {
            filterByEatKing();
        }
    }

    /**
     * Leave only trees where the piece eating is a King.
     */
    private void filterByEatKing() {
        Predicate<Coordinate> predicate = c -> getBoard().getBlock(c).pieceExists()
                && getBoard().getBlock(c).getPiece().get().getType().equals(PieceType.KING);
        setStepTrees(getStepTrees().keySet().stream().filter(predicate)
                .collect(Collectors.toMap(c -> c, c -> getStepTrees().get(c))));
    }

    /**
     * Check if some trees contains a Step where a King is eaten. if so, delete all
     * the others, then run leaveMajorKingEat method, else leave everything as it
     * is.
     */
    private void leaveOnlyKingEaten() {
        Predicate<Entry<Coordinate, Tree<Step>>> predicate = e -> e.getValue()
                .levelOfFirstAppearance(tree -> tree.getRoot().getDeadPiece().isPresent()
                        && tree.getRoot().getDeadPiece().get().getY().getType().equals(PieceType.KING))
                .isPresent();
        // If there are opposing Kings.
        if (kings.values().stream().anyMatch(c -> !c.equals(getActualTurn()))) {
            Map<Coordinate, Tree<Step>> kingsEatean = getStepTrees().entrySet().stream().filter(predicate)
                    .collect(Collectors.toMap(e -> e.getKey(), e -> e.getValue()));
            if (!kingsEatean.isEmpty()) {
                setStepTrees(kingsEatean);
                leaveMajorKingEat();
            }
        }
    }

    /**
     * Called after leaveOnlyKingEat, leave only trees where the number of kings
     * eatable is max. Call
     */
    private void leaveMajorKingEat() {
        if (getStepTrees().keySet().size() > 1) {
            int max = Math.toIntExact(getStepTrees().values().stream()
                    .mapToLong(t -> t.getAllValues().stream().filter(s -> s.getDeadPiece().isPresent())
                            .filter(s -> s.getDeadPiece().get().getY().getType().equals(PieceType.KING)).count())
                    .max().getAsLong());
            setStepTrees(getStepTrees().entrySet().stream()
                    .filter(e -> e.getValue().getAllValues().stream().filter(s -> s.getDeadPiece().isPresent())
                            .filter(s -> s.getDeadPiece().get().getY().getType().equals(PieceType.KING)).count() >= max)
                    .collect(Collectors.toMap(e -> e.getKey(), e -> e.getValue())));
            leaveOnlyFirstKing();
        }
    }

    /**
     * Eliminate all the trees where the King appears farther than the others.
     */
    private void leaveOnlyFirstKing() {
        if (getStepTrees().keySet().size() > 1) {
            int level = getStepTrees().values().stream().filter(t -> calculateFirstKingLevel(t).isPresent())
                    .mapToInt(t -> calculateFirstKingLevel(t).get()).min().getAsInt();
            setStepTrees(
                    getStepTrees().entrySet().stream().filter(e -> calculateFirstKingLevel(e.getValue()).isPresent())
                            .filter(e -> calculateFirstKingLevel(e.getValue()).get() <= level)
                            .collect(Collectors.toMap(e -> e.getKey(), e -> e.getValue())));
        }
    }

    private Optional<Integer> calculateFirstKingLevel(final Tree<Step> tree) {
        return tree.levelOfFirstAppearance(
                t -> t.getRoot().getDeadPiece().isPresent() && isKing(t.getRoot().getDeadPiece().get().getX())); // TODO
    }

    /**
     * Place in the King set the coordinates of the kings.
     */
    private void calculateKingCoordinates() {
        this.kings = getBoard().getBlocks().keySet().stream().filter(c -> getBoard().getBlock(c).getPiece().isPresent())
                .filter(c -> getBoard().getBlock(c).getPiece().get().getType().equals(PieceType.KING))
                .collect(Collectors.toMap(c -> c, c -> getBoard().getBlock(c).getPiece().get().getColor()));
    }

    private boolean isKing(final Coordinate coord) {
        return kings.containsKey(coord);
    }

    /**
     * 
     */
    private void trimAllTreesByEat() {
        // If at least a piece dies in a Tree
        if (getStepTrees().values().stream().flatMap(t -> t.getAllValues().stream())
                .filter(s -> s.getDeadPiece().isPresent()).findAny().isPresent()) {
            getStepTrees().entrySet().stream()
                    .forEach(e -> e.getValue().getChildren().removeIf(c -> !c.getRoot().getDeadPiece().isPresent()));
        }
    }

    /**
     * Delete all the branches shorter than maxHeight on every Tree.
     */
    private void trimAllTreesByHeight() {
        getStepTrees().values().stream().peek(t -> t.balanceToHeight(t.height()));
    }
}
