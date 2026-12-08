package com.example.memoapp;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class MemoApp extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        TextArea memoArea = new TextArea();
        Button newButton = new Button("새 메모");
        Button saveButton = new Button("저장");
        Button loadButton = new Button("불러오기");
        Label statusLabel = new Label("메모 입력하세요");
        HBox buttonBox = new HBox(10, newButton, saveButton, loadButton);
        VBox root = new VBox(10, buttonBox, memoArea, statusLabel);

        newButton.setOnAction((ActionEvent e) -> {
            memoArea.clear();
            statusLabel.setText("새 메모를 시작합니다.");
        });
        saveButton.setOnAction(e -> {
            try {
                Files.writeString(Path.of("memo.txt"), memoArea.getText());
                statusLabel.setText("저장 성공!");
            } catch (IOException ex) {
                statusLabel.setText("저장 실패" + ex.getMessage());
            }
        });

        loadButton.setOnAction(e -> {
            try {
                String text = Files.readString(Path.of("memo.txt"));
                memoArea.setText(text);
                statusLabel.setText("memo.txt를 불러왔습니다.");
            } catch (IOException ex) {
                statusLabel.setText("불러오기 실패 " + ex.getMessage());
            }
        });

        Scene scene = new Scene(root, 400, 250);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
