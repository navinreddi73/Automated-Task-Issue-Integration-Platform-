package com.dev.project.dev.project;


import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor

public class IssueLinkService {

    @Autowired
    private IssueLinkRepositry issueLinkRepo;

    public IssueLink createLink(Long issueSourceId,Long issueTargetId,String linkType){


    IssueLink link = new IssueLink();
    link.setSourceIssueId(issueSourceId);
    link.setTargetIssueId(issueTargetId);
    link.setLinkType(linkType);

    return issueLinkRepo.save(link);

}

public List<IssueLink>getLinkBySource(Long issueSourceId){
    return issueLinkRepo.findByTargetissueId(issueSourceId);
}

