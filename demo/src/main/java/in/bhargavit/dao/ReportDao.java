package in.bhargavit.dao;

import org.springframework.stereotype.Repository;

@Repository
public class ReportDao {
    public String getNameId(Integer userid){
        if (userid==100){
            return "John";
        } else if (userid==101) {
            return "smith";
        }else {
            return "Name not found";
        }
    }
}
