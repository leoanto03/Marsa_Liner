angular.module('app').config([ '$stateProvider', '$urlRouterProvider', function($stateProvider, $urlRouterProvider) {

    $stateProvider.state('app.user', {
        abstract : true,
        data : {
            title : 'Master'
        }
    })

    .state('app.user.update', {
        url : '/userupdate',
        data : {
            title : 'Update Profile Details'
        },
        views : {
            "content@app" : {
                controller : 'empmasterUpdateCtrl',
                templateUrl : 'views/hr/empmaster/empmasterUpdate',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/hr/empmaster/empmasterAddCtrl.js' ]);
                    } ]
                }
            }
        }

    })
        .state('app.user.updatepwd', {
        url : '/userupdatepwd',
        data : {
            title : 'Change Password'
        },
        views : {
            "content@app" : {
                controller : 'empmasterUpdateCtrl',
                templateUrl : 'views/hr/empmaster/empmasterPwdUpdate',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/hr/empmaster/empmasterAddCtrl.js' ]);
                    } ]
                }
            }
        }

    });

    $stateProvider.state('app.master', {
        abstract : true,
        data : {
            title : 'Master'
        }
    })

    // Deployment Alert -- admin-managed maintenance banner (form F3897)
    $stateProvider.state('app.master.deploymentAlert', {
        abstract : true,
        data : {
            title : 'Deployment Alert'
        }
    })

    .state('app.master.deploymentAlert.manage', {
        url : '/deploymentAlert/manage',
        data : {
            title : 'Deployment Alert'
        },
        views : {
            "content@app" : {
                controller : 'deploymentAlertCtrl',
                templateUrl : 'views/master/deploymentAlert/deploymentAlert',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/deploymentAlert/deploymentAlertCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    $stateProvider.state('app.crm', {
        abstract : true,
        data : {
            title : 'CRM'
        }
    })


 .state('app.master.containerType', {
        abstract : true,
        data : {
            title : 'containerType'
        }
    })

    .state('app.master.containerType.cntType', {
        url : '/containertype/request',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'containerTypeCtrl',
                templateUrl : 'views/salesmarketing/ContainerType/containerList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/containerType/containerTypeCtrl.js' ]);
                    } ]
                }

            }

        }
    })

    .state('app.master.containerType.add', {
        url : '/containertype/requestadd',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'containerTypeCtrlAdEd',
                templateUrl : 'views/salesmarketing/ContainerType/containerAddEdit',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/containerType/containerTypeAddEdit.js' ]);
                    } ]
                }

            }

        }
    })



 
    .state('app.master.sessionlog', {
        abstract : true,
        data : {
            title : 'Session Log'
        }
    })
    
    
   /* .state('app.master.holidaycalendar', {
        abstract : true,
        data : {
            title : 'Holiday Calendar'
        }
    })*/
    
    .state('app.master.sessionlog.list', {
        url : '/sessionlog/list',
        data : {
            title : 'Session Log'
        },
        views : {
            "content@app" : {
                controller : 'sesLogListCtrl',
                templateUrl : 'views/master/auditlog/sesLogPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/auditlog/auditLogCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    
    .state('app.master.userlog', {
        abstract : true,
        data : {
            title : 'Manage User Log'
        }
    })

    .state('app.master.userlog.list', {
        url : '/userlog/list',
        data : {
            title : 'User Log'
        },
        views : {
            "content@app" : {
                controller : 'userLogListCtrl',
                templateUrl : 'views/master/auditlog/userLogPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/auditlog/auditLogCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    
    // Vessel User Log 
    
     .state('app.master.vesseluserlog', {
        abstract : true,
        data : {
            title : 'Manage Booking log'
        }
    })

    .state('app.master.vesseluserlog.list', {
        url : '/vesseluserlog/list',
        data : {
            title : 'Booking log history'
        },
        views : {
            "content@app" : {
                controller : 'userLogListCtrl',
                templateUrl : 'views/master/auditlog/vesseluserLogPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/auditlog/vesselauditLogCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    
 //User IP Log Starts
    
    .state('app.master.useriplog', {
        abstract : true,
        data : {
            title : 'Manage User IP Log'
        }
    })

    .state('app.master.useriplog.list', {
        url : '/useriplog/list',
        data : {
            title : 'User IP Log'
        },
        views : {
            "content@app" : {
                controller : 'userIpLogListCtrl',
                templateUrl : 'views/master/auditlog/userIPLog',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/auditlog/auditLogCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    // User IP Log Ends

    $stateProvider.state('app.master.auditlog', {
        abstract : true,
        data : {
            title : 'Manage Audit Log'
        }
    })

    // Audit Log (com.feedertech.common.audit). This is the EXISTING menu entry,
    // kept deliberately: no second "Audit Log" row is added, so this screen's
    // form_master_new row, its form code and the rights already granted on it all
    // stay as they are. What changed is the page it opens - it used to load the
    // Mongo-era auditLogPage, whose DAO has been commented out for years.
    //
    // The kit declares controller / templateUrl at the top level of the state,
    // because its projects render into the default ui-view. Every state in this
    // project renders into the named "content@app" view instead, so the same three
    // properties sit inside a views block here - without that the screen would not
    // appear at all.
    //
    // The ?v= token is the kit's version token. Bump it whenever one of these files
    // changes: the states lazy load them, so a browser would otherwise keep the old
    // copy. ocLazyLoad loads a url once, so auditConsoleKit is registered once
    // however many states ask for it.
    .state('app.master.auditlog.list', {
        url : '/auditlog/list',
        data : {
            title : 'Audit Log'
        },
        views : {
            "content@app" : {
                controller : 'activityLogCtrl',
                templateUrl : 'views/master/auditlog/activityLogList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/auditlog/auditConsoleKit.js?v=20261103a3',
                                'js/app/master/auditlog/activityLogCtrl.js?v=20261103a3' ]);
                    } ]
                }
            }
        }
    })

    // Error Log. Deliberately NOT in the menu: there is no form_master_new row for
    // it and none is wanted, so it is reached only by the Error Log button on the
    // Audit Log console above (ui-sref="app.master.auditlog.errorlog"). Nested under
    // app.master.auditlog so it inherits that entry's place in the breadcrumb.
    .state('app.master.auditlog.errorlog', {
        url : '/auditlog/errors',
        data : {
            title : 'Error Log'
        },
        views : {
            "content@app" : {
                controller : 'errorLogCtrl',
                templateUrl : 'views/master/auditlog/errorLogList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/auditlog/auditConsoleKit.js?v=20261103a3',
                                'js/app/master/auditlog/errorLogCtrl.js?v=20261103a3' ]);
                    } ]
                }
            }
        }
    })
    
    
    
    
     $stateProvider.state('app.master.invoiceauditreport', {
        abstract : true,
        data : {
            title : 'Invoice Audit Report'
        }
    })
    
    
        .state('app.master.invoiceauditreport.list', {
        url : '/invoiceauditreport/list',
        data : {
            title : 'Invoice Audit Report'
        },
        views : {
            "content@app" : {
                controller : 'invoiceAuditReportCtrl',
                templateUrl : 'views/master/invoiceAuditReport/invoiceAuditReportList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/invoiceAuditReport/invoiceAuditReportCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    
    

    
    
    
            $stateProvider.state('app.master.invoiceauditlog', {
        abstract : true,
        data : {
            title : 'Invoice Audit Log'
        }
    })
        /*invoice report*/

    .state('app.master.invoiceauditlog.list', {
        url : '/invoiceauditlog/invoiceView',
        data : {
            title : 'Invoice Audit Report'
        },
        views : {
            "content@app" : {
                controller : 'invoiceauditLogCtrl',
                templateUrl : 'views/master/auditlog/invoiceAuditReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/auditlog/invoiceauditLogCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.master.invoiceauditlog-view', {
    
   //  url : '/invoiceauditlog/invoiceViewPage/:id/:refername/:vessel/:voyage/:fromDate',
       url : '/invoiceauditlog/invoiceViewPage/:id/:refername/:vessel/:voyage/:fromDate/:toDate',
        data : {
            title : 'Invoice Audit Report View'
        },
        views : {
            "content@app" : {
                controller : 'invoiceauditviewCtrl',
                templateUrl : 'views/master/auditlog/invoiceAuditReportView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/auditlog/invoiceauditviewCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    

    $stateProvider.state('app.master.user', {
        abstract : true,
        data : {
            title : 'User'
        }
    })

    .state('app.master.user.usermaster', {
        url : '/user/master',
        data : {
            title : 'User Management'
        },
        views : {
            "content@app" : {
                controller : 'userMasterListCtrl',
                templateUrl : 'views/master/user/userMasterPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/user/userMasterCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    //Finance User Rights
    .state('app.master.user.usermasterFinance', {
        url : '/user/masterFinance',
        data : {
            title : 'User Management Finance'
        },
        views : {
            "content@app" : {
                controller : 'userMasterFinanceCtrl',
                templateUrl : 'views/master/user/finance/userMasterPageFinance',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/user/finance/userMasterFinanceCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    //Operation User Rights
    .state('app.master.user.usermasterOperation', {
        url : '/user/masterOperation',
        data : {
            title : 'User Management Operation'
        },
        views : {
            "content@app" : {
                controller : 'userMasterOperationCtrl',
                templateUrl : 'views/master/user/operation/userMasterPageOperation',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/user/operation/userMasterOperationCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.user.designationmaster', {
        url : '/designation/master',
        data : {
            title : 'Designation Management'
        },
        views : {
            "content@app" : {
                controller : 'designationMasterListCtrl',
                templateUrl : 'views/master/user/designationMasterPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/user/userMasterCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    //IT Support  (cache-buster on JS + JSP so browsers always pick up latest)
    .state('app.master.user.itsupport', {
        url : '/user/itsupport',
        data : {
            title : 'IT Support'
        },
        views : {
            "content@app" : {
                controller : 'itsupportlistctrl',
                templateUrl : 'views/master/user/itsupport/itSupportPage?v=20260504q',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/user/itsupport/itsupportCtrl.js?v=20260504q' ]);
                    } ]
                }
            }
        }
    })
    .state('app.master.user.itsupportAdd', {
        url : '/user/itsupport/add?supportId',
        data : {
            title : 'IT Support Add'
        },
        views : {
            "content@app" : {
                controller : 'itsupportaddctrl',
                templateUrl : 'views/master/user/itsupport/itSupportAddPage?v=20260504q',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/user/itsupport/itsupportCtrl.js?v=20260504q' ]);
                    } ]
                }
            }
        }
    })
      .state('app.master.user.itsupportEdit', {
        url : '/user/itsupport/edit?supportId',
        data : {
            title : 'IT Support Edit'
        },
        views : {
            "content@app" : {
                controller : 'itsupportaddctrl',
                templateUrl : 'views/master/user/itsupport/itSupportAddPage?v=20260504q',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/user/itsupport/itsupportCtrl.js?v=20260504q' ]);
                    } ]
                }
            }
        }
    })
     .state('app.master.user.itsupportView', {
        url : '/user/itsupport/view?supportId',
        data : {
            title : 'IT Support View'
        },
        views : {
            "content@app" : {
                controller : 'itsupportaddctrl',
                templateUrl : 'views/master/user/itsupport/itSupportViewPage?v=20260504q',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/user/itsupport/itsupportCtrl.js?v=20260504q' ]);
                    } ]
                }
            }
        }
    })    

    .state('app.master.user.resetpassword', {
        url : '/user/resetpassword',
        data : {
            title : 'Reset Password'
        },
        views : {
            "content@app" : {
                controller : 'resetPasswordCtrl',
                templateUrl : 'views/master/user/resetPasswordPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/user/resetPasswordCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.user.user-add', {
        url : '/user/master/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'vesselMasterAddCtrl',
                templateUrl : 'views/master/vessel/vesselMasterDetails',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/vessel/vesselMasterAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.vessel', {
        abstract : true,
        data : {
            title : 'Vessel'
        }
    })

    .state('app.master.vessel.master', {
        url : '/vessel/master',
        data : {
            title : 'Vessel Master'
        },
        views : {
            "content@app" : {
                controller : 'vesselMasterCtrl',
                templateUrl : 'views/master/vessel/vesselMasterPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/vessel/vesselMasterCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.vessel.master-add', {
        url : '/vessel/master/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'vesselMasterAddCtrl',
                templateUrl : 'views/master/vessel/vesselMasterDetails',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/vessel/vesselMasterAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.vessel.master-edit', {
        url : '/vessel/master/edit',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'vesselMasterAddCtrl',
                templateUrl : 'views/master/vessel/vesselMasterDetails',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/vessel/vesselMasterAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.vessel.master-view', {
        url : '/vessel/master/view',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'vesselMasterAddCtrl',
                templateUrl : 'views/master/vessel/vesselMasterView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/vessel/vesselMasterAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    /*.state('app.master.vessel.vesselDeparture', {
        url : '/vesselDeparture/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'vesselDepartureListCtrl',
                templateUrl : 'views/master/vesselDeparture/vesselDepartureList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/vesselDeparture/vesselDepartureListCtrl.js' ]);
                    } ]
                }
            }
        }

    })
    
    .state('app.master.vessel.vesselDeparture-view', {
        url : '/vesselDeparture/view',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'vesselDepartureListCtrl',
                templateUrl : 'views/master/vesselDeparture/vesselDepartureView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/vesselDeparture/vesselDepartureListCtrl.js' ]);
                    } ]
                }
            }
        }

    })
    
    .state('app.master.vessel.vesselDeparture-approve1', {
        url : '/vesselDeparture/approve1',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'vesselDepartureListCtrl',
                templateUrl : 'views/master/vesselDeparture/vesselDepartureapprove1',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/vesselDeparture/vesselDepartureListCtrl.js' ]);
                    } ]
                }
            }
        }

    })
    
    
    .state('app.master.vessel.vesselDeparture-approve2', {
        url : '/vesselDeparture/approve2',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'vesselDepartureListCtrl',
                templateUrl : 'views/master/vesselDeparture/vesselDepartureapprove2',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/vesselDeparture/vesselDepartureListCtrl.js' ]);
                    } ]
                }
            }
        }

    })
    
    
    .state('app.master.vessel.vesselArrival', {
        url : '/vesselArrival/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'vesselArrivalListCtrl',
                templateUrl : 'views/master/vesselArrival/vesselArrivalList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/vesselArrival/vesselArrivalListCtrl.js' ]);
                    } ]
                }
            }
        }

    })
    
    .state('app.master.vessel.vesselArrival-view', {
        url : '/vesselArrival/view',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'vesselArrivalListCtrl',
                templateUrl : 'views/master/vesselArrival/vesselArrivalView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/vesselArrival/vesselArrivalListCtrl.js' ]);
                    } ]
                }
            }
        }

    })
    
      .state('app.master.vessel.vesselArrival-approve1', {
        url : '/vesselArrival/approve1',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'vesselArrivalListCtrl',
                templateUrl : 'views/master/vesselArrival/vesselArrivalapprove1',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/vesselArrival/vesselArrivalListCtrl.js' ]);
                    } ]
                }
            }
        }

    })
    
      .state('app.master.vessel.vesselArrival-approve2', {
        url : '/vesselArrival/approve2',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'vesselArrivalListCtrl',
                templateUrl : 'views/master/vesselArrival/vesselArrivalapprove2',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/vesselArrival/vesselArrivalListCtrl.js' ]);
                    } ]
                }
            }
        }

    })*/

    .state('app.master.vessel.service', {
        url : '/vessel/service',
        data : {
            title : 'Service'
        },
        views : {
            "content@app" : {
                controller : 'vesselSectorCtrl',
                templateUrl : 'views/master/vessel/vesselSectorList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/vessel/vesselSectorCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.vessel.service-add', {
        url : '/vessel/service/add',
        data : {
            title : 'Service Add'
        },
        views : {
            "content@app" : {
                controller : 'vesselSectorAddCtrl',
                templateUrl : 'views/master/vessel/vesselSectorAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/vessel/vesselSectorAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.vessel.service-edit', {
        url : '/vessel/service/edit',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'vesselSectorAddCtrl',
                templateUrl : 'views/master/vessel/vesselSectorAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/vessel/vesselSectorAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.customer', {
        abstract : true,
        data : {
            title : 'Customer'
        }
    })
    
    .state('app.master.sector', {
        abstract : true,
        data : {
            title : 'Sector'
        }
    })

    .state('app.master.customer.customer', {
        url : '/customer/customer',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'customer',
                templateUrl : 'views/master/customer/customer',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/customer/customer.js' ]);
                    } ]
                }
            }
        }
    })

    $stateProvider.state('app.master.scheduler', {
        abstract : true,
        data : {
            title : 'Scheduler'
        }
    })

    .state('app.master.scheduler.scheduler', {
        url : '/scheduler/scheduler',
        data : {
            title : 'Scheduler List'
        },
        views : {
            "content@app" : {
                controller : 'scheduler',
                templateUrl : 'views/master/scheduler/scheduler',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/scheduler/scheduler.js' ]);
                    } ]
                }
            }
        }
    })
    
	.state('app.master.scheduler.schedulerEdit', {
			url: '/scheduler/scheduler/edit',
			data: {
				title: 'Edit Scheduler'
			},
			views: {
				"content@app": {
					controller: 'editScheduler',
					templateUrl: 'views/master/scheduler/schedulerEdit',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/master/scheduler/scheduler.js']);
						}]
					}
				}
			}
		})

    .state('app.master.scheduler.schedulertab', {
        url : '/scheduler/schedulertab',
        data : {
            title : 'Scheduler Table'
        },
        views : {
            "content@app" : {
                controller : 'schedulertab',
                templateUrl : 'views/master/scheduler/schedulertab',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/scheduler/schedulertab.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.scheduler.schedulerinfo', {
        url : '/scheduler/schedulerinfo',
        data : {
            title : 'Scheduler Info'
        },
        views : {
            "content@app" : {
                controller : 'schedulerInfo',
                templateUrl : 'views/master/scheduler/schedulerInfo',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/scheduler/schedulerInfoCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    $stateProvider.state('app.master.service', {
        abstract : true,
        data : {
            title : 'Service'
        }
    })

    .state('app.master.service.userwisesector', {
        url : '/service/userwisesector',
        data : {
            title : 'User Wise Sector'
        },
        views : {
            "content@app" : {
                controller : 'userwiseCtrl',
                templateUrl : 'views/master/service/userwisesectorpage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/service/userwiseCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.service.userwisesector-Add', {
        url : '/service/userwisesector/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'userwiseAddCtrl',
                templateUrl : 'views/master/service/userwisesectorAddpage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/service/userwiseAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.service.userwisesectorView', {
        url : '/service/userwisesector/view/:empName',
        data : {
            title : 'User Wise Sector View'
        },
        views : {
            "content@app" : {
                controller : 'userwiseViewCtrl',
                templateUrl : 'views/master/service/userwisesectorViewpage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/service/userwiseViewCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.service.userwisesector-Edit', {
        url : '/service/userwisesector/Edit/:empId',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'userwiseEditCtrl',
                templateUrl : 'views/master/service/userwisesectorEditpage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/service/userwiseEditCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.master.service.userwisesectorDelete', {
        url : '/service/userwisesector/Delete/:empId',
        data : {
            title : 'User Wise Sector Delete'
        },
        views : {
            "content@app" : {
                controller : 'userwiseDeleteCtrl',
                templateUrl : 'views/master/service/userwisesectorDeletePage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/service/userwiseDeleteCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.master.service.servicemaster', {
        url : '/service/servicemaster',
        data : {
            title : 'Service Master'
        },
        views : {
            "content@app" : {
                controller : 'serviceMasterListCtrl',
                templateUrl : 'views/master/service/serviceMasterListPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/service/serviceMasterListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.service.servicemaster-add', {
        url : '/service/servicemaster/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'serviceMasterAddCtrl',
                templateUrl : 'views/master/service/serviceMasterAddPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/service/serviceMasterAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
          
    .state('app.master.service.servicemaster-view', {
        url : '/service/servicemaster/view',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : { 
                controller : 'serviceMasterAddCtrl',
                templateUrl : 'views/master/service/serviceMasterViewPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/service/serviceMasterAddCtrl.js']);
                                                
                    } ]
                }
            }
        }
    })
    
    .state('app.master.service.boundwisesetuplist', {
        url : '/service/boundwisesetup',
        data : {
            title : 'Bound Wise Setup'
        },
        views : {
            "content@app" : {
                controller : 'boundWiseSetupListCtrl',
                templateUrl : 'views/master/boundWiseSetup/boundWiseSetupList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/boundWiseSetup/boundWiseSetupList.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.service.boundwisesetupadd', {
        url : '/service/boundwisesetup/add',
        data : {
            title : 'Bound Wise Setup Add'
        },
        views : {
            "content@app" : {
                controller : 'boundWiseSetupAddCtrl',
                templateUrl : 'views/master/boundWiseSetup/boundWiseSetupAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/boundWiseSetup/boundWiseSetupAdd.js' ]);
                    } ]
                }
            }
        }
    })
    
    
    
    .state('app.master.service.servicemaster-edit', {
        url : '/service/servicemaster/edit',
        data : {
            title : 'Service Master'
        },
        views : {
            "content@app" : {
                controller : 'serviceMasterAddCtrl',
                templateUrl : 'views/master/service/serviceMasterAddPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/service/serviceMasterAddCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.master.service.serviceprofile', {
        url : '/service/serviceprofile',
        data : {
            title : 'Service Profile'
        },
        views : {
            "content@app" : {
                controller : 'serviceProfileListCtrl',
                templateUrl : 'views/master/service/serviceProfileListPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/service/serviceProfileListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.service.serviceprofile-add', {
        url : '/service/serviceprofile/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'serviceProfileAddCtrl',
                templateUrl : 'views/master/service/serviceProfileAddPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/service/serviceProfileAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
          
    .state('app.master.service.serviceprofile-view', {
        url : '/service/serviceprofile/view',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : { 
                controller : 'serviceProfileAddCtrl',
                templateUrl : 'views/master/service/serviceProfileViewPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/service/serviceProfileAddCtrl.js']);
                                                
                    } ]
                }
            }
        }
    })
    
    
    
    .state('app.master.service.serviceprofile-edit', {
        url : '/service/serviceprofile/edit',
        data : {
            title : 'Service Profile'
        },
        views : {
            "content@app" : {
                controller : 'serviceProfileAddCtrl',
                templateUrl : 'views/master/service/serviceProfileAddPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/service/serviceProfileAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    // portAgency
    $stateProvider.state('app.master.port', {
        abstract : true,
        data : {
            title : 'Port'
        }
    })

    .state('app.master.port.portAgency', {
        url : '/port/portAgency',
        data : {
            title : 'PortAgency'
        },
        views : {
            "content@app" : {
                controller : 'portAgencyList',
                templateUrl : 'views/master/port/portAgencyList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/port/portAgencyList.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.port.portAgency-add', {
        url : '/port/portAgency/add',
        data : {
            title : 'PortAgency Add'
        },
        views : {
            "content@app" : {
                controller : 'portAgencyAdd',
                templateUrl : 'views/master/port/portAgencyAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/port/portAgencyAdd.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.port.portAgency-edit', {
        url : '/port/portAgency/edit/:slNo',
        data : {
            title : 'Port And Agency Edit'
        },
        views : {
            "content@app" : {
                controller : 'portAgencyEdit',
                templateUrl : 'views/master/port/portAgencyAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/port/portAgencyAdd.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.port.portMaster', {
        url : '/port/portMaster',
        data : {
            title : 'Port Master'
        },
        views : {
            "content@app" : {
                controller : 'portMasterCtrl',
                templateUrl : 'views/master/port/portMasterPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/port/portMasterCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    //customerlogin
    .state('app.master.cust.custrLogin', {
        url : '/customer/customerLogin',
        data : {
            title : 'Customer Log In'
        },
        views : {
            "content@app" : {
                controller : 'custLoginCtrl',
                templateUrl : 'views/master/cust/customerLoginPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/cust/customerLoginCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.port.portMaster.add', {
        url : '/port/portMaster/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'portMasterAddCtrl',
                templateUrl : 'views/master/port/portMasterAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/port/portMasterAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.port.portMaster-edit', {
        url : '/port/portMaster/Edit/:portNumber',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'portMasterEditCtrl',
                templateUrl : 'views/master/port/portMasterAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/port/portMasterAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    .state('app.master.port.portMaster.view', {
        url : '/portMaster/view',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'portmasterviewCtrl',
                templateUrl : 'views/hr/empmaster/portMasterView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/hr/empmaster/portmasterviewCtrl.js']);
                                                
                    } ]
                }
            }
        }
    })

    .state('app.master.general', {
        abstract : true,
        data : {
            title : 'General'
        }
    })

    .state('app.master.general.surcharge', {
        url : '/general/surcharge',
        data : {
            title : 'Surcharge'
        },
        views : {
            "content@app" : {
                controller : 'surchargeListCtrl',
                templateUrl : 'views/master/general/surchargeListPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/surchargeListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.general.surcharge-add', {
        url : '/general/surcharge/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'surchargeAddCtrl',
                templateUrl : 'views/master/general/surchargeAddPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/surchargeAddCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.master.general.surcharge-edit', {
        url : '/general/surcharge/edit',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'surchargeAddCtrl',
                templateUrl : 'views/master/general/surchargeAddPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/surchargeAddCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.master.general.surcharge-view', {
        url : '/general/surcharge/view',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'surchargeAddCtrl',
                templateUrl : 'views/master/general/surchargeViewPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/surchargeAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    // Company Details

    .state('app.master.general.companydetails', {
        url : '/general/companydetails',
        data : {
            title : 'Company Details'
        },
        views : {
            "content@app" : {
                controller : 'CompanyDetailsCtrl',
                templateUrl : 'views/master/general/CompanyDetails/CompanyDetailsListPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/CompanyDetails/CompanyDetailsCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.general.companydetails-add', {
        url : '/general/companydetails/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'CompanyDetailsAddCtrl',
                templateUrl : 'views/master/general/CompanyDetails/CompanyDetailsAddPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/CompanyDetails/CompanyDetailsAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.general.companydetails-edit', {
        url : '/general/companydetails/edit',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'CompanyDetailsEditCtrl',
                templateUrl : 'views/master/general/CompanyDetails/CompanyDetailsAddPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/CompanyDetails/CompanyDetailsEditCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    // consignee
    .state('app.master.general.consignee', {
        url : '/general/consignee',
        data : {
            title : 'Consignee'
        },
        views : {
            "content@app" : {
                controller : 'consigneeListCtrl',
                templateUrl : 'views/master/general/consigneeListPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/consigneeListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    // consignee add
    .state('app.master.general.consignee-add', {
        url : '/general/consignee/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'consigneeAddCtrl',
                templateUrl : 'views/master/general/consigneeAddPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/consigneeAddCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.master.general.country', {
        url : '/general/country',
        data : {
            title : 'Country'
        },
        views : {
            "content@app" : {
                controller : 'countryCtrl',
                templateUrl : 'views/master/general/Country/countryList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/Country/countryCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.general.country-Add', {
        url : '/general/country/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'countryAddCtrl',
                templateUrl : 'views/master/general/Country/countryAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/Country/countryAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.general.country-Edit', {
        url : '/general/country/edit',
        data : {
            title : 'Country Edit'
        },
        views : {
            "content@app" : {
                controller : 'countryAddCtrl',
                templateUrl : 'views/master/general/Country/countryAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/Country/countryAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.general.distance', {
        url : '/general/distance',
        data : {
            title : 'Distance'
        },
        views : {
            "content@app" : {
                controller : 'distanceCtrl',
                templateUrl : 'views/master/general/Distance/distanceList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/Distance/distanceCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.general.distance-Add', {
        url : '/general/distance/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'distanceAddCtrl',
                templateUrl : 'views/master/general/Distance/distanceAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/Distance/distanceAddCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.master.general.distance-Edit', {
        url : '/general/distance/edit',
        data : {
            title : 'Distance Edit'
        },
        views : {
            "content@app" : {
                controller : 'distanceAddCtrl',
                templateUrl : 'views/master/general/Distance/distanceAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/Distance/distanceAddCtrl.js' ]);
                    } ]
                }
            }
        }

    }).state('app.master.general.distance-View', {
     url : '/general/distance/view',
        data : {
            title : 'Distance View'
        },
        views : {
            "content@app" : {
                controller : 'distanceAddCtrl',
                templateUrl : 'views/master/general/Distance/distanceView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/Distance/distanceAddCtrl.js' ]);
                    } ]
                }
            }
        }

    })

    .state('app.master.general.finyear', {
        url : '/general/finyear',
        data : {
            title : 'Financial Year List'
        },
        views : {
            "content@app" : {
                controller : 'finyearCtrl',
                templateUrl : 'views/master/general/Financialyear/manageFinancialYear',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/Financialyear/manageFinancialYearCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.general.finyear-Add', {
        url : '/general/finyear/add',
        data : {
            title : 'Financial Year Add'
        },
        views : {
            "content@app" : {
                controller : 'financialYearAddCtrl',
                templateUrl : 'views/master/general/Financialyear/manageFinancialYearAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/Financialyear/manageFinancialYearAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.general.finyear-Edit', {
        url : '/general/finyear/edit',
        data : {
            title : 'Financial Year Edit'
        },
        views : {
            "content@app" : {
                controller : 'financialYearAddCtrl',
                templateUrl : 'views/master/general/Financialyear/manageFinancialYearAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/Financialyear/manageFinancialYearAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.general.govtstatutory', {
        url : '/general/govtstatutory',
        data : {
            title : 'Government Statutory'
        },
        views : {
            "content@app" : {
                controller : 'govtstatutoryCtrl',
                templateUrl : 'views/master/general/Governmentstatutory/govtstatutoryList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/Governmentstatutory/govtstatutoryCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.master.general.govtstatutory-Add', {
        url : '/general/govtstatutory/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'govtstatutoryAddCtrl',
                templateUrl : 'views/master/general/Governmentstatutory/govtstatutoryAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/Governmentstatutory/govtstatutoryAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.general.formmaster', {
        url : '/general/formmaster',
        data : {
            title : 'Form Master'
        },
        views : {
            "content@app" : {
                controller : 'formmasterCtrl',
                templateUrl : 'views/master/general/Formmaster/formmasterList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/Formmaster/formmasterCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.master.general.formmaster-Add', {
        url : '/general/formmaster/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'formmasterAddCtrl',
                templateUrl : 'views/master/general/Formmaster/formmasterAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/Formmaster/formmasterAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.phc', {
        abstract : true,
        data : {
            title : 'PHC'
        }
    })
    

    .state('app.crm.customer', {
        abstract : true,
        data : {
            title : 'Customer'
        }
    })
    
    .state('app.crm.territory', {
        abstract : true,
        data : {
            title : 'Territory'
        }
    })
    
      .state('app.crm.salescall', {
        abstract : true,
        data : {
            title : 'SalesCall'
        }
    })

    
      .state('app.crm.mrg', {
        abstract : true,
        data : {
            title : 'MRG'
        }
    })
    

    // Container PHC Rates
    .state('app.master.phc.rates', {
        url : '/phc/containerphcrates',
        data : {
            title : 'Container PHC Rates'
        },
        views : {
            "content@app" : {
                controller : 'containerphcratesCtrl',
                templateUrl : 'views/master/phc/containerphcrates/containerphcrates',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/phc/containerphcratesCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.phc.rates-add', {
        url : '/phc/containerphcrates/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'containerphcratesAddCtrl',
                templateUrl : 'views/master/phc/containerphcrates/containerphcrateAddPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/phc/containerphcratesAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.phc.rates-edit', {
        url : '/phc/containerphcrates/edit',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'containerphcratesEditCtrl',
                templateUrl : 'views/master/phc/containerphcrates/containerphcrateAddPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/phc/containerphcratesEditCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.phc.container', {
        url : '/phc/container',
        data : {
            title : 'PHC For Container'
        },
        views : {
            "content@app" : {
                controller : 'PhcContainerCtrl',
                templateUrl : 'views/master/phc/phcContainerPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/phc/PhcContainerCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.phc.phcContainerAdd', {
        url : '/phc/phcContainerAdd',
        data : {
            title : 'PhcContainerAdd'
        },
        views : {
            "content@app" : {
                controller : 'PhcContainerCtrlAdd',
                templateUrl : 'views/master/phc/phcContainerAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/phc/PhcContainerCtrlAdd.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.phc.billdocumentAdd', {
        url : '/phc/billAdd',
        data : {
            title : 'Bill Add'
        },
        views : {
            "content@app" : {
                controller : 'billAddCtrl',
                templateUrl : 'views/master/billdocument/billdocumentAddpage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/billdocument/billdocumentAdd.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.phc.billdocumentEdit', {
        url : '/phc/billEdit',
        data : {
            title : 'Bill Edit'
        },
        views : {
            "content@app" : {
                controller : 'billAddCtrl',
                templateUrl : 'views/master/billdocument/billdocumentAddpage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/billdocument/billdocumentAdd.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.phc.bill', {
        url : '/phc/bill',
        data : {
            title : 'Bill View'
        },
        views : {
            "content@app" : {
                controller : 'billController',
                templateUrl : 'views/master/billdocument/billdocumentListPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/billdocument/billdocumentListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    // company group form state added by anandan]

    .state('app.master.general.companygroup', {
        abstract : true,
        data : {
            title : 'Company Group'
        }
    })

    .state('app.master.general.companygroup.list', {
        url : '/general/companygroup/list',
        data : {
            title : ''
        },
        views : {
            "content@app" : {
                controller : 'CompanyGroupCtrl',
                templateUrl : 'views/master/general/CompanyGroup/companyGroupListPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/CompanyGroup/companyGroupCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.general.companygroup.add', {
        url : '/general/companygroup/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'CompanyGroupAddCtrl',
                templateUrl : 'views/master/general/CompanyGroup/companyGroupAddPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/CompanyGroup/companyGroupAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.general.companygroup.edit', {
        url : '/general/companygroup/edit',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'CompanyGroupEditCtrl',
                templateUrl : 'views/master/general/CompanyGroup/companyGroupAddPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/CompanyGroup/companyGroupEditCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.employee', {
        abstract : true,
        data : {
            title : 'Employee'
        }
    })

    .state('app.master.employee.empdetails', {
        url : '/empdetails',
        data : {
            title : 'Employee Details'
        },
        views : {
            "content@app" : {
                controller : 'empdetailsCtrl',
                templateUrl : 'views/hr/empdetails/empdetailsList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/hr/empdetails/empdetailsCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.employee.designation', {
        url : '/designation',
        data : {
            title : 'Designation'
        },
        views : {
            "content@app" : {
                controller : 'designationCtrl',
                templateUrl : 'views/hr/designation/designationList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/hr/designation/designationCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.master.employee.designation-Add', {
        url : '/designation/add',
        data : {
            title : 'Designation Add'
        },
        views : {
            "content@app" : {
                controller : 'designationAddCtrl',
                templateUrl : 'views/hr/designation/designationAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/hr/designation/designationAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.employee.designation-Edit', {
        url : '/designation/edit',
        data : {
            title : 'Designation Edit'
        },
        views : {
            "content@app" : {
                controller : 'designationAddCtrl',
                templateUrl : 'views/hr/designation/designationAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/hr/designation/designationAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.employee.designation-view', {
        url : '/designation/view',
        data : {
            title : 'Designation View'
        },
        views : {
            "content@app" : {
                controller : 'designationAddCtrl',
                templateUrl : 'views/hr/designation/designationView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/hr/designation/designationAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.employee.department', {
        url : '/department',
        data : {
            title : 'Department'
        },
        views : {
            "content@app" : {
                controller : 'departmentCtrl',
                templateUrl : 'views/hr/department/departmentList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/hr/department/departmentCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.master.employee.department-Add', {
        url : '/department/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'departmentAddCtrl',
                templateUrl : 'views/hr/department/departmentAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/hr/department/departmentAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.employee.department-Edit', {
        url : '/department/edit',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'departmentAddCtrl',
                templateUrl : 'views/hr/department/departmentAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/hr/department/departmentAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.employee.empmaster', {
        url : '/empmaster',
        data : {
            title : 'User Master'
        },
        views : {
            "content@app" : {
                controller : 'empmasterCtrl',
                templateUrl : 'views/hr/empmaster/empmasterList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/hr/empmaster/empmasterCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.master.employee.empmaster-Add', {
        url : '/empmaster/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'empmasterAddCtrl',
                templateUrl : 'views/hr/empmaster/empmasterAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/hr/empmaster/empmasterAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.employee.empmaster-Edit', {
        url : '/empmaster/edit',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'empmasterEditCtrl',
                templateUrl : 'views/hr/empmaster/empmasterAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/hr/empmaster/empmasterAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.employee.empmaster-View', {
        url : '/empmaster/view',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'empmasterEditCtrl',
                templateUrl : 'views/hr/empmaster/empmasterView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/hr/empmaster/empmasterAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    // CustomerGroup Master

    .state('app.master.customer.customergroup', {
        url : '/customer/customergroup',
        data : {
            title : 'CustomerGroup List'
        },
        views : {
            "content@app" : {
                controller : 'customergroupCtrl',
                templateUrl : 'views/master/customer/customergroup/customergroupList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/customer/customergroup/customergroupCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    
     .state('app.master.sector.sectorgroup', {
        url : '/sector/sectorgroup',
        data : {
            title : 'SectorGroup List'
        },
        views : {
            "content@app" : {
                controller : 'sectorgroupCtrl',
                templateUrl : 'views/master/customer/customergroup/sectorgroupList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/customer/customergroup/sectorgroupCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
     .state('app.master.sector.sectorgroup-add', {
        url : '/sector/sectorgroupAdd',
        data : {
            title : 'SectorGroupAdd'
        },
        views : {
            "content@app" : {
                controller : 'sectorgroupAddCtrl',
                templateUrl : 'views/master/customer/customergroup/sectorgroupAddPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/customer/customergroup/sectorgroupAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.customer.customergroup-add', {
        url : '/customer/customergroupAdd',
        data : {
            title : 'customergroupAdd'
        },
        views : {
            "content@app" : {
                controller : 'customergroupAddCtrl',
                templateUrl : 'views/master/customer/customergroup/customergroupAddPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/customer/customergroup/customergroupAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    
     .state('app.master.sector.sectorgroup-edit', {
        url : '/sector/sectorgroupEdit',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'sectorgroupEditCtrl',
                templateUrl : 'views/master/customer/customergroup/sectorgroupAddPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/customer/customergroup/sectorgroupEditCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
        .state('app.master.sector.sectorgroup-view', {
        url : '/sector/sectorgroupView',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'sectorgroupViewCtrl',
                templateUrl : 'views/master/customer/customergroup/sectorgroupViewPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/customer/customergroup/sectorgroupViewCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.customer.customergroup-edit', {
        url : '/customer/customergroupEdit',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'CustomerGroupEditCtrl',
                templateUrl : 'views/master/customer/customergroup/customergroupAddPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/customer/customergroup/customergroupEditCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.customer.customergroup-view', {
        url : '/customer/customergroupView',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'CustomerGroupViewCtrl',
                templateUrl : 'views/master/customer/customergroup/customergroupViewPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/customer/customergroup/customergroupViewCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    // Project declaration

        //list
    .state('app.master.general.projectdeclaration', {
        url : '/general/projectdeclaration/List',
        data : {
            title : 'Project Declaration'
        },
        views : {
            "content@app" : {
                controller : 'serviceReportFormatlistCtrl',
                templateUrl : 'views/operations/loading/service/serviceReportFormatlist',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/service/serviceReportFormatListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    //add
    .state('app.master.general.projectdeclaration-add', {
        url : '/general/projectdeclaration/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'serviceReportFormataddCtrl',
                templateUrl : 'views/operations/loading/service/serviceReportFormatAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/service/serviceReportFormatAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
     .state('app.master.general.projectdeclaration-addCode', {
        url : '/general/projectdeclaration/add/:serviceCode/:serviceName',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'serviceReportFormataddCtrl',
                templateUrl : 'views/operations/loading/service/serviceReportFormatAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/service/serviceReportFormatAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
     //edit
    .state('app.master.general.projectdeclaration-edit', {
        url : '/general/projectdeclaration/:serviceNo',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'serviceReportFormataddCtrl',
                templateUrl : 'views/operations/loading/service/serviceReportFormatAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/service/serviceReportFormatAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    //view
    .state('app.master.general.projectdeclaration-view', {
     url : '/general/projectdeclaration/View/:serviceNo',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'serviceReportFormataddCtrl',
                templateUrl : 'views/operations/loading/service/serviceReportFormatView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/service/serviceReportFormatAddCtrl.js' ]);
                    } ]
                }
            }
        }

    });
    //Porject declaraction Ends
   
    
    
    
    $stateProvider.state('app.master.lead', {
        abstract : true,
        data : {
            title : 'Lead'
        }
    }).state('app.master.lead.viewLead', {
        url : '/general/lead/viewLead',
        data : {
            title : 'Manage Lead'
        },
        views : {
            "content@app" : {
                controller : 'leadMasterCtrl',
                templateUrl : 'views/master/general/lead/LeadList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/lead/LeadCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.master.lead.viewLead-add', {
        url : '/general/lead/Add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'leadMasterAddCtrl',
                templateUrl : 'views/master/general/lead/LeadAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/lead/LeadAddCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.master.dashboard', {
        url : '/home/dashboard',
        data : {
            title : 'Details'
        },
        views : {
            "content@app" : {
                controller : 'DashBoardCtrl',
                templateUrl : 'views/layout/dashboard',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/dashboard.js' ]);
                    } ]
                }
            }
        }
    })
    .state('app.master.user.dashboardAccess', {
        url : '/user/dashboardAccess',
        data : {
            title : 'Dashboard Access Setup'
        },
        views : {
            "content@app" : {
                controller : 'dashboardAccessCtrl',
                templateUrl : 'views/master/user/dashboardAccess/dashboardAccess',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/user/dashboardAccess/dashboardAccessCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.general.activitymaster-add', {
        url : '/general/activitymaster/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'activityMasterAddCtrl',
                templateUrl : 'views/master/general/activityMaster/activityMasterAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/activityMaster/activityMasterAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.general.activitymaster-list', {
        url : '/general/activitymaster',
        data : {
            title : 'Activity Master'
        },
        views : {
            "content@app" : {
                controller : 'acitivityMasterCtrl',
                templateUrl : 'views/master/general/activityMaster/acitivityMasterListPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/activityMaster/acitivityMasterCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.general.activitymaster-edit', {
        url : '/general/activityMaster/Edit/:activityNumber',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'activityMasterEditCtrl',
                templateUrl : 'views/master/general/activityMaster/activityMasterAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/activityMaster/activityMasterAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    // Misc Activity Type
    .state('app.master.general.miscactivitytype-add', {
        url : '/general/miscactivitytype/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'miscActivityTypeAddCtrl',
                templateUrl : 'views/master/general/miscActivityType/miscActivityTypeAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/miscActivityType/miscActivityTypeAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.general.miscactivitytype-list', {
        url : '/general/miscactivitytype',
        data : {
            title : 'Misc Activity Type'
        },
        views : {
            "content@app" : {
                controller : 'miscActivityTypeCtrl',
                templateUrl : 'views/master/general/miscActivityType/miscActivityTypeListPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/miscActivityType/miscActivityTypeCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.general.miscactivitytype-edit', {
        url : '/general/miscActivityType/Edit/:activityNumber',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'miscActivityTypeEditCtrl',
                templateUrl : 'views/master/general/miscActivityType/miscActivityTypeAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/miscActivityType/miscActivityTypeAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    // end Misc Activity Type
.state('app.master.thcatuqr', {
        url : '/master/thcatuqr',
        data : {
            title : 'THC AT UQR'
        },
        views : {
            "content@app" : {
                controller : 'thcatqtyCtrl',
                templateUrl : 'views/master/thcatuqr',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/thcatuqr.js' ]);
                    } ]
                }
            }
        }
    })
    .state('app.master.desktopApp', {
        url : '/master/desktopApp',
        data : {
            title : 'Desktop Application'
        },
        views : {
            "content@app" : {
                controller : 'desktopAppCtrl',
                templateUrl : 'views/master/desktopApp',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/desktopApp.js' ]);
                    } ]
                }
            }
        }
    })
    
    // PHC For Customer
    .state('app.master.phc.phcForCustomer', {
        url : '/phc/phcForCustomer/list',
        data : {
            title : 'Customer-PHC Payer Mapping'
        },
        views : {
            "content@app" : {
                controller : 'phcForCustomerListCtrl',
                templateUrl : 'views/master/phc/phcForCustomer/phcForCustomerList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/phc/phcForCustomer/phcForCustomerCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.phc.phcForCustomerAdd', {
        url : '/phc/phcForCustomer/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'phcForCustomerAddCtrl',
                templateUrl : 'views/master/phc/phcForCustomer/phcForCustomerAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/phc/phcForCustomer/phcForCustomerCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    
     // PHC Exclusion
    .state('app.master.phc.phcExclusion', {
        url : '/phc/phcExclusion/list',
        data : {
            title : 'PHC- Exclusion'
        },
        views : {
            "content@app" : {
                controller : 'phcExclusionListCtrl',
                templateUrl : 'views/master/phc/phcExclusion/phcExclusionList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/phc/phcExclusion/phcExclusionCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.phc.phcExclusionAdd', {
        url : '/phc/phcExclusion/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'phcExclusionAddCtrl',
                templateUrl : 'views/master/phc/phcExclusion/phcExclusionAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/phc/phcExclusion/phcExclusionCtrl.js' ]);
                    } ]
                }
            }
        }
    })
     .state('app.master.phc.phcExclusionEdit', {
            url : '/phc/phcExclusion/edit/:id',
            
            data : {
                title : 'Edit'
            },
            views : {
                "content@app" : {
                    controller : 'phcExclusionAddCtrl',
                    templateUrl : 'views/master/phc/phcExclusion/phcExclusionAdd',
                    resolve : {
                        deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                            return $ocLazyLoad.load([ 'js/app/master/phc/phcExclusion/phcExclusionCtrl.js' ]);
                        } ]
                    }
                }
            }
        })
    .state('app.master.user.supportMail', {
        url : '/user/supportMail',
        data : {
            title : 'Support Mail'
        },
        views : {
            "content@app" : {
                controller : 'supportMailCtrl',
                templateUrl : 'views/master/user/supportMailPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/user/property/supportMailCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    

.state('app.master.user.supportMailSummary', {
    url : '/user/supportMailSummary ',
    data : {
        title : 'Support Mail Summary'
    },
    views : {
        "content@app" : {
            controller : 'supportMailSummaryCtrl',
            templateUrl : 'views/master/user/supportMailSummary',
            resolve : {
                deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                    return $ocLazyLoad.load([ 'js/app/master/user/property/supportMailSummaryCtrl.js' ]);
                } ]
            }
        }
    }
})






//Recently Changed
.state('app.master.user.recentlyChanged', {
        url : '/user/recentlyChangedList',
        data : {
            title : 'Recently Changed'
        },
        views : {
            "content@app" : {
                controller : 'RecentlyChangedCtrl',
                templateUrl : 'views/master/user/recentlyChanged/recentlyChangedList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/user/recentlyChanged/recentlyChangedCtrl.js' ]);
                    } ]
                }
            }
        }
    })
 .state('app.master.user.recentlyChanged.recentlyChangedAdd', {
        url : '/user/recentlyChangedAdd',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'RecentlyChangedAddCtrl',
                templateUrl : 'views/master/user/recentlyChanged/recentlyChangedAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/user/recentlyChanged/recentlyChangedAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
 .state('app.master.user.recentlyChanged.recentlyChangedEdit', {
        url : '/user/recentlyChangedEdit/:recentlyChangedCode',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'RecentlyChangedAddCtrl',
                templateUrl : 'views/master/user/recentlyChanged/recentlyChangedAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/user/recentlyChanged/recentlyChangedAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    
//User Entry List
.state('app.master.user.userEntries', {
        url : '/user/userEntryList',
        data : {
            title : 'User Entries'
        },
        views : {
            "content@app" : {
                controller : 'UserEntryCtrl',
                templateUrl : 'views/master/user/UserEntry/UserEntryList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/user/UserEntry/UserEntryCtrl.js' ]);
                    } ]
                }
            }
        }
    })
//payerGroup Master


  .state('app.master.payer', {
        abstract : true,
        data : {
            title : 'Payer'
        }
    })
 
.state('app.master.payer.payergroup', {
    url : '/payer/payergroup',
    data : {
        title : 'PayerGroup View'
    },
    views : {
        "content@app" : {
            controller : 'PayerGroupCtrl',
            templateUrl : 'views/master/payer/payergroup/payergroupList',
            resolve : {
                deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                    return $ocLazyLoad.load([ 'js/app/master/payer/payergroup/payergroupCtrl.js' ]);
                } ]
            }
        }
    }
})

      .state('app.master.payer.payergroup-add', {
        url : '/payer/payergroupAdd',
        data : {
            title : 'payergroupAdd'
        },
        views : {
            "content@app" : {
                controller : 'PayergroupAddCtrl',
                templateUrl : 'views/master/payer/payergroup/payergroupAddPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/payer/payergroup/payergroupAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.payer.payergroup-edit', {
        url : '/payer/payergroupEdit',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'PayerGroupEditCtrl',
                templateUrl : 'views/master/payer/payergroup/payergroupAddPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/payer/payergroup/payergroupEditCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    
    
      .state('app.master.general.location', {
        url : '/general/location',
        data : {
            title : 'Location'
        },
        views : {
            "content@app" : {
                controller : 'locationCtrl',
                templateUrl : 'views/master/general/Distance/locationList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/Distance/locationCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.general.location-Add', {
        url : '/general/location/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'locationAddCtrl',
                templateUrl : 'views/master/general/Distance/locationAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/Distance/locationAddCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.master.general.location-Edit', {
        url : '/general/location/edit',
        data : {
            title : 'Location Edit'
        },
        views : {
            "content@app" : {
                controller : 'locationAddCtrl',
                templateUrl : 'views/master/general/Distance/locationAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/Distance/locationAddCtrl.js' ]);
                    } ]
                }
            }
        }

    }).state('app.master.general.location-View', {
     url : '/general/location/view',
        data : {
            title : 'Location View'
        },
        views : {
            "content@app" : {
                controller : 'locationAddCtrl',
                templateUrl : 'views/master/general/Distance/locationView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/Distance/locationAddCtrl.js' ]);
                    } ]
                }
            }
        }

    })
      .state('app.master.consolerr', {
        abstract : true,
        data : {
            title : 'Console Error'
        }
    })
    
    .state('app.master.consolerr.list', {
    url : '/consolerr/list',
    data : {
        title : 'List'
    },
    views : {
        "content@app" : {
            controller : 'consolerrorListCtrl',
            templateUrl : 'views/master/consolerr/consolErrorList',
            resolve : {
                deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                    return $ocLazyLoad.load([ 'js/app/master/consolerr/consolerrorListCtrl.js' ]);
                } ]
            }
        }
    }
})

 //JS/JSP File Override Starts

    .state('app.master.fileoverride', {
        abstract : true,
        data : {
            title : 'Manage JS/JSP File Override'
        }
    })

    .state('app.master.fileoverride.list', {
        url : '/fileoverride/list',
        data : {
            title : 'JS/JSP File Override'
        },
        views : {
            "content@app" : {
                controller : 'fileOverrideCtrl',
                templateUrl : 'views/master/fileoverride/fileOverridePage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/fileoverride/fileOverrideCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    
    
    .state('app.master.general.portcostCalc', {
    url : '/portcostCalc/list',
    data : {
        title : 'List'
    },
    views : {
        "content@app" : {
            controller : 'portcostCalcListCtrl',
            templateUrl : 'views/master/general/portcostCalc/porttariffcalcList',
            resolve : {
                deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                    return $ocLazyLoad.load([ 'js/app/master/general/portcostCalc/portcostCalcCtrl.js' ]);
                } ]
            }
        }
    }
})

.state('app.master.general.portcostCalc-add', {
        url : '/portcostCalc/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'PortCostDetailAddCtrl',
                templateUrl : 'views/master/general/portcostCalc/portCostDetailAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/portcostCalc/portcostCalcCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.master.general.portcostCaledit', {
        url : '/portcostCalc/edit/:tariffcode',
        data : {
            title : 'Port Tariff Details'
        },
        views : {
            "content@app" : {
                controller : 'PortCostDetailEditCtrl',
                templateUrl : 'views/master/general/portcostCalc/portCostDetailAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/portcostCalc/portcostCalcCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    
    //query editor
    
    
    /*
    .state('app.master.query', {
        abstract : true,
        data : {
            title : 'Manage Query'
        }
    })

    .state('app.master.query.list', {
        url : '/queryeditor/list',
        data : {
            title : 'Query Editor'
        },
        views : {
            "content@app" : {
                controller : 'queryListCtrl',
                templateUrl : 'views/master/query/queryList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/query/queryListCtrl.js' ]);
                    } ]
                }
            }
        }
    })
*/
    
    
    $stateProvider.state('app.master.query', {
        abstract : true,
        data : {
            title : 'User'
        }
    })

    .state('app.master.query.queryeditor', {
        url : '/query/queryeditor',
        data : {
            title : 'Query Editor'
        },
        views : {
            "content@app" : {
                controller : 'queryMasterListCtrl',
                templateUrl : 'views/master/query/queryMasterPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/query/queryMasterCtrl.js' ]);
                    } ]
                }
            }
        }
    })       
    
    .state('app.master.query.dbdata', {
        url : '/query/dbdata',
        data : {
            title : 'DataBase Data'
        },
        views : {
            "content@app" : {
                controller : 'dbdataListCtrl',
                templateUrl : 'views/master/query/dbdataPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/query/dbdataCtrl.js' ]);
                    } ]
                }
            }
        }
    })  
                   

 // Direct Billing Misc Activity Type
 .state('app.master.general.directbillingmiscactivitytype-add', {
 url : '/general/directbillingmiscactivitytype/add',
 data : {
 title : 'Add'
 },
 views : {
 "content@app" : {
 controller : 'directBillingMiscActivityTypeAddCtrl',
 templateUrl : 'views/master/general/directBillingMiscActivityType/DirectBillingMiscActivityTypeAdd',
 resolve : {
 deps : [ '$ocLazyLoad', function($ocLazyLoad) {
 return $ocLazyLoad.load([ 'js/app/master/general/directBillingMiscActivityType/directBillingMiscActivityTypeAddCtrl.js' ]);

 } ]
 }
 }
 }
 })

 .state('app.master.general.directbillingmiscactivitytype-list', {
 url : '/general/directbillingmiscactivitytype',
 data : {
 title : 'Direct Billing Misc Activity Type'
 },
 views : {
 "content@app" : {
 controller : 'directBillingMiscActivityTypeCtrl',
 templateUrl : 'views/master/general/directBillingMiscActivityType/DirectBillingMiscActivityTypeListPage',
 resolve : {
 deps : [ '$ocLazyLoad', function($ocLazyLoad) {
 return $ocLazyLoad.load([ 'js/app/master/general/directBillingMiscActivityType/directBillingMiscActivityTypeCtrl.js' ]);

 } ]
 }
 }
 }
 })

 .state('app.master.general.directbillingmiscactivitytype-edit', {
 url : '/general/directBillingMiscActivityType/Edit/:activityNumber',
 data : {
 title : 'Edit'
 },
 views : {
 "content@app" : {
 controller : 'directBillingMiscActivityTypeEditCtrl',
 templateUrl : 'views/master/general/directBillingMiscActivityType/DirectBillingMiscActivityTypeAdd',
 resolve : {
 deps : [ '$ocLazyLoad', function($ocLazyLoad) {
 return $ocLazyLoad.load([ 'js/app/master/general/directBillingMiscActivityType/directBillingMiscActivityTypeAddCtrl.js' ]);
 } ]
 }
 }
 }
 })
 // end Direct Billing Misc Activity Type
 
 //staff master start
 .state('app.master.employee.staffmaster', {
        url : '/staffmaster',
        data : {
            title : 'Staff Master'
        },
        views : {
            "content@app" : {
                controller : 'staffmasterCtrl',
                templateUrl : 'views/hr/staffmaster/staffmasterList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/hr/staffmaster/staffmasterCtrl.js' ]);
                    } ]
                }
            }
        }
    })
     .state('app.master.employee.staffmaster-Add', {
        url : '/staffmaster/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'staffmasterAddCtrl',
                templateUrl : 'views/hr/staffmaster/staffmasterAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/hr/staffmaster/staffmasterAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.master.employee.staffmaster-Edit', {
        url : '/staffmaster/edit',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'staffmasterAddCtrl',
                templateUrl : 'views/hr/staffmaster/staffmasterAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/hr/staffmaster/staffmasterAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
     .state('app.master.employee.staffmaster-View', {
        url : '/staffmaster/View',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'staffmasterAddCtrl',
                templateUrl : 'views/hr/staffmaster/staffmasterView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/hr/staffmaster/staffmasterAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
 //staff master end
 
  .state('app.master.general.exportlog', {
        url : '/general/exportlog',
        data : {
            title : 'Export Log'
        },
        views : {
            "content@app" : {
                controller : 'exportlogCtrl',
                templateUrl : 'views/master/general/Exportlog/exportlogList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/Exportlog/exportlogCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
     //ADPortLog
    
    .state('app.master.general.ADPortLog', {
        url : '/general/ADPortLog',
        data : {
            title : 'AD Port Log'
        },
        views : {
            "content@app" : {
                controller : 'ADPort	LogCtrl',
                templateUrl : 'views/master/general/ADPortLog/ADPortLogList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/ADPortLog/ADPortLogCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
         //VoyageSyncLog
    
    .state('app.master.general.VoyageSyncLog', {
        url : '/general/VoyageSyncLog',
        data : {
            title : 'Voyage Sync Log'
        },
        views : {
            "content@app" : {
                controller : 'VoyageSyncLogCtrl',
                templateUrl : 'views/master/general/VoyageSyncLog/VoyageSyncLogList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/VoyageSyncLog/VoyageSyncLogCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    	
    .state('app.master.general.masterVoyageSyncLog', {
        url : '/general/MasterSyncLog',
        data : {
            title : 'Master Voyage Sync Log'
        },
        views : {
            "content@app" : {
                controller : 'MasterSyncLogCtrl',
                templateUrl : 'views/master/general/MasterSyncLog/masterSyncLog',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/VoyageSyncLog/VoyageSyncLogCtrl.js' ]);
                    } ]
                }
            }
        }
    })
     
      // Start Customer Code Creation
      
     .state('app.master.general.customercodecreation', {
        url : '/general/CustomerPayerCodeCreate/list',
        data : {
            title : 'Customer/Payer Code Creation'
        },
        views : {
            "content@app" : {
                controller : 'CustCCListCtrl',
                templateUrl : 'views/master/general/custCodeCretList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/custCodeCretListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.general.customercodecreation-add', {
        url : '/general/CustomerPayerCodeCreate/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'CustCCAddCtrl',
                templateUrl : 'views/master/general/custCodeCretAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/custCodeCretAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.general.customercodecreation-edit', {
        url : '/general/CustomerPayerCodeCreate/edit',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'CustCCEditCtrl',
                templateUrl : 'views/master/general/custCodeCretEdit',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/custCodeCretEditCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.master.general.customercodecreation-view', {
        url : '/general/CustomerPayerCodeCreate/view',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'CustCCEditCtrl',
                templateUrl : 'views/master/general/custCodeCretView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/custCodeCretEditCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    // End Customer Code Creation
    
    
    //  Utilization Report
    .state('app.master.vessel.utilizationReport', {
        url : '/vessel/utilizationReport',
        data : {
            title : 'Utilization Report'
        },
        views : {
            "content@app" : {
                controller : 'utilizationReportCtrl',
                templateUrl : 'views/master/vessel/utilizationReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/vessel/utilizationReportCtrl.js' ]);
                    } ]
                }
            }
        }
    })
     /*  // holiday calendar
    .state('app.master.holidaycalendar', {
        url : '/master/holidaycalendar',
        data : {
            title : 'Holiday Calendar'
        },
        views : {
            "content@app" : {
                controller : 'holidaycalendarCtrl',
                templateUrl : 'views/master/vessel/holidayCalendar',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/vessel/holidayCalendarCtrl.js' ]);
                    } ]
                }
            }
        }
    })*/
    
    
    /*.state('app.master.holidaycalendar.list', {
        url : '/master/holidaycalendarList',
        data : {
            title : 'Holiday Calendar List'
        },
        views : {
            "content@app" : {
                controller : 'holidayCalendarListCtrl',
                templateUrl : 'views/master/vessel/holidayCalendarList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/vessel/holidayCalendarList.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.holidaycalendar.add', {
        url : '/master/holidaycalendarAdd',
        data : {
            title : 'Holiday Calendar Add'
        },
        views : {
            "content@app" : {
                controller : 'holidayCalendarAddCtrl',
                templateUrl : 'views/master/vessel/holidayCalendar',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/vessel/holidayCalendarCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.master.holidaycalendar.view', {
        url : '/master/holidaycalendarView',
        data : {
            title : 'Holiday Calendar View'
        },
        views : {
            "content@app" : {
                controller : 'holidayCalendarViewCtrl',
                templateUrl : 'views/master/vessel/calendarView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/vessel/calendarViewCtrl.js' ]);
                    } ]
                }
            }
        }
    })*/
    
     //  Vessel Consumption List
    .state('app.master.vessel.consumption', {
        url : '/vessel/vesselConsumption/list',
        data : {
            title : 'vessel Consumption'
        },
        views : {
            "content@app" : {
                controller : 'vesselConsumptionListCtrl',
                templateUrl : 'views/master/vessel/vesselConsumptionList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/vessel/vesselConsumptionlist.js' ]);
                    } ]
                }
            }
        }
    })
    
    //  Vessel Consumption Add
    .state('app.master.vessel.vesselConsumptionAdd', {
        url : '/vessel/vesselConsumption/Add',
        data : {
            title : 'vessel Consumption ADD'
        },
        views : {
            "content@app" : {
                controller : 'vesselConsumptionAddCtrl',
                templateUrl : 'views/master/vessel/vesselConsumptionAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/vessel/vesselConsumptionadd.js' ]);
                    } ]
                }
            }
        }
    })
    
    //  Vessel Consumption Edit
    .state('app.master.vessel.vesselConsumptionedit', {
        url : '/vessel/vesselConsumption/edit/',
        data : {
            title : 'vessel Consumption EDIT'
        },
        views : {
            "content@app" : {
                controller : 'vesselConsumptionEditCtrl',
                templateUrl : 'views/master/vessel/vesselConsumptionAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/vessel/vesselConsumptionadd.js' ]);
                    } ]
                }
            }
        }
    })
    
    //Agency tariff Master File Start 
     .state('app.master.general.Agencytariffmasterfile', {
        url : '/master/tariffmaster/Agencytariffmasterfilelist',
        data : {
            title : 'Agencytariffmasterfilelist'
        },
        views : {
            "content@app" : {
                controller : 'AgencytariffmasterfilelistCtrl',
                templateUrl : 'views/master/tariffmaster/agencytariffmasterfileList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/tariffmaster/agencytariffmasterfileListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.general.Agencytariffmasterfile-Add', {
        url : '/master/tariffmaster/Agencytariffmasterfile/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'AgencytariffmasterfileeAddCtrl',
                templateUrl : 'views/master/tariffmaster/agencytariffmasterfileAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/tariffmaster/agencytariffmasterfileAddCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.master.general.Agencytariffmasterfile-Edit', {
        url : '/master/tariffmaster/Agencytariffmasterfile/edit/:atmidcode',
        data : {
            title : 'Agencytariffmasterfile Edit'
        },
        views : {
            "content@app" : {
                controller : 'AgencytariffmasterfileeEditCtrl',
                templateUrl : 'views/master/tariffmaster/agencytariffmasterfileAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/tariffmaster/agencytariffmasterfileAddCtrl.js' ]);
                    } ]
                }
            }
        }

    }).state('app.master.general.Agencytariffmasterfile-View', {
     url : '/master/tariffmaster/Agencytariffmasterfile/view/:atmidcode',
        data : {
            title : 'Agencytariffmasterfile View'
        },
        views : {
            "content@app" : {
                controller : 'AgencytariffmasterfileeViewCtrl',
                templateUrl : 'views/master/tariffmaster/agencytariffmasterfileView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/tariffmaster/agencytariffmasterfileAddCtrl.js' ]);
                    } ]
                }
            }
        }

    })
    //end
    
    //Port tariff Master File Start 
     .state('app.master.general.Porttariffmasterfile', {
        url : '/master/tariffmaster/Porttariffmasterfilelist',
        data : {
            title : 'Porttariffmasterfilelist'
        },
        views : {
            "content@app" : {
                controller : 'PorttariffmasterfilelistCtrl',
                templateUrl : 'views/master/tariffmaster/porttariffmasterfileList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/tariffmaster/porttariffmasterfileListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.master.general.Porttariffmasterfile-Add', {
        url : '/master/tariffmaster/Porttariffmasterfile/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'PorttariffmasterfileAddCtrl',
                templateUrl : 'views/master/tariffmaster/porttariffmasterfileAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/tariffmaster/porttariffmasterfileAddCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.master.general.Porttariffmasterfile-Edit', {
        url : '/master/tariffmaster/Porttariffmasterfile/edit/:ptmidcode',
        data : {
            title : 'Agencytariffmasterfile Edit'
        },
        views : {
            "content@app" : {
                controller : 'PorttariffmasterfileEditCtrl',
                templateUrl : 'views/master/tariffmaster/porttariffmasterfileAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/tariffmaster/porttariffmasterfileAddCtrl.js' ]);
                    } ]
                }
            }
        }

    }).state('app.master.general.Porttariffmasterfile-View', {
     url : '/master/tariffmaster/Porttariffmasterfile/view/:ptmidcode',
        data : {
            title : 'Agencytariffmasterfile View'
        },
        views : {
            "content@app" : {
                controller : 'PorttariffmasterfileViewCtrl',
                templateUrl : 'views/master/tariffmaster/porttariffmasterfileView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/tariffmaster/porttariffmasterfileAddCtrl.js' ]);
                    } ]
                }
            }
        }

    })
    //end
    
    	// Customer
//	$stateProvider.state('app.master.user.rca', {
//        abstract : true,
//        data : {
//            title : 'Customer'
//        }
//    })

		// customer
	
    
    // Customer Master
		.state('app.crm.customer.customerlist', {
			url: '/customer/list',
			data: {
				title: 'Customer List'
			},
			views: {
				"content@app": {
					controller: 'customerMasterCtrl',
					templateUrl: 'views/finance/controlscreen/customer/customerList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/customer/customerMasterCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.crm.customer.customer-add', {
			url: '/customer/addpage',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'CustomerMasterAddCtrl',
					templateUrl: 'views/finance/controlscreen/customer/customerMasterAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/customer/customerMasterAddCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.crm.customer.customer-addactive', {
			url: '/customer/addactive',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'CustomerMasterAddCtrl',
					templateUrl: 'views/finance/controlscreen/customer/customeraddactive',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/customer/customerMasterAddCtrl.js']);
						}]
					}
				}
			}
		})
			
			/*.state('app.crm.customer.list', {
        url : '/customer/List',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'customerListCtrl',
                templateUrl : 'views/master/crmCustomer/customerList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/crmCustomer/customerListCtrl.js' ]);
                    }]
                }
            }
        }
    })

		.state(
			'app.crm.customer.add',
			{
				url: '/customer/Add',
				data: {
					title: 'Add'
				},
				 views : {
				"content@app" : {
				controller: 'customerAddCtrl',
				templateUrl: 'views/master/crmCustomer/customerAdd',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/crmCustomer/customerAddCtrl.js'])
						}]
				}
				}
				 }

			})

		.state(
			'app.crm.customer.edit',
			{
				url: '/customer/Edit',
				data: {
					title: 'Edit'
				},
				 views : {
				"content@app" : {
				controller: 'customerAddCtrl',
				templateUrl: 'views/master/crmCustomer/customerAdd',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/crmCustomer/customerAddCtrl.js'])
						}]
				}
				}
				 }

			})
		.state(
			'app.crm.customer.view',
			{
				url: '/customer/View',
				data: {
					title: 'View'
				},
				 views : {
						"content@app" : {
				controller: 'customerAddCtrl',
				templateUrl: 'views/master/crmCustomer/customerView',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/crmCustomer/customerAddCtrl.js'])
						}]
				}
						}
				 }

			})*/
    
			
		.state('app.crm.salesplancalend', {
						        abstract : true,
						        data : {
						            title : 'Pre Plan Calendar'
						        }
						    })		//SALES PLAN CALENDAR
						
						
						
							 .state(
						'app.crm.salesplancalend.list',
						{
							url : '/master/inventory/salesPlanCalender',
							data : {
								title : 'List'
							},
							 views : {
									"content@app" : {
							controller : 'salesplancalendListCtrl',
							templateUrl : 'views/master/inventory/salesforecastingentry/salesplancalendList',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/salesforecastingentry/salesplancalendListCtrl.js' ]);
										} ]
							}
									}
							 }
						})
						
						 .state(
						'app.crm.salesplancalend.add',
						{
							url : '/master/inventory/salesPlanCalenderAdd',
							data : {
								title : 'Add'
							},
							 views : {
									"content@app" : {
							controller : 'salesplancalendAddCtrl',
							templateUrl : 'views/master/inventory/salesforecastingentry/salesplancalendAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/salesforecastingentry/salesplancalendAddCtrl.js' ]);
										} ]
							}
									}
							 }
						})
						
						.state(
			             'app.crm.salesplancalend.salesplancalendEdit',
			              {
				           url: '/crm/salesplancalend/Edit/:calCode/:prePlanId',
				           data: {
				           title: 'Edit'
				          },
				          views : {
								"content@app" : {
				           controller: 'salesplancalendAddCtrl',
				           templateUrl: 'views/master/inventory/salesforecastingentry/salesplancalendView',
				           resolve: {
				           deps: [
						       '$ocLazyLoad',
						        function($ocLazyLoad) {
							    return $ocLazyLoad
								.load(['js/app/master/inventor/salesforecastingentry/salesplancalendAddCtrl.js'])
						    }]
				          }
								}
				          }
				          
                        })
						
                        
                        //Sales Call List
							.state(
					'app.crm.salescall.list',
					{
						url : '/sales/list',
						data : {
							title : 'List'
						},
						 views : {
								"content@app" : {
						templateUrl : "views/sales/salescall/salescallList",
						controller : 'salescallListCtrl',
						resolve : {
							deps : [
									'$ocLazyLoad',
									function($ocLazyLoad) {
										return $ocLazyLoad
												.load([ 'js/app/crmSalesmarketing/salescall/salescallListCtrl.js' ]);
									} ]
						}
								}
						 }
					})
					
					//Sales Call Edit
							.state(
					'app.crm.salescall.edit',
					{
						url : '/salescall/edit',
						data : {
							title : 'Edit'
						},
						views : {
							"content@app" : {
						templateUrl : "views/sales/salescall/salescallAdd",
						controller : 'salescallAddCtrl',
						resolve : {
							deps : [
									'$ocLazyLoad',
									function($ocLazyLoad) {
										return $ocLazyLoad
												.load([ 'js/app/crmSalesmarketing/salescall/salescallAddCtrl.js' ]);
									} ]
						}
							}
						}
					})
					//Sales Call View
							.state(
					'app.crm.salescall.view',
					{
						url : '/salescall/view',
						data : {
							title : 'View'
						},
						views : {
							"content@app" : {
						templateUrl : "views/sales/salescall/salesCallViewNew",
						controller : 'salescallAddCtrl',
						resolve : {
							deps : [
									'$ocLazyLoad',
									function($ocLazyLoad) {
										return $ocLazyLoad
												.load([ 'js/app/crmSalesmarketing/salescall/salescallAddCtrl.js' ]);
									} ]
						}
							}
						}
					})

					
					
					//SALES CALL REPORT
						
							.state('app.crm.salescallreport', {
										abstract : true,
										data : {
											title : 'Sales Call Report'
										}
									})
						
						
							 .state(
						'app.crm.salescallreport.list',
						{
							url : '/marketing/salescallreport',
							data : {
								title : 'Search'
							},
							 views : {
									"content@app" : {
							controller : 'salescallreportCtrl',
							templateUrl : 'views/master/inventory/salesforecastingentry/salesCallReportSearch',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/salesforecastingentry/salesCallReportCtrl.js' ]);
										} ]
							}
									}
							 }
						})
                        
                        //SALES Update ENtry
						
						
						.state('app.crm.salesUpdateEntry', {
										abstract : true,
										data : {
											title : 'Sales Support Entry'
										}
									})
						
		.state('app.crm.salesUpdateEntry.salesUpdateEntryList',
			{
				url: '/crm/salesUpdateEntryList',
				data: {
					title: 'List'
				},
				views : {
		            "content@app" : {
				controller: 'salesUpdateEntryListCtrl',
				templateUrl: 'views/master/salesUpdateEntry/salesUpdateEntryList',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/salesUpdateEntry/salesUpdateEntryListCtrl.js']);
						}]
				}
		            }
				}
			})	
			
			
			.state('app.crm.salesUpdateEntry.salesUpdateEntryAdd',
			{
				url: '/crm/salesUpdateEntryAdd',
				data: {
					title: 'Add'
				},
				views : {
		            "content@app" : {
				controller: 'salesUpdateEntryAddCtrl',
				templateUrl: 'views/master/salesUpdateEntry/salesUpdateEntryAdd',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/salesUpdateEntry/salesUpdateEntryListCtrl.js']);
						}]
				}
		            }
				}
			})	
			
			.state('app.crm.salesUpdateEntry.salesUpdateEntryEdit',
			{
				url: '/crm/salesUpdateEntryEdit/:salesSupportId',
				data: {
					title: 'Edit'
				},
				views : {
		            "content@app" : {
				controller: 'salesUpdateEntryAddCtrl',
				templateUrl: 'views/master/salesUpdateEntry/salesUpdateEntryAdd',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/salesUpdateEntry/salesUpdateEntryListCtrl.js']);
						}]
				}
		            }
				}
			})	

            .state('app.crm.salesUpdateEntry.salesUpdateEntryView',
			{
				url: '/crm/salesUpdateEntryView/:salesSupportId',
				data: {
					title: 'View'
				},
				views : {
		            "content@app" : {
				controller: 'salesUpdateEntryViewCtrl',
				templateUrl: 'views/master/salesUpdateEntry/salesUpdateEntryView',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/salesUpdateEntry/salesUpdateEntryListCtrl.js']);
						}]
				}
		            }
				}
			})	
						
						//SALES MEETING REPORT
						
						
							 .state(
						'app.crm.salesmeeting.list',
						{
							url : '/master/inventory/salesMeeting',
							data : {
								title : 'List'
							},
							views : {
					            "content@app" : {
							controller : 'salesmeetingListListCtrl',
							templateUrl : 'views/master/inventory/salesforecastingentry/salesmeetingList',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/salesforecastingentry/salesmeetingListListCtrl.js' ]);
										} ]
							}
					            }
							}
							
						})
						
						
					
						
						
						//Sales Plan Entry
						 .state(
						'app.crm.salesplan.list',
						{
							url : '/master/inventory/salesplan',
							data : {
								title : 'List'
							},
							views : {
					            "content@app" : {
							controller : 'salesplanctrl',
							templateUrl : 'views/master/inventory/salesforecastingentry/salesplanList',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/salesforecastingentry/salesplanListCtrl.js' ]);
										} ]
							}
					            }
							}
						})
						
						 .state(
						'app.crm.salesplan.add',
						{
							url : '/master/inventory/salesplanadd',
							data : {
								title : 'Add'
							},
							views : {
					            "content@app" : {
							controller : 'salesplanaddctrl',
							templateUrl : 'views/master/inventory/salesforecastingentry/salesplanadd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/salesforecastingentry/salesplanAddCtrl.js' ]);
										} ]
							}
					            }
							}
						})
						.state(
						'app.crm.salesplan.edit',
						{
							url : '/master/inventory/salesplanedit',
							data : {
								title : 'List'
							},
							views : {
					            "content@app" : {
							controller : 'salesplanaddctrl',
							templateUrl : 'views/master/inventory/salesforecastingentry/salesplanadd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/salesforecastingentry/salesplanAddCtrl.js' ]);
										} ]
							}
					            }
							}
						})
						
						.state(
						'app.crm.salesplan.view',
						{
							url : '/master/inventory/salesplanview',
							data : {
								title : 'View'
							},
							views : {
					            "content@app" : {
							controller : 'salesplanaddctrl',
							templateUrl : 'views/master/inventory/salesforecastingentry/salesplanview',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/salesforecastingentry/salesplanAddCtrl.js' ]);
										} ]
							}}
							}
						})
			
			
			// Documentation Charges
		/*.state('app.crm.territory', {
			abstract: true,
			templateUrl: "views/common.jsp",
			data: {
				title: 'Territory'
			}
		})*/
						
						//sales call report
						
						    .state('app.crm.salesRpt', {
							        url : '/crm/salesRpt',
							        data : {
							            title : 'Sales Report'
							        },
							        views : {
							            "content@app" : {
							                controller : 'salesRptCtrl',
							                templateUrl : 'views/reports/sales/salesRpt',
							                resolve : {
							                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
							                        return $ocLazyLoad.load([ 'js/app/reports/sales/salesRpt.js' ]);
							                    } ]
							
							                }
							            }
							        }
							    })
						
						
						//-----------------------------

		.state('app.crm.territory.territoryList',
			{
				url: '/crm/territoryList',
				data: {
					title: 'List'
				},
				 views : {
						"content@app" : {
				controller: 'territoryListCtrl',
				templateUrl: 'views/master/territory/territoryList',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/territory/territoryCtrl.js']);
						}]
				}
						}
				 }
			})
		.state('app.crm.territory.territoryAdd',
			{
				url: '/crm/territoryAdd',
				data: {
					title: 'Add'
				},
				views : {
					"content@app" : {
				controller: 'territoryAddCtrl',
				templateUrl: 'views/master/territory/territoryAdd',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/territory/territoryCtrl.js']);
						}]
				}
					}
				}
			})



		.state(
			'app.crm.territory.territoryEdit',
			{
				url: '/crm/territory/Edit/:territorycode',
				data: {
					title: 'Edit'
				},views : {
					"content@app" : {
				controller: 'territoryAddCtrl',
				templateUrl: 'views/master/territory/territoryAdd',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/territory/territoryCtrl.js'])
						}]
				}
					}
				}

			})
		.state('app.crm.territory.territoryView',
			{
				url: '/master/territory/View/:territorycode',
				data: {
					title: 'View'
				},
				views : {
					"content@app" : {
				controller: 'territoryAddCtrl',
				templateUrl: 'views/master/territory/territoryView',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/territory/territoryCtrl.js'])
						}]
				}
					}
				}
				

			})

		.state('app.crm.territory.territorychange',
			{
				url: '/master/territory/change',
				data: {
					title: 'Change'
				},
				views : {
					"content@app" : {
				controller: 'salespersonCtrl',
				templateUrl: 'views/master/territory/territorysalesperson',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/territory/territoryCtrl.js'])
						}]
				}
					}
				}

			})
		.state('app.master.territory.territoryregionView',
			{
				url: '/master/territory/regionView',
				data: {
					title: 'RegionView'
				},
				views : {
					"content@app" : {
				controller: 'regionViewCtrl',
				templateUrl: 'views/master/territory/territoryregionView',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/territory/territoryCtrl.js'])
						}]
				}
					}
				}
				

			})


.state('app.master.territory.territorycountryView',
			{
				url: '/master/territory/country',
				data: {
					title: 'Country View'
				},
				views : {
					"content@app" : {
				controller: 'regionCountryviewCtrl',
				templateUrl: 'views/master/territory/territoryCountryView',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/territory/territoryCtrl.js'])
						}]
				}
					}
				}

			})
			
			
	/// FOR Country Level 		
			
			.state('app.master.territory.territorycountryViewMultiple',
			{
				url: '/master/territory/regionCountry',
				data: {
					title: 'Country View'
				},
				controller: 'multipleCountryviewCtrl',
				templateUrl: 'views/master/territory/territoryCountryView',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/territory/territoryCtrl.js'])
						}]
				}

			})

.state('app.master.territory.territoryCodeView',
			{
				url: '/master/territory/territoryCode/terriView',
				data: {
					title: 'View'
				},
				controller: 'territoryCodeCtrl',
				templateUrl: 'views/master/territory/territoryCodeView',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/territory/territoryCtrl.js'])
						}]
				}

			})
			
			
			
			.state('app.master.territory.territoryCusWeekView',
			{
				url: '/master/territory/territoryCode/terriCusView',
				data: {
					title: 'View'
				},
				controller: 'territoryCUSWEEKCtrl',
				templateUrl: 'views/master/territory/terriCusView',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/territory/territoryCtrl.js'])
						}]
				}

			})
			
			
			.state('app.master.territory.territoryLocationView',
			{
				url: '/master/territory/territoryCode/locationView',
				data: {
					title: 'View'
				},
				controller: 'territoryLoctCtrl',
				templateUrl: 'views/master/territory/territoryLocationView',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/territory/territoryCtrl.js'])
						}]
				}

			})
			
			
			.state('app.master.territory.territorycountryViewProperty',
			{
				url: '/master/territory/countryProperty',
				data: {
					title: 'Country View'
				},
				controller: 'regionCountryPropertyviewCtrl',
				templateUrl: 'views/master/territory/territoryCountryView',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/territory/territoryCtrl.js'])
						}]
				}

			})
			
		
			// Territory Sales Charges
		
		
			// Territory Revenue
		.state('app.crm.territoryrev', {
			abstract: true,
			templateUrl: "views/common.jsp",
			data: {
				title: 'Territory Revenue'
			}
		})
		
		.state('app.crm.territoryrev.territoryRevenueList',
			{
				url: '/crm/territoryRevenueList',
				data: {
					title: 'List'
				},
				controller: 'territoryRevenueListCtrl',
				templateUrl: 'views/master/territoryrev/territoryRevenueList',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/territoryrev/territoryRevenueListCtrl.js']);
						}]
				}
			})
			
			// Territory Sales Charges
			
			.state('app.crm.territorysales', {
			abstract: true,
			data: {
				title: 'Territory Outlook'
			}
		})
			
		.state('app.crm.territorysales.territorysalesList',
			{
				url: '/crm/territorysalesList',
				data: {
					title: 'List'
				},
				views : {
					"content@app" : {
				controller: 'territorysalesListCtrl',
				templateUrl: 'views/master/territorysales/territorysalesList',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/territorysales/territorysalesCtrl.js']);
						}]
				}
					}
				}
				
			})
			
			.state('app.crm.territorysales.territorysalesAdd',
			{
				url: '/crm/territorysalesAdd',
				data: {
					title: 'Add'
				},
				views : {
					"content@app" : {
				controller: 'territorysalesAddCtrl',
				templateUrl: 'views/master/territorysales/territorysalesAdd',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/territorysales/territoryAddCtrl.js']);
						}]
				}
					}
				}
			})

			.state(
			'app.crm.territorysales.territorysalesEdit',
			{
				url: '/crm/territorysales/Edit/:tsCode',
				data: {
					title: 'Edit'
				},
				views : {
					"content@app" : {
				controller: 'territorysalesAddCtrl',
				templateUrl: 'views/master/territorysales/territorysalesAdd',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/territorysales/territoryAddCtrl.js'])
						}]
				}
					}
				}

			})
			

		.state(
			'app.crm.territory.salescalendar',
			{
				url: '/territory/salescalendar/add',
				data: {
					title: 'Add'
				},
				controller: 'salescanlendarCtrl',
				templateUrl: 'views/master/territory/territorySalesCalendarEntry.jsp',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/territory/territoryCtrl.js'])
						}]
				}

			})
			
			//MRG
			
			 .state(
							'app.crm.mrg.list',
							{
								url : '/master/inventory/mrgView',
								data : {
									title : 'List'
								},
								views : {
									"content@app" : {
								controller : 'mrgListCtrl',
								templateUrl : 'views/salesmarketing/mrg/mrgViewList',
								resolve : {
									deps : [
											'$ocLazyLoad',
											function($ocLazyLoad) {
												return $ocLazyLoad
														.load([ 'js/app/crmSalesmarketing/mrg/mrgListCtrl.js' ]);
											} ]
								}
									}
								}
								
							})
			
						
						.state(
						'app.crm.mrg.add',
						{
							url : '/marketing/mrg/add',
							data : {
								title : 'Add'
							},
							views : {
								"content@app" : {
							controller : 'mrgAddCtrl',
							templateUrl : 'views/salesmarketing/mrg/mrgAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/crmSalesmarketing/mrg/mrgAddCtrl.js' ]);
										} ]
							}
								}
							}
						})	
						
						.state(
						'app.crm.mrg.edit',
						{
							url : '/marketing/mrg/edit/:quotationNo',
							data : {
								title : 'Edit'
							},
							views : {
								"content@app" : {
							controller : 'mrgAddCtrl',
							templateUrl : 'views/salesmarketing/mrg/mrgAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/crmSalesmarketing/mrg/mrgAddCtrl.js' ]);
										} ]
							}
								}
							}
						})
						
						.state(
						'app.crm.mrg.view',
						{
							url : '/marketing/mrg/view/:quotationNo',
							data : {
								title : 'View'
							},
							views : {
								"content@app" : {
							controller : 'mrgViewCtrl',
							templateUrl : 'views/salesmarketing/mrg/mrgView',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/crmSalesmarketing/mrg/mrgAddCtrl.js' ]);
										} ]
							}
								}
							}
						})
						
						.state(
						'app.crm.mrg.copy',
						{
							url : '/marketing/mrg/copy',
							data : {
								title : 'Add'
							},
							controller : 'mrgAddCtrl',
							templateUrl : 'views/salesmarketing/mrg/mrgAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/crmSalesmarketing/mrg/mrgAddCtrl.js' ]);
										} ]
							}
						})
						
			
			
				// Territory Allocation
		.state('app.crm.territoryallc', {
			abstract: true,
			data: {
				title: 'Territory Allocation'
			}
		})
		
		.state('app.crm.territoryallc.territoryAllocationList',
			{
				url: '/crm/territoryAllocationList',
				data: {
					title: 'List'
				},
				views : {
					"content@app" : {
				controller: 'territoryAllocationListCtrl',
				templateUrl: 'views/master/territoryAllocation/territoryAllocationList',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/territoryAllocation/territoryAllocationListCtrl.js']);
						}]
				}
					}
				}
				
			})	
			
			
			.state('app.crm.territoryallc.territoryAllocationAdd',
			{
				url: '/crm/territoryAllocationAdd',
				data: {
					title: 'Add'
				},
				views : {
					"content@app" : {
				controller: 'territoryAllocationAddCtrl',
				templateUrl: 'views/master/territoryAllocation/territoryAllocationAdd',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/territoryAllocation/territoryAllocationListCtrl.js']);
						}]
				}
					}
				}
			})	
			
			.state('app.crm.territoryallc.territoryAllocationEdit',
			{
				url: '/crm/territoryAllocationEdit/:taCode',
				data: {
					title: 'Edit'
				},
				views : {
					"content@app" : {
				controller: 'territoryAllocationAddCtrl',
				templateUrl: 'views/master/territoryAllocation/territoryAllocationAdd',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/territoryAllocation/territoryAllocationListCtrl.js']);
						}]
				}
					}
				}
				
			})	

            .state('app.crm.territoryallc.territoryAllocationView',
			{
				url: '/crm/territoryAllocationView/:taCode',
				data: {
					title: 'View'
				},
				views : {
					"content@app" : {
				controller: 'territoryAllocationViewCtrl',
				templateUrl: 'views/master/territoryAllocation/territoryAllocationView',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/territoryAllocation/territoryAllocationListCtrl.js']);
						}]
				}
					}
				}
				
			})
			
			
    // --------------- ROOT CAUSE ANALYSIS MODULE (RAC) ----------------
	
	//IT Support
    .state('app.master.user.rca', {
        url : '/user/rca',
        data : {
            title : 'Root Cause Analysis'
        },
        views : {
            "content@app" : {
                controller : 'rcaListCtrl',
                templateUrl : 'views/master/user/rca/rcaList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/user/rca/rcaCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    .state('app.master.user.rcaAdd', {
        url : '/user/rca/add',
        data : {
            title : 'Root Cause Analysis Add'
        },
        views : {
            "content@app" : {
                controller : 'rcaAddCtrl',
                templateUrl : 'views/master/user/rca/rcaAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/user/rca/rcaCtrl.js' ]);
                    } ]
                }
            }
        }
    })   
    
    .state('app.master.user.rcaEdit', {
        url : '/user/rca/edit/:tktNo',
        data : {
            title : 'Root Cause Analysis Edit'
        },
        views : {
            "content@app" : {
                controller : 'rcaAddCtrl',
                templateUrl : 'views/master/user/rca/rcaAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/user/rca/rcaCtrl.js' ]);
                    } ]
                }
            }
        }

    })
    
    .state('app.master.user.rcaView', {
     url : '/user/rca/view',
        data : {
            title : 'Root Cause Analysis View'
        },
        views : {
            "content@app" : {
                controller : 'rcaAddCtrl',
                templateUrl : 'views/master/user/rca/rcaView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/user/rca/rcaCtrl.js' ]);
                    } ]
                }
            }
        }

    })
		
	// -------------------------------------------------
	
	//E-invoice Log
	.state('app.master.general.einvoicelog', {
        url : '/general/myrinvoiceLog',
        data : {
            title : 'E-Invoice Log'
        },
        views : {
            "content@app" : {
                controller : 'einvoiceLogCtrl',
                templateUrl : 'views/master/general/Exportlog/einvoicelogList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/general/Exportlog/einvoicelogCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    

	// --- LEGAL ABSTRACT STATE ---
    .state('app.master.legal', {
        abstract: true,
        url: '/legal',
        template: '<div ui-view class="fade-in-up"></div>'
    })

    .state('app.master.legal.list', {
        url: '/list',
        data: {
            title: 'Legal Claims List'
        },
        views: {
            "content@app": {
                templateUrl: "views/master/legal/legalList",
                controller: 'legalListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/legal/legalListCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 2. LEGAL ADD SCREEN ---
    .state('app.master.legal.add', {
        url: '/add',
        data: {
            title: 'Legal Claims Add'
        },
        views: {
            "content@app": {
                templateUrl: "views/master/legal/legalAdd",
                controller: 'legalAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/legal/legalAddCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 3. LEGAL EDIT SCREEN ---
    .state('app.master.legal.edit', {
        url: '/edit/:legalClaimCode',
        data: {
            title: 'Legal Claims Edit'
        },
        views: {
            "content@app": {
                templateUrl: "views/master/legal/legalAdd",
                controller: 'legalEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/legal/legalAddCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 4. LEGAL VIEW SCREEN ---
    .state('app.master.legal.view', {
        url: '/view/:legalClaimCode',
        data: {
            title: 'Legal Claims View'
        },
        views: {
            "content@app": {
                templateUrl: "views/master/legal/legalView", 
                controller: 'legalEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/legal/legalAddCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    
    
    
    .state('app.master.legalClaimTariff', {
        abstract: true,
        url: '/legalClaimTariff',
        template: '<div ui-view class="fade-in-up"></div>'
    })

    // --- 1. LEGAL CLAIM TARIFF LIST SCREEN ---
    .state('app.master.legalClaimTariff.list', {
        url: '/list',
        data: {
            title: 'Legal Claim Tariff List'
        },
        views: {
            "content@app": {
                templateUrl: "views/master/legalClaimTariff/legalClaimTariffList",
                controller: 'legalClaimTariffListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/legalClaimTariff/legalClaimTariffListCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 2. LEGAL CLAIM TARIFF ADD SCREEN ---
    .state('app.master.legalClaimTariff.add', {
        url: '/add',
        data: {
            title: 'Legal Claim Tariff Add'
        },
        views: {
            "content@app": {
                templateUrl: "views/master/legalClaimTariff/legalClaimTariffAdd",
                controller: 'legalClaimTariffAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/legalClaimTariff/legalClaimTariffAddCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 3. LEGAL CLAIM TARIFF EDIT SCREEN ---
    .state('app.master.legalClaimTariff.edit', {
        url: '/edit/:lctcCode',
        data: {
            title: 'Legal Claim Tariff Edit'
        },
        views: {
            "content@app": {
                templateUrl: "views/master/legalClaimTariff/legalClaimTariffAdd",
                controller: 'legalClaimTariffAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/legalClaimTariff/legalClaimTariffAddCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 4. LEGAL CLAIM TARIFF VIEW SCREEN ---
    .state('app.master.legalClaimTariff.view', {
        url: '/view/:lctcCode',
        data: {
            title: 'Legal Claim Tariff View'
        },
        views: {
            "content@app": {
                templateUrl: "views/master/legalClaimTariff/legalClaimTariffView", 
                controller: 'legalClaimTariffAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/legalClaimTariff/legalClaimTariffAddCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    
    
    // --- LEGAL STAGE ABSTRACT STATE ---
    .state('app.master.legalStage', {
        abstract: true,
        url: '/legalStage',
        template: '<div ui-view class="fade-in-up"></div>'
    })

    // --- 1. LEGAL STAGE LIST SCREEN ---
    .state('app.master.legalStage.list', {
        url: '/list',
        data: {
            title: 'Legal Stage List'
        },
        views: {
            "content@app": {
                templateUrl: "views/master/legalStage/legalStageList",
                controller: 'legalStageListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/legalStage/legalStageCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 2. LEGAL STAGE ADD SCREEN ---
    .state('app.master.legalStage.add', {
        url: '/add',
        data: {
            title: 'Legal Stage Add'
        },
        views: {
            "content@app": {
                templateUrl: "views/master/legalStage/legalStageAdd",
                controller: 'legalStageAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/legalStage/legalStageCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 3. LEGAL STAGE EDIT SCREEN ---
    .state('app.master.legalStage.edit', {
        url: '/edit/:legalCode',
        data: {
            title: 'Legal Stage Edit'
        },
        views: {
            "content@app": {
                templateUrl: "views/master/legalStage/legalStageAdd",
                controller: 'legalStageAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/legalStage/legalStageCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 4. LEGAL STAGE VIEW SCREEN ---
    .state('app.master.legalStage.view', {
        url: '/view/:legalCode',
        data: {
            title: 'Legal Stage View'
        },
        views: {
            "content@app": {
                templateUrl: "views/master/legalStage/legalStageView",
                controller: 'legalStageAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/legalStage/legalStageCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- CLAIM TYPE MASTER (added 2026-05-08) ---
    .state('app.master.claimType', {
        abstract: true,
        url: '/claimType',
        template: '<div ui-view class="fade-in-up"></div>'
    })
    .state('app.master.claimType.list', {
        url: '/list',
        data: { title: 'Claim Type List' },
        views: {
            "content@app": {
                templateUrl: "views/master/claimType/claimTypeList",
                controller: 'claimTypeListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/claimType/claimTypeCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    .state('app.master.claimType.add', {
        url: '/add',
        data: { title: 'Claim Type Add' },
        views: {
            "content@app": {
                templateUrl: "views/master/claimType/claimTypeAdd",
                controller: 'claimTypeAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/claimType/claimTypeCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    .state('app.master.claimType.edit', {
        url: '/edit/:claimTypeCode',
        data: { title: 'Claim Type Edit' },
        views: {
            "content@app": {
                templateUrl: "views/master/claimType/claimTypeAdd",
                controller: 'claimTypeAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/claimType/claimTypeCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    .state('app.master.claimType.view', {
        url: '/view/:claimTypeCode',
        data: { title: 'Claim Type View' },
        views: {
            "content@app": {
                templateUrl: "views/master/claimType/claimTypeView",
                controller: 'claimTypeAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/claimType/claimTypeCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- RISK TYPE MASTER (added 2026-06-22) ---
    .state('app.master.riskType', {
        abstract: true,
        url: '/riskType',
        template: '<div ui-view class="fade-in-up"></div>'
    })
    .state('app.master.riskType.list', {
        url: '/list',
        data: { title: 'Risk Type Master List' },
        views: {
            "content@app": {
                templateUrl: "views/master/riskType/riskTypeList",
                controller: 'riskTypeListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/riskType/riskTypeCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    .state('app.master.riskType.add', {
        url: '/add',
        data: { title: 'Risk Type Master Add' },
        views: {
            "content@app": {
                templateUrl: "views/master/riskType/riskTypeAdd",
                controller: 'riskTypeAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/riskType/riskTypeCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    .state('app.master.riskType.edit', {
        url: '/edit/:riskTypeCode',
        data: { title: 'Risk Type Master Edit' },
        views: {
            "content@app": {
                templateUrl: "views/master/riskType/riskTypeAdd",
                controller: 'riskTypeAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/riskType/riskTypeCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    .state('app.master.riskType.view', {
        url: '/view/:riskTypeCode',
        data: { title: 'Risk Type Master View' },
        views: {
            "content@app": {
                templateUrl: "views/master/riskType/riskTypeView",
                controller: 'riskTypeAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/riskType/riskTypeCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- RISK REFERENCE MASTER (added 2026-06-22) ---
    .state('app.master.riskReference', {
        abstract: true,
        url: '/riskReference',
        template: '<div ui-view class="fade-in-up"></div>'
    })
    .state('app.master.riskReference.list', {
        url: '/list',
        data: { title: 'Risk Reference Master List' },
        views: {
            "content@app": {
                templateUrl: "views/master/riskReference/riskReferenceList",
                controller: 'riskReferenceListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/riskReference/riskReferenceCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    .state('app.master.riskReference.add', {
        url: '/add',
        data: { title: 'Risk Reference Master Add' },
        views: {
            "content@app": {
                templateUrl: "views/master/riskReference/riskReferenceAdd",
                controller: 'riskReferenceAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/riskReference/riskReferenceCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    .state('app.master.riskReference.edit', {
        url: '/edit/:riskReferenceCode',
        data: { title: 'Risk Reference Master Edit' },
        views: {
            "content@app": {
                templateUrl: "views/master/riskReference/riskReferenceAdd",
                controller: 'riskReferenceAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/riskReference/riskReferenceCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    .state('app.master.riskReference.view', {
        url: '/view/:riskReferenceCode',
        data: { title: 'Risk Reference Master View' },
        views: {
            "content@app": {
                templateUrl: "views/master/riskReference/riskReferenceView",
                controller: 'riskReferenceAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/riskReference/riskReferenceCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- PARTY LIABLE MASTER (added 2026-05-08) ---
    .state('app.master.partyLiable', {
        abstract: true,
        url: '/partyLiable',
        template: '<div ui-view class="fade-in-up"></div>'
    })
    .state('app.master.partyLiable.list', {
        url: '/list',
        data: { title: 'Party Liable List' },
        views: {
            "content@app": {
                templateUrl: "views/master/partyLiable/partyLiableList",
                controller: 'partyLiableListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/partyLiable/partyLiableCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    .state('app.master.partyLiable.add', {
        url: '/add',
        data: { title: 'Party Liable Add' },
        views: {
            "content@app": {
                templateUrl: "views/master/partyLiable/partyLiableAdd",
                controller: 'partyLiableAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/partyLiable/partyLiableCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    .state('app.master.partyLiable.edit', {
        url: '/edit/:partyLiableCode',
        data: { title: 'Party Liable Edit' },
        views: {
            "content@app": {
                templateUrl: "views/master/partyLiable/partyLiableAdd",
                controller: 'partyLiableAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/partyLiable/partyLiableCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    .state('app.master.partyLiable.view', {
        url: '/view/:partyLiableCode',
        data: { title: 'Party Liable View' },
        views: {
            "content@app": {
                templateUrl: "views/master/partyLiable/partyLiableView",
                controller: 'partyLiableAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/partyLiable/partyLiableCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- VESSEL INSURANCE VALUES MASTER (added 2026-06-05) ---
    .state('app.master.vesselInsuranceValues', {
        abstract: true,
        url: '/vesselInsuranceValues',
        template: '<div ui-view class="fade-in-up"></div>'
    })
    .state('app.master.vesselInsuranceValues.list', {
        url: '/list',
        data: { title: 'Vessel Values List' },
        views: {
            "content@app": {
                templateUrl: "views/master/vesselInsuranceValues/vesselInsuranceValuesList",
                controller: 'vesselInsuranceValuesListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/vesselInsuranceValues/vesselInsuranceValuesCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    .state('app.master.vesselInsuranceValues.add', {
        url: '/add',
        data: { title: 'Vessel Values Add' },
        views: {
            "content@app": {
                templateUrl: "views/master/vesselInsuranceValues/vesselInsuranceValuesAdd",
                controller: 'vesselInsuranceValuesAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/vesselInsuranceValues/vesselInsuranceValuesCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    .state('app.master.vesselInsuranceValues.edit', {
        url: '/edit/:vivCode',
        data: { title: 'Vessel Values Edit' },
        views: {
            "content@app": {
                templateUrl: "views/master/vesselInsuranceValues/vesselInsuranceValuesAdd",
                controller: 'vesselInsuranceValuesAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/vesselInsuranceValues/vesselInsuranceValuesCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    .state('app.master.vesselInsuranceValues.view', {
        url: '/view/:vivCode',
        data: { title: 'Vessel Values View' },
        views: {
            "content@app": {
                templateUrl: "views/master/vesselInsuranceValues/vesselInsuranceValuesView",
                controller: 'vesselInsuranceValuesAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/vesselInsuranceValues/vesselInsuranceValuesCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- INSURANCE COMPARISON (added 2026-06-05) ---
    .state('app.master.insuranceComparison', {
        abstract: true,
        url: '/insuranceComparison',
        template: '<div ui-view class="fade-in-up"></div>'
    })
    .state('app.master.insuranceComparison.list', {
        url: '/list',
        data: { title: 'Insurance Comparison List' },
        views: {
            "content@app": {
                templateUrl: "views/master/insuranceComparison/insuranceComparisonList",
                controller: 'insuranceComparisonListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/insuranceComparison/insuranceComparisonCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    .state('app.master.insuranceComparison.add', {
        url: '/add',
        data: { title: 'Insurance Comparison Add' },
        views: {
            "content@app": {
                templateUrl: "views/master/insuranceComparison/insuranceComparisonAdd",
                controller: 'insuranceComparisonAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/insuranceComparison/insuranceComparisonCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    .state('app.master.insuranceComparison.edit', {
        url: '/edit/:comparisonId',
        data: { title: 'Insurance Comparison Edit' },
        views: {
            "content@app": {
                templateUrl: "views/master/insuranceComparison/insuranceComparisonAdd",
                controller: 'insuranceComparisonAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/insuranceComparison/insuranceComparisonCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    .state('app.master.insuranceComparison.view', {
        url: '/view/:comparisonId',
        data: { title: 'Insurance Comparison View' },
        views: {
            "content@app": {
                templateUrl: "views/master/insuranceComparison/insuranceComparisonAdd",
                controller: 'insuranceComparisonAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/insuranceComparison/insuranceComparisonCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    .state('app.master.agencyAgreementDraft', {
        abstract: true,
        url: '/agencyAgreementDraft',
        template: '<div ui-view class="fade-in-up"></div>'
    })
 
    // --- 1. LIST SCREEN ---
    .state('app.master.agencyAgreementDraft.list', {
        url: '/list',
        data: {
            title: 'Agency Agreement List'
        },
        views: {
            "content@app": {
                templateUrl: "views/master/agencyAgreementDraft/agencyAgreementDraftList",
                controller: 'agencyAgreementDraftListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/agencyAgreementDraft/agencyAgreementDraftListCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
 
    // --- 2. ADD SCREEN ---
    .state('app.master.agencyAgreementDraft.add', {
        url: '/add',
        data: {
            title: 'Agency Agreement Add'
        },
        views: {
            "content@app": {
                templateUrl: "views/master/agencyAgreementDraft/agencyAgreementDraftAdd",
                controller: 'agencyAgreementDraftListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/agencyAgreementDraft/agencyAgreementDraftListCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
 
    // --- 3. EDIT SCREEN ---
    .state('app.master.agencyAgreementDraft.edit', {
        url: '/edit/:agentAgreementId',
        data: {
            title: 'Agency Agreement Edit'
        },
        views: {
            "content@app": {
                templateUrl: "views/master/agencyAgreementDraft/agencyAgreementDraftAdd",
                controller: 'agencyAgreementDraftListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/agencyAgreementDraft/agencyAgreementDraftListCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    
    // --- 4. VIEW SCREEN ---
    .state('app.master.agencyAgreementDraft.view', {
        url: '/view/:agentAgreementId',
        data: {
            title: 'Agency Agreement View'
        },
        views: {
            "content@app": {
               
                templateUrl: "views/master/agencyAgreementDraft/agencyAgreementDraftView",
                controller: 'agencyAgreementDraftListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/agencyAgreementDraft/agencyAgreementDraftListCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    
    .state('app.master.ownershipDocReg', {
        abstract: true,
        url: '/ownershipDocReg',
        template: '<div ui-view class="fade-in-up"></div>'
    })

    // --- 1. LIST SCREEN ---
    .state('app.master.ownershipDocReg.list', {
        url: '/list',
        data: { title: 'Ownership Documents List' },
        views: {
            "content@app": {
                templateUrl: "views/master/ownershipDocReg/ownershipDocRegList",
                controller: 'ownershipDocRegListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/ownershipDocReg/ownershipDocRegList.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 2. ADD SCREEN ---
    .state('app.master.ownershipDocReg.add', {
        url: '/add',
        data: { title: 'Ownership Documents Add' },
        views: {
            "content@app": {
                templateUrl: "views/master/ownershipDocReg/ownershipDocRegAdd",
                controller: 'ownershipDocRegAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/ownershipDocReg/ownershipDocRegAdd.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 3. EDIT SCREEN ---
    .state('app.master.ownershipDocReg.edit', {
        url: '/edit/:documentId',
        data: { title: 'Ownership Documents Edit' },
        views: {
            "content@app": {
                templateUrl: "views/master/ownershipDocReg/ownershipDocRegAdd",
                controller: 'ownershipDocRegAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/ownershipDocReg/ownershipDocRegAdd.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 4. VIEW SCREEN ---
    .state('app.master.ownershipDocReg.view', {
        url: '/view/:documentId',
        data: { title: 'Ownership Documents View' },
        views: {
            "content@app": {
                templateUrl: "views/master/ownershipDocReg/ownershipDocRegAddView", 
                controller: 'ownershipDocRegViewsCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/ownershipDocReg/ownershipDocRegAdd.js'], { cache: false });
                    }]
                }
            }
        }
    })
    
    .state('app.master.insTypeMaster', {
        abstract: true,
        url: '/insTypeMaster',
        template: '<div ui-view class="fade-in-up"></div>'
    })

    // --- 1. LIST SCREEN ---
    .state('app.master.insTypeMaster.list', {
        url: '/list',
        data: { title: 'Insurance Type List' },
        views: {
            "content@app": {
                templateUrl: "views/master/insTypeMaster/insTypeMasterList",
                controller: 'insTypeMasterListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/insTypeMaster/insTypeMasterList.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 2. ADD SCREEN ---
    .state('app.master.insTypeMaster.add', {
        url: '/add',
        data: { title: 'Insurance Type Add' },
        views: {
            "content@app": {
                templateUrl: "views/master/insTypeMaster/insTypeMasterAdd",
                controller: 'insuranceTypeAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/insTypeMaster/insTypeMasterAdd.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 3. EDIT SCREEN ---
    .state('app.master.insTypeMaster.edit', {
        url: '/edit/:insTypeCode',
        data: { title: 'Insurance Type Edit' },
        views: {
            "content@app": {
                templateUrl: "views/master/insTypeMaster/insTypeMasterAdd",
                controller: 'insuranceTypeAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/insTypeMaster/insTypeMasterAdd.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 4. VIEW SCREEN ---
    .state('app.master.insTypeMaster.view', {
        url: '/view/:insTypeCode',
        data: { title: 'Insurance Type View' },
        views: {
            "content@app": {
                templateUrl: "views/master/insTypeMaster/insTypeMasterView", 
                controller: 'insTypeMasterViewsCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/insTypeMaster/insTypeMasterAdd.js'], { cache: false });
                    }]
                }
            }
        }
    })
    
    .state('app.master.deadFreight', {
        abstract: true,
        url: '/deadFreight',
        template: '<div ui-view class="fade-in-up"></div>'
    })

    // --- 1. LIST SCREEN ---
    .state('app.master.deadFreight.list', {
        url: '/list',
        data: { title: 'Dead Freight List' },
        views: {
            "content@app": {
                templateUrl: "views/master/deadFreight/deadFreightList",
                controller: 'deadFreightListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/deadFreight/deadFreightListCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 2. ADD SCREEN ---
    .state('app.master.deadFreight.add', {
        url: '/add',
        data: { title: 'Dead Freight Add' },
        views: {
            "content@app": {
                templateUrl: "views/master/deadFreight/deadFreightAdd",
                controller: 'deadFreightAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/deadFreight/deadFreightCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 3. EDIT SCREEN ---
    .state('app.master.deadFreight.edit', {
        url: '/edit/:code',
        data: { title: 'Dead Freight Edit' },
        views: {
            "content@app": {
                templateUrl: "views/master/deadFreight/deadFreightAdd",
                controller: 'deadFreightAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/deadFreight/deadFreightCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 4. VIEW SCREEN ---
    .state('app.master.deadFreight.view', {
        url: '/view/:code',
        data: { title: 'Dead Freight View' },
        views: {
            "content@app": {
                templateUrl: "views/master/deadFreight/deadFreightView", 
                controller: 'deadFreightAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/deadFreight/deadFreightCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    
    // --- INSURANCE MASTER ABSTRACT STATE ---
    .state('app.master.insMaster', {
        abstract: true,
        url: '/insMaster',
        template: '<div ui-view class="fade-in-up"></div>'
    })

    .state('app.master.insMaster.list', {
        url: '/list',
        data: { title: 'Insurance Master List' },
        views: {
            "content@app": {
                templateUrl: "views/master/insMaster/insMasterList.jsp",
                controller: 'insMasterListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/insMaster/insMasterListCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    .state('app.master.insMaster.add', {
        url: '/add',
        data: { title: 'Insurance Master Add' },
        views: {
            "content@app": {
                templateUrl: "views/master/insMaster/insMasterAdd.jsp",
                controller: 'insMasterAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/insMaster/insMasterAddCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    .state('app.master.insMaster.edit', {
        url: '/edit/:documentId',
        data: { title: 'Insurance Master Edit' },
        views: {
            "content@app": {
                templateUrl: "views/master/insMaster/insMasterAdd.jsp",
                controller: 'insMasterAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/insMaster/insMasterAddCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    .state('app.master.insMaster.view', {
        url: '/view/:documentId',
        data: { title: 'Insurance Master View' },
        views: {
            "content@app": {
                templateUrl: "views/master/insMaster/insMasterView.jsp",
                controller: 'insMasterAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/insMaster/insMasterAddCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    
      .state('app.master.evidenceReadinessTracker', {
        abstract: true,
        url: '/evidenceReadinessTracker',
        template: '<div ui-view class="fade-in-up"></div>'
    })

    // --- LIST SCREEN ---
    .state('app.master.evidenceReadinessTracker.list', {
        url: '/list',
        params: { fromDate: null, toDate: null },
        data: {
            title: 'Evidence Readiness Tracker List'
        },
        views: {
            "content@app": {
                templateUrl: "views/master/evidenceReadinessTracker/ertList",
                controller: 'ertListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/evidenceReadinessTracker/ertListCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    
    .state('app.master.quarterlyReports', {
        abstract: true,
        url: '/quarterlyReports',
        template: '<div ui-view class="fade-in-up"></div>'
    })

    // --- LIST SCREEN ---
    .state('app.master.quarterlyReports.list', {
        url: '/list',
        data: { title: 'Quarterly Reports' },
        views: {
            "content@app": {
                templateUrl: "views/master/quarterlyReports/quarterlyReportList",
                controller: 'quarterlyReportListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/quarterlyReports/quarterlyReportListCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    .state('app.master.quarterlyReports.add', {
        url: '/add',
        data: { title: 'Quarterly Report Add' },
        views: {
            "content@app": {
                templateUrl: "views/master/quarterlyReports/quarterlyReportAdd",
                controller: 'quarterlyReportAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/quarterlyReports/quarterlyReportAddCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    .state('app.master.quarterlyReports.edit', {
        url: '/edit/:qrId',
        data: { title: 'Quarterly Report Edit' },
        views: {
            "content@app": {
                templateUrl: "views/master/quarterlyReports/quarterlyReportAdd",
                controller: 'quarterlyReportAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/quarterlyReports/quarterlyReportAddCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    .state('app.master.quarterlyReports.view', {
        url: '/view/:qrId',
        data: { title: 'Quarterly Report View' },
        views: {
            "content@app": {
                templateUrl: "views/master/quarterlyReports/quarterlyReportView",
                controller: 'quarterlyReportAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/quarterlyReports/quarterlyReportAddCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- KPI CATEGORIES ABSTRACT STATE ---
    .state('app.master.kpiCategories', {
        abstract: true,
        url: '/kpiCategories',
        template: '<div ui-view class="fade-in-up"></div>'
    })

    // --- 1. LIST SCREEN ---
    .state('app.master.kpiCategories.list', {
        url: '/list',
        data: { title: 'KPI Category Master List' },
        views: {
            "content@app": {
                templateUrl: "views/master/kpiCategories/kpiCategoriesList",
                controller: 'kpiCategoriesListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/kpiCategories/kpiCategoriesCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 2. ADD SCREEN ---
    .state('app.master.kpiCategories.add', {
        url: '/add',
        data: { title: 'KPI Category Master Add' },
        views: {
            "content@app": {
                templateUrl: "views/master/kpiCategories/kpiCategoriesAdd",
                controller: 'kpiCategoriesAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/kpiCategories/kpiCategoriesCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 3. EDIT SCREEN ---
    .state('app.master.kpiCategories.edit', {
        url: '/edit/:catcode',
        data: { title: 'KPI Category Master Edit' },
        views: {
            "content@app": {
                templateUrl: "views/master/kpiCategories/kpiCategoriesAdd",
                controller: 'kpiCategoriesAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/kpiCategories/kpiCategoriesCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 4. VIEW SCREEN ---
    .state('app.master.kpiCategories.view', {
        url: '/view/:catcode',
        data: { title: 'KPI Category Master View' },
        views: {
            "content@app": {
                templateUrl: "views/master/kpiCategories/kpiCategoriesView", 
                controller: 'kpiCategoriesAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/kpiCategories/kpiCategoriesCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    
    // --- KPI GRADING INTERPRETATION ABSTRACT STATE ---
    .state('app.master.kpiGradeLogin', {
        abstract: true,
        url: '/kpiGradeLogin',
        template: '<div ui-view class="fade-in-up"></div>'
    })

    // --- 1. LIST SCREEN ---
    .state('app.master.kpiGradeLogin.list', {
        url: '/list',
        data: { title: 'KPI Score Master List' },
        views: {
            "content@app": {
                templateUrl: "views/master/kpiGradeLogin/kpiGradeList",
                controller: 'kpiGradeListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/kpiGradeLogin/kpiGradeCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 2. ADD SCREEN ---
    .state('app.master.kpiGradeLogin.add', {
        url: '/add',
        data: { title: 'KPI Score Master Add' },
        views: {
            "content@app": {
                templateUrl: "views/master/kpiGradeLogin/kpiGradeAdd.jsp",
                controller: 'kpiGradeAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/kpiGradeLogin/kpiGradeCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    .state('app.master.kpiGradeLogin.edit', {
        url: "/edit/:gradeId", // URL parameter
        data: { title: 'KPI Score Master Edit' },
        views: {
            "content@app": {
                templateUrl: "views/master/kpiGradeLogin/kpiGradeAdd.jsp",
                controller: 'kpiGradeAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/kpiGradeLogin/kpiGradeCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 4. VIEW SCREEN ---
    .state('app.master.kpiGradeLogin.view', {
        url: '/view/:gradeId',
        data: { title: 'KPI Score Master View' },
        views: {
            "content@app": {
                templateUrl: "views/master/kpiGradeLogin/kpiGradeView", 
                controller: 'kpiGradeAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/kpiGradeLogin/kpiGradeCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    
    // --- KPI EVALUATION SCHEME ABSTRACT STATE ---
    .state('app.master.kpiEvaluationScheme', {
        abstract: true,
        url: '/kpiEvaluationScheme',
        template: '<div ui-view class="fade-in-up"></div>'
    })

    // --- 1. LIST SCREEN ---
    .state('app.master.kpiEvaluationScheme.list', {
        url: '/list',
        data: { title: 'KPI Evaluation Scheme List' },
        views: {
            "content@app": {
                templateUrl: "views/master/kpiEvaluationScheme/kpiEvalSchemeList",
                controller: 'kpiEvalListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/kpiEvaluationScheme/kpiEvaluationListCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 2. ADD SCREEN ---
    .state('app.master.kpiEvaluationScheme.add', {
        url: '/add',
        data: { title: 'KPI Evaluation Scheme Add' },
        views: {
            "content@app": {
                templateUrl: "views/master/kpiEvaluationScheme/kpiEvalSchemeAdd",
                controller: 'kpiEvalAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/kpiEvaluationScheme/kpiEvaluationAddCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 3. EDIT SCREEN ---
    .state('app.master.kpiEvaluationScheme.edit', {
        url: '/edit/:esCode',
        data: { title: 'KPI Evaluation Scheme Edit' },
        views: {
            "content@app": {
                templateUrl: "views/master/kpiEvaluationScheme/kpiEvalSchemeAdd",
                controller: 'kpiEvalAddEditCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/kpiEvaluationScheme/kpiEvaluationAddCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    .state('app.master.documentType', {
    abstract: true,
    url: '/documentType',
    template: '<div ui-view class="fade-in-up"></div>'
})

.state('app.master.documentType.list', {  
    url: '/master/documentType',
    data: { title: 'Document Type List' },
    views: {
        "content@app": {
            controller: 'documentTypeList',
            templateUrl: 'views/master/documentType/documentTypeList',
            resolve: {
                deps: ['$ocLazyLoad', function($ocLazyLoad) {
                    return $ocLazyLoad.load(['js/app/master/documentType/documentTypeList.js'], { cache: false });
                }]
            }
        }
    }
})

.state('app.master.documentType.add', {  
    url: '/add',
    data: { title: 'Document ADD' },
    views: {
        "content@app": {
            controller: 'documentTypeAddCtrl',
            templateUrl: 'views/master/documentType/documentTypeAdd.jsp',
            resolve: {
                deps: ['$ocLazyLoad', function($ocLazyLoad) {
                    return $ocLazyLoad.load(['js/app/master/documentType/documentTypeAddCtrl.js'], { cache: false });
                }]
            }
        }
    }
})

.state('app.master.documentType.view', {
    url : '/view/:lctcCode', // Parameters added correctly
    data : { title : 'View' },
    views : {
        "content@app" : {
            controller : 'documentTypeAddCtrl',
            templateUrl : 'views/master/documentType/documentTypeView',
            resolve : {
                deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                    return $ocLazyLoad.load([ 'js/app/master/documentType/documentTypeAddCtrl.js' ], { cache: false });
                } ]
            }
        }
    }
})

.state('app.master.documentType.edit', {
    url : '/edit/:lctcCode', // Parameters added correctly
    data : { title : 'Edit' },
    views : {
        "content@app" : {
            controller : 'documentTypeAddCtrl',
            templateUrl : 'views/master/documentType/documentTypeAdd.jsp',
            resolve : {
                deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                    return $ocLazyLoad.load([ 'js/app/master/documentType/documentTypeAddCtrl.js' ], { cache: false });
                } ]
            }
        }
    }
})

// --- PORT AGENT KPI EVALUATION ABSTRACT STATE ---
    .state('app.master.portAgentKpiEvaluation', {
        abstract: true,
        url: '/portAgentKpiEvaluation',
        template: '<div ui-view class="fade-in-up"></div>'
    })

    // --- 1. LIST SCREEN ---
    .state('app.master.portAgentKpiEvaluation.list', {
        url: '/list',
        data: { title: 'Port Agent KPI List' },
        views: {
            "content@app": {
                templateUrl: "views/master/portAgentKpiEvaluation/portAgentKpiEvaluationList",
                controller: 'portAgentKpiEvaluationListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/portAgentKpiEvaluation/portAgentKpiEvaluationCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 2. ADD SCREEN ---
    .state('app.master.portAgentKpiEvaluation.add', {
        url: '/add',
        data: { title: 'Port Agent KPI Add' },
        views: {
            "content@app": {
                templateUrl: "views/master/portAgentKpiEvaluation/portAgentKpiEvaluationAdd.jsp",
                controller: 'portAgentKpiEvaluationAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/portAgentKpiEvaluation/portAgentKpiEvaluationCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 3. EDIT SCREEN ---
    .state('app.master.portAgentKpiEvaluation.edit', {
        url: '/edit/:portcode',
        data: { title: 'Port Agent KPI Edit' },
        views: {
            "content@app": {
                templateUrl: "views/master/portAgentKpiEvaluation/portAgentKpiEvaluationAdd",
                controller: 'portAgentKpiEvaluationAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/portAgentKpiEvaluation/portAgentKpiEvaluationCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    
    // --- HANDOVER REQUEST ABSTRACT STATE ---
    .state('app.master.handOverRequest', {
        abstract: true,
        url: '/handOverRequest',
        template: '<div ui-view class="fade-in-up"></div>'
    })

    // --- 1. LIST SCREEN ---
    .state('app.master.handOverRequest.list', {
        url: '/list',
        data: { title: 'Port Agent Handover Request List' },
        views: {
            "content@app": {
                templateUrl: "views/master/handOverRequest/handOverRequestList",
                controller: 'handOverRequestListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/handOverRequest/handOverRequestList.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 2. ADD SCREEN ---
    .state('app.master.handOverRequest.add', {
        url: '/add',
        data: { title: 'Port Agent Handover Request Add' },
        views: {
            "content@app": {
                templateUrl: "views/master/handOverRequest/handOverRequestAdd",
                controller: 'handOverRequestAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/handOverRequest/handOverRequestAdd.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 3. EDIT SCREEN ---
    .state('app.master.handOverRequest.edit', {
        url: '/edit/:sno',
        data: { title: 'Port Agent Handover Request Edit' },
        views: {
            "content@app": {
                templateUrl: "views/master/handOverRequest/handOverRequestAdd",
                controller: 'handOverRequestAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/handOverRequest/handOverRequestAdd.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 4. VIEW PAGE (Summary) ---
    .state('app.master.handOverRequest.viewPage', {
        url: '/viewPage/:sno',
        data: { title: 'Port Agent Handover Request View' },
        views: {
            "content@app": {
                templateUrl: "views/master/handOverRequest/handOverRequestViewPage", 
                controller: 'handOverRequestViewsCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/handOverRequest/handOverRequestAdd.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 5. APPROVE/REJECT SCREEN ---
    .state('app.master.handOverRequest.view', {
        url: '/approve/:sno',
        data: { title: 'Port Agent Handover Request Approval' },
        views: {
            "content@app": {
                templateUrl: "views/master/handOverRequest/handOverRequestView", 
                controller: 'handOverRequestViewsCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/handOverRequest/handOverRequestAdd.js'], { cache: false });
                    }]
                }
            }
        }
    })
    
    // --- COMPANY DOCUMENTS REGISTER ABSTRACT STATE ---
    .state('app.master.companyDocReg', {
        abstract: true,
        url: '/companyDocReg',
        template: '<div ui-view class="fade-in-up"></div>'
    })

    // --- 1. LIST SCREEN ---
    .state('app.master.companyDocReg.list', {
        url: '/list',
        data: { title: 'Company Documents List' },
        views: {
            "content@app": {
                templateUrl: "views/master/companyDocReg/companyDocRegList",
                controller: 'companyDocRegListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/companyDocReg/companyDocRegListCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 2. ADD SCREEN ---
    .state('app.master.companyDocReg.add', {
        url: '/add',
        data: { title: 'Company Documents Add' },
        views: {
            "content@app": {
                templateUrl: "views/master/companyDocReg/companyDocRegAdd",
                controller: 'companyDocRegAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/companyDocReg/companyDocRegAddCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 3. EDIT SCREEN ---
    .state('app.master.companyDocReg.edit', {
        url: '/edit/:companyDocID',
        data: { title: 'Company Documents Edit' },
        views: {
            "content@app": {
                templateUrl: "views/master/companyDocReg/companyDocRegAdd",
                controller: 'companyDocRegAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/companyDocReg/companyDocRegAddCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 4. VIEW SCREEN ---
    .state('app.master.companyDocReg.view', {
        url: '/view/:documentId',
        data: { title: 'Company Documents View' },
        views: {
            "content@app": {
                templateUrl: "views/master/companyDocReg/companyDocRegView", 
                controller: 'companyDocRegViewCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/companyDocReg/companyDocRegAddCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- CREDIT AGREEMENT REGISTER ABSTRACT STATE ---
    .state('app.master.creditAgreementReg', {
        abstract: true,
        url: '/creditAgreementReg',
        template: '<div ui-view class="fade-in-up"></div>'
    })

    // --- 1. LIST SCREEN ---
    .state('app.master.creditAgreementReg.list', {
        url: '/list',
        data: { title: 'Credit Agreement List' },
        views: {
            "content@app": {
                templateUrl: "views/master/creditAgreementReg/creditAgreementRegList",
                controller: 'creditAgreementRegListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/creditAgreementReg/creditAgreementRegListCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 2. ADD SCREEN ---
    .state('app.master.creditAgreementReg.add', {
        url: '/add',
        data: { title: 'Credit Agreement Add' },
        views: {
            "content@app": {
                templateUrl: "views/master/creditAgreementReg/creditAgreementRegAdd",
                controller: 'creditAgreementRegAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/creditAgreementReg/creditAgreementRegAddCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 3. EDIT SCREEN ---
    .state('app.master.creditAgreementReg.edit', {
        url: '/edit/:creditId',
        data: { title: 'Credit Agreement Edit' },
        views: {
            "content@app": {
                templateUrl: "views/master/creditAgreementReg/creditAgreementRegAdd",
                controller: 'creditAgreementRegAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/creditAgreementReg/creditAgreementRegAddCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 4. VIEW SCREEN ---
    .state('app.master.creditAgreementReg.view', {
        url: '/view/:creditId',
        data: { title: 'Credit Agreement View' },
        views: {
            "content@app": {
                templateUrl: "views/master/creditAgreementReg/creditAgreementRegView",
                controller: 'creditAgreementRegViewCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/creditAgreementReg/creditAgreementRegAddCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- INSURANCE DOCUMENTS REGISTER ABSTRACT STATE ---
    .state('app.master.insuranceDocReg', {
        abstract: true,
        url: '/insuranceDocReg',
        template: '<div ui-view class="fade-in-up"></div>'
    })

    // --- 1. LIST SCREEN ---
    .state('app.master.insuranceDocReg.list', {
        url: '/list',
        data: { title: 'Insurance Documents List' },
        views: {
            "content@app": {
                templateUrl: "views/master/insuranceDocReg/insuranceDocRegList",
                controller: 'insuranceDocRegListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/insuranceDocReg/insuranceDocRegListCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 2. ADD SCREEN ---
    .state('app.master.insuranceDocReg.add', {
        url: '/add',
        data: { title: 'Insurance Documents Add' },
        views: {
            "content@app": {
                templateUrl: "views/master/insuranceDocReg/insuranceDocRegAdd",
                controller: 'insuranceDocRegAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/insuranceDocReg/insuranceDocRegAddCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 3. EDIT SCREEN ---
    .state('app.master.insuranceDocReg.edit', {
        url: '/edit/:documentId',
        data: { title: 'Insurance Documents Edit' },
        views: {
            "content@app": {
                templateUrl: "views/master/insuranceDocReg/insuranceDocRegAdd",
                controller: 'insuranceDocRegAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/insuranceDocReg/insuranceDocRegAddCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 4. VIEW SCREEN ---
    .state('app.master.insuranceDocReg.view', {
        url: '/view/:documentId',
        data: { title: 'Insurance Documents View' },
        views: {
            "content@app": {
                templateUrl: "views/master/insuranceDocReg/insuranceDocRegView", 
                controller: 'insuranceDocRegViewCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/insuranceDocReg/insuranceDocRegAddCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })
    
    // --- LEASE DOCUMENTS REGISTER ABSTRACT STATE ---
    .state('app.master.leaseDocReg', {
        abstract: true,
        url: '/leaseDocReg',
        template: '<div ui-view class="fade-in-up"></div>'
    })

    // --- 1. LIST SCREEN ---
    .state('app.master.leaseDocReg.list', {
        url: '/list',
        data: { title: 'Lease Documents List' },
        views: {
            "content@app": {
                templateUrl: "views/master/leaseDocReg/leaseDocRegList",
                controller: 'leaseDocRegListCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/leaseDocReg/leaseDocRegListCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 2. ADD SCREEN ---
    .state('app.master.leaseDocReg.add', {
        url: '/add',
        data: { title: 'Lease Documents Add' },
        views: {
            "content@app": {
                templateUrl: "views/master/leaseDocReg/leaseDocRegAdd",
                controller: 'leaseDocRegAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/leaseDocReg/leaseDocRegAddCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 3. EDIT SCREEN ---
    .state('app.master.leaseDocReg.edit', {
        url: '/edit/:documentId',
        data: { title: 'Lease Documents Edit' },
        views: {
            "content@app": {
                templateUrl: "views/master/leaseDocReg/leaseDocRegAdd",
                controller: 'leaseDocRegAddCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/leaseDocReg/leaseDocRegAddCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

    // --- 4. VIEW SCREEN ---
    .state('app.master.leaseDocReg.view', {
        url: '/view/:documentId',
        data: { title: 'Lease Documents View' },
        views: {
            "content@app": {
                templateUrl: "views/master/leaseDocReg/leaseDocRegView", 
                controller: 'leaseDocRegViewCtrl',
                resolve: {
                    deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                        return $ocLazyLoad.load(['js/app/master/leaseDocReg/leaseDocRegAddCtrl.js'], { cache: false });
                    }]
                }
            }
        }
    })

} ]);
