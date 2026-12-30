angular.module('app').config([ '$stateProvider', '$urlRouterProvider', function($stateProvider, $urlRouterProvider) {

    $stateProvider.state('app.commercial', {
        abstract : true,
        data : {
            title : 'Commercial'
        }
    });
     
    
    $stateProvider.state('app.commercial.surveyortariff', {
        abstract : true,
        data : {
            title : 'Surveyor Tariff'
        }
    });
    
    //Bunker Lab
    $stateProvider.state('app.commercial.bunkerLab', {
        abstract : true,
        data : {
            title : 'Bunker Lab'
        }
    });
    
  /* //Vendor Tariff 
    $stateProvider.state('app.commercial.bunkerLab.vendortariff', {
        abstract : true,
        data : {
            title : 'Vendor Tariff'
        }
    });
    
    //Bunker Manage Vendor
    $stateProvider.state('app.commercial.bunkerLab.bunkerManageVendor', {
        abstract : true,
        data : {
            title : 'Bunker Manage Vendor'
        }
    })    */
      
    //Bunker Surveyor
    $stateProvider.state('app.commercial.bunkerSurveyor', {
        abstract : true,
        data : {
            title : 'Bunker Surveyor'
        }
    });
    
    $stateProvider.state('app.commercial.purchaseOrderSurveyor', {
        abstract : true,
        data : {
            title : 'purchase Order Surveyor'
        }
    });
    
    $stateProvider.state('app.commercial.updatesurveylist', {
        abstract : true,
        data : {
            title : 'Update Survey List'
        }
    });

    $stateProvider.state('app.commercial.bunkerRate', {
        abstract : true,
        data : {
            title : 'Bunker Quote'
        }
    });
    
    $stateProvider.state('app.commercial.bunkerSupplier', {
        abstract : true,
        data : {
            title : 'Bunker Supplier'
        }
    });

    $stateProvider.state('app.commercial.bunkerType', {
        abstract : true,
        data : {
            title : 'Bunker Type'
        }
    });
    
    $stateProvider.state('app.commercial.bunkerRobEntry', {
        abstract : true,
        data : {
            title : 'Bunker ROB Entry'
        }
    });

    $stateProvider.state('app.commercial.bunkerConsumption', {
        abstract : true,
        data : {
            title : 'Bunker Consumption Report'
        }
    });

    $stateProvider.state('app.commercial.bunkerPlats', {
        abstract : true,
        data : {
            title : 'Bunker Platts'
        }
    });
    
    $stateProvider.state('app.commercial.bunkerreport', {
        abstract : true,
        data : {
            title : 'Bunker Platts Report'
        }
    });
    $stateProvider.state('app.commercial.purchaseOrder', {
        abstract : true,
        data : {
            title : ' Purchase Order'
        }
    })
    $stateProvider.state('app.commercial.supplierFeedBack', {
        abstract : true,
        data : {
            title : ' Supplier Feedback'
        }
    })
    $stateProvider.state('app.commercial.chartering', {
        abstract : true,
        data : {
            title : 'Chartering'
        }
    })
    
     $stateProvider.state('app.commercial.bunkerDue', {
        abstract : true,
        data : {
            title : 'Bunker Due Report'
        }
    })
    
    $stateProvider.state('app.commercial.charterStmtRedelivery', {
        abstract : true,
        data : {
            title : 'Charter Hire Statement ReDelivery'
        }
    })
    
       .state('app.commercial.bunkerDue.duereport', {
        url : '/bunkerDue/List',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'bunkerDueReportCtrl',
                templateUrl : 'views/commercial/BunkerQtyReport/bunkerDueReport',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/BunkerQtyReport/bunkerDueReport.js' ])

                    } ]
                }
            }
        }
    })

    .state('app.commercial.bunkerType.list', {
        url : '/bunkerType/list',
        data : {
            title : 'Bunker Type List'
        },
        views : {
            "content@app" : {
                controller : 'BunkerTypeCntrl',
                templateUrl : 'views/commercial/BunkerType/BunkerTypeList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerType/bunkertypecntr.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.commercial.bunkerType.add', {
        url : '/bunkerType/add',
        data : {
            title : 'BunkerType Add'
        },
        views : {
            "content@app" : {
                controller : 'BunkerTypeCntrlAdd',
                templateUrl : 'views/commercial/BunkerType/BunkerTypeAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerType/bunkertypecntrAdd.js' ]);
                    } ]
                }
            }
        }
    })

    $stateProvider.state('app.commercial.bunkerRequest', {
        abstract : true,
        data : {
            title : 'Bunker Request'
        }
    })

    .state('app.commercial.bunkerRequest.list', {
        url : '/bunkerRequest/list',
        data : {
            title : 'Bunker Request List'
        },
        views : {
            "content@app" : {
                controller : 'BunkerRequestCntrl',
                templateUrl : 'views/commercial/bunkerRequest/BunkerRequestList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRequest/BunkerRequestCntrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.commercial.bunkerRequest.report', {
        url : '/bunkerRequest/report',
        data : {
            title : 'Bunker Request Report'
        },
        views : {
            "content@app" : {
                controller : 'BunkerRequestReportCntrl',
                templateUrl : 'views/commercial/bunkerRequestReport/BunkerRequestReport',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRequestReport/BunkerRequestReportCntrl.js' ]);
                    } ]
                }
            }
        }
    })

    
    
     .state('app.commercial.bunkerRequest.confirm', {
        url : '/bunkerRequest/bunkerConfirm',
        data : {
            title : ' Bunker Request Arranged'
        },
        views : {
            "content@app" : {
                controller : 'BunkerRequestConfirmCntrl',
                templateUrl : 'views/commercial/bunkerRequest/bunkerRequestConfirmList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRequest/BunkerRequestCntrl.js' ])
                    } ]
                }
            }
        }
    })
    
    .state('app.commercial.bunkerRequest.list-add', {
        url : '/bunkerRequest/list/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'BunkerRequestAddCntrl',
                templateUrl : 'views/commercial/bunkerRequest/BunkerRequestAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRequest/BunkerRequestAddCntrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.commercial.bunkerRequest.list-edit', {
        url : '/bunkerRequest/edit/:requestNo',
        data : {
            title : 'edit'
        },
        views : {
            "content@app" : {
                controller : 'BunkerRequestAddCntrl',
                templateUrl : 'views/commercial/bunkerRequest/BunkerRequestAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRequest/BunkerRequestAddCntrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.commercial.bunkerRequest.view', {
        url : '/bunkerRequest/view/:requestNo',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'BunkerRequestAddCntrl',
                templateUrl : 'views/commercial/bunkerRequest/BunkerRequestView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRequest/BunkerRequestAddCntrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.commercial.bunkerRate.list', {
        url : '/bunkerQuote/list',
        data : {
            title : 'Bunker Quotes List'
        },
        views : {
            "content@app" : {
                controller : 'BunkerRateCntrl',
                templateUrl : 'views/commercial/BunkerRate/BunkerRateList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRate/bunkerratecntr.js' ])

                    } ]
                }
            }
        }
    })

    .state('app.commercial.bunkerRate.list-add', {
        url : '/bunkerQuote/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'BunkerRateCntrlAdd',
                templateUrl : 'views/commercial/BunkerRate/BunkerRateAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRate/bunkerratecntrAdd.js' ])
                    } ]
                }
            }
        }
    })

    .state('app.commercial.bunkerRate.list-edit', {
        url : '/bunkerRate/edit',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'BunkerRateCntrlEdit',
                templateUrl : 'views/commercial/BunkerRate/BunkerRateAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRate/bunkerratecntrAdd.js' ])
                    } ]
                }
            }
        }
    })
    
.state('app.commercial.bunkerRate.list-editApprove', {
        url : '/bunkerRate/editApprove',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'BunkerRateCntrlEdit',
                templateUrl : 'views/commercial/BunkerRate/BunkerRateEdit',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRate/bunkerratecntrAdd.js' ])
                    } ]
                }
            }
        }
    })
    
    
    
    
    .state('app.commercial.bunkerRate.list-view', {
        url : '/bunkerRate/view',
        data : {
            title : ' Bunker Rate View'
        },
        views : {
            "content@app" : {
                controller : 'BunkerRateCntrlEdit',
                templateUrl : 'views/commercial/BunkerRate/BunkerRateView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRate/bunkerratecntrAdd.js' ])
                    } ]
                }
            }
        }
    })
    
     
    
    
    .state('app.commercial.bunkerRate.confirm', {
        url : '/bunkerRate/bunkerConfirm',
        data : {
            title : ' Bunker Confirmation'
        },
        views : {
            "content@app" : {
                controller : 'BunkerRateCntrlConfirm',
                templateUrl : 'views/commercial/BunkerRate/bunkerConfirmList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRate/bunkerratecntrAdd.js' ])
                    } ]
                }
            }
        }
    })
    .state('app.commercial.bunkerRate.allquotes', {
        url : '/bunkerRate/allquotes',
        data : {
            title : ' Bunker Quotes'
        },
        views : {
            "content@app" : {
                controller : 'allBunkerquotes',
                templateUrl : 'views/commercial/BunkerRate/allbunkerQuoteList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRate/bunkerratecntrAdd.js' ])
                    } ]
                }
            }
        }
    })
    .state('app.commercial.bunkerRate.approveBunker', {
        url : '/bunkerRate/approveBunker',
        data : {
            title : ' Bunker Rate Approve'
        },
        views : {
            "content@app" : {
                controller : 'BunkerRateCntrlEdit',
                templateUrl : 'views/commercial/BunkerRate/BunkerRateApprove',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRate/bunkerratecntrAdd.js' ])
                    } ]
                }
            }
        }
    })

   
    
     /*Surveyor Notification*/
    .state('app.commercial.bunkerratesurveyor.surveyorNotification', {
        url : '/commercial/bunkerratesurveyor/surveyorNotification',
        data : {
            title : 'Surveyor Notification'
        },
        views : {
            "content@app" : {
                controller : 'surveyorNotificationCtrl',
                templateUrl : 'views/bunkerSurveyorNotification/surveyorNotification',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerSurveyorNotification/surveyorNotificationCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
    /*surveyorNotificationArgd*/
    .state('app.commercial.bunkerratesurveyor.surveyorNotificationArgd', {
        url : '/commercial/bunkerratesurveyor/surveyorNotificationArgd',
        data : {
            title : 'Surveyor Notification'
        },
        views : {
            "content@app" : {
                controller : 'surveyorNotificationArgdCtrl',
                templateUrl : 'views/bunkerSurveyorNotification/surveyorNotificationArgd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerSurveyorNotification/surveyorNotificationCtrl.js' ]);
                    } ]

                }
            }
        }
    })

    /*Surveyor Report*/
    .state('app.commercial.bunkerratesurveyor.surveyorreport', {
        url : '/commercial/bunkerratesurveyor/surveyorreport',
        data : {
            title : 'Surveyor Report'
        },
        views : {
            "content@app" : {
                controller : 'surveyorreportController',
                templateUrl : 'views/commercial/bunkerRateSurveyor/surveyorReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRateSurveyor/surveyorReportCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
    /*
     * Bunker Rate Surveyor
     */

     $stateProvider.state('app.commercial.bunkerratesurveyor', {
        abstract : true,
        data : {
            title : 'Bunker Rate Surveyor'
        }
    })
    
     $stateProvider.state('app.commercial.bunkerratesurveyor.managesurveyor', {
        abstract : true,
        data : {
            title : 'Manage Surveyor'
        }
    })
    $stateProvider.state('app.commercial.bunkerratesurveyor.surveyorreportentry', {
        abstract : true,
        data : {
            title : 'Surveyor Report Entry'
        }
    })
    
    
    .state('app.commercial.bunkerratesurveyor.managesurveyor.list', {
        url : '/managesurveyor/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'managesurveyorCtrl',
                templateUrl : 'views/commercial/bunkerRateSurveyor/manageSurveyorList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRateSurveyor/manageSurveyorListCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.commercial.bunkerratesurveyor.managesurveyor.add', {
        url : '/managesurveyor/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'managesurveyorAddCtrl',
                templateUrl : 'views/commercial/bunkerRateSurveyor/manageSurveyorAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRateSurveyor/manageSurveyorAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.commercial.bunkerratesurveyor.managesurveyor.edit', {
        url : '/managesurveyor/edit',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'managesurveyorAddCtrl',
                templateUrl : 'views/commercial/bunkerRateSurveyor/manageSurveyorAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRateSurveyor/manageSurveyorAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    $stateProvider.state('app.commercial.spca', {
        abstract : true,
        data : {
            title : 'SPCA'
        }
    })

    /*
     * Vessel Information
     */

    $stateProvider.state('app.commercial.spca.vesselinformation', {
        abstract : true,
        data : {
            title : 'Vessel Information'
        }
    })

    .state('app.commercial.spca.vesselinformation.list', {
        url : '/vesselinformation/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'vesselInformationCtrl',
                templateUrl : 'views/commercial/spca/vesselInformationList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/spca/vesselInformationCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.commercial.spca.vesselinformation.add', {
        url : '/vesselinformation/add/:isedit',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'vesselInformationAddCtrl',
                templateUrl : 'views/commercial/spca/vesselInformationAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/spca/vesselInformationCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.commercial.spca.vesselinformation.edit', {
        url : '/vesselinformation/edit/:vesselInfoId/:isedit',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'vesselInformationAddCtrl',
                templateUrl : 'views/commercial/spca/vesselInformationAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/spca/vesselInformationCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    /*
     * SPCA Report
     */
    $stateProvider.state('app.commercial.spca.spcareport', {
        abstract : true,
        data : {
            title : 'SPCA Report'
        }
    })

    .state('app.commercial.spca.spcareport.search', {
        url : '/spcareport/search',
        data : {
            title : 'Search'
        },
        views : {
            "content@app" : {
                controller : 'spcaReportCtrl',
                templateUrl : 'views/commercial/spca/spcaReportSearch',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/spca/spcaReportCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.commercial.spca.spcareport.edit', {
        url : '/spcareport/edit/:id',
        data : {
            title : 'SPCA Details'
        },
        views : {
            "content@app" : {
                controller : 'spcaDetailEditCtrl',
                templateUrl : 'views/commercial/spca/spcaReportEdit',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/spca/spcaReportCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    
    .state('app.commercial.spca.spcareport.addArr', {
        url : '/spcareport/addArr',
        data : {
            title : 'SPCA Arrival'
        },
        views : {
            "content@app" : {
                controller : 'spcaDetailAddArrCtrl',
                templateUrl : 'views/commercial/spca/spcaReportAddArr',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/spca/spcaReportCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.commercial.spca.spcareport.addDept', {
        url : '/spcareport/addDept',
        data : {
            title : 'SPCA'
        },
        views : {
            "content@app" : {
                controller : 'spcaDetailAddDeptCtrl',
                templateUrl : 'views/commercial/spca/spcaReportAddDept',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/spca/spcaReportCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
     .state('app.commercial.spca.spcareport.add', {
        url : '/spcareport/add',
        data : {
            title : 'SPCA'
        },
        views : {
            "content@app" : {
                controller : 'spcaDetailEditCtrl',
                templateUrl : 'views/commercial/spca/spcaReportAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/spca/spcaReportCtrl.js' ]);
                    } ]
                }
            }
        }
    })
        
    .state('app.commercial.spca.spcareport.list',{
        url: '/spcaerrorreport/list',
        data : {
            title: 'Error Report'
        },
        views : {
            "content@app" : {
                controller : 'spcaErrorReportCtrl',
                templateUrl : 'views/commercial/spca/SpcaErrorReport',
                resolve : {
                    
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/spca/spcaErrorReportCtrl.js']);
                    }]
                }
            }
        }
    })
    
    
   //EOSP CAPT MSG 
    $stateProvider.state('app.commercial.spca.eosp', {
        abstract : true,
        data : {
            title : 'EOSP'
        }
    })
      .state('app.commercial.spca.eosp.list', {
        url : '/commercial/eosp/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'eospCaptMsgCtrl',
                templateUrl : 'views/commercial/eosp/eospCaptMsgList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/eosp/eospCaptMsgCtrl.js' ]);

                    } ]
                }
            }
        }
    })

    .state('app.commercial.spca.eosp.add', {
        url : '/commercial/eosp/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'eospCaptMsgAddCtrl',
                templateUrl : 'views/commercial/eosp/eospCaptMsgAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/eosp/eospCaptMsgCtrl.js' ]);

                    } ]
                }
            }
        }
    })
    
    
    .state('app.commercial.purchaseOrder.list', {
        url : '/purchaseOrder/list',
        data : {
            title : 'Purchase Order List'
        },
        views : {
            "content@app" : {
                controller : 'purchaseOrderCtrl',
                templateUrl : 'views/commercial/PurchaseOrder/PurchaseOrderList',
                resolve : {
                deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/purchaseOrder/purchaseOrderCtrl.js' ])
                    } ]
                }
            }
        }
    })
    
    .state('app.commercial.purchaseOrder.confirmList', {
        url : '/purchaseOrder/ConfirmList',
        data : {
            title : 'Purchase Order Confirm List'
        },
        views : {
            "content@app" : {
                controller : 'purchaseOrderConfirmListCtrl',
                templateUrl : 'views/commercial/PurchaseOrder/PurchaseOrderConfirmList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/purchaseOrder/purchaseOrderCtrl.js' ])
                    } ]
                }
            }
        }
    })

    .state('app.commercial.purchaseOrder.edit', {
        url : '/purchaseOrder/edit',
        data : {
            title : 'Purchase Order Edit'
        },
        views : {
            "content@app" : {
                controller : 'purchaseOrderEditCtrl',
                templateUrl : 'views/commercial/PurchaseOrder/PurchaseOrderEdit',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/purchaseOrder/purchaseOrderEditCtrl.js' ])
                    } ]
                }
            }
        }
    })
    
    .state('app.commercial.purchaseOrder.view', {
        url : '/purchaseOrder/view',
        data : {
            title : 'Purchase Order View'
        },
        views : {
            "content@app" : {
                controller : 'purchaseOrderViewCtrl',
                templateUrl : 'views/commercial/PurchaseOrder/PurchaseOrderView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/purchaseOrder/purchaseOrderEditCtrl.js' ])
                    } ]
                }
            }
        }
    })
    
    .state('app.commercial.purchaseOrder.confirmview', {
        url : '/purchaseOrder/confirmlistview',
        data : {
            title : 'PO Confirm View'
        },
        views : {
            "content@app" : {
                controller : 'purchaseOrderConfirmListViewCtrl',
                templateUrl : 'views/commercial/PurchaseOrder/PurchaseOrderConfirmListView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/purchaseOrder/purchaseOrderEditCtrl.js' ])
                    } ]
                }
            }
        }
    })
    
    
    
    .state('app.commercial.supplierFeedBack.list', {
        url : '/supplierFeedBack/list',
        data : {
            title : 'Supplier Feedback List'
        },
        views : {
            "content@app" : {
                controller : 'supplierFeedbackCtrl',
                templateUrl : 'views/commercial/supplierFeedback/supplierFeedbackList',
                resolve : {
                deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/supplierFeedback/supplierFeedbackCtrl.js' ])
                    } ]
                }
            }
        }
    })
    
    .state('app.commercial.supplierFeedBack.confirmList', {
        url : '/supplierFeedBack/ConfirmList',
        data : {
            title : 'Supplier Feedback Confirm List'
        },
        views : {
            "content@app" : {
                controller : 'supplierFeedbackConfirmListCtrl',
                templateUrl : 'views/commercial/supplierFeedback/supplierFeedbackConfirmList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/supplierFeedback/supplierFeedbackCtrl.js' ])
                    } ]
                }
            }
        }
    })

    .state('app.commercial.supplierFeedBack.edit', {
        url : '/supplierFeedBack/edit',
        data : {
            title : 'Supplier Feedback Edit'
        },
        views : {
            "content@app" : {
                controller : 'supplierFeedbackEditCtrl',
                templateUrl : 'views/commercial/supplierFeedback/supplierFeedbackEdit',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/supplierFeedback/supplierFeedbackEditCtrl.js' ])
                    } ]
                }
            }
        }
    })
    
    .state('app.commercial.supplierFeedBack.view', {
        url : '/supplierFeedBack/view',
        data : {
            title : 'Supplier Feedback View'
        },
        views : {
            "content@app" : {
                controller : 'supplierFeedbackViewCtrl',
                templateUrl : 'views/commercial/supplierFeedback/supplierFeedbackView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/supplierFeedback/purchaseOrderEditCtrl.js' ])
                    } ]
                }
            }
        }
    })
    
    //Monthly Supplier feedback  
    .state('app.commercial.supplierFeedBack.monthlyFeedbackList', {
        url : '/supplierFeedBackMonthly/list',
        data : {
            title : 'Monthly Average List'
        },
        views : {
            "content@app" : {
                controller : 'supplierMonthlyFeedbackCtrl',
                templateUrl : 'views/commercial/supplierMonthlyFeedback/supplierMonthlyFeedbackList',
                resolve : {
                deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/supplierMonthlyFeedback/supplierMonthlyFeedbackCtrl.js' ])
                    } ]
                }
            }
        }
    })

    /*
     * SPCA Report
     */
    $stateProvider.state('app.commercial.captainmessage', {
        abstract : true,
        data : {
            title : 'Captain Message'
        }
    })

    .state('app.commercial.captainmessage.list', {
        url : '/captainmessage/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'captainmessageCtrl',
                templateUrl : 'views/commercial/CaptainMessageList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/captainMessageCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    //bunker Rate Enquiry
    
    $stateProvider.state('app.commercial.bunkerEnquiry', {
        abstract : true,
        data : {
            title : 'Bunker Rate Enquiry'
        }
    })
   
        .state('app.commercial.bunkerEnquiry.list', {
        url : '/bunkerRateEnquiry/list',
        data : {
            title : 'Bunker Enquiry'
        },
        views : {
            "content@app" : {
                controller : 'bunkerRateEnquiry',
                templateUrl : 'views/commercial/BunkerRateEnquiry/BunkerRateEnquiry',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRateEnquiry/bunkerRateEnquiry.js' ])

                    } ]
                }
            }
        }
    })
    
    .state('app.commercial.bunkerEnquiry.add', {
        url : '/bunkerRateEnquiry/add',
        data : {
            title : 'Bunker Enquiry Add'
        },
        views : {
            "content@app" : {
                controller : 'bunkerRateEnquiryAdd',
                templateUrl : 'views/commercial/BunkerRateEnquiry/BunkerRateEnquiryAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRateEnquiry/bunkerRateEnquiryAdd.js' ])

                    } ]
                }
            }
        }
    })

    .state('app.commercial.bunkerEnquiry.edit', {
        url : '/bunkerRateEnquiry/edit',
        data : {
            title : 'Bunker Enquiry Edit'
        },
        views : {
            "content@app" : { 
                controller : 'BunkerEnquiryCntrlEdit',
                templateUrl : 'views/commercial/BunkerRateEnquiry/BunkerRateEnquiryAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRateEnquiry/bunkerRateEnquiryAdd.js' ]);
                    } ]
                }
            }
        }
    })   
     .state('app.commercial.bunkerratesurveyor.surveyorreportentry.list', {
        url : '/bunkerRateSurveyor/surveyorReportEntry/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'surveyorReportEntryCtrl',
                templateUrl : 'views/commercial/bunkerRateSurveyor/surveyorReportEntryList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRateSurveyor/surveyorReportEntryList.js' ])

                    } ]
                }
            }
        }
    })
    
    .state('app.commercial.bunkerratesurveyor.surveyorreportentry.add', {
        url : '/bunkerRateSurveyor/surveyorReportEntry/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'surveyorReportEntryAddCtrl',
                templateUrl : 'views/commercial/bunkerRateSurveyor/surveyorReportEntryAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRateSurveyor/surveyorReportEntryList.js' ])

                    } ]
                }
            }
        }
    })
    .state('app.commercial.bunkerratesurveyor.surveyorreportentry.edit', {
        url : '/bunkerRateSurveyor/surveyorReportEntry/edit/:surveyorEntryNo',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'surveyorReportEntryAddCtrl',
                templateUrl : 'views/commercial/bunkerRateSurveyor/surveyorReportEntryAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRateSurveyor/surveyorReportEntryList.js' ])

                    } ]
                }
            }
        }
    })
    
    
    
    .state('app.commercial.chartering.reportBuilder', {
        url : '/commerical/reportBuilder',
        data : {
            title : 'Report Builder'
        },
        views : {
            "content@app" : {
                controller : 'charterReportBuilderCtrl',
                templateUrl : 'views/commercial/chartering/charterHireReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/chartering/charterHireReportCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    

    $stateProvider.state('app.commercial.bunkerRateReport', {
        abstract : true,
        data : {
            title : 'Bunker Rate Report'
        }
    })
     .state('app.commercial.bunkerRateReport.report', {
        url : '/bunkerRateWise/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'bunkerReportListCtrl',
                templateUrl : 'views/commercial/BunkerRateReport/bunkerReportList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerReport/bunkerReportListCtrl.js' ])

                    } ]
                }
            }
        }
    })
    $stateProvider.state('app.commercial.bunkerQtyReport', {
        abstract : true,
        data : {
            title : 'Bunker Quantity Report'
        }
    })
    .state('app.commercial.bunkerQtyReport.qtyreport', {
        url : '/bunkerQtyWise/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'bunkerQtyReportListCtrl',
                templateUrl : 'views/commercial/BunkerQtyReport/bunkerQtyReport',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerReport/bunkerReportQtyListCtrl.js' ])

                    } ]
                }
            }
        }
    })
    
    
     .state('app.commercial.bunkerRate.bunkerPlattsRateRpt', {
        url : '/bunkerRate/bunkerPlattsRateRpt',
        data : {
            title : 'bunkerPlattsRateRpt'
        },
        views : {
            "content@app" : {
                controller : 'bunkerPlattsRateReportCtrl',
                templateUrl : 'views/commercial/BunkerRateReport/bunkerPlattsRateReport',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerReport/bunkerPlattsRateReportCtrl.js' ])

                    } ]
                }
            }
        }
    })
    
     .state('app.commercial.bunkerRate.regionWiseBunkerReport', {
        url : '/bunkerReport/RegionWiseBunkerReport',
        data : {
            title : 'RegionWiseBunkerReport'
        },
        views : {
            "content@app" : {
                controller : 'bunkerRegionWiseBunkerReportCtrl',
                templateUrl : 'views/commercial/BunkerRateReport/regionWiseBunkerReport',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerReport/bunkerRegionWiseBunkerReportCtrl.js' ])

                    } ]
                }
            }
        }
    })
     .state('app.commercial.bunkerRate.foQtyBunkerReport', {
        url : '/bunkerReport/Bunker Report - Graphs',
        data : {
            title : 'Bunker Report - Graphs'
        },
        views : {
            "content@app" : {
                controller : 'foQtyBunkerReportCtrl',
                templateUrl : 'views/commercial/BunkerRateReport/foQtyBunkerReport',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerReport/BunkerReportGraphCtrl.js' ])

                    } ]
                }
            }
        }
    })
    //Bunker platts - Graphs
      .state('app.commercial.bunkerRate.bunkerPlattsGraph', {
        url : '/bunkerReport/Bunker platts - Graphs',
        data : {
            title : 'Bunker Platts - Graphs'
        },
        views : {
            "content@app" : {
                controller : 'bunkerPlattsGraphCtrl',
                templateUrl : 'views/commercial/BunkerRateReport/bunkerPlattsGraph',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerReport/bunkerPlattsGraphCtrl.js' ])

                    } ]
                }
            }
        }
    })
    .state('app.commercial.platsPrice', {
        abstract : true,
        data : {
            title : 'Platts Price'
        }
    })
    .state('app.commercial.platsPrice.platsPrice', {
        url : '/plattsPrice/PlattsPrice',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'platsPriceCtrl',
                templateUrl : 'views/commercial/platsPrice/platsPriceList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/platsPrice/platsPriceCntrl.js' ])

                    } ]
                }
            }
        }
    })
    
     $stateProvider.state('app.commercial.bunkerratesurveyor.surveyorinvoice', {
        abstract : true,
        data : {
            title : 'Surveyor Invoice'
        }
    })
    .state('app.commercial.bunkerratesurveyor.surveyorinvoice.list', {
        url : '/bunkerRateSurveyor/surveyorInvoice/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'surveyorInvoiceCtrl',
                templateUrl : 'views/commercial/bunkerRateSurveyor/surveyorInvoice/surveyorInvoiceList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRateSurveyor/surveyorInvoice/surveyorInvoiceCtrl.js' ])

                    } ]
                }
            }
        }
    })
    .state('app.commercial.bunkerratesurveyor.surveyorinvoice.add', {
        url : '/bunkerRateSurveyor/surveyorInvoice/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'surveyorInvoiceAddCtrl',
                templateUrl : 'views/commercial/bunkerRateSurveyor/surveyorInvoice/surveyorInvoiceAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRateSurveyor/surveyorInvoice/surveyorInvoiceCtrl.js' ])

                    } ]
                }
            }
        }
    })
     .state('app.commercial.bunkerratesurveyor.surveyorinvoice.edit', {
        url : '/bunkerRateSurveyor/surveyorInvoice/edit/:surveyorInvoiceNo',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'surveyorInvoiceAddCtrl',
                templateUrl : 'views/commercial/bunkerRateSurveyor/surveyorInvoice/surveyorInvoiceAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRateSurveyor/surveyorInvoice/surveyorInvoiceCtrl.js' ])

                    } ]
                }
            }
        }
    })
     .state('app.commercial.bunkerratesurveyor.surveyorinvoice.approve', {
        url : '/bunkerRateSurveyor/surveyorInvoice/approve/:surveyorInvoiceNo',
       // params: {surveyorInvoiceNo: null,formCode:null},
        data : {
            title : 'Approve'
        },
        views : {
            "content@app" : {
                controller : 'surveyorInvoiceAddCtrl',
                templateUrl : 'views/commercial/bunkerRateSurveyor/surveyorInvoice/surveyorInvoiceAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRateSurveyor/surveyorInvoice/surveyorInvoiceCtrl.js' ])

                    } ]
                }
            }
        }
    })
    
     $stateProvider.state('app.commercial.generalInv', {
        abstract : true,
        data : {
            title : 'General'
        }
    })
       .state('app.commercial.generalInv.invoicelist', {
        url : '/general/invoiceList',
        data : {
            title : 'Invoice List'
        },
        views : {
            "content@app" : {
                controller : 'CommercialInvoiceListCtrl',
                templateUrl : 'views/commercial/General/Invoices/CommercialInvoiceList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/general/CommercialInvoiceListCtrl.js' ])

                    } ]
                }
            }
        }
    })
    
    
    $stateProvider.state('app.commercial.general.reports', {
        abstract : true,
        data : {
            title : 'Bunker Reports'
        }
    })
       .state('app.commercial.general.reports.supplierAmt', {
        url : '/reports/supplierAmt',
        data : {
            title : 'Supplier Wise - Total Amount (In USD)'
        },
        views : {
            "content@app" : {
                controller : 'BunkerReportsSupplerAmtListCtrl',
                templateUrl : 'views/commercial/General/BunkerReports/SupplierAmt',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/general/BunkerReports/BunkerReportsListCtrl.js' ])

                    } ]
                }
            }
        }
    })
 
    
    //Raveena
     /* .state('app.commercial.bunkerPlats.list', {
        url : '/bunkerPlatts/list',
        data : {
            title : 'Bunker Platts List'
        },
        views : {
            "content@app" : {
                controller : 'BunkerPlattsListctrl',
                templateUrl : 'views/commercial/BunkerPlats/BunkerPlattsList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/BunkerPlats/BunkerPlattsListctrl.js' ]);
                    } ]
                }
            }
        }
    }) */
    
    //Kishore
      .state('app.commercial.bunkerPlats.listNew', {
        url : '/bunkerPlatts/list',
        data : {
            title : 'Bunker Platts List'
        },
        views : {
            "content@app" : {
                controller : 'BunkerPlattsNewListctrl',
                templateUrl : 'views/commercial/BunkerPlats/BunkerPlattsListNew',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/BunkerPlats/BunkerPlattsListNewctrl.js' ]);
                    } ]
                }
            }
        }
    })

    //Bunker Platts Report
    .state('app.commercial.bunkerreport.list', {
        url : '/bunkerPlattsreport/list',
        data : {
            title : 'Bunker Platts Report List'
        },
        views : {
            "content@app" : {
                controller : 'BunkerReportListctrl',
                templateUrl : 'views/commercial/BunkerPlats/BunkerReportList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/BunkerPlats/BunkerReportPlattsListctrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.commercial.bunkerPlats.add', {
        url : '/bunkerPlatts/add',
        data : {
            title : 'Bunker Platts Add'
        },
        views : {
            "content@app" : {
                controller : 'BunkerPlattsAddctrl',
                templateUrl : 'views/commercial/BunkerPlats/BunkerPlattsAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/BunkerPlats/BunkerPlattsAddctrl.js' ]);
                    } ]
                }
            }
        }
    })  .state('app.commercial.bunkerPlats.edit', {

        url :  '/bunkerPlatts/edit/:bunkerCode',
        data : {
            title : ' Edit'
        },
        views : {
            "content@app" : {
                controller : 'bunkerEditCtrl',
                templateUrl : 'views/commercial/BunkerPlats/BunkerPlattsEdit',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/BunkerPlats/BunkerPlattsAddctrl.js' ])
                    } ]
                }
            }
        }
    }) 
	.state('app.commercial.bunkerPlats.addSpclPorts', {
        url : '/bunkerPlatts/addSpclPorts',
        data : {
            title : 'Bunker Platts Add Special Ports'
        },
        views : {
            "content@app" : {
                controller : 'BunkerPlattsAddSpclPortctrl',
                templateUrl : 'views/commercial/BunkerPlats/BunkerPlattsAddSpclPorts',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/BunkerPlats/BunkerPlattsAddctrl.js' ]);
                    } ]
                }
            }
        }
    })
     
    .state('app.commercial.purchaseOrderSurveyor.list', {
        url : '/purchaseOrderSurveyor/list',
        data : {
            title : 'Purchase Order Surveyor List'
        },
        views : {
            "content@app" : {
                controller : 'PurchaseOrderSurveyorListCtrl',
                templateUrl : 'views/commercial/PurchaseOrder/PurchaseOrderSurveyorList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/purchaseOrder/PurchaseOrderSurveyorListCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
     .state('app.commercial.purchaseOrderSurveyor.confirmList', {
        url : '/purchaseOrderSurveyor/ConfirmList',
        data : {
            title : 'Purchase Order Surveyor Confirm List'
        },
        views : {
            "content@app" : {
                controller : 'purchaseOrderSurveyorConfirmListCtrl',
                templateUrl : 'views/commercial/PurchaseOrder/PurchaseOrderSurveyorConfirmList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/purchaseOrder/PurchaseOrderSurveyorListCtrl.js' ])
                    } ]
                }
            }
        }
    })
    
     .state('app.commercial.updatesurveylist.list', {
        url : '/updatesurveylist/list',
        data : {
            title : 'Update Survey List'
        },
        views : {
            "content@app" : {
                controller : 'BunkerSurveyorUpdateListCtrl',
                templateUrl : 'views/commercial/BunkerSurveyor/UpdateSurveyorList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/BunkerSurveyor/BunkerSurveyorUpdateListCtrl.js' ]);
                    } ]
                }
            }
        }
    })
      .state('app.commercial.purchaseOrderSurveyor.edit', {
        url : '/purchaseOrderSurveyor/edit',
        data : {
            title : 'Purchase Order Surveyor Edit'
        },
        views : {
            "content@app" : {
                controller : 'purchaseOrderEditCtrl',
                templateUrl : 'views/commercial/PurchaseOrder/PurchaseOrderSurveyorEdit',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/purchaseOrder/PurchaseOrderSurveyorEditCtrl.js' ])
                    } ]
                }
            }
        }
    })
    
    .state('app.commercial.purchaseOrderSurveyor.confirm', {
        url : '/purchaseOrderSurveyor/confirm',
        data : {
            title : 'Purchase Order Surveyor Edit'
        },
        views : {
            "content@app" : {
                controller : 'purchaseOrderEditCtrl',
                templateUrl : 'views/commercial/PurchaseOrder/PurchaseOrderSurveyorApproveEdit',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/purchaseOrder/PurchaseOrderSurveyorEditCtrl.js' ])
                    } ]
                }
            }
        }
    })
    
    .state('app.commercial.purchaseOrderSurveyor.view', {
        url : '/purchaseOrderSurveyor/view',
        data : {
            title : 'Purchase Order Surveyor View'
        },
        views : {
            "content@app" : {
                controller : 'purchaseOrderEditCtrl',
                templateUrl : 'views/commercial/PurchaseOrder/PurchaseOrderSurveyorEdit',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/purchaseOrder/PurchaseOrderSurveyorEditCtrl.js' ])
                    } ]
                }
            }
        }
    })
        //Bunker Surveyor
    .state('app.commercial.bunkerSurveyor.list', {
        url : '/bunkerSurveyor/list',
        data : {
            title : 'Bunker Surveyor Confirmation List'
        },
        views : {
            "content@app" : {
                controller : 'BunkerSurveyorListCtrl',
                templateUrl : 'views/commercial/BunkerSurveyor/BunkerSurveyorList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/BunkerSurveyor/BunkerSurveyorListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.commercial.bunkerSurveyor.add', {
        url : '/bunkerSurveyor/add',
        data : {
            title : 'Bunker Surveyor Confirmation Add'
        },
        views : {
            "content@app" : {
                controller : 'BunkerSurveyorAddctrl',
                templateUrl : 'views/commercial/BunkerSurveyor/BunkerSurveyorAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/BunkerSurveyor/BunkerSurveyorAddCtrl.js' ]);
                    } ]
                }
            }
        }
    }) .state('app.commercial.bunkerSurveyor.edit', {

        url :  '/bunkerSurveyor/edit/:bunkerCode',
        data : {
            title : ' Edit'
        },
        views : {
            "content@app" : {
                controller : 'bunkerSurveyorEditCtrl',
                templateUrl : 'views/commercial/BunkerSurveyor/BunkerSurveyorEdit',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/BunkerSurveyor/BunkerSurveyorAddCtrl.js' ])
                    } ]
                }
            }
        }
    })  .state('app.commercial.bunkerSurveyor.editfromRateReq', {

        url :  '/bunkerSurveyor/editfromRateReq/:bunkerCode',
        data : {
            title : ' Edit'
        },
        views : {
            "content@app" : {
                controller : 'bunkerSurveyorEditRateReqCtrl',
                templateUrl : 'views/commercial/BunkerSurveyor/BunkerSurveyorEditRateReq',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/BunkerSurveyor/BunkerSurveyorAddCtrl.js' ])
                    } ]
                }
            }
        }
    })  .state('app.commercial.bunkerSurveyor.view', {

        url :  '/bunkerSurveyor/view/:bunkerCode',
        data : {
            title : ' View'
        },
        views : {
            "content@app" : {
                controller : 'bunkerSurveyorEditCtrl',
                templateUrl : 'views/commercial/BunkerSurveyor/BunkerSurveyorView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/BunkerSurveyor/BunkerSurveyorAddCtrl.js' ])
                    } ]
                }
            }
        }
    }) 
    
     
  /*  $stateProvider.state('app.commercial.bunkerLab.labInvoice', {
        abstract : true,
        data : {
            title : 'Lab Invoice Confirmation'
        }
    });*/
    
     //Lab Invoice Confirmation
    
       .state('app.commercial.bunkerLab.labInvoiceConfirmation', {
        url : '/labInvoiceConfirmation/list',
        data : {
            title : 'Lab Invoice Confirmation'
        },
        views : {
            "content@app" : {
                controller : 'LabInvoiceConfirmationListCtrl',
                templateUrl : 'views/commercial/LabInvoiceConfirmation/LabInvoiceList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/LabInvoiceConfirmation/LabInvoiceListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.commercial.bunkerLab.labInvoiceConfirmation.add', {
        url : '/labInvoice/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'LabInvoiceConfirmationAddctrl',
                templateUrl : 'views/commercial/LabInvoiceConfirmation/LabInvoiceAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/LabInvoiceConfirmation/LabInvoiceAddCtrl.js' ]);
                    } ]
                }
            }
        }
    }) .state('app.commercial.bunkerLab.labInvoiceConfirmation.edit', {

        url :  '/labInvoiceConfirmation/edit/:bunkerCode',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'LabInvoiceConfirmationEditCtrl',
                templateUrl : 'views/commercial/LabInvoiceConfirmation/LabInvoiceEdit',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/LabInvoiceConfirmation/LabInvoiceAddCtrl.js' ])
                    } ]
                }
            }
        }
    })   .state('app.commercial.bunkerLab.labInvoiceConfirmation.view', {

        url :  '/labInvoice/view/:bunkerCode',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'LabInvoiceConfirmationEditCtrl',
                templateUrl : 'views/commercial/LabInvoiceConfirmation/LabInvoiceView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/LabInvoiceConfirmation/LabInvoiceAddCtrl.js' ])
                    } ]
                }
            }
        }
    }) 
    
    //Bunker Survey Tariff
     .state('app.commercial.surveyortariff.list', {
        url : '/surveyortariff/list',
        data : {
            title : 'Bunker Surveyor Tariff List'
        },
        views : {
            "content@app" : {
                controller : 'SurveyorTariffListCtrl',
                templateUrl : 'views/commercial/SurveyorTariff/SurveyorTariffList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/SurveyorTariff/SurveyorTariffListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.commercial.surveyortariff.add', {
        url : '/surveyortariff/add',
        data : {
            title : 'Bunker Surveyor Tariff Add'
        },
        views : {
            "content@app" : {
                controller : 'SurveyorTariffAddCtrl',
                templateUrl : 'views/commercial/SurveyorTariff/SurveyorTariffAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/SurveyorTariff/SurveyorTariffAddCtrl.js' ]);
                    } ]
                }
            }
        }
    }) .state('app.commercial.surveyortariff.edit', {

        url :  '/surveyortariff/edit/:code',
        data : {
            title : 'Bunker Surveyor Tariff Edit'
        },
        views : {
            "content@app" : {
                controller : 'SurveyorTariffEditCtrl',
                templateUrl : 'views/commercial/SurveyorTariff/SurveyorTariffEdit',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/SurveyorTariff/SurveyorTariffAddCtrl.js' ])
                    } ]
                }
            }
        }
    })
       /////POSTFIXTURE REDELIVERY
    .state('app.commercial.charterStmtRedelivery.list', {
        url : '/charterhirestmtRedelivry/list',
        data : {
            title : 'Charter Hire Statement Redelivery List'
        },
        views : {
            "content@app" : {
                controller : 'charterhireStatementListCtrl',
                templateUrl : 'views/operations/vesselapproval/charterhireStatemntRedeliveryList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselapproval/charterhireStatementListCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    
    .state('app.commercial.charterReport', {
       url : '/charter/charterReport',
       data : {
           title : 'Charter Report'
       },
       views : {
           "content@app" : {
               controller : 'charterCtrl',
               templateUrl : 'views/commercial/charterReport/charterReport',
               resolve : {

                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/commercial/charterReport/charterReport.js' ]);
                   } ]
               }
           }
       }
   })
   
   
   
     //Lab Invoice - Manage Vendor
   /* $stateProvider.state('app.commercial.bunkerLab.bunkerManageVendor', {
        abstract : true,
        data : {
            title : 'Manage Vendor'
        }
    });*/
   
     .state('app.commercial.bunkerLab.bunkerManageVendor', {
        url : '/bunkerManageVendor/list',
        data : {
            title : 'ManageVendor'
        },
        views : {
            "content@app" : {
                controller : 'bunkerManageVendorCtrl',
                templateUrl : 'views/commercial/BunkerManageVendor/bunkerManageVendorList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/BunkerManageVendor/bunkerManageVendorListCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.commercial.bunkerLab.bunkerManageVendor.add', {
        url : '/bunkerManageVendor/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'bunkerManageVendorAddCtrl',
                templateUrl : 'views/commercial/BunkerManageVendor/bunkerManageVendorAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/BunkerManageVendor/bunkerManageVendorAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.commercial.bunkerLab.bunkerManageVendor.edit', {
        url : '/bunkermanagevendor/edit/',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'bunkerManageVendorEditCtrl',
                templateUrl : 'views/commercial/BunkerManageVendor/bunkerManageVendorAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/BunkerManageVendor/bunkerManageVendorAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    
     //Lab Invoice - Vendor Tariff
   /* $stateProvider.state('app.commercial.bunkerLab.vendorTariff', {
        abstract : true,
        data : {
            title : 'Vendor Tariff'
        }
    });*/
    
     .state('app.commercial.bunkerLab.vendorTariff', {
        url : '/vendorTariff/list',
        data : {
            title : 'VendorTariff'
        },
        views : {
            "content@app" : {
                controller : 'VendorTariffListCtrl',
                templateUrl : 'views/commercial/VendorTariff/vendorTariffList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/VendorTariff/vendorTariffListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.commercial.bunkerLab.vendorTariff.add', {
        url : '/vendorTariff/add',
        data : {
            title : ' Add'
        },
        views : {
            "content@app" : {
                controller : 'VendorTariffAddCtrl',
                templateUrl : 'views/commercial/VendorTariff/vendorTariffAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/VendorTariff/vendorTariffAddCtrl.js' ]);
                    } ]
                }
            }
        }
    }) .state('app.commercial.bunkerLab.vendorTariff.edit', {

        url :  '/vendorTariff/edit/:code',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'VendorTariffEditCtrl',
                templateUrl : 'views/commercial/VendorTariff/vendorTariffEdit',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/VendorTariff/vendorTariffAddCtrl.js' ])
                    } ]
                }
            }
        }
    })
    //Bunker quotes view page
    .state('app.commercial.bunkerRate.viewpage', {
        url : '/bunkerRate/viewpage',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'BunkerRateCntrlEdit',
                templateUrl : 'views/commercial/BunkerRate/BunkerRateViewpage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRate/bunkerratecntrAdd.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.commercial.vesselcharteringdetail', {
        url : '/commercial/vesselcharteringdetail',
        data : {
            title : 'Vessel Chartering Detail'
        },
        views : {
            "content@app" : {
                controller : 'vesselCharterCyc',
                templateUrl : 'views/commercial/chartering/vesselcharteringdetail/vesselcharteringdetail',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/chartering/vesselcharteringdetail/vesselcharteringdetail.js' ]);
                    } ]

                }
            }
        }
    })  
     
     
      .state('app.commercial.vesselcharteringdetail.add', {
        url : '/commercial/vesselcharteringdetail/add',
        data : {
            title : 'Vessel Chartering Detail'
        },
        views : {
            "content@app" : {
                controller : 'vesselCharterCycAdd',
                templateUrl : 'views/commercial/chartering/vesselcharteringdetail/vesselcharteringdetailadd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/chartering/vesselcharteringdetail/vesselcharteringdetail.js' ]);
                    } ]

                }
            }
        }
    })  
     
     .state('app.commercial.vesselcharteringdetail.Edit', {
        url : '/commercial/vesselcharteringdetail/Edit',
        data : {
            title : 'Vessel Chartering Detail'
        },
        views : {
            "content@app" : {
                controller : 'vesselCharterCycEdit',
                templateUrl : 'views/commercial/chartering/vesselcharteringdetail/vesselcharteringdetailadd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/chartering/vesselcharteringdetail/vesselcharteringdetail.js' ]);
                    } ]

                }
            }
        }
    })  
     
     
    /* .state('app.commercial.bunkerRobEntry.list', {
        url : '/bunkerRobEntry/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'BunkerRobEntListCtrl',
                templateUrl : 'views/commercial/BunkerROB/BunkerRobEntryList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRateEnquiry/bunkerRateEnquiry.js' ]);
                    } ]
                }
            }
        }
    })*/

    .state('app.commercial.bunkerRobEntry.add', {
        url : '/bunkerRobEntry/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'BunkerRobEntAddCtrl',
                templateUrl : 'views/commercial/BunkerROB/BunkerRobEntryAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/BunkerROB/BunkerRobEntryAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.commercial.bunkerRobEntry.list', {
        url : '/bunkerRobEntry/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'BunkerRobEntListCtrl',
                templateUrl : 'views/commercial/BunkerROB/BunkerRobEntryList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/BunkerROB/BunkerRobEntryListCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.commercial.bunkerRobEntry.list-edit', {
        url : '/bunkerRobEntry/edit/:requestNo',
        data : {
            title : 'edit'
        },
        views : {
            "content@app" : {
                controller : 'BunkerRobEntAddCtrl',
                templateUrl : 'views/commercial/BunkerROB/BunkerRobEntryAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/BunkerROB/BunkerRobEntryAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    // ===================================================================
    // Bunker Consumption Report - lives next to Bunker ROB Entry per
    // existing menu grouping. The JSP and controller already exist
    // (added separately); this is the route registration that makes the
    // screen reachable.
    //
    // Hash URL: #/bunkerConsumption/list
    // Note the case: directory under webapp/views is "BunkerConsumption"
    // (capital B+C) while the JS folder is "Bunkerconsumption" (only
    // capital B). Tomcat on Linux is case-sensitive, so these strings
    // must match the actual paths exactly.
    // ===================================================================
    .state('app.commercial.bunkerConsumption.list', {
        url : '/bunkerConsumption/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'BunkerconsumptionCtrl',
                templateUrl : 'views/commercial/BunkerConsumption/bunkerconsumptionList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/Bunkerconsumption/bunkerconsumptionListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.commercial.bunkerSupplier.list', {
        url : '/bunkerSupplier/list',
        data : {
            title : 'Bunker Supplier List'
        },
        views : {
            "content@app" : {
                controller : 'BunkerSupplierCtrl',
                templateUrl : 'views/commercial/BunkerSupplier/bunkerSupplierList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/BunkerSupplier/bunkerSupplierListCtrl.js' ])

                    } ]
                }
            }
        }
    })
    
    
} ]);