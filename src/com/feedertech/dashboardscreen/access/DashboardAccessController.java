package com.feedertech.dashboardscreen.access;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.master.user.UserDetail;

@RestController
@RequestMapping("app/dashboard/access")
public class DashboardAccessController {
    @Autowired
    private DashboardAccessService dashboardAccessService;

    @RequestMapping(value = "/my-widgets", method = RequestMethod.GET)
    public DashboardAccessResultBean getMyWidgets() {
        return dashboardAccessService.getMyAccess(currentUser());
    }

    @RequestMapping(value = "/setup", method = RequestMethod.GET)
    public DashboardAccessResultBean getSetup() {
        return dashboardAccessService.getSetup(currentUser());
    }

    @RequestMapping(value = "/setup", method = RequestMethod.POST)
    public DashboardAccessResultBean saveSetup(@RequestBody List<DashboardWidgetAccessBean> widgets) {
        return dashboardAccessService.saveSetup(widgets, currentUser());
    }

    private UserDetail currentUser() {
        return (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
}