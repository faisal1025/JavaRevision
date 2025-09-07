package org.airtribe;

import org.airtribe.cohot.Cohot;
import org.airtribe.courses.*;
import org.airtribe.instructure.Instructure;
import org.airtribe.learner.Learner;

public class Main {
    public static void main(String[] arg) {
        Learner faisal = new Learner(2001, "Faisal", "8271406688", Medium.node);
        Learner alfishan = new Learner(2002, "Alfishan", "1234567890", Medium.node);
        Learner sabista = new Learner(2003, "Sabista", "0978653421", Medium.java);
        Instructure zeenat = new Instructure(4000, "Zeenat", "zees42@gmail.com");
        Cohot c1 = new Cohot(10001,
                "C1",
                "There Java is being taught as a main subject");
        c1.addInstructor(zeenat);
        c1.addLearners(faisal);
        c1.addLearners(alfishan);
        Courses javaBatch = new Online(20001,
                "BJ14",
                "Here we will learn about Java Backend Development",
                Medium.java,
                "https://zoom.com/123");
        javaBatch.addCohort(c1);

    }
}
