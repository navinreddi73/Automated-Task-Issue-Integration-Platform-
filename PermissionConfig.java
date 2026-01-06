package com.dev.project.dev.project;

import jakarta.persistence.SecondaryTable;
import org.hibernate.metamodel.internal.AbstractDynamicMapInstantiator;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;

import java.lang.reflect.Array;
import java.util.*;

public class PermissionConfig {
    public static Map<Role, Set<Permission>> getRolePermissions() {

        Map<Role, Set<Permission>> map = new HashMap<>();

        map.put(Role.ADMIN, new HashSet<>(Arrays.asList(
                Permission.ISSUE_VIEW,
                Permission.ISSUE_CREATE,
                Permission.ISSUE_EDIT,
                Permission.ISSUE_DELETE,
                Permission.COMMENT_ADD,
                Permission.COMMENT_DELETE,
                Permission.ISSUE_MANAGE
        )));

        map.put(Role.MANAGER, new HashSet<>(Arrays.asList(
                Permission.ISSUE_VIEW,
                Permission.ISSUE_CREATE,
                Permission.ISSUE_EDIT,
                Permission.COMMENT_ADD
        )));

        map.put(Role.DEVELOPER, new HashSet<>(Arrays.asList(
                Permission.ISSUE_VIEW,
                Permission.COMMENT_ADD,
                Permission.ISSUE_EDIT
        )));

        map.put(Role.QA, new HashSet<>(Arrays.asList(
                Permission.ISSUE_VIEW,
                Permission.ISSUE_CREATE,
                Permission.COMMENT_ADD
        )));

        map.put(Role.PRODUCTION, new HashSet<>(Arrays.asList(
                Permission.ISSUE_VIEW
        )));

        map.put(Role.SUPPORTER, new HashSet<>(Arrays.asList(
                Permission.ISSUE_VIEW,
                Permission.COMMENT_ADD
        )));

        map.put(Role.NON_TECH, new HashSet<>(Arrays.asList(
                Permission.ISSUE_VIEW
        )));

        map.put(Role.HR, new HashSet<>(Arrays.asList(
                Permission.ISSUE_VIEW
        )));

        return map;
    }
}
