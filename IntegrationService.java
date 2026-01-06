package com.dev.project.dev.project;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.springframework.security.config.annotation.web.RequestMatcherFactory.matcher;

public class IntegrationService {


    @Autowired
    private IssueClient issueClient;

    public void handCommitMessage(String commitMsg,String author){

        String regex = "([A-Z]+-\\d+)";
        Matcher matcher = java.util.regex.Pattern.compile(regex).matcher(commitMsg);

        if(matcher.find()){
            String issueKey = matcher.group(1);

            Long issueId = Long.valueOf(issueKey.split("-")[1]);


            issueClient.status(issueId,5 , author);
            issueClient.commit(issueId,author,"Automatically close by commit:"+commitMsg);





        }
    }

    public void handlePullRequest(String title,String author){
        String regex = "([A-Z]+-\\d+)";
        Matcher matcher = java.util.regex.Pattern.compile(regex).matcher(title);

        if(matcher.find()){
            String issueKey = matcher.group(1);
            Long issueId = Long.valueOf(issueKey.split("-")[1]);

            issueClient.status(issueId,IssueStatus.IN_PROCESS ,issueKey);
            issueClient.commit(issueId,author,"Pull Request opened:"+title);
        }
    }

    public void processGithubEvent(String event, Map<String ,Object>payload){

        if(event.equals("PUSH")){

            Object commitObj = payload.get("commit");
            if(commitObj instanceof List){
                System.out.println("no commit found");
                return;
            }
            List<?> commits = (List<?>) commitObj;

            for (Object obj :commits) {
                if(!(obj instanceof Map)) continue;

                Map<String,Object> c = (Map<String,Object>) obj;

                String masg=(String) c.get("message");

                Map<String,Object> authorMap = (Map<String,Object>) c.get("author");
                String author= authorMap !=null ? (String) authorMap.get("name"): "Unknown";

            }

        }
    }
    private void extractIssueKeyAndUpdate(String commitMsg,String user){
        String regex = "([A-Z]+-\\d+)";
        Matcher matcher = Pattern.compile(regex).matcher(commitMsg);

        if(m.find()){
            long issueId = Long.parseLong(matcher.group(1).split("-")[1]);
            issueClient.addCommit(issueId,user,"Auto_closed via commit"+commitMsg);


        }
    }

    private void extractIssueKeyandMoveInprocess(String title,String user){
        String regex = "([A-Z]+-\\d+)";
        Matcher matcher = Pattern.compile(regex).matcher(title);

        if(matcher.find()){

            Long issueId = Long.valueOf(matcher.group(1).split("-")[1]);
            issueClient.updateStatus(issueId,IssueStatus.IN_PROCESS,user);
        }

    }

    public void precessJenkinsEvent(Map<String ,Object>body) {
        String jobName = (String) body.get("Name");
        String result = (String)  body.get("Result");
        String log = (String) body.get("Log");

        Matcher m = Pattern.compile("([A-Z)+-\\d+)").matcher(jobName);

        if (m.find()) {
            Long issId = Long.parseLong(m.group(1).split("-")[1]);

            if (result.equals("FAILED")) {
                issueClient.addCommit(issueId,"Jakins","Builder Failed\n''''\n"+log+"\n''''");

            }
        }
    }

    public void precessDockerEvent(Map<String ,Object>payload) {
        String status = (String) payload.get("Status");
        String image = (String) payload.get("from");

        Map<String,Object> actor = (Map<String,Object>) payload.get("Actor");
        Map<String,Object> attributes = (Map<String,Object>) payload.get("attributes"):null;

        String containerName = attributes != null? (String) attributes.get("Name"):"";
        String imageName = attributes != null? (String) attributes.get("Name"):"";

        String issueKey = extraIssueKey(containerName+""+imageName);


        if (issueKey == null) {
            System.out.println("no issue key found");
            return;
        }
        Long issueId =Long.parseLong(issueKey.split("-")[1]);

        switch (status.toLowerCase()){

        }
    }

    private String extraIssueKey(String text){
        if (text==null) return "";

        Matcher matcher = Pattern.compile("[A-Z]+-\\\\d+").matcher(text);
        if(matcher.find()){
            return matcher.group(1);
        }
        return null;
    }
}
