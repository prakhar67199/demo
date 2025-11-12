package in.bhargavit.service;

import in.bhargavit.dao.ReportDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class RepostService {
    private ReportDao reportDao;

    public RepostService(ReportDao reportDao){
        System.out.println("This is param constructore");
        this.reportDao=reportDao;
    }
    @Autowired
    public void setReportDao(ReportDao reportDao) {
        System.out.println("SetReportDao() Method Called");
        this.reportDao = reportDao;
    }

    public void printName(Integer userid){
        String nameId = reportDao.getNameId(userid);
        System.out.println(nameId);
        System.out.println("prakhar chandra gupta");
    }
}
