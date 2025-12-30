package Helper;

import javax.swing.JOptionPane;

public class helper {

    public static void showMsg(String str){
        String msg;
        
        switch(str){
            case "fill":
                msg="Lütfen tüm alanları doldurunuz";
                break;
            default:
                msg=str;
                
        }
        JOptionPane.showMessageDialog(null, msg,"Mesaj",JOptionPane.INFORMATION_MESSAGE);
        
        
        
    }
    public static boolean confirm(String str) {
    String msg;
    switch (str) {
        case "sure":
            msg = "Bu işlemi gerçekleştirmek istediğinize emin misiniz?";
            break;
        default:
            msg = str;
            break;
    }
    // Eğer kullanıcı 'Evet' (YES) derse true döner
    int res = javax.swing.JOptionPane.showConfirmDialog(null, msg, "Onay", javax.swing.JOptionPane.YES_NO_OPTION);
    if (res == 0) {
        return true;
    } else {
        return false;
    }
}
    
}
