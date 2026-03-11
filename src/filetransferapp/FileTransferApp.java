package filetransferapp;

import filechinh.Database;
import filechinh.MainForm;

public class FileTransferApp {

    public static void main(String[] args) {

        Database.connect();

        new MainForm().setVisible(true);
    }
}