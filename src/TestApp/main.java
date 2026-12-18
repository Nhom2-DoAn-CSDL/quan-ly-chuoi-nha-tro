package TestApp;

import dao.BranchDAO;
import dao.RoomDAO;

public class main {
    public static void main(String[] args) {
        System.out.println("Số cơ sở: " + new BranchDAO().getAll().size());
        System.out.println("Số phòng CS1: " + new RoomDAO().getByBranch(1).size());
    }
}