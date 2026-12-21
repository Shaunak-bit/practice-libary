package libary;

public class Main {
    public static void main(String[] args) {
//        MemberDAO.addMember(new Member("Saya", "saya@example.com"));
//
//        for (Member m : MemberDAO.getAllMembers()) {
//            System.out.println(m.getId() + " | " + m.getName() + " | " + m.getEmail());
//        }
//
//        Member found = MemberDAO.findById(1);
//        if (found != null) {
//            found.setName("Satya Kumar");
//            System.out.println("Updated: " + MemberDAO.updateMember(found));
//        }
//
//        System.out.println("Deleted: " + MemberDAO.deleteMember(999));  // should print false

        TransactionDAO.recordIssue(1, 1);
        System.out.println(TransactionDAO.findBorrowedByMember(1).size());  // 1
        System.out.println(TransactionDAO.returnRecord(1, 1));              // true
        System.out.println(TransactionDAO.returnRecord(1, 1));              // false
        System.out.println(TransactionDAO.findBorrowedByMember(1).size());  // 0
    }
}