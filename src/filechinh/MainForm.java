package filechinh;

import java.io.File;
import java.sql.ResultSet;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class MainForm extends javax.swing.JFrame {

    File selectedFile = null;
    DefaultTableModel model;

    public MainForm() {

        initComponents();

        model = (DefaultTableModel) table.getModel();

        loadFiles();
    }

    void chooseFile(){

        JFileChooser chooser = new JFileChooser();

        int result = chooser.showOpenDialog(this);

        if(result == JFileChooser.APPROVE_OPTION){

            selectedFile = chooser.getSelectedFile();

        }

    }

    void sendFile(){

        if(selectedFile == null){

            JOptionPane.showMessageDialog(this,"Chọn file trước");

            return;

        }

        String receiver = receiverField.getText();

        FileService service = new FileService();

        service.sendFile(selectedFile, receiver);

        loadFiles();

    }

    void loadFiles(){

        try{

            model.setRowCount(0);

            FileService service = new FileService();

            ResultSet rs = service.getFiles();

            while(rs.next()){

                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("receiver"),
                        rs.getString("filename"),
                        rs.getString("filepath")
                });

            }

        }catch(Exception e){
            e.printStackTrace();
        }

    }

    void deleteFile(){

        int row = table.getSelectedRow();

        if(row == -1){

            JOptionPane.showMessageDialog(this,"Chọn file trước");

            return;

        }

        int id = (int)model.getValueAt(row,0);

        FileService service = new FileService();

        service.deleteFile(id);

        loadFiles();

    }

    void downloadFile(){

        int row = table.getSelectedRow();

        if(row == -1){

            JOptionPane.showMessageDialog(this,"Chọn file trước");

            return;

        }

        String path = (String)model.getValueAt(row,3);

        JOptionPane.showMessageDialog(this,"File nằm tại:\n"+path);

    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        receiverField = new javax.swing.JTextField();
        chooseBtn = new javax.swing.JButton();
        sendBtn = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        downloadBtn = new javax.swing.JButton();
        deleteBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        chooseBtn.setText("Chọn File");
        chooseBtn.addActionListener(evt -> chooseFile());

        sendBtn.setText("Gửi File");
        sendBtn.addActionListener(evt -> sendFile());

        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {"ID","Receiver","File Name","Path"}
        ));

        jScrollPane1.setViewportView(table);

        downloadBtn.setText("Download");
        downloadBtn.addActionListener(evt -> downloadFile());

        deleteBtn.setText("Delete");
        deleteBtn.addActionListener(evt -> deleteFile());

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());

        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(receiverField,200,200,200)
                .addComponent(chooseBtn)
                .addComponent(sendBtn))
            .addComponent(jScrollPane1)
            .addGroup(layout.createSequentialGroup()
                .addComponent(downloadBtn)
                .addComponent(deleteBtn))
        );

        layout.setVerticalGroup(
            layout.createSequentialGroup()
            .addGroup(layout.createParallelGroup()
                .addComponent(receiverField)
                .addComponent(chooseBtn)
                .addComponent(sendBtn))
            .addComponent(jScrollPane1,200,200,200)
            .addGroup(layout.createParallelGroup()
                .addComponent(downloadBtn)
                .addComponent(deleteBtn))
        );

        pack();
    }

    public static void main(String args[]) {

        Database.connect();

        java.awt.EventQueue.invokeLater(new Runnable() {

            public void run() {

                new MainForm().setVisible(true);

            }

        });

    }

    private javax.swing.JButton chooseBtn;
    private javax.swing.JButton deleteBtn;
    private javax.swing.JButton downloadBtn;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField receiverField;
    private javax.swing.JButton sendBtn;
    private javax.swing.JTable table;

}