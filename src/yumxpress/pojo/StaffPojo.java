/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package yumxpress.pojo;

/**
 *
 * @author Ashutosh Thakur
 */
public class StaffPojo {

    public StaffPojo(String emailId, String password, String staffId, String companyId, String staffName) {
        this.emailId = emailId;
        this.password = password;
        this.staffId = staffId;
        this.companyId = companyId;
        this.staffName = staffName;
    }
    public StaffPojo(){
    }

    @Override
    public String toString() {
        return "StaffPojo{" + "emailId=" + emailId + ", password=" + password + ", staffId=" + staffId + ", companyId=" + companyId + ", staffName=" + staffName + '}';
    }
    

    public String getStaffId() {
        return staffId;
    }

    public void setStaffId(String staffId) {
        this.staffId = staffId;
    }

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    public String getStaffName() {
        return staffName;
    }

    public void setStaffName(String staffName) {
        this.staffName = staffName;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    private String emailId;
    private String password;
    private String staffId;
    private String companyId;
    private String staffName;
}
