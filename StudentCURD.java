import java.sql.*;
import java.util.Scanner;
public class StudentCRUD {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
             Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/schooldb",
                "USER",
                "password");
            while(true){
                 System.out.println("\n=== Students management===\n");
                System.out.println("1)Isert Students\n2)View Students\n3)update Students\n4)Delete Students\n5)Exit");
                System.out.println("Enter your choice");
                int choice=sc.nextInt();
                switch(choice){
                    case 1:
                        System.out.println("Enter id");
                        int sid=sc.nextInt();
                        System.out.println("Enter Name");
                        String sname=sc.next();
                        System.out.println("Enter salary");
                        double ssalary=sc.nextDouble();
                        String insertsql= "insert into Students values(?,?,?)";
                        PreparedStatement ps1=con.prepareStatement(insertsql);
                        ps1.setInt(1,sid);
                        ps1.setString(2,sname);
                        ps1.setDouble(3,ssalary);
                        int rows=ps1.executeUpdate();
                        System.out.println(rows +" Students Inserted Successfully");
                        break;
                    case 2:
                        String selectsql="select * from Students";
                        PreparedStatement ps2=con.prepareStatement(selectsql);
                        ResultSet rs=ps2.executeQuery();
                        System.out.println("\nID\tNAME\tSALARY");
                        while(rs.next()){
                            System.out.println(
                                rs.getInt("sid")+ "\t"+ 
                                rs.getString("sname")+"\t"+
                                rs.getDouble("ssalary"));
                        }
                        break;
                    case 3:
                        System.out.print("Enter Employee ID: ");
                        int updateId=sc.nextInt();
                        System.out.print("Enter New Salary: ");
                        double newsalary=sc.nextDouble();
                        String updatesql="update Students set ssalary=? where sid=?";
                        PreparedStatement ps3=con.prepareStatement(updatesql);
                        ps3.setDouble(1,newsalary);
                        ps3.setInt(2,updateId);
                        int updated=ps3.executeUpdate();
                        System.out.println(updated+ "Students updated");
                        break;
                    case 4:
                        System.out.println("Enter Students id");
                        int deleteId=sc.nextInt();
                        String deletesql="delete from Students where sid=?";
                        PreparedStatement ps4=con.prepareStatement(deletesql);
                        ps4.setInt(1,deleteId);
                        int deleted=ps4.executeUpdate();
                        System.out.println(deleted+ "Students deleted");
                        break;
                    case 5:
                        con.close();
                        System.out.println("Application Closed");
                        System.exit(0);
                    default:
                        System.out.println("Invalid Choice");                   
                }
            }
        }
        catch(Exception e) {
            e.printStackTrace();
        }
        sc.close();
    }
}
