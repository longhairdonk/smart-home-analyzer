package com.smarthome;

import com.smarthome.model.Appliance;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.util.converter.DoubleStringConverter;

public class PrimaryController {

    @FXML
    private StackPane contentArea;
    @FXML
public void initialize() {
    // 程序启动时，尝试读取根目录下的 appliances.csv
    java.nio.file.Path path = java.nio.file.Paths.get("appliances.csv");
    if (java.nio.file.Files.exists(path)) {
        try {
            java.util.List<String> lines = java.nio.file.Files.readAllLines(path);
            for (int i = 1; i < lines.size(); i++) { // 跳过第一行表头
                if (!lines.get(i).isBlank()) {
                    Appliance a = Appliance.fromCsvLine(lines.get(i));
                    if (a != null) {
                        applianceData.add(a);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("读取数据失败: " + e.getMessage());
        }
    }
    
    // 如果读取成功，直接默认显示“数据输入”界面
    showInputView();
}

    // 这是你的核心数据源！
    private ObservableList<Appliance> applianceData = FXCollections.observableArrayList();

    @FXML
    private void showInputView() {
        contentArea.getChildren().clear();

        // 1. 创建表格
        TableView<Appliance> table = new TableView<>();
        table.setEditable(true); // 允许双击编辑
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY); // 自动填满宽度

        // 2. 定义列并绑定到 Appliance 的属性
        TableColumn<Appliance, String> nameCol = new TableColumn<>("名称");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameCol.setCellFactory(TextFieldTableCell.forTableColumn());
        nameCol.setOnEditCommit(e -> e.getRowValue().setName(e.getNewValue()));

        TableColumn<Appliance, Double> powerCol = new TableColumn<>("额定功率(W)");
        powerCol.setCellValueFactory(new PropertyValueFactory<>("ratedPower"));
        powerCol.setCellFactory(TextFieldTableCell.forTableColumn(new DoubleStringConverter()));
        powerCol.setOnEditCommit(e -> e.getRowValue().setRatedPower(e.getNewValue()));

        TableColumn<Appliance, Double> standbyCol = new TableColumn<>("待机功率(W)");
        standbyCol.setCellValueFactory(new PropertyValueFactory<>("standbyPower"));
        standbyCol.setCellFactory(TextFieldTableCell.forTableColumn(new DoubleStringConverter()));
        standbyCol.setOnEditCommit(e -> e.getRowValue().setStandbyPower(e.getNewValue()));

        TableColumn<Appliance, Double> hoursCol = new TableColumn<>("每天使用(小时)");
        hoursCol.setCellValueFactory(new PropertyValueFactory<>("hoursPerDay"));
        hoursCol.setCellFactory(TextFieldTableCell.forTableColumn(new DoubleStringConverter()));
        hoursCol.setOnEditCommit(e -> e.getRowValue().setHoursPerDay(e.getNewValue()));

        // 将列加入表格
        table.getColumns().addAll(nameCol, powerCol, standbyCol, hoursCol);
        table.setItems(applianceData); // 绑定数据源
        VBox.setVgrow(table, javafx.scene.layout.Priority.ALWAYS); // 表格占满剩余高度

        // 3. 添加按钮
        Button addBtn = new Button("添加空行");
        addBtn.setOnAction(e -> applianceData.add(new Appliance("新电器", 100, 0, 1, 1)));

        Button delBtn = new Button("删除选中");
        delBtn.setOnAction(e -> {
            int index = table.getSelectionModel().getSelectedIndex();
            if (index >= 0) applianceData.remove(index);
        });

        Button saveBtn = new Button("保存到 CSV");
        saveBtn.setStyle("-fx-background-color: #2b70ff; -fx-text-fill: white; -fx-background-radius: 5px;");
        saveBtn.setOnAction(e -> saveToCsv());

        HBox btnBox = new HBox(10, addBtn, delBtn, saveBtn); // 按钮水平排列

        // 4. 组装界面
        VBox layout = new VBox(15, new Label("请在下方表格中编辑电器数据（双击单元格修改,输入完按回车保存）："), table, btnBox);
        contentArea.getChildren().add(layout);
    }

    @FXML
    private void showAnalysisView() {
        contentArea.getChildren().clear();
        VBox analysisView = new VBox(10);
        
        // 这里暂时显示数据源里有多少条数据
        Label info = new Label("这里以后放【能耗分析】结果。\n目前共有 " + applianceData.size() + " 个电器记录。");
        info.setStyle("-fx-font-size: 16px;");
        
        analysisView.getChildren().add(info);
        contentArea.getChildren().add(analysisView);
    }

    // --- 保存逻辑 ---
    private void saveToCsv() {
        try {
            // 对应你之前的 CsvWriter 逻辑。这里为了演示直接写文件
            java.nio.file.Path path = java.nio.file.Paths.get("appliances.csv");
            StringBuilder sb = new StringBuilder("name,ratedPower,standbyPower,hoursPerDay\n");
            for (Appliance a : applianceData) {
                sb.append(a.getName()).append(",")
                  .append(a.getRatedPower()).append(",")
                  .append(a.getStandbyPower()).append(",")
                  .append(a.getHoursPerDay()).append("\n");
            }
            java.nio.file.Files.writeString(path, sb.toString());
            
            // 弹出成功提示
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "数据已保存到项目根目录的 appliances.csv！");
            alert.show();
        } catch (Exception ex) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "保存失败: " + ex.getMessage());
            alert.show();
        }
    }
}