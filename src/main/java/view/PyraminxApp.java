package view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.Move;
import model.Pyraminx;

public class PyraminxApp extends Application
{
    private final Pyraminx cube = new Pyraminx();
    private final TextArea log = new TextArea();

    @Override
    public void start(Stage stage)
    {
	  stage.setTitle("Pyraminx – Abstraction to Implementation");
	  // Controls
	  Button btnReset = new Button("Reset (Solved)");
	  Button btnScramble = new Button("Scramble x20");
	  Button btnR = new Button("R");
	  Button btnRprime = new Button("R'");
	  Button btnL = new Button("L");
	  Button btnLprime = new Button("L'");
	  Button btnU = new Button("U");
	  Button btnUprime = new Button("U'");
	  Button btnTips = new Button("Step 1: Solve Tips");
	  Button btnCenters = new Button("Step 2: Solve Centers");
	  Button btnEdges = new Button("Step 3: Solve Edges");
	  Button btnSecond = new Button("Step 4: Second Layer");
	  TextField seqField = new TextField("U' L' U L");
	  Button btnRunSeq = new Button("Run Sequence");
	  // Layout
	  HBox topRow = new HBox(10, btnReset, btnScramble);
	  HBox moveRow = new HBox(10, btnR, btnRprime, btnL, btnLprime, btnU, btnUprime);
	  HBox stepRow = new HBox(10, btnTips, btnCenters, btnEdges, btnSecond);
	  HBox seqRow = new HBox(10, new Label("Algorithm:"), seqField, btnRunSeq);
	  topRow.setPadding(new Insets(10));
	  moveRow.setPadding(new Insets(10));
	  stepRow.setPadding(new Insets(10));
	  seqRow.setPadding(new Insets(10));
	  log.setEditable(false);
	  log.setPrefRowCount(14);
	  log.setWrapText(true);
	  VBox root = new VBox(10, topRow, moveRow, stepRow, seqRow, new Label("State:"),
		    log);
	  root.setPadding(new Insets(10));
	  // Wiring
	  btnReset.setOnAction(e ->
	  {
		cube.resetSolved();
		writeState("Reset to solved.");
	  });
	  btnScramble.setOnAction(e ->
	  {
		cube.scramble(20);
		writeState("Scrambled 20 random moves.");
	  });
	  btnR.setOnAction(e ->
	  {
		cube.apply(Move.R);
		writeState("R");
	  });
	  btnRprime.setOnAction(e ->
	  {
		cube.apply(Move.R_PRIME);
		writeState("R'");
	  });
	  btnL.setOnAction(e ->
	  {
		cube.apply(Move.L);
		writeState("L");
	  });
	  btnLprime.setOnAction(e ->
	  {
		cube.apply(Move.L_PRIME);
		writeState("L'");
	  });
	  btnU.setOnAction(e ->
	  {
		cube.apply(Move.U);
		writeState("U");
	  });
	  btnUprime.setOnAction(e ->
	  {
		cube.apply(Move.U_PRIME);
		writeState("U'");
	  });
	  btnTips.setOnAction(e ->
	  {
		cube.solveTips();
		writeState("Step 1: solveTips()");
	  });
	  btnCenters.setOnAction(e ->
	  {
		cube.solveCenters();
		writeState("Step 2: solveCenters()");
	  });
	  btnEdges.setOnAction(e ->
	  {
		cube.solveEdges();
		writeState("Step 3: solveEdges()");
	  });
	  btnSecond.setOnAction(e ->
	  {
		cube.solveSecondLayer();
		writeState("Step 4: solveSecondLayer()");
	  });
	  btnRunSeq.setOnAction(e ->
	  {
		String seq = seqField.getText();
		try
		{
		    cube.apply(seq);
		    writeState("Applied: " + seq);
		} catch (Exception ex)
		{
		    append("Error: " + ex.getMessage());
		}
	  });
	  // Initial state
	  writeState("Ready.");
	  stage.setScene(new Scene(root, 720, 520));
	  stage.show();
    }

    private void writeState(String header)
    {
	  StringBuilder sb = new StringBuilder();
	  sb.append(header).append('\n');
	  for (int f = 0; f < 4; f++)
	  {
		sb.append(cube.faceSummary(f)).append('\n');
	  }
	  sb.append("Status: ").append(cube.status()).append('\n');
	  log.setText(sb.toString());
    }

    private void append(String line)
    {
	  log.appendText(line + "\n");
    }

    public static void main(String[] args)
    {
	  launch(args);
    }
}