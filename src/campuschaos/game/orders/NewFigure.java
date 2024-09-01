package campuschaos.game.orders;

import campuschaos.game.pleyer.Player;
import campuschaos.game.pleyer.figure.Figure;
import campuschaos.gameboard.field.Field;
import campuschaos.gameboard.field.StartField;
import campuschaos.program.session.Session;
import campuschaos.program.session.SessionManager;


/**
 * The {@code NewFigure} class implements the {@code GameOrder} interface to handle the action of
 * introducing a new figure onto the campuschaos.commandhandler.game board. This class is responsible for executing the command
 * to place a new figure for the current player, managing the player's figures, and updating the campuschaos.commandhandler.game board.
 * @author uktup
 */
public class NewFigure implements GameOrder {

    @Override
    public void execute(String[] arguments) {
        Session currentSession = SessionManager.getActiveSession();
        Field[][] gameboard = currentSession.getGame().getGameBoard();
        Player currentPlayer = currentSession.getGame().getCurrentPlayer();
        Figure nextFigure = currentPlayer.getFigures().get(0);
        currentPlayer.getFigures().remove(0);

        // añadirla al mapa y

        int rowNumber = nextFigure.getRowNumberStartPosition();
        int colNumber = nextFigure.getColumnNumberStartPosition();
        StartField startPlayerField = (StartField) gameboard[rowNumber][colNumber];
        startPlayerField.setPlayerOnTheField(currentPlayer);
        startPlayerField.setFigureOnTheField(nextFigure);

        //  a als figuras en axion

        currentPlayer.getFiguresOnAction().add(nextFigure);


        // settear la posicion actual en la figura

        nextFigure.assignRowAndColumnNumber(rowNumber, colNumber);

        System.out.println(nextFigure.getFigureId().toUpperCase());

        /*
        for (Figure figure: currentPlayer.getFiguresOnAction()) {
            System.out.println("figure ID:  " + figure.getFigureId());
            System.out.println("currentRow:  " + figure.getRowNumberCurrentPosition());
            System.out.println("currentColumn:  " + figure.getColumnNumberCurrentPosition());
        }
         */
    }


    @Override
    public boolean argumentsTester(String[] arguments) {
        return true;
    }

    @Override
    public boolean availability() {
        return true;
    }
}
