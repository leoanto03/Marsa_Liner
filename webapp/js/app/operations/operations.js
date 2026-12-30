angular.module('app').config([ '$stateProvider', '$urlRouterProvider', function($stateProvider, $urlRouterProvider) {
    $stateProvider.state('app.operations', {
        abstract : true,
        data : {
            title : 'Operations'
        }
    })
    
    $stateProvider.state('app.sales', {
        abstract : true,
        data : {
            title : 'Sales'
        }
    })
    
    $stateProvider.state('app.miss', {
        abstract : true,
        data : {
            title : 'MIS'
        }
    })

    .state('app.operations.loading', {
        abstract : true,
        data : {
            title : 'Loading'
        }
    })
    
    
       .state('app.operations.vesselreports', {
        abstract : true,
        data : {
            title : 'Vessel Reports'
        }
    })
    

    .state('app.operations.holidaycalendar', {
        abstract : true,
        data : {
            title : 'Holiday Calendar'
        }
    })
    
    
    .state('app.tswindow', {
        abstract : true,
        data : {
            title : 'Transhipment'
        }
    })


    .state('app.operations.voyage', {
        abstract : true,
        data : {
            title : 'Voyage'
        }
    })

    .state('app.operations.vesselrequest', {
        abstract : true,
        data : {
            title : 'Vessel Request'
        }
    }).state('app.operations.report', {
        abstract : true,
        data : {
            title : 'Reports'
        }
    })
    
    .state('app.miss.invoice', {
        abstract : true,
        data : {
            title : 'Management'
        }
    })

    .state('app.operations.opreport', {
        abstract : true,
        data : {
            title : 'Report'
        }
    })

    .state('app.operations.opsreports', {
        abstract : true,
        data : {
            title : 'Ops Reports'
        }
    })

    .state('app.operations.dpa', {
        abstract : true,
        data : {
            title : 'DPA'
        }
    })

    .state('app.sales.transhipment', {
        abstract : true,
        data : {
            title : 'Pricing'
        }
    })
    
    .state('app.operations.transhipment', {
        abstract : true,
        data : {
            title : 'T/S'
        }
    })
   
    .state('app.operations.mailbank', {
        abstract : true,
        data : {
            title : 'Email'
        }
    })

    .state('app.operations.transhipment.report', {
        abstract : true,
        data : {
            title : 'Report'
        }
    })

    .state('app.operations.agencyJob', {
        abstract : true,
        data : {
            title : 'Agency Job'
        }
    })
    
    .state('app.operations.agency', {
        abstract : true,
        data : {
            title : 'Agency'
        }
    })
        
    .state('app.operations.offHireClaimReport', {
        abstract : true,
        data : {
            title : 'OffHire Claim Report'
        }
    })
    
        /*added by dhivya*/
       .state('app.operations.report.requestForCorrection', {
        url : '/operations/loading/loadingsummary/requestForCorrection',
        data : {
            title : 'Loading Summary Correction'
        },
        params : {
            vessel : null,
            voyage : null,
            pol : null,
            pod : null,
            slot : null,
            method : null,
            stack : null
        },
        views : {
            "content@app" : {
                controller : 'requestForCorrectionCtrl',
                templateUrl : 'views/operations/loading/requestForCorrection',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/requestForCorrection.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.operations.loading.caapprovalpending', {
        url : '/operations/loading/caapprovalpending',
        data : {
            title : 'CA Approval Pending'
        },
        views : {
            "content@app" : {
                controller : 'caApprovalPendingCtrl',
                templateUrl : 'views/operations/loading/caApprovalPending',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/caApprovalPending.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.report.portProductivity', {
        url : '/operations/report/portProductivity',
        data : {
            title : 'Port Productivity'
        },
        views : {
            "content@app" : {
                controller : 'vesselPerformanceCtrl',
                templateUrl : 'views/reports/mis/VesselPerformance',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/mis/utilization.js' ]);
                    } ]

                }
            }
        }
    })
    
    //worst performance
    
    
    .state('app.operations.report.worstPerformance', {
        url : '/operations/report/worstPerformance',
        data : {
            title : 'Worst Performers'
        },
        views : {
            "content@app" : {
                controller : 'worstPerformanceCtrl',
                templateUrl : 'views/reports/mis/worstPerformance',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/mis/worstPerformanceCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
    // worst performance end
    
    
    
    .state('app.operations.opsreports.CompetitorPerformance', {
        url : '/operations/opsreports/CompetitorPerformance',
        data : {
            title : 'Competitor Performance'
        },
        views : {
            "content@app" : {
                controller : 'competitorPerformanceCtrl',
                templateUrl : 'views/operations/opsreports/CompetitorPerformance',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/opsreports/competitorPerformanceCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.opsreports.CompetitorPerformanceview', {
        url : '/competitorPerformance/view/:id',
        data : {
            title : 'Competitor Performance View'
        },
        views : {
            "content@app" : {
                controller : 'CompetitorPerformanceViewCtrl',
                templateUrl : 'views/operations/opsreports/CompetitorPerformanceView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/opsreports/competitorPerformanceCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    /** ********************** Vessel Request Starts *************************** */

    
    .state('app.operations.dangerousGoods', {
        abstract : true,
        data : {
            title : 'Dangerous Goods'
        }
    })
    
    .state('app.operations.oog', {
        abstract : true,
        data : {
            title : 'OOG'
        }
    })
    
       .state('app.operations.flexitank', {
        abstract : true,
        data : {
            title : 'Flexi-Tank'
        }
    })
    
        .state('app.operations.flexitank.list', {
        url : '/operations/flexitank/upload',
        data : {
            title : 'Upload'
        },
        views : {
            "content@app" : {
                controller : 'flexitankUploadCtrl',
                templateUrl : 'views/operations/flexitank/flexitankUpload',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/flexitank/flexitankCtrl.js' ]);

                    } ]
                }
            }
        }
    })
    
     .state('app.operations.oog.list', {
        url : '/operations/oog/upload',
        data : {
            title : 'Upload'
        },
        views : {
            "content@app" : {
                controller : 'oogUploadCtrl',
                templateUrl : 'views/operations/oog/oogUpload',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/oog/oogUploadCtrl.js' ]);

                    } ]
                }
            }
        }
    })
    
    
    
    .state('app.operations.dangerousGoods.upload', {
        url : '/operations/dangerousGoods/Approval',
        data : {
            title : 'Statistics'
        },
        views : {
            "content@app" : {
                controller : 'dgstaticsCtrl',
                templateUrl : 'views/operations/dangerousgoods/dangerousgoodsUpload',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/dangerousgoods/dgStatisticsCtrl.js' ]);

                    } ]
                }
            }
        }
    })
    
    
    .state('app.operations.dangerousGoods.list', {
        url : '/operations/dangerousGoods/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'dangerousGoodsCtrl',
                templateUrl : 'views/operations/dangerousgoods/dangerousgoodsList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/dangerousgoods/dangerousgoods.js' ]);

                    } ]
                }
            }
        }
    })
    
    .state('app.operations.dangerousGoods.add', {
        url : '/operations/dangerousGoods/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'dangerousGoodsAddCtrl',
                templateUrl : 'views/operations/dangerousgoods/dangerousgoodsAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/dangerousgoods/dangerousgoodsAddCtrl.js' ]);

                    } ]
                }
            }
        }
    })
    
      .state('app.operations.dangerousGoods.edit', {
        url : '/operations/dangerousGoods/edit',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'dangerousGoodsEditCtrl',
                templateUrl : 'views/operations/dangerousgoods/dangerousgoodsEdit',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/dangerousgoods/dangerousgoodsEditCtrl.js' ]);

                    } ]
                }
            }
        }
    })
    
    
    .state('app.operations.dangerousGoods.addView', {
        url : '/operations/dangerousGoods/view',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'dangerousGoodsEditCtrl',
                templateUrl : 'views/operations/dangerousgoods/dangerousGoodsView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/dangerousgoods/dangerousgoodsEditCtrl.js' ]);

                    } ]
                }
            }
        }
    })
    
       .state('app.operations.dangerousGoods.approval', {
        url : '/operations/dangerousGoods/Approval/edit',
        data : {
            title : 'Approval Edit'
        },
        views : {
            "content@app" : {
                controller : 'dangerousGoodsApprvEditCtrl',
                templateUrl : 'views/operations/dangerousgoods/dangerGoodsApprovalEdit',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/dangerousgoods/dangerousGoodsApprovalEdit.js' ]);

                    } ]
                }
            }
        }
    })
      
     .state('app.operations.dangerousGoods.view', {
        url : '/operations/dangerousGoods/Approval/View',
        data : {
            title : 'Approval View'
        },
        views : {
            "content@app" : {
                controller : 'dangerousGoodsApprvEditCtrl',
                templateUrl : 'views/operations/dangerousgoods/dangerousGoodsApprovalView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/dangerousgoods/dangerousGoodsApprovalEdit.js' ]);

                    } ]
                }
            }
        }
    })
    
    
       .state('app.operations.dangerousGoods.report', {
        url : '/operations/DG Stats/Report',
        data : {
            title : 'Stats Report'
        },
        views : {
            "content@app" : {
                controller : 'dgStatsReportCtrl',
                templateUrl : 'views/operations/dangerousgoods/dgstatsReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/dangerousgoods/dgStatsReportCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
    
    
    .state('app.operations.vesselreport', {
        abstract : true,
        data : {
            title : 'Vessel Report'
        }
    })

    .state('app.operations.vesselrequest.list', {
        url : '/operations/vesselrequest/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'vesselRequestCtrl',
                templateUrl : 'views/operations/vesselrequest/vesselRequestList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselrequest/vesselRequest.js' ]);

                    } ]
                }
            }
        }
    })

    .state('app.operations.vesselrequest.add', {
        url : '/operations/vesselrequest/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'vesselRequestAddCtrl',
                templateUrl : 'views/operations/vesselrequest/vesselRequestAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselrequest/vesselRequest.js' ]);

                    } ]
                }
            }
        }
    })

    .state('app.operations.vesselrequest.edit', {
        url : '/operations/vesselrequest/edit/:requestId/:status',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'vesselRequestEditCtrl',
                templateUrl : 'views/operations/vesselrequest/vesselRequestAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselrequest/vesselRequest.js' ]);

                    } ]
                }
            }
        }
    })

    /** ********************** Vessel Request Ends *************************** */

    /** ********************** Vessel Approval Starts *************************** */

    .state('app.operations.vesselapproval', {
        abstract : true,
        data : {
            title : 'Vessel Approval'
        }
    })

    .state('app.operations.vesselapproval.list', {
        url : '/operations/vesselapproval/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'vesselApprovalListCtrl',
                templateUrl : 'views/operations/vesselapproval/vesselApprovalList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselapproval/vesselApproval.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.vesselapproval.edit', {
        url : '/operations/vesselapproval/edit/:vesselApprovalId',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'vesselApprovalEditCtrl',
                templateUrl : 'views/operations/vesselapproval/vesselApprovalEdit',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselapproval/vesselApproval.js' ]);
                    } ]
                }
            }
        }
    }).state('app.operations.vesselapproval.view', {
        url : '/operations/vesselapproval/view/:vesselApprovalId',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'vesselApprovalEditCtrl',
                templateUrl : 'views/operations/vesselapproval/vesselApprovalView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselapproval/vesselApproval.js' ]);
                    } ]
                }
            }
        }
    })

    /** ********************** Vessel Approval Ends *************************** */

    /** ********************** Post Fixture Starts *************************** */

    .state('app.operations.postfixture', {
        abstract : true,
        data : {
            title : 'Post Fixture'
        }
    })

    .state('app.operations.postfixture.list', {
        url : '/operations/postfixture/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'postfixtureListCtrl',
                templateUrl : 'views/operations/vesselapproval/postFixtureList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselapproval/postFixture.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.postfixture.edit', {
        url : '/operations/postfixture/edit/:vesselApprovalId',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'postfixtureEditCtrl',
                templateUrl : 'views/operations/vesselapproval/postFixtureEdit',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselapproval/postFixture.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.postfixture.view', {
        url : '/operations/postfixture/view/:vesselApprovalId',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'postfixtureEditCtrl',
                templateUrl : 'views/operations/vesselapproval/postFixtureView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselapproval/postFixture.js' ]);
                    } ]
                }
            }
        }
    })
    
    
    
    
    .state('app.operations.charterhirestatement', {
        abstract : true,
        data : {
            title : 'Charter Hire Statement'
        }
    })

    .state('app.operations.charterhirestatement.list', {
        url : '/operations/charterhirestatement/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'charterhireStatementListCtrl',
                templateUrl : 'views/operations/vesselapproval/charterhireStatementList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselapproval/charterhireStatementListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.charterhirestatement.edit', {
        url : '/operations/charterhirestatement/edit/:vesselApprovalId',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'charterhireStatementEditCtrl',
                templateUrl : 'views/operations/vesselapproval/charterhireStatementEdit',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselapproval/charterhireStatementListCtrl.js' ]);
                    } ]
                }
            }
        }
    })
   .state('app.operations.charterhirestatement.generate', {
    url : '/operations/charterhirestatement/generate',
    params: {
        agencyView: null // This allows passing the object without showing it in the URL bar
    },
    data : {
        title : 'Charter Party Agreement'
    },
    views : {
        "content@app" : {
            controller : 'charterhireStatementGenerateCtrl',
            templateUrl : 'views/operations/vesselapproval/CharterPartyAgreement', // Ensure this matches your HTML filename
            resolve : {
                deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                    return $ocLazyLoad.load([ 'js/app/operations/vesselapproval/charterhireStatementListCtrl.js' ]);
                } ]
            }
        }
    }
})
//RAM
    .state('app.operations.charterhirestatement.view', {
        url : '/operations/charterhirestatement/view/:vesselApprovalId',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'charterhireStatementEditCtrl',
                templateUrl : 'views/operations/vesselapproval/charterhirestatementView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselapproval/charterhireStatementListCtrl.js' ]);
                    } ]
                }
            }
        }
    })
     
    .state('app.operations.charterhireInsurance', {
        abstract : true,
        data : {
            title : 'Charter Hire Insurance'
        }
    })
    .state('app.operations.charterhireInsurance.list', {
        url : '/operations/charterhireInsurance/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'charterhireInsuranceListCtrl',
                templateUrl : 'views/operations/vesselapproval/charterhireInsuranceList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselapproval/charterhireInsuranceListCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
     .state('app.operations.postfixture.customer-add', {
        url : '/postfixture/customer',
        data : {
            title : 'Customer-Add'
        },
        views : {
            "content@app" : {
                controller : 'customerAddCtrl',
                templateUrl : 'views/operations/vesselapproval/customerAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/finance/invoice/invoiceCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    /** ********************** COPRAR REPORT *************************** */

    .state('app.operations.report.coprarReport', {
        url : '/operations/report/coprarReport',
        data : {
            title : 'COPRAR REPORT'
        },
        views : {
            "content@app" : {
                controller : 'coprarRptCtrl',
                templateUrl : 'views/operations/report/coprarReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/coprarReportCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    /** ********************** Post Fixture Ends *************************** */

    .state('app.operations.report.portCosting', {
        url : '/operations/report/portCosting',
        data : {
            title : 'Port Costing'
        },
        views : {
            "content@app" : {
                controller : 'portCostingCtrl',
                templateUrl : 'views/operations/report/portCosting',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/portCostingCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.report.voyageCosting', {
        url : '/operations/report/voyageCosting',
        data : {
            title : 'Port Costing'
        },
        views : {
            "content@app" : {
                controller : 'voyageCostingCtrl',
                templateUrl : 'views/operations/report/voyageCosting',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/voyageCostingCtrl.js' ]);
                    } ]
                }
            }
        }
    })
	
	.state('app.operations.report.voyageRvcClose', {
	        url : '/operations/report/voyageRvcClose',
	        data : {
	            title : 'Voyage RVC Close'
	        },
	        views : {
	            "content@app" : {
	                controller : 'voyageRvcCloseListCtrl',
	                templateUrl : 'views/operations/report/voyageRvcClose',
	                resolve : {
	                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
	                        return $ocLazyLoad.load([ 'js/app/operations/report/voyageRvcClose.js' ]);
	                    } ]
	                }
	            }
	        }
	    })
    
     .state('app.operations.report.voyageCostingRemarks', {
        url : '/operations/report/voyageCostingRemarks/:voyageCode',
        data : {
            title : 'Voyage Costing Remarks'
        },
        views : {
            "content@app" : {
                controller : 'voyageCostingRemarksCtrl',
                templateUrl : 'views/operations/report/voyageCostingRemarks',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/voyageCostingCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    
     .state('app.operations.report.voyageWiseCost', {
        url : '/operations/report/voyageWiseCost',
        data : {
            title : 'voyage Wise Costing'
        },
        views : {
            "content@app" : {
                controller : 'voyageWiseCostingCtrl',
                templateUrl : 'views/operations/report/voyageWiseCost',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/voyageWiseCostCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    
    .state('app.operations.report.portRotationReport', {
        url : '/operations/report/portRotationReport',
        data : {
            title : 'Port Rotation Report'
        },
        views : {
            "content@app" : {
                controller : 'portRotationReportCtrl',
                templateUrl : 'views/operations/report/portRotationReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/portRotationReport.js' ]);
                    } ]
                }
            }
        }
    })
    
    
     .state('app.operations.report.bunkerReport', {
        url : '/operations/report/bunkerReport',
        data : {
            title : 'Bunker Report'
        },
        views : {
            "content@app" : {
                controller : 'bunkerReportCtrl',
                templateUrl : 'views/operations/report/bunkerReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/bunkerReportCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    // JV Voyage Costing starts
    .state('app.operations.report.JVVoyageCosting', {
        url : '/operations/report/JVVoyageCosting',
        data : {
            title : 'JV Voyage Costing'
        },
        views : {
            "content@app" : {
                controller : 'JVVoyageCostingCtrl',
                templateUrl : 'views/operations/report/JVVoyageCosting',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/JVVoyageCostingCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    // JV Voyage Costing ends

    .state('app.operations.loading.mloslotmapping', {
        url : '/operations/loading/mloslotmapping',
        data : {
            title : 'Customer Slot Mapping'
        },
        views : {
            "content@app" : {
                controller : 'mloSlotMappingCtrl',
                templateUrl : 'views/operations/loading/mloSlotMapping',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/mloSlotMappingCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    // transhipment loading
    .state('app.operations.loading.transhipmentLoading', {
        url : '/operations/loading/transLoadingSearch',
        data : {
            title : 'Transhipment Loading'
        },
        views : {
            "content@app" : {
                controller : 'transLoadingSearchCtrl',
                templateUrl : 'views/operations/loading/transLoadingSearch',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/transLoadingSearchCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.loading.transhipmentLoading-view', {
        url : '/operations/loading/transLoadingSearch/view/:pol/:pod/:fpod/:exvoyage',
        data : {
            title : 'Transhipment Loading View'
        },
        views : {
            "content@app" : {
                controller : 'transLoadingViewCtrl',
                templateUrl : 'views/operations/loading/transLoadingReportView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/transLoadingSearchCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.operations.loading.transhipmentLoading-container', {
        url : '/operations/loading/transLoadingSearch/container',
        data : {
            title : 'Transhipment Loading Container'
        },
        views : {
            "content@app" : {
                controller : 'transLoadingContainerCtrl',
                templateUrl : 'views/operations/loading/transLoadingReportContainer',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/transLoadingSearchCtrl.js' ]);
                    } ]
                },

            }
        }
    })

    .state('app.operations.loading.transReqLoading-container', {
        url : '/operations/loading/transLoadingreqSearch/container',
        data : {
            title : 'Transhipment Loading Container'
        },
        views : {
            "content@app" : {
                controller : 'transLoadingReqContainerCtrl',
                templateUrl : 'views/operations/loading/transLoadingReportContainer',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/transLoadingSearchCtrl.js' ]);
                    } ]
                },

            }
        }
    })

    // transhipment loading

    .state('app.operations.loading.slotmessage', {
        url : '/operations/loading/slotmessage',
        data : {
            title : 'Slot Message'
        },
        views : {
            "content@app" : {
                controller : 'slotMessageCtrl',
                templateUrl : 'views/operations/loading/slotMessage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/slotMessageCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.operations.loading.slotmsg-update-customer', {
        url : '/operations/loading/slotmsg/updatecustomer',
        data : {
            title : 'Update Customer'
        },
        params : {
            reportDate : null,
            vessel : null,
            voyage : null,
            pol : null,
            pod : null,
            fpod : null,
            slot : null,
            customer : null
            
        },
        views : {
            "content@app" : {
                controller : 'slotMessageUpdateCustomerCtrl',
                templateUrl : 'views/operations/loading/slotMessageUpdateCustomer',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/slotMessageCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.loading.tsslotmessage', {
        url : '/operations/loading/tsslotmessage',
        data : {
            title : 'TS-Slot Message'
        },
        views : {
            "content@app" : {
                controller : 'tsslotMessageCtrl',
                templateUrl : 'views/operations/loading/tsslotMessage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/tsslotMessageCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.vesselreport.weeklyperformace', {
        url : '/operations/vesselreport/weeklyperformace',
        data : {
            title : 'Weekly Performance Report'
        },
        views : {
            "content@app" : {
                controller : 'weeklyPerformanceCtrl',
                templateUrl : 'views/operations/vesselreport/weeklyPerformanceReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/weeklyPerformanceReport.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.vesselreport.weeklyperformaceView', {
        url : '/operations/vesselreport/weeklyperformaceView/:companyCode/:fromDate/:toDate/:week/:year/:type/:tpFlag',
        data : {
            title : 'Weekly Performance View'
        },
        views : {
            "content@app" : {
                controller : 'weeklyPerformanceCtrlView',
                templateUrl : 'views/operations/vesselreport/weeklyPerformanceReportView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/weeklyPerformanceReport.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.operations.vesselreport.performancepandlreport', {
        url : '/operations/vesselreport/performancepandlreport',
        data : {
            title : 'Performance P and L Report'
        },
        views : {
            "content@app" : {
                controller : 'performancePANDLCtrl',
                templateUrl : 'views/operations/vesselreport/PerformancePandLreport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/PerformancePandLreport.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.vesselreport.performancepandlreportview', {
        url : '/operations/vesselreport/performancepandlreportview/:companyCode/:fromDate/:toDate/:week/:year/:type/:tpFlag',
        data : {
            title : 'Performance P and L Report View'
        },
        views : {
            "content@app" : {
                controller : 'performancePANDLCtrlView',
                templateUrl : 'views/operations/vesselreport/PerformancePandLReportView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/PerformancePandLreport.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.vesselreport.mosbudget', {
        url : '/operations/vesselreport/mosbudget',
        data : {
            title : 'MOS Budget vs Actual'
        },
        views : {
            "content@app" : {
                controller : 'mosBudgetCtrl',
                templateUrl : 'views/operations/vesselreport/mosBudget',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        // offline-exporting.js: chart downloads are made in the browser, not on Highcharts' export server.
                        return $ocLazyLoad.load([ 'css/mosBudget.css', 'js/vendor/angular-chart/offline-exporting.js',
                                                  'js/app/operations/vesselreport/mosBudget.js' ]);
                    } ]
                }
            }
        }
    })

    // Same screen as MOS Budget vs Actual; mosBudgetCtrl reads this state name and works on the projection.
    .state('app.operations.vesselreport.mosprojection', {
        url : '/operations/vesselreport/mosprojection',
        data : {
            title : 'MOS Projection vs Actual'
        },
        views : {
            "content@app" : {
                controller : 'mosBudgetCtrl',
                templateUrl : 'views/operations/vesselreport/mosBudget',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'css/mosBudget.css', 'js/vendor/angular-chart/offline-exporting.js',
                                                  'js/app/operations/vesselreport/mosBudget.js' ]);
                    } ]
                }
            }
        }
    })
    
    //pending WPR 
    
     .state('app.operations.vesselreport.pendingWeeklyperformace', {
        url : '/operations/vesselreport/pendingWeeklyperformace',
        data : {
            title : 'Pending WPR'
        },
        views : {
            "content@app" : {
                controller : 'pendingWeeklyPerformanceCtrl',
                templateUrl : 'views/operations/vesselreport/pendingWeeklyPerformanceReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/pendingWeeklyPerformanceReport.js' ]);
                    } ]
                }
            }
        }
    })
    
    
    .state('app.operations.vesselreport.pendingWeeklyperformaceView', {
        url : '/operations/vesselreport/pendingWeeklyperformaceView/:voyageCode/:week/:year/:pendingWprStatus/:pendingId/:approve',
        data : {
            title : 'Pending WPR View'
        },
        views : {
            "content@app" : {
                controller : 'pendingWeeklyPerformanceCtrlView',
                templateUrl : 'views/operations/vesselreport/pendingWeeklyPerformanceReportView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/pendingWeeklyPerformanceReport.js' ]);
                    } ]
                }
            }
        }
    })
    
    
    
    
    .state('app.operations.vesselreport.noonreport', {
        url : '/operations/vesselreport/noonreport',
        data : {
            title : 'Noon Report'
        },
        views : {
            "content@app" : {
                controller : 'noonReportListCtrl',
                templateUrl : 'views/operations/vesselreport/noonReportList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/noonReportListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.vesselreport.noonreport-view', {
        url : '/operations/vesselreport/noonreport/view',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'noonReportAddCtrl',
                templateUrl : 'views/operations/vesselreport/noonReportView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/noonReportAddCtrl.js' ]);
                    } ]
                }
            }
        }

    })
    
    
    .state('app.operations.vesselreport.arrivalreport', {
        url : '/operations/vesselreport/arrivalreport',
        data : {
            title : 'Arrival Report'
        },
        views : {
            "content@app" : {
                controller : 'vesselArrivalReportListCtrl',
                templateUrl : 'views/operations/vesselreport/vesselArrivalReportList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/vesselArrivalReportListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.vesselreport.arrivalreport-add', {
        url : '/operations/vesselreport/arrivalreport/add',
        data : {
            title : 'Arrival Report Add'
        },
        views : {
            "content@app" : {
                controller : 'vesselArrivalReportAddCtrl',
                templateUrl : 'views/operations/vesselreport/vesselArrivalReportAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/vesselArrivalReportAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.vesselreport.arrivalreport-edit', {
        url : '/operations/vesselreport/arrivalreport/edit',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'vesselArrivalReportAddCtrl',
                templateUrl : 'views/operations/vesselreport/vesselArrivalReportAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/vesselArrivalReportAddCtrl.js' ]);
                    } ]
                }
            }
        }

    })

    .state('app.operations.vesselreport.arrivalreport-view', {
        url : '/operations/vesselreport/arrivalreport/view',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'vesselArrivalReportAddCtrl',
                templateUrl : 'views/operations/vesselreport/vesselArrivalReportView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/vesselArrivalReportAddCtrl.js' ]);
                    } ]
                }
            }
        }

    })
    
 
     .state('app.operations.vesselreport.arrivalreport-addCR', {
        url : '/operations/vesselreport/arrivalreport/addCR',
        data : {
            title : 'Arrival Report Add CR'
        },
        views : {
            "content@app" : {
                controller : 'vesselArrivalReportAddCtrl',
                templateUrl : 'views/operations/vesselreport/vesselArrivalReportAddCR',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/vesselArrivalReportAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    //Suresh Area
    
    //Depature Starts
    .state('app.operations.vesselreport.vesseldeparturecorrection', {
        url : '/operations/vesselreport/vesseldeparturecorrection',
        data : {
            title : 'Vessel Departure Correction List'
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
    
     .state('app.operations.vesselreport.vesseldeparturecorrection-view', {
        url : '/operations/vesselreport/vesseldeparturecorrection/view',
        data : {
            title : 'Vessel Departure Correction View'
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
    
    .state('app.operations.vesselreport.vesseldeparturecorrection-approve1', {
        url : '/operations/vesselreport/vesseldeparturecorrection/approve1',
        data : {
            title : 'Vessel Departure Correction Approve1'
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
    
    
    .state('app.operations.vesselreport.vesseldeparturecorrection-approve2', {
        url : '/operations/vesselreport/vesseldeparturecorrection/approve2',
        data : {
            title : 'Vessel Departure Correction Approve2'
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
        //Depature Ends
    
       //Arrival Starts
    
     
    .state('app.operations.vesselreport.vesselarrivalcorrection', {
        url : '/operations/vesselreport/vesselarrivalcorrection/list',
        data : {
            title : 'Vessel Arrival Correction List'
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
    
    .state('app.operations.vesselreport.vesselarrivalcorrection-view', {
        url : '/operations/vesselreport/vesselarrivalcorrection/view',
        data : {
            title : 'Vessel Arrival Correction View'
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
    
      .state('app.operations.vesselreport.vesselarrivalcorrection-approve1', {
        url : '/operations/vesselreport/vesselarrivalcorrection/approve1',
        data : {
            title : 'Vessel Arrival Correction Approve1'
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
    
      .state('app.operations.vesselreport.vesselarrivalcorrection-approve2', {
        url : '/operations/vesselreport/vesselarrivalcorrection/approve2',
        data : {
            title : 'Vessel Arrival Correction Approve2'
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

    })
    
    //Arrival Ends
    
    //Suresh Area
    

    .state('app.operations.vesselreport.departurereport', {
        url : '/operations/vesselreport/departurereport',
        data : {
            title : 'Departure Report'
        },
        views : {
            "content@app" : {
                controller : 'vesselDepartureReportListCtrl',
                templateUrl : 'views/operations/vesselreport/vesselDepartureReportList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/vesselDepartureReportListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.vesselreport.departurereport-add', {
        url : '/operations/vesselreport/departurereport/add',
        data : {
            title : 'Departure Report Add'
        },
        views : {
            "content@app" : {
                controller : 'vesselDepartureReportAddCtrl',
                templateUrl : 'views/operations/vesselreport/vesselDepartureReportAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/vesselDepartureReportAddCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.operations.vesselreport.departurereport-edit', {
        url : '/operations/vesselreport/departurereport/edit',
        data : {
            title : 'Departure Report Edit'
        },
        views : {
            "content@app" : {
                controller : 'vesselDepartureReportAddCtrl',
                templateUrl : 'views/operations/vesselreport/vesselDepartureReportAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/vesselDepartureReportAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.vesselreport.departurereport-view', {
        url : '/operations/vesselreport/departurereport/view',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'vesselDepartureReportAddCtrl',
                templateUrl : 'views/operations/vesselreport/vesselDepartureReportView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/vesselDepartureReportAddCtrl.js' ]);
                    } ]
                }
            }
        }

    })
    
     .state('app.operations.vesselreport.departurereport-addCR', {
        url : '/operations/vesselreport/departurereport/addCR',
        data : {
            title : 'Departure Report Add CR'
        },
        views : {
            "content@app" : {
                controller : 'vesselDepartureReportAddCtrl',
                templateUrl : 'views/operations/vesselreport/vesselDepartureReportAddCR',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/vesselDepartureReportAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.vesselreport.terminaldeparturereport', {
        url : '/operations/vesselreport/terminaldeparturereport',
        data : {
            title : 'Terminal Departure Report'
        },
        views : {
            "content@app" : {
                controller : 'terminalDepartureReportCtrl',
                templateUrl : 'views/operations/vesselreport/TerminalDepartureReportSearch',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/TerminalDepartureReportCtrl.js' ]);
                    } ]
                }
            }
        }

    })

    .state('app.operations.vesselreport.terminaldeparturereport-view', {
        url : '/operations/vesselreport/terminaldeparturereport/view',
        data : {
            title : 'Terminal Departure Report View'
        },
        params : {
            vessel : null,
            voyage : null,
            pol : null,
            pod : null,
            method : null
        },
        views : {
            "content@app" : {
                controller : 'terminalDepartureReportSubmitCtrl',
                templateUrl : 'views/operations/vesselreport/TerminalDepartureReportView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/TerminalDepartureReportViewCtrl.js' ]);
                    } ]
                }
            }
        }

    })

    .state('app.operations.voyage.planVoyage', {
        url : '/operations/voyage/planVoyage',
        data : {
            title : 'Plan Voyage'
        },
        views : {
            "content@app" : {
                controller : 'planVoyageCtrl',
                templateUrl : 'views/operations/voyage/planVoyage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/planVoyageCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.voyage.planVoyage-add', {
        url : '/operations/voyage/planVoyage/add',
        data : {
            title : 'Plan Voyage'
        },
        views : {
            "content@app" : {
                controller : 'planVoyageAddCtrl',
                templateUrl : 'views/operations/voyage/planVoyageAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/planVoyageAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })





// Pre VoyageEstimation

.state('app.operations.voyage.VoyageEstimationlist', {

        url : '/operations/voyage/VoyageEstimationlist',

        data : {

            title : 'Voyage Forecast Vs Actual Analysis'

        },

        views : {

            "content@app" : {

                controller : 'VoyageEstimationlistCtrl',

                templateUrl : 'views/operations/vesselreport/VoyageEstimationlist',

                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {

                        return $ocLazyLoad.load([ 'js/app/operations/voyage/VoyageEstimationlist.js' ]);

                    } ]

                }

            }

        }

    })
 

.state('app.operations.voyage.VoyageEstimationReportEdit', {
        url : '/operations/voyage/VoyageEstimationEdit/:voyageEstId',
        data : {
            title : 'Voyage Forecast Vs Actual Analysis Edit'
        },
        views : {
            "content@app" : {
                controller : 'VoyageEstimation',
                templateUrl : 'views/operations/voyage/VoyageEstimationReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        // report tabs + the Freight Manifest view controller they mount
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/VoyageEstimation.js',
                                                  'js/app/operations/voyage/VoyageEstimationReportTabs.js',
                                                  'js/app/finance/transaction/FreightManifestCtrl.js' ]);
                    } ]
                }
            }
        }
    })


 .state('app.operations.voyage.VoyageEstimationReport', {
        url : '/operations/voyage/VoyageEstimation',
        data : {
            title : 'Voyage Forecast Vs Actual Analysis'
        },
        views : {
            "content@app" : {
                controller : 'VoyageEstimation',
                templateUrl : 'views/operations/voyage/VoyageEstimationReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        // report tabs + the Freight Manifest view controller they mount
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/VoyageEstimation.js',
                                                  'js/app/operations/voyage/VoyageEstimationReportTabs.js',
                                                  'js/app/finance/transaction/FreightManifestCtrl.js' ]);
                    } ]
                }
            }
        }
    })



//new code added by prathap

	  .state('app.operations.voyage.runningVoyage', {
        url : '/operations/voyage/runningVoyages',
        data : {
            title : 'Running Voyages'
        },
        views : {
            "content@app" : {
                controller : 'runningVoyageCtrl',
                templateUrl : 'views/operations/voyage/runningVoyage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/runningVoyageCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.operations.voyage.thirdPartyVoyage', {
        url : '/operations/voyage/thirdPartyVoyage',
        data : {
            title : 'Third Party Voyage'
        },
        views : {
            "content@app" : {
                controller : 'thirdPartyVoyageCtrl',
                templateUrl : 'views/operations/voyage/thirdPartyVoyage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/thirdPartyVoyageCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.voyage.thirdPartyVoyage-add', {
        url : '/operations/voyage/thirdPartyVoyage/add',
        data : {
            title : 'Third Party Add Voyage'
        },
        views : {
            "content@app" : {
                controller : 'thirdPartyAddCtrl',
                templateUrl : 'views/operations/voyage/thirdPartyVoyageAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/thirdPartyVoyageAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.voyage.scheduleVoyage', {
        url : '/operations/voyage/scheduleVoyage',
        data : {
            title : 'Schedule Voyage'
        },
        views : {
            "content@app" : {
                controller : 'scheduleVoyageListCtrl',
                templateUrl : 'views/operations/voyage/scheduleVoyageList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/scheduleVoyageListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.voyage.scheduleVoyage-add', {
        url : '/operations/voyage/scheduleVoyage/add',
        data : {
            title : 'Schedule Voyage Add'
        },
        views : {
            "content@app" : {
                controller : 'scheduleVoyageCtrl',
                templateUrl : 'views/operations/voyage/scheduleVoyage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/scheduleVoyageCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    
    
    ////////////////////IMR-SCHEDULE-VOYAGE////////////////////////
    
     .state('app.operations.voyage.imrscheduleVoyage', {
        url : '/operations/voyage/imrscheduleVoyage',
        data : {
            title : ' IMR Schedule Voyage'
        },
        views : {
            "content@app" : {
                controller : 'imrscheduleVoyageListCtrl',
                templateUrl : 'views/operations/voyage/imrscheduleVoyageList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/imrscheduleVoyageListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.voyage.imrscheduleVoyage-add', {
        url : '/operations/voyage/imrscheduleVoyage/add',
        data : {
            title : 'IMR Schedule Voyage Add'
        },
        views : {
            "content@app" : {
                controller : 'imrscheduleVoyageCtrl',
                templateUrl : 'views/operations/voyage/imrscheduleVoyage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/imrscheduleVoyageCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    ////////////////////IMR-SCHEDULE-VOYAGE////////////////////////

    .state('app.operations.voyage.actulaVoyage', {
        url : '/operations/voyage/actualVoyage',
        data : {
            title : 'Actual Voyage'
        },
        views : {
            "content@app" : {
                controller : 'actualVoyageCtrl',
                templateUrl : 'views/operations/voyage/actualVoyage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/actualVoyageCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.voyage.actulaVoyage-view', {
        url : '/operations/voyage/actualVoyage/view',
        data : {
            title : 'Third Party Schedule Voyage'
        },
        views : {
            "content@app" : {
                controller : 'actualVoyageViewCtrl',
                templateUrl : 'views/operations/voyage/actualVoyageView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/actualVoyageCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.operations.voyage.actulaVoyage-add', {
        url : '/operations/voyage/actualVoyage/add',
        data : {
            title : 'Feedback'
        },
        views : {
            "content@app" : {
                controller : 'actualVoyageViewCtrl',
                templateUrl : 'views/operations/voyage/actualVoyageadd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/actualVoyageCtrl.js' ]);
                    } ]
                }
            }
        }
    })
     .state('app.operations.voyage.actulaVoyage-edit', {
        url : '/operations/voyage/actualVoyage/edit',
        data : {
            title : 'Feedback'
        },
        views : {
            "content@app" : {
                controller : 'actualVoyageViewCtrl',
                templateUrl : 'views/operations/voyage/actualVoyageadd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/actualVoyageCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    ///---------------OPS REMARKS------------------
    
    .state('app.operations.voyage.opsremarks', {
        url : '/operations/voyage/opsremarks',
        data : {
            title : 'OPS Remarks'
        },
        views : {
            "content@app" : {
                controller : 'actualVoyageCtrl',
                templateUrl : 'views/operations/voyage/opsremarks',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/opsremarks.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.voyage.opsremarks-view', {
        url : '/operations/voyage/opsremarks/view',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'actualVoyageViewCtrl',
                templateUrl : 'views/operations/voyage/opsremarksAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/opsremarks.js' ]);
                    } ]
                }
            }
        }
    })
    
//    ---------------------------END ----------------------
    
    
    .state('app.operations.voyage.voyageCreation', {
        url : '/views/operations/voyage/voyageCreation',
        data : {
            title : 'Voyage Creation'
        },
        views : {
            "content@app" : {
                controller : 'voyageCreationCtrl',
                templateUrl : 'views/operations/voyage/voyageCreation',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/voyageCreationCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    .state('app.operations.documentation', {
        abstract : true,
        data : {
            title : 'Documentation'
        }
    }).state('app.operations.documentation.billofladding', {
        url : '/documentation/billofladding',
        data : {
            title : 'Bill of Lading'
        },
        views : {
            "content@app" : {
                controller : 'billofladdingCtrl',
                templateUrl : 'views/operations/documentation/billOfLaddingList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/documentation/billOfLaddingCtrl.js' ]);
                    } ]
                }

            }

        }
    })
    // bill of ladding view
    .state('app.operations.documentation.billofladding.view', {
        url : '/documentation/billofladding/view',
        data : {
            title : 'Bill of Ladding View'
        },
        views : {
            "content@app" : {
                controller : 'billofladdingListCtrlView',
                templateUrl : 'views/operations/documentation/billOfLaddingView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/documentation/billOfLaddingView.js' ]);
                    } ]
                }
            }
        }
    })

    // bill of ladding edit
    .state('app.operations.documentation.billofladding-edit', {
        url : '/documentation/billofladding/edit',
        data : {
            title : 'Bill of Ladding Edit'
        },
        views : {
            "content@app" : {
                controller : 'billofladdingEditCtrl',
                templateUrl : 'views/operations/documentation/billOfLaddingEdit',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/documentation/billOfLaddingEditCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.documentation.freshbillofladding', {
        url : '/documentation/freshbillofladding',
        data : {
            title : 'Fresh Bill of Ladding'
        },
        views : {
            "content@app" : {
                controller : 'freshbillofladdingListCtrl',
                templateUrl : 'views/operations/documentation/freshBillOfLaddingList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/documentation/freshBillOfLaddingCtrl.js' ]);
                    } ]
                }

            }

        }
    })

    // bill of ladding add
    .state('app.operations.documentation.freshbillofladding.add', {
        url : '/documentation/freshbillofladding/add',
        data : {
            title : 'Fresh Bill of Ladding Add'
        },
        views : {
            "content@app" : {
                controller : 'freshbillofladdingAddCtrl',
                templateUrl : 'views/operations/documentation/freshBillOfLaddingAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/documentation/freshBillOfLaddingAdd.js' ]);
                    } ]
                }
            }
        }
    })
 // bill of ladding edit
    .state('app.operations.documentation.freshbillofladding.edit', {
        url : '/documentation/freshbillofladding/edit/:blno',
        data : {
            title : 'Fresh Bill of Ladding Edit'
        },
        views : {
            "content@app" : {
                controller : 'freshbillofladdingAddCtrl',
                templateUrl : 'views/operations/documentation/freshBillOfLaddingAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/documentation/freshBillOfLaddingAdd.js' ]);
                    } ]
                }
            }
        }
    })
      .state('app.operations.documentation.freshbillofladding.view', {
        url : '/documentation/freshbillofladding/view/:blno',
        data : {
            title : 'Fresh Bill of Ladding view'
        },
        views : {
            "content@app" : {
                controller : 'freshbillofladdingAddCtrl',
                templateUrl : 'views/operations/documentation/freshBillOfLaddingView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/documentation/freshBillOfLaddingAdd.js' ]);
                    } ]
                }
            }
        }
    })
    // Loading Summary
    .state('app.operations.loading.loadingsummary', {
        url : '/operations/loading/loadingsummary',
        data : {
            title : 'Loading Summary'
        },
        views : {
            "content@app" : {
                controller : 'loadingSummarylistctrl',
                templateUrl : 'views/operations/loading/loadingsummarylist',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/loadingSummaryListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.loading.loadingsummaryAdd', {
        url : '/operations/loading/loadingsummary/Add',
        data : {
            title : 'Loading Summary Add'
        },
        params : {
            vessel : null,
            voyage : null,
            pol : null,
            pod : null,
            slot : null,
            method : null,
            stack : null,
            mloName : null,
        },
        views : {
            "content@app" : {
                controller : 'loadingSummaryAddctrl',
                templateUrl : 'views/operations/loading/loadingSummaryadd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/loadingSummaryListCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.operations.loading.loadingsummaryNilAdd', {
        url : '/operations/loading/loadingsummary/NilAdd',
        data : {
            title : 'Loading Summary NIL Add'
        },
        params : {
            vessel : null,
            voyage : null,
            pol : null,
            pod : null,
            slot : null,
            method : null,
            stack : null,
            mloName : null,
        },
        views : {
            "content@app" : {
                controller : 'loadingSummaryNILAddctrl',
                templateUrl : 'views/operations/loading/loadingSummaryNiladd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/loadingSummaryListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.loading.loadingsummaryEdit', {
        url : '/operations/loading/loadingsummary/edit',
        data : {
            title : 'Loading Summary Edit'
        },
        params : {
            loadingId : null,
            method : null,
            voyage : null,
            vessel : null
        },
        views : {
            "content@app" : {
                controller : 'loadingSummaryEditctrl',
                templateUrl : 'views/operations/loading/LoadingSummaryView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/loadingSummaryListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.loading.loadingsummaryApprove', {
        url : '/operations/loading/loadingsummary/Approve',
        data : {
            title : 'Loading Summary Approve'
        },
        params : {
            vessel : null,
            voyage : null,
            pol : null,
            pod : null,
            sailingDate : null,
            slot : null,
            method : null,
            stack : null,
            mloName:null,
        },
        views : {
            "content@app" : {
                controller : 'loadingSummaryEditctrl',
                templateUrl : 'views/operations/loading/LoadingSummaryView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/loadingSummaryListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.loading.loadingsummaryAdminDraft', {
        url : '/operations/loading/loadingsummary/Admin',
        data : {
            title : 'Loading Summary Approve'
        },
        params : {
            vessel : null,
            voyage : null,
            pol : null,
            pod : null,
            slot : null,
            method : null,
            stack : null,
            mloName:null,
        },
        views : {
            "content@app" : {
                controller : 'loadingSummaryAdminDraftctrl',
                templateUrl : 'views/operations/loading/LoadingSummaryAdminDraft',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/loadingSummaryAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.loading.loadingsummaryCorrection', {
        url : '/operations/loading/loadingsummary/correction',
        data : {
            title : 'Loading Summary Correction'
        },
        params : {
            vessel : null,
            voyage : null,
            pol : null,
            pod : null,
            slot : null,
            method : null,
            stack : null,
            mloName:null,
        },
        views : {
            "content@app" : {
                controller : 'loadingSummaryCorrectionctrl',
                templateUrl : 'views/operations/loading/LoadingSummaryCorrection',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/loadingSummaryAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })


    .state('app.operations.loading.loadingsummaryfinalview', {
        url : '/operations/loading/loadingsummary/view',
        data : {
            title : 'Loading Summary View'
        },
        params : {
            vessel : null,
            voyage : null,
            pol : null,
            pod : null,
            slot : null,
            stack : null,
            loadingId : null,
            mloName:null,
        },
        views : {
            "content@app" : {
                controller : 'loadingSummaryviewctrl',
                templateUrl : 'views/operations/loading/LoadiingSummaryFinalView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/loadingSummaryViewCtrl.js' ]);
                    } ]
                }
            }
        }
        
    })
    
    .state('app.operations.loading.loadingsummaryHyperlinkview', {
            url : '/operations/loading/loadingsummary/hyperview/:vessel/:voyage/:pol/:pod/:flag',
            data : {
                title : 'Loading Summary Filtered View'
            },
            views : {
                "content@app" : {
                    controller : 'loadingSummaryviewctrl',
                    templateUrl : 'views/operations/loading/LoadiingSummaryFinalView',
                    resolve : {
                        deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                            return $ocLazyLoad.load([ 'js/app/operations/loading/loadingSummaryViewCtrl.js' ]);
                        } ]
                    }
                }
            }
        })
        
    .state('app.operations.opsreports.offHire', {
        url : '/operations/opsreports/offHire/view',
        data : {
            title : 'Off Hire List'
        },
        views : {
            "content@app" : {
                controller : 'offHireCtrl',
                templateUrl : 'views/operations/ops Reports/offhireList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/opsreports/offHireCtrl.js' ])
                    } ]
                }
            }
        }
    }).state('app.operations.opsreports.offHire-add', {
        url : '/operations/opsreports/offHire/Add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'offHireAddCtrl',
                templateUrl : 'views/operations/ops Reports/offHireAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/opsreports/offHireAddCtrl.js' ])
                    } ]
                }
            }
        }
    }).state('app.operations.opsreports.offHire-view', {
        url : '/operations/opsreports/offHire/viewOffhire',
        data : {
            title : 'View'
        },
        params : {
            offHireId : null
        },
        views : {
            "content@app" : {
                controller : 'offHireViewCtrl',
                templateUrl : 'views/operations/ops Reports/offHireView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/opsreports/offHireCtrl.js' ])
                    } ]
                }
            }
        }
    })
    
      //  OFFHIRE CLAIM REPORT
      
      .state('app.operations.opsreports.vesselTechnicalIncidentSummaryList', {
        url : '/operations/opsreports/vesselTechnicalIncidentSummaryList',
        data : {
            title : 'Vessel Technical Incident Summary List'
        },
        views : {
            "content@app" : {
                controller : 'offHireClaimReportListCtrl',
                templateUrl : 'views/operations/ops Reports/offHireClaimReport/offHireClaimReportList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/opsreports/offHireClaimReport/offHireClaimReportAdd.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.operations.opsreports.vesselTechnicalIncidentSummaryAdd', {
        url : '/operations/opsreports/vesselTechnicalIncidentSummaryAdd',
        data : {
            title : 'Vessel Technical Incident Summary Add'
        },
        views : {
            "content@app" : {
                controller : 'offHireClaimReportAddCtrl',
                templateUrl : 'views/operations/ops Reports/offHireClaimReport/offHireClaimReportAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/opsreports/offHireClaimReport/offHireClaimReportAdd.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.operations.opsreports.vesselTechnicalIncidentSummaryEdit', {
        url : '/operations/opsreports/vesselTechnicalIncidentSummaryEdit',
        data : {
            title : 'Vessel Technical Incident Summary Edit'
        },
        views : {
            "content@app" : {
                controller : 'offHireClaimReportAddCtrl',
                templateUrl : 'views/operations/ops Reports/offHireClaimReport/offHireClaimReportEdit',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/opsreports/offHireClaimReport/offHireClaimReportAdd.js' ]);
                    } ]
                }
            }
        }
    })
    
        .state('app.operations.opsreports.vesselTechnicalIncidentSummaryView', {
        url : '/operations/opsreports/vesselTechnicalIncidentSummaryview',
        data : {
            title : 'Vessel Technical Incident Summary View'
        },
        views : {
            "content@app" : {
                controller : 'offHireClaimReportAddCtrl',
                templateUrl : 'views/operations/ops Reports/offHireClaimReport/offHireClaimReportView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/opsreports/offHireClaimReport/offHireClaimReportAdd.js' ]);
                    } ]
                }
            }
        }
    })

	//Loading VS TDR approval Date
    .state('app.operations.loading.loading_approval', {
        url : '/operations/loading/tdrApprovalDate',
        data : {
            title : 'Sailing VS TDR Approval'
        },
        views : {
            "content@app" : {
                controller : 'sailingVsTdrApprCtrl',
                templateUrl : 'views/operations/loading/sailingVSTDRApproval',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/sailingVSTDRApprovalCtrl.js' ])
                    } ]
                }
            }
        }
    })
    /*
     * Final Loading Summary
     */

    .state('app.operations.loading.finalloadingsummary', {
        url : '/operations/loading/fls/1',
        data : {
            title : 'FinalLoadingSummary'
        },
        views : {
            "content@app" : {
                controller : 'finalLoadingSummaryCtrl',
                templateUrl : 'views/operations/loading/finalloadingsummary',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/finalLoadingSummaryCtrl.js' ])
                    } ]
                }
            }
        }
    }).state('app.operations.loading.finalloadingsummaryview', {
        url : '/operations/loading/fls/view',
        data : {
            title : 'List'
        },
        params : {
            vessel : null,
            voyage : null,
            pol : null,
            pod : null,
            slot : null,
            stack : null,
            sid : null,
            sec : null,
            fpod : null,
            subslot : null,
            mloshtname : null

        },
        views : {
            "content@app" : {
                controller : 'finalLoadingSummarySubmitCtrl',
                templateUrl : 'views/operations/loading/finalloadingsummaryview',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/finalLoadingSummaryViewCtrl.js' ])
                    } ]
                }
            }
        }
    }).state('app.operations.loading.finalloadingsummaryhistory', {
        url : '/operations/loading/fls/history',
        data : {
            title : 'List'
        },
        params : {
            vessel : null,
            voyage : null,
            pol : null,
            pod : null,
            slot : null,
            stack : null
        },
        views : {
            "content@app" : {
                controller : 'finalLoadingSummaryHistoryCtrl',
                templateUrl : 'views/operations/loading/finalLoadingSummaryHistoryView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/finalLoadingSummaryViewCtrl.js' ])
                    } ]
                }
            }
        }
    }).state('app.operations.loading.finalloadingsummaryContainer', {
        url : '/operations/loading/fls/container',
        data : {
            title : 'List'
        },
        params : {
            vessel : null,
            voyage : null,
            pol : null,
            pod : null,
            slot : null,
            stack : null,
            method : null,
            fpod : null,
            subslot : null,
            mloshtname : null
        },
        views : {
            "content@app" : {
                controller : 'finalLoadingSummaryContainerCtrl',
                templateUrl : 'views/operations/loading/finalloadingsummaryview',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/finalLoadingSummaryViewCtrl.js' ])
                    } ]
                }
            }
        }
    }).state('app.operations.opsreports.onHire', {
        url : '/operations/opsreports/onHire/list',
        data : {
            title : 'On Hire List'
        },
        views : {
            "content@app" : {
                controller : 'onHireCtrl',
                templateUrl : 'views/operations/ops Reports/OnHireList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/opsreports/onHireCtrl.js' ])
                    } ]
                }
            }
        }
    })

    .state('app.operations.opsreports.onHire-add', {
        url : '/operations/opsreports/onHire/Add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'onHireAddCtrl',
                templateUrl : 'views/operations/ops Reports/OnHireAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/opsreports/onHireAddCtrl.js' ])
                    } ]
                }
            }
        }
    }).state('app.operations.opsreports.onHire-view', {
        url : '/operations/opsreports/onHire/viewOnhire',
        data : {
            title : 'View'
        },
        params : {
            onHireId : null
        },
        views : {
            "content@app" : {
                controller : 'onHireViewCtrl',
                templateUrl : 'views/operations/ops Reports/OnHireView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/opsreports/onHireCtrl.js' ])
                    } ]
                }
            }
        }
    })

    .state('app.operations.report.voyageReport', {
        url : '/operations/report/voyagereport',
        data : {
            title : 'Voyage Report'
        },
        views : {
            "content@app" : {
                controller : 'voyagereportCtrl',
                templateUrl : 'views/operations/report/voyagereport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/voyagereportCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.vesselreport.dischargeSummary', {
        url : '/operations/vesselreport/dischargeSummary',
        data : {
            title : 'Discharge Summary'
        },
        views : {
            "content@app" : {
                controller : 'DischargeSummaryCtrl',
                templateUrl : 'views/operations/vesselreport/DischargeSummary',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/DischargeSummaryCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.operations.vesselreport.dischargeSummaryView', {
        url : '/operations/loading/dischargeSummary/view',
        data : {
            title : 'Discharge Summary Report'
        },
        params : {
            vessel : null,
            voyage : null,
            pol : null,
            pod : null,
            slot : null,
            stack : null

        },
        views : {
            "content@app" : {
                controller : 'DischargeSubmitCtrl',
                templateUrl : 'views/operations/vesselreport/DischargeSummaryView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/DischargeSummaryViewCtrl.js' ])
                    } ]
                }
            }
        }
    })

    .state('app.operations.dpa.portnet', {
        url : '/operations/dpa/portnet',
        data : {
            title : 'Port Net Upload'
        },

        views : {
            "content@app" : {
                controller : 'portnetCtrl',
                templateUrl : 'views/operations/dpa/portnet',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/dpa/portnet.js' ])
                    } ]
                }
            }
        }
    })

    .state('app.operations.dpa.portmsg', {
        url : '/operations/dpa/portmsg',
        data : {
            title : 'Port Message'
        },

        views : {
            "content@app" : {
                controller : 'portmsgCtrl',
                templateUrl : 'views/operations/dpa/portmsg',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/dpa/portmsg.js' ])
                    } ]
                }
            }
        }
    }).state('app.operations.dpa.tdrconvert', {
        url : '/operations/dpa/tdrconvert',
        data : {
            title : 'TDR Operation'
        },

        views : {
            "content@app" : {
                controller : 'tdrconvertCtrl',
                templateUrl : 'views/operations/dpa/tdrconvert',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/dpa/tdrconvert.js' ])
                    } ]
                }
            }
        }
    })

    // FLS Slot Variance

    .state('app.operations.loading.flsSlotVariance', {
        url : '/operations/loading/flsSlotVariance',
        data : {
            title : 'FLS Slot Variance'
        },
        views : {
            "content@app" : {
                controller : 'flsSlotVarianceCtrl',
                templateUrl : 'views/operations/loading/flsSlotVarianceSearch',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/flsSlotVarianceCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.operations.loading.flsSlotVarianceView', {
        url : '/operations/loading/flsSlotVariance/view/:voyage/:pol/:pod/:slot/:mlo',
        data : {
            title : 'FLS Slot Variance View'
        },
        views : {
            "content@app" : {
                controller : 'flsSlotVarianceViewCtrl',
                templateUrl : 'views/operations/loading/flsSlotVarianceView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/flsSlotVarianceCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
     // FLS Booking Variance

    .state('app.operations.loading.flsBookingVariance', {
        url : '/operations/loading/flsBookingVariance',
        data : {
            title : 'Loading Vs Booking'
        },
        views : {
            "content@app" : {
                controller : 'flsBookingVarianceCtrl',
                templateUrl : 'views/operations/loading/flsBookingVarianceSearch',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/flsBookingVarianceCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.operations.loading.flsBookingVarianceView', {
        url : '/operations/loading/flsBookingVariance/view/:voyage/:pol/:pod/:slot/:mlo',
        data : {
            title : 'Loading Vs Booking View'
        },
        views : {
            "content@app" : {
                controller : 'flsBookingVarianceViewCtrl',
                templateUrl : 'views/operations/loading/flsBookingVarianceView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/flsBookingVarianceCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.vesselreport.cargoarrival', {
        url : '/Sales/CustomerServiceDepartment/CargoArrival',
        data : {
            title : 'Cargo Arrival'
        },
        views : {
            "content@app" : {
                controller : 'cargoArrivalCtrl',
                templateUrl : 'views/operations/vesselreport/cargoArrival',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/cargoArrivalCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.vesselreport.cargoarrival.view', {
        url : '/operations/vesselreport/cargoarrival/view/:vessel/:voyage/:port/:pol/:portIsoCode',
        data : {
            title : 'Cargo Arrival Notice'
        },
        views : {
            "content@app" : {
                controller : 'cargoArrivalViewCtrl',
                templateUrl : 'views/operations/vesselreport/cargoArrivalView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/cargoArrivalCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.transhipment.report.transcontainerDet', {
        url : '/operations/loading/transcontainerDet',
        data : {
            title : 'Transhipment Container Details'
        },
        views : {
            "content@app" : {
                controller : 'transContainerDetCtrl',
                templateUrl : 'views/operations/transContainerDetail/transcontainerdetails',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/transcontainerdetails.js' ]);
                    } ]
                },

            }
        }
    })

    .state('app.operations.opreport.bunkerproconsum', {
        url : '/operations/report/bunkerproconsum',
        data : {
            title : 'Bunker Proforma Vs Bunker Consumption'
        },
        views : {
            "content@app" : {
                controller : 'bunkerPerfConCtrl',
                templateUrl : 'views/operations/report/bunkerperconsum',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/bunkerperconsu.js' ]);
                    } ]
                },

            }
        }
    })

    $stateProvider.state('app.operations.bunkerRequestApproval', {
        abstract : true,
        data : {
            title : 'Bunker Request Approval'
        }
    })

    .state('app.operations.bunkerRequestApproval.list', {
        url : '/bunkerRequestApproval/list',
        data : {
            title : 'Bunker Request Approval List'
        },
        views : {
            "content@app" : {
                controller : 'BunkerRequestCntrl',
                templateUrl : 'views/commercial/bunkerRequest/BunkerRequestApprovalList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRequest/BunkerRequestCntrl.js' ]);
                    } ]
                }
            }
        }
    })

    // confirm Page

    .state('app.operations.bunkerRequestApproval.list-confirm', {
        url : '/bunkerRequestApproval/confirm/:requestNo',
        data : {
            title : 'Bunker Request Confirm'
        },
        views : {
            "content@app" : {
                controller : 'BunkerRequestAddCntrl',
                templateUrl : 'views/commercial/bunkerRequest/bunkerConfirm',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/bunkerRequest/BunkerRequestAddCntrl.js' ]);
                    } ]
                }
            }
        }
    })

    // transhipment loading summary
    .state('app.operations.loading.transhipmentLoadingSummary', {
        url : '/operations/loading/transhipmentLoadingSummaryList',
        data : {
            title : 'Transhipment Loading Summary'
        },
        views : {
            "content@app" : {
                controller : 'transhipmentLoadingSummaryListCtrl',
                templateUrl : 'views/operations/loading/transhipmentLoadingSummaryList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/transhipmentLoadingSummaryListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.transhipment.report.transcontainercost', {
        url : '/operations/loading/transcontainercost',
        data : {
            title : 'Transhipment Container Cost'
        },
        views : {
            "content@app" : {
                controller : 'transContainerCostCtrl',
                templateUrl : 'views/operations/transContainerDetail/transcontainercost',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/transcontainercostctrl.js' ]);
                    } ]
                },

            }
        }
    })
    
    /*************** Eamil Bank *****************/
    
    .state('app.salesmarketing.pricing.emailbankList', {
        url : '/emailbank/list',
        data : {
            title : 'Email Bank'
        },
        views : {
            "content@app" : {
                controller : 'emailbankListCtrl',
                templateUrl : 'views/operations/emailbank/emailbankList',
                                
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/emailbank/emailbankListCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    .state('app.salesmarketing.pricing.emailbankAdd', {
        url : '/emailbank/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'emailbankAddCtrl',
                templateUrl : 'views/operations/emailbank/emailbankAdd.jsp',
                                
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/emailbank/emailbankAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.pricing.emailbankEdit', {
        url : '/emailbank/bankcode/edit',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'emailbankAddCtrl',
                templateUrl : 'views/operations/emailbank/emailbankAdd.jsp',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/emailbank/emailbankAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
     .state('app.salesmarketing.pricing.emailbankView', {
        url : '/emailbank/bankcode/view',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'emailbankAddCtrl',
                templateUrl : 'views/operations/emailbank/emailbankView.jsp',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/emailbank/emailbankAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    

    /** ***** TS Port Cost Starts ******** */

    .state('app.sales.transhipment.tsPortCost', {
        url : '/tsPortCost/list',
        data : {
            title : 'T/S THC Cost'
        },
        views : {
            "content@app" : {
                controller : 'tsPortCostListCtrl',
                templateUrl : 'views/operations/transhipment/tsPortCostList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/trashipment/tsPortCostListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.sales.transhipment.tsPortCostAdd', {
        url : '/tsPortCost/Add',
        data : {
            title : 'THC Cost'
        },
        views : {
            "content@app" : {
                controller : 'tsPortCostAddCtrl',
                templateUrl : 'views/operations/transhipment/tsPortCostAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/trashipment/tsPortCostCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.sales.transhipment.tsPortCostEdit', {

        url : '/tsPortCost/edit/:rateControlCode',
        data : {
            title : 'THC Cost'
        },
        views : {
            "content@app" : {
                controller : 'tsPortCostEditCtrl',
                templateUrl : 'views/operations/transhipment/tsPortCostAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/trashipment/tsPortCostCtrl.js' ])
                    } ]
                }
            }
        }
    })

    .state('app.sales.transhipment.tsPortCostView', {

        url : '/tsPortCost/view/:rateControlCode',
        data : {
            title : 'THC Cost'
        },
        views : {
            "content@app" : {
                controller : 'tsPortCostViewCtrl',
                templateUrl : 'views/operations/transhipment/tsPortCostView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/trashipment/tsPortCostCtrl.js' ])
                    } ]
                }
            }
        }
    })

    .state('app.operations.loading.transReqLoading-view', {
        url : '/operations/loading/transLoadingSearch/reqview/:pol/:pod/:fpod/:exvoyage',
        data : {
            title : 'Transhipment Loading View'
        },
        views : {
            "content@app" : {
                controller : 'transLoadingReqViewCtrl',
                templateUrl : 'views/operations/loading/transloading/transLoadingCsrAssign',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/transLoadingSearchCtrl.js' ]);
                    } ]
                }
            }
        }
    })
   
    /** ***** Rate Control Ends ******** */

    .state('app.operations.opreport.transTrace', {
        url : '/operations/loading/transTrace',
        data : {
            title : 'Transhipment Trace'
        },
        views : {
            "content@app" : {
                controller : 'transContainerTraceCtrl',
                templateUrl : 'views/operations/transContainerDetail/transcontainerdetails',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/transcontainerdetails.js' ]);
                    } ]
                },

            }
        }
    })
    
    .state('app.tswindow.containermoves', {
        url : '/operations/loading/containermoves',
        data : {
            title : 'Container Moves'
        },
        views : {
            "content@app" : {
                controller : 'containerMovesCtrl',
                templateUrl : 'views/operations/report/containermoves',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/containermoves.js' ]);
                    } ]
                },

            }
        }
    })

    .state('app.operations.opreport.auditorinvertory', {
        url : '/operations/loading/auditorinvertory',
        data : {
            title : 'Yard Audit Inventory Upload'
        },
        views : {
            "content@app" : {
                controller : 'auditorinvertoryContCtrl',
                templateUrl : 'views/operations/report/auditorinvertorycont',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/auditorinvertory.js' ]);
                    } ]
                },

            }
        }
    })

    .state('app.operations.transhipment.report.transrevenuereport', {
        url : '/operations/loading/transrevenuereport',
        data : {
            title : 'Transhipment Revenue Report'
        },
        views : {
            "content@app" : {
                controller : 'transCRevenuereportCtrl',
                templateUrl : 'views/operations/report/transrevenuereport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/transrevenuereportctrl.js' ]);
                    } ]
                },

            }
        }
    })

    .state('app.operations.transhipment.report.transdischargeload', {
        url : '/operations/loading/transdischargeload',
        data : {
            title : 'T/S Discharge Load'
        },
        views : {
            "content@app" : {
                controller : 'transDischargeLoadCtrl',
                templateUrl : 'views/operations/report/transDischargeLoad',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/transDischargeLoad.js' ]);
                    } ]
                },

            }
        }
    })
    .state('app.operations.transhipment.report.findcontainer', {
        url : '/operations/loading/findcontainer',
        data : {
            title : 'Find Container'
        },
        views : {
            "content@app" : {
                controller : 'findContainerCtrl',
                templateUrl : 'views/operations/report/findcontainer',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/findcontainer.js' ]);
                    } ]
                },

            }
        }
    })

    .state('app.operations.transhipment.report.transsummary', {
        url : '/operations/loading/transsummary',
        data : {
            title : 'T/S Summary'
        },
        views : {
            "content@app" : {
                controller : 'transSummaryCtrl',
                templateUrl : 'views/operations/report/transSummary',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/transSummary.js' ]);
                    } ]
                },

            }
        }
    })

    .state('app.operations.loading.transhipmentmodify', {
        url : '/operations/loading/transhipmentmodify',
        data : {
            title : 'Transhipment Modify'
        },
        views : {
            "content@app" : {
                controller : 'transModifyCtrl',
                templateUrl : 'views/operations/loading/transhipmentModify',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/transModifyCtrl.js' ]);
                    } ]
                },

            }
        }
    })

    .state('app.operations.opreport.transaccountposting', {
        url : '/operations/loading/transaccountposting',
        data : {
            title : 'T/S Account Posting'
        },
        views : {
            "content@app" : {
                controller : 'transaccountpostingCtrl',
                templateUrl : 'views/operations/report/transaccountposting',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/transrevenuereportctrl.js' ]);
                    } ]
                },

            }
        }
    })
  .state('app.operations.opreport.transaccountposting.allocate', {
       url : '/operations/loading/transaccountposting/allocate',
       data : {
           title : 'Un Allocated Voyage'
       },
       params : {
           fromdate : null,            
           todate : null,
           vessel:null,          
           voyage:null
       },
       views : {
           "content@app" : {
               controller : 'AccountCostingCtrl',      
               templateUrl : 'views/operations/report/viewUnallocatedReport',
               resolve : {

                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/operations/report/transrevenuereportctrl.js' ]);
                   } ]
               }
           }
       }
   })
   
   .state('app.operations.opreport.transaccountposting.allocate-view', {
        url : '/operations/loading/transaccountposting/voyagespecific/:surchargeCode',
        data : {
            title : 'Voyage specific'
        },
        params : {
            fromdate : null,            
            todate : null,
            vessel:null,          
            voyage:null
        },
        views : {
            "content@app" : {
                controller : 'AccountJvandVoyageCtrl',
                templateUrl : 'views/operations/report/unallocaedVoyageSpecificReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/transrevenuereportctrl.js' ]);
                    } ]
                }
            }
        }
    })
    .state('app.operations.loading.transCyfo', {
        url : '/operations/loading/transCyfo/:pol/:pod/:fpod/:exvoyage/:shipType',
        data : {
            title : 'Transhipment CYFO Assignment'
        },
        views : {
            "content@app" : {
                controller : 'transcyfoCtrl',
                templateUrl : 'views/operations/loading/transcyfo/transcyfoassign',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/transcyfoctrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.operations.loading.transcyfo-container', {
        url : '/operations/loading/transcyfo/container',
        data : {
            title : 'Transhipment CYFO Container'
        },
        views : {
            "content@app" : {
                controller : 'transCyfoContainerCtrl',
                templateUrl : 'views/operations/loading/transcyfo/transCyfoContainer',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/transcyfoctrl.js' ]);
                    } ]
                },

            }
        }
    })
.state('app.operations.loading.transCytk', {
        url : '/operations/loading/transCytk/:pol/:pod/:fpod/:exvoyage/:shipType',
        data : {
            title : 'Transhipment CYTK Assignment'
        },
        views : {
            "content@app" : {
                controller : 'transcyfoCtrl',
                templateUrl : 'views/operations/loading/transcyfo/transcyfoassign',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/transcyfoctrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.operations.loading.transCycy', {
        url : '/operations/loading/transCycy/:pol/:pod/:fpod/:exvoyage/:shipType',
        data : {
            title : 'Transhipment CYCY Assignment'
        },
        views : {
            "content@app" : {
                controller : 'transcyfoCtrl',
                templateUrl : 'views/operations/loading/transcyfo/transcyfoassign',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/transcyfoctrl.js' ]);
                    } ]
                }
            }
        }
    })
    
        .state('app.operations.opreport.thcaccountposting', {
        url : '/operations/loading/thcaccountposting',
        data : {
            title : 'T/S THC Account Posting'
        },
        views : {
            "content@app" : {
                controller : 'thcaccountpostingCtrl',
                templateUrl : 'views/operations/report/thcaccountposting',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/transrevenuereportctrl.js' ]);
                    } ]
                },

            }
        }
    })
    
     .state('app.operations.transhipment.report.transvolumnreport', {
        url : '/operations/loading/transvolumnreport',
        data : {
            title : 'T/S Volume Report'
        },
        views : {
            "content@app" : {
                controller : 'transVolumeReportCtrl',
                templateUrl : 'views/operations/transContainerDetail/transVolumeReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/transVolumeReport.js' ]);
                    } ]
                },

            }
        }
    })
    
        .state('app.operations.loading.dpwtrans', {
        url : '/operations/loading/dpwtrans',
        data : {
            title : 'Transhipment > DPW Transhipment'
        },
        views : {
            "content@app" : {
                controller : 'dpwtransCtrl',
                templateUrl : 'views/operations/loading/dpwtrans',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/dpwtrans.js' ]);
                    } ]
                }
            }
        }
    })
    
      .state('app.operations.loading.ITT', {
        url : '/operations/loading/itt',
        data : {
            title : 'ITT Request'
        },        
        views : {
            "content@app" : {
                controller : 'ittformatCtrl',
                templateUrl : 'views/operations/loading/ITTformat',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/Ittformat.js' ]);
                    } ]
                }
            }
        }
    })
    .state('app.operations.report.monthendreport', {
        url : '/operations/report/monthendreport/upload',
        data : {
            title : 'Month End Report Upload Format-I'
        },
        views : {
            "content@app" : {
                controller : 'monthEndReportUploadCtrl',
                templateUrl : 'views/operations/report/monthEndReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/monthEndReportUpload.js' ]);
                    } ]

                }
            }
        }
    })
    
     .state('app.operations.report.monthEndReport', {
        url : '/operations/report/monthEndReport',
        data : {
            title : 'Month End Report'
        },
        views : {
            "content@app" : {
                controller : 'monthEndReportCtrl',
                templateUrl : 'views/reports/monthEndReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/monthEndReport.js' ]);
                    } ]

                }
            }
        }
    })
    
    
    
      .state('app.operations.report.monthEndReportEntryList', {
        url : '/operations/report/monthEndReportEntryList',
        data : {
            title : 'Month End Report Entry > List'
        },
        views : {
            "content@app" : {
                controller : 'monthEndReportEntryCtrl',
                templateUrl : 'views/operations/report/monthEndReportEntryList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/monthEndReportEntry.js' ]);
                    } ]

                }
            }
        }
    })
    
    
    
          .state('app.operations.report.monthEndReportEntryAdd', {
        url : '/operations/report/monthEndReportEntryAdd',
        data : {
            title : 'Month End Report Entry > Add'
        },
        views : {
            "content@app" : {
                controller : 'monthEndReportEntryAddCtrl',
                templateUrl : 'views/operations/report/monthEndReportEntryAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/monthEndReportEntry.js' ]);
                    } ]

                }
            }
        }
    })
    
    
     .state('app.operations.report.monthEndReportEntryEdit', {
        url : '/operations/report/monthEndReportEntryEdit/:monthEndReportDtlId',
        data : {
            title : 'Edit'
        },
            views : {
                "content@app" : {
                    controller : 'monthEndReportEntryAddCtrl',
                    templateUrl : 'views/operations/report/monthEndReportEntryAdd',
                    resolve : {
                        deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                            return $ocLazyLoad.load([ 'js/app/operations/report/monthEndReportEntry.js' ]);

                    } ]
                }
            }
            }
    })
    
      .state('app.operations.report.monthEndReportWithVessel', {
        url : '/operations/report/monthendreportwithvessel/upload',
        data : {
            title : 'Month End Report Upload - Format-II'
        },
        views : {
            "content@app" : {
                controller : 'monthEndReportWithVesselUploadCtrl',
                templateUrl : 'views/operations/report/monthEndReportWithVessel',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/monthEndReportWithVesselUploadCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
     .state('app.operations.report.bunkerConsumptionGraphList', {
        url : '/operations/report/bunkerConsumptionGraphList',
        data : {
            title : 'Bunker Consumption Graph'
        },
        views : {
            "content@app" : {
                controller : 'bunkerConsumptionGraph',
                templateUrl : 'views/operations/report/bunkerConsumptionGraphList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/bunkerConsumptionGraph.js' ]);
                    } ]

                }
            }
        }
    })
    
    .state('app.operations.report.pendingallocation', {
        url : '/operations/report/pendingallocation',
        data : {
            title : 'PENDING ALLOCATION'
        },
        views : {
            "content@app" : {
                controller : 'pendingContainerListCtrl',
                templateUrl : 'views/reports/mis/tsPendingAssign',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/mis/transreport.js' ]);
                    } ]

                }
            }
        }
    })
        .state('app.operations.report.uploadpending', {
        url : '/operations/report/uploadpending',
        data : {
            title : ' TDL Upload Pending'
        },
        views : {
            "content@app" : {
                controller : 'uploadpendingListCtrl',
                templateUrl : 'views/reports/mis/UploadPending',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/mis/UploadPending.js' ]);
                    } ]

                }
            }
        }
    })
    
    .state('app.operations.report.bunkerConsumptionReport', {
        url : '/operations/report/bunkerConsumptionReport',
        data : {
            title : 'Bunker Consumption Report'
        },
        views : {
            "content@app" : {
                controller : 'bunkerConsumptionReport',
                templateUrl : 'views/operations/report/bunkerConsumptionReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/bunkerConsumptionReport.js' ]);
                    } ]

                }
            }
        }
    })
    
    
    
    .state(
                        'app.operations.loading.robCodRequestFormat',
                        {
                            url : '/operations/loading/robCodRequestFormat',
                            data : {
                                title : 'Rob/Cod Request Form'
                            },
                            views : {
                                "content@app" : {

                            controller : 'robCodRequestFormatlistCtrl',
                            templateUrl : 'views/operations/loading/robCodRequestFormatlist',
                            resolve : {
                                deps : [
                                        '$ocLazyLoad',
                                        function($ocLazyLoad) {
                                            return $ocLazyLoad
                                                    .load([ 'js/app/operations/loading/robCodRequestFormatListCtrl.js' ])
                                        } ]
                            }
                        }

                            }
                        })
                .state(
                        'app.operations.loading.robCodRequestFormat.add',
                        {
                            url : '/operations/loading/robCodRequestFormatAdd',
                            data : {
                                title : 'Add'
                            },
                            views : {
                                "content@app" : {
                            controller : 'robCodRequestFormataddCtrl',
                            templateUrl : 'views/operations/loading/robCodRequestFormatAdd',
                            resolve : {
                                deps : [
                                        '$ocLazyLoad',
                                        function($ocLazyLoad) {
                                            return $ocLazyLoad
                                                    .load([ 'js/app/operations/loading/robCodRequestFormatAddCtrl.js' ])
                                        } ]
                            }
                                }
                            }

                        })
                        
                       
                        .state(
                        'app.operations.loading.robCodRequestFormat.edit',
                        {
                            url : '/operations/loading/rob/edit/:robNo',
                           // url : '/operations/loading/robCodRequestFormatEdit',
                            data : {
                                title : 'Edit'
                            },
                            views : {
                                "content@app" : {
                            controller : 'robCodRequestFormataddCtrl',
                            templateUrl : 'views/operations/loading/robCodRequestFormatAdd',
                            resolve : {
                                deps : [
                                        '$ocLazyLoad',
                                        function($ocLazyLoad) {
                                            return $ocLazyLoad
                                                    .load([ 'js/app/operations/loading/robCodRequestFormatAddCtrl.js' ])
                                        } ]
                            }
                                }
                            }

                        })
                        
                     .state(
                        'app.operations.loading.robCodRequestFormat.view',
                        {
                            url : '/operations/loading/rob/view/:robNo',
                           
                            data : {
                                title : 'View'
                            },
                            views : {
                                "content@app" : {
                            controller : 'robCodRequestFormataddCtrl',
                            templateUrl : 'views/operations/loading/robCodRequestFormatView',
                            resolve : {
                                deps : [
                                        '$ocLazyLoad',
                                        function($ocLazyLoad) {
                                            return $ocLazyLoad
                                                    .load([ 'js/app/operations/loading/robCodRequestFormatAddCtrl.js' ])
                                        } ]
                            }
                                }
                            }

                        })
                        // ROB / COD Removal
                         .state(
                        'app.operations.loading.robCodRemoval',
                        {
                            url : '/operations/loading/robCodRemoval',
                            data : {
                                title : 'Rob/Cod Removal'
                            },
                            views : {
                                "content@app" : {

                            controller : 'robCodRemovallistCtrl',
                            templateUrl : 'views/operations/loading/robCodRemovallist',
                            resolve : {
                                deps : [
                                        '$ocLazyLoad',
                                        function($ocLazyLoad) {
                                            return $ocLazyLoad
                                                    .load([ 'js/app/operations/loading/robCodRemovalListCtrl.js' ])
                                        } ]
                            }
                        }

                            }
                        })
                       
         // ROB/COD Report
                        
                        
       .state('app.operations.report.robCodReport', {
        url : '/operations/reports/robCodReports',
        data : {
            title : 'ROB/COD Report'
        },
        params : {
            vessel : null,
            voyage : null,
            pol : null,
            pod : null,
            slot : null,
            method : null,
            stack : null
        },
        views : {
            "content@app" : {
                controller : 'robReportCtrl',
                templateUrl : 'views/operations/loading/robCodReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/robCodReportCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.operations.loading.transhipmentHoldContainer', {
        url : '/operations/loading/transLoadingSearch/holdcontainer/:bookingId',
        data : {
            title : 'TBL Container Hold'
        },
        views : {
            "content@app" : {
                controller : 'transHoldContainerCtrl',
                templateUrl : 'views/operations/loading/transContHold',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/transLoadingSearchCtrl.js' ]);
                    } ]
                },

            }
        }
    })
     .state('app.operations.vesselreport.weeklyperfRevCost', {
        url : '/operations/vesselreport/weeklyperfRevCost/:companyCode/:fromDate/:toDate/:week/:year/:voyage/:operType',
        data : {
            title : 'Weekly Performance'
        },
        views : {
            "content@app" : {
                controller : 'weeklyPerfRevCostCtrl',
                templateUrl : 'views/operations/vesselreport/weeklyPerfRevCost',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/weeklyPerformanceReport.js' ]);
                    } ]
                }
            }
        }
    })
    
     .state('app.operations.vesselreport.weeklyperfTeus', {
        url : '/operations/vesselreport/weeklyperfTeus/:companyCode/:fromDate/:toDate/:week/:year/:voyage/:operType/:vesselOptr',
        data : {
            title : 'Weekly Performance'
        },
        views : {
            "content@app" : {
                controller : 'weeklyPerfTeusCtrl',
                templateUrl : 'views/operations/vesselreport/weeklyPerfTeus',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/weeklyPerformanceReport.js' ]);
                    } ]
                }
            }
        }
    })
    
    
    .state('app.operations.vesselreport.arrivalCorrectionReport', {
        url : '/operations/vesselreport/arrivalCorrectionReport',
        data : {
            title : 'Arrival Correction Report'
        },
        params : {
            vessel : null,
            voyage : null,
            pol : null,
            pod : null,
            slot : null,
            method : null,
            stack : null
        },
        views : {
            "content@app" : {
                controller : 'arrivalCorrectionReportListCtrl',
                templateUrl : 'views/operations/vesselreport/arrivalCorrectionReportList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/arrivalCorrectionReportListCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.operations.vesselreport.arrivalCorrectionReport-view', {
        url : '/operations/vesselreport/arrivalCorrectionReport/view',
        data : {
            title : 'Arrival Correction Report'
        },
        views : {
            "content@app" : {
                controller : 'arrivalCorrectionReportAddCtrl',
                templateUrl : 'views/operations/vesselreport/arrivalCorrectionReportView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/arrivalCorrectionReportAddCtrl.js' ]);
                    } ]
                }
            }
        }

    })
    
    
    .state('app.operations.voyage.actulaVoyageSlotSwap', {
        url : '/operations/voyage/actualVoyageSlotSwap',
        data : {
            title : 'Actual Voyage Slot Swap'
        },
        views : {
            "content@app" : {
                controller : 'actualVoyageSlotSwapCtrl',
                templateUrl : 'views/operations/voyage/actualVoyageSlotSwap',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/actualVoyageSlotSwapCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.voyage.actulaVoyageSlotSwap-view', {
        url : '/operations/voyage/actualVoyageSlotSwap/view',
        data : {
            title : 'Third Party Schedule Voyage'
        },
        views : {
            "content@app" : {
                controller : 'actualVoyageSlotSwapViewCtrl',
                templateUrl : 'views/operations/voyage/actualVoyageSlotSwapView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/actualVoyageSlotSwapCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    
    //Actual Voyage DF
    
        .state('app.operations.voyage.actulaVoyageDF', {
        url : '/operations/voyage/actualVoyageDF',
        data : {
            title : 'Actual Voyage Dead Freight'
        },
        views : {
            "content@app" : {
                controller : 'actualVoyageDFCtrl',
                templateUrl : 'views/operations/voyage/actualVoyageDF',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/actualVoyageDFCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.voyage.actulaVoyageDF-view', {
        url : '/operations/voyage/actualVoyageDF/view',
        data : {
            title : 'Third Party Schedule Voyage'
        },
        views : {
            "content@app" : {
                controller : 'actualVoyageDFViewCtrl',
                templateUrl : 'views/operations/voyage/actualVoyageDFView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/actualVoyageDFCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    
    //Actual Voyage DFP
    
        .state('app.operations.voyage.actulaVoyageDFP', {
        url : '/operations/voyage/actualVoyageDFP',
        data : {
            title : 'Actual Voyage Dead Freight Purchase'
        },
        views : {
            "content@app" : {
                controller : 'actualVoyageDFPCtrl',
                templateUrl : 'views/operations/voyage/actualVoyageDFP',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/actualVoyageDFPCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.voyage.actulaVoyageDFP-view', {
        url : '/operations/voyage/actualVoyageDFP/view',
        data : {
            title : 'Actual Voyage Dead Freight Purchase View'
        },
        views : {
            "content@app" : {
                controller : 'actualVoyageDFPViewCtrl',
                templateUrl : 'views/operations/voyage/actualVoyageDFPView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/actualVoyageDFPCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    //Departure Correction Report
    
    .state('app.operations.vesselreport.departureCorrectionReport', {
        url : '/operations/vesselreport/departureCorrectionReport',
        data : {
            title : 'Departure Correction Report'
        },
        params : {
            vessel : null,
            voyage : null,
            pol : null,
            pod : null,
            slot : null,
            method : null,
            stack : null
        },
        views : {
            "content@app" : {
                controller : 'departureCorrectionReportListCtrl',
                templateUrl : 'views/operations/vesselreport/departureCorrectionReportList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/departureCorrectionReportListCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.operations.vesselreport.departureCorrectionReport-view', {
        url : '/operations/vesselreport/departureCorrectionReport/view',
        data : {
            title : 'Departure Correction Report'
        },
        views : {
            "content@app" : {
                controller : 'departureCorrectionReportAddCtrl',
                templateUrl : 'views/operations/vesselreport/departureCorrectionReportView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/departureCorrectionReportAddCtrl.js' ]);
                    } ]
                }
            }
        }

    })
    
    
    
    //customerlogin
.state('app.tswindow.uploadfiles', {
    url : '/tswindow/uploadfiles',
    data : {
        title : 'Upload Files'
    },
    views : {
        "content@app" : {
            controller : 'uploadfilesCtrl',
            templateUrl : 'views/tswindow/uploadfiles',
            resolve : {
                deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                    return $ocLazyLoad.load([ 'js/app/tswindow/uploadfilesCtrl.js' ]);
                } ]
            },

        }
    }
})

    //dispute Correction
.state('app.operations.loading.disputeloadingsummaryCorrection', {
        url : '/operations/loading/disputeloadingsummaryCorrection/:invoiceno/:vessel/:voyage/:pol/:pod /:method',
        data : {
            title : 'Loading Summary Correction'
        },
        views : {
            "content@app" : {
                controller : 'loadingSummaryCorrectiondisputectrl',
                templateUrl : 'views/operations/loading/LoadingSummaryCorrection',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/loadingSummaryAddCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
    //Schedule check  
    .state('app.operations.vesselreport.schedulerCheckReports', {
        url : '/operations/vesselreport/schedulerCheckReports',
        data : {
            title : 'Scheduler Check'
        },
        views : {
            "content@app" : {
                controller : 'schedulerCheckReportsCtrl',
                 templateUrl : 'views/operations/vesselreport/schedulerCheckReportsList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/schedulerCheckReportsCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    //VESSEL REPORT
    
    
  
    .state('app.operations.vesselreport.vesselreports', {
        url : '/operations/vesselreport/vesselreports',
        data : {
            title : 'Vessel  Report'
        },
        views : {
            "content@app" : {
                controller : 'vesselReportListCtrl',
                 templateUrl : 'views/operations/vesselreport/vesselReportsList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/vesselReportListCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    //Long Term Vesssel Schedule Report
    .state('app.operations.vesselreport.vesselScheduleReport', {
        url : '/operations/vesselreport/longTermScheduleReport',
        data : {
            title : 'Long Term Schedule Report'
        },
        views : {
            "content@app" : {
                controller : 'longTermScheduleReportCtrl',
                 templateUrl : 'views/operations/vesselreport/longTermScheduleReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/longTermScheduleReportCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    //STACK USAGE CA REPORT
       .state('app.operations.report.stackusagecareport', {
        url : '/operations/stackusageCareport/stackusageCareport',
        data : {
            title : 'Stack Usage CA Report'
        },
        params : {
            vessel : null,
            voyage : null,
            pol : null,
            pod : null,
            slot : null,
            method : null,
            stack : null
        },
        views : {
            "content@app" : {
                controller : 'stackusagecareportListCtrl',
                templateUrl : 'views/operations/loading/stackusagecareport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/stackusagecareportList.js' ]);
                    } ]
                }
            }
        }
    })
    
    
    
     /// DA Additional Charge
    
    .state('app.operations.additionalCharge', {
        url : '/controlscreen/additionalCharge',
        data : {
            title : 'Container details for THC cost (KRPUS)'
        },
        views : {
            "content@app" : {
                controller : 'additionalChargeListCtrl',
                templateUrl : 'views/finance/controlscreen/additionalCharges/additionalCharge',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/finance/controlscreen/additionalCharges/additionalCharge.js' ]);
                    } ]
                }
            }
        }
        
    })
    
     .state('app.operations.additionalCharge.add', {
        url : '/controlscreen/additionalCharge',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'additionalChargeCtrl',
                templateUrl : 'views/finance/controlscreen/additionalCharges/additionalChargeAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/finance/controlscreen/additionalCharges/additionalCharge.js' ]);
                    } ]
                }
            }
        }
        
    })
    
    
    .state('app.operations.additionalCharge.edit', {
        url : '/controlscreen/additionalCharge/edit/:acId/:isedit',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'additionalChargeEditCtrl',
                templateUrl : 'views/finance/controlscreen/additionalCharges/additionalChargeAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/finance/controlscreen/additionalCharges/additionalCharge.js' ])
                    } ]
                }
            }
        }
    })
    
    
    
     .state('app.operations.additionalCharge.view', {
        url : '/controlscreen/additionalCharge/view/:acId/:isview   ',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'additionalChargeEditCtrl',
                templateUrl : 'views/finance/controlscreen/additionalCharges/additionalChargeView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/finance/controlscreen/additionalCharges/additionalCharge.js' ]);
                    } ]
                }
            }
        }
        
    })
    
  
     /// CHINA Additional Charge
    
    .state('app.operations.chinaadditionalCharge', {
        url : '/controlscreen/chinaadditionalCharge',
        data : {
            title : 'China-Additional Charges'
        },
        views : {
            "content@app" : {
                controller : 'chinaadditionalChargeListCtrl',
                templateUrl : 'views/finance/controlscreen/chinaadditionalCharges/chinaadditionalCharge',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/finance/controlscreen/chinaadditionalCharges/chinaadditionalCharge.js' ]);
                    } ]
                }
            }
        }
        
    })
    
     .state('app.operations.chinaadditionalCharge.add', {
        url : '/controlscreen/chinaadditionalCharge',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'chinaadditionalChargeCtrl',
                templateUrl : 'views/finance/controlscreen/chinaadditionalCharges/chinaadditionalChargeAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/finance/controlscreen/chinaadditionalCharges/chinaadditionalCharge.js' ]);
                    } ]
                }
            }
        }
        
    })
    
    
    .state('app.operations.chinaadditionalCharge.edit', {
        url : '/controlscreen/chinaadditionalCharge/edit/:acId/:isedit',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'chinaadditionalChargeEditCtrl',
                templateUrl : 'views/finance/controlscreen/chinaadditionalCharges/chinaadditionalChargeAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/finance/controlscreen/chinaadditionalCharges/chinaadditionalCharge.js' ])
                    } ]
                }
            }
        }
    })
    
    
    
     .state('app.operations.chinaadditionalCharge.view', {
        url : '/controlscreen/chinaadditionalCharge/view/:acId/:isview   ',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'chinaadditionalChargeEditCtrl',
                templateUrl : 'views/finance/controlscreen/chinaadditionalCharges/chinaadditionalChargeView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/finance/controlscreen/chinaadditionalCharges/chinaadditionalCharge.js' ]);
                    } ]
                }
            }
        }
        
    })
    
    //ACTULA VOYAGE -SLOT SWAP JV
    
    
    .state('app.operations.voyage.actulaVoyageSlotSwapjv', {
        url : '/operations/voyage/actualVoyageSlotSwapjv',
        data : {
            title : 'Actual Voyage Slot Swap JV'
        },
        views : {
            "content@app" : {
                controller : 'actualVoyageSlotSwapjvCtrl',
                templateUrl : 'views/operations/voyage/actualVoyageSlotSwapjv',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/actualVoyageSlotSwapjvCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    
    
         //operation details
    
     .state('app.operations.loading.operationdetails', {
        url : '/operations/loading/operationdetails',
        data : {
            title : 'Operation details'
        },
        views : {
            "content@app" : {
                controller : 'operationlistctrl',
                templateUrl : 'views/operations/loading/operationdetails',
                
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/operationdetailsListCtrl.js' ]);
                        
                        
                    } ]
                }
            }
        }
    })
    
    

    .state('app.operations.voyage.actulaVoyageSlotSwapjv-view', {
        url : '/operations/voyage/actualVoyageSlotSwapjv/view',
        data : {
            title : 'Third Party Schedule Voyage JV'
        },
        views : {
            "content@app" : {
                controller : 'actualVoyageSlotSwapViewjvCtrl',
                templateUrl : 'views/operations/voyage/actualVoyageSlotSwapViewjv',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/actualVoyageSlotSwapjvCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    // Loading Work Order / WO
    .state('app.operations.loading.loadingWO', {
        url : '/operations/loading/loadingWorkOrder',
        data : {
            title : 'Loading Work Order Updation'
        },
        views : {
            "content@app" : {
                controller : 'loadingWOlistctrl',
                templateUrl : 'views/operations/loading/loadingWO/loadingworkorder',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/loadingWO/loadingworkorderCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.loading.finalloadingsummaryTsDtls', {
        url : '/operations/loading/fls/viewTdDet/:BkNo',
        data : {
            title : 'View TS Details '
        },
        views : {
            "content@app" : {
                controller : 'finalLoadingSummaryTsDtlCtrl',
                templateUrl : 'views/operations/loading/flsLoadingTsDetails',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/finalLoadingSummaryViewCtrl.js' ])
                    } ]
                }
            }
        }
    })
    
    
    //Performance start
    .state('app.operations.report.rvreport', {
        url : '/operations/report/rvReport',
        data : {
            title : 'RV Report'
        },
        views : {
            "content@app" : {
                controller : 'rvReportCtrl',
                templateUrl : 'views/operations/report/rvReport',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/rvReportCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    //Performance end
    
	// Agency Job Master
    .state('app.operations.agencyJob.agencyJobList', {
        url : '/operations/agencyJob/agencyJobList',
        data : {
            title : 'Agency Job Master'
        },
        views : {
            "content@app" : {
                controller : 'agencyJobController',
                templateUrl : 'views/operations/agencyJobMaster/agencyJobMasterList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/agencyJobMaster/agencyJobMasterListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.agencyJob.agencyJobAdd', {
        url : '/operations/agencyJob/agencyJobAdd',
        data : {
            title : 'Agency Job Master Add'
        },
        views : {
            "content@app" : {
                controller : 'agencyJobAddCtrl',
                templateUrl : 'views/operations/agencyJobMaster/agencyJobMasterAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/agencyJobMaster/agencyJobMasterAddCtrl.js' ])
                    } ]
                }
            }
        }
    })
    .state('app.operations.agencyJob.agencyJobedit', {
        url : '/operations/agencyJob/edit/:agencyID',
        data : {
            title : 'Agency Job Master Edit'
        },
        views : {
            "content@app" : {
                controller : 'agencyJobEditCtrl',
                templateUrl : 'views/operations/agencyJobMaster/agencyJobMasterAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/agencyJobMaster/agencyJobMasterAddCtrl.js' ])
                    } ]
                }
            }
        }
    })

     .state('app.operations.agencyJob.agencyJobView', {
        url : '/operations/agencyJob/view/:agencyID',
        data : {
            title : 'Agency Job Master View'
        },
        views : {
            "content@app" : {
                controller : 'agencyJobEditCtrl',
                templateUrl : 'views/operations/agencyJobMaster/agencyJobMasterView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/agencyJobMaster/agencyJobMasterAddCtrl.js' ]);
                    } ]
                }
            }
        }
        
    })

    .state('app.operations.transhipment.report.transcycle', {
        url : '/operations/loading/transcycle',
        data : {
            title : 'T/S Cycle'
        },
        views : {
            "content@app" : {
                controller : 'transhipmentsummarySearchCtrl',
                templateUrl : 'views/operations/report/transhipmentSummaryNew',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/transhipmentCycleSummary.js' ]);
                    } ]
                },

            }
        }
    })
    
    
    // DF Report
    
    .state('app.operations.report.dfreport', {
        url : '/operations/report/dfReport',
        data : {
            title : 'DF Report'
        },
        views : {
            "content@app" : {
                controller : 'dfReportCtrl',
                templateUrl : 'views/operations/report/dfReport',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/dfReportCtrl.js' ]);
                    } ]
                }
            }
        }
    })        

    
    
    
    //Agency Job
    .state('app.operations.agency.agencyJob', {
        url : '/operations/agency/agencyJob',
        data : {
            title : 'Agency Job'
        },
        views : {
            "content@app" : {
                controller : 'agencyJobListCtrl',
                templateUrl : 'views/operations/agency/agencyJobList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/agency/agencyJobCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
     .state('app.operations.agency.agencyJobadd', {
        url : '/operations/agency/agencyJob/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'agencyJobAddCtrl',
                templateUrl : 'views/operations/agency/agencyJobAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/agency/agencyJobCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
     .state('app.operations.agency.agencyJobEdit', {
        url : '/operations/agency/agencyJob/edit/:disbursementAcctCode/:isedit',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'agencyJobAddCtrl',
                templateUrl : 'views/operations/agency/agencyJobAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/agency/agencyJobCtrl.js' ])
                    } ]
                }
            }
        }
    })
    
    .state('app.operations.agency.agencyJobView', {
        url : '/operations/agency/agencyJob/view/:disbursementAcctCode/:isedit/:operation',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'agencyJobAddCtrl',
                templateUrl : 'views/operations/agency/agencyJobAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/agency/agencyJobCtrl.js' ])
                    } ]
                }
            }
        }
    })
    //Agency Job Voyage Wise
    .state('app.operations.agency.agencyJobVoyageWise', {
        url : '/operations/agency/agencyJobVoyageWise',
        data : {
            title : 'Agency Job List VoyageWise'
        },
        views : {
            "content@app" : {
                controller : 'agencyJobVoyageListCtrl',
                templateUrl : 'views/operations/agency/agencyJobVoyageWiseList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/agency/agencyJobVoyageWiseCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    //:isedit/:fromPort/:toPort/:voyage/:rotationNo/:eta/:etb/:etd/:jobType/:status
     .state('app.operations.agency.agencyJobVoyageWiseadd', {
        url : '/operations/agency/agencyJobVoyageWise/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'agencyJobVoyageAddCtrl',
                templateUrl : 'views/operations/agency/agencyJobVoyageWiseAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/agency/agencyJobVoyageWiseCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    
    .state('app.operations.vesselreport.reportanalysis', {
        url : '/operations/vesselreport/reportanalysis',
        data : {
            title : 'Report Analysis'
        },
        views : {
            "content@app" : {
                controller : 'reportanalysisCtrl',
                templateUrl : 'views/operations/vesselreport/reportanalysisResponsive',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/reportanalysisResponsive.js' ]);
                    } ]
                }
            }
        }
    })
 
    //Country as Agency Data
   
    .state('app.operations.agency.agencydata', {
        url : '/operations/agency/agencyData',
        data : {
            title : 'Agency Data'
        },
        views : {
            "content@app" : {
                controller : 'agencyDataCtrl',
                templateUrl : 'views/operations/agency/agencyDataList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/agency/agencyDataCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
     .state('app.operations.agency.agencydataadd', {
        url : '/operations/agency/agencyData/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'agencyDataAddCtrl',
                templateUrl : 'views/operations/agency/agencyDataAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/agency/agencyDataAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
     .state('app.operations.agency.agencydataEdit', {
        url : '/operations/agency/agencyData/edit',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'agencyDataAddCtrl',
                templateUrl : 'views/operations/agency/agencyDataAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/agency/agencyDataAddCtrl.js' ])
                    } ]
                }
            }
        }
    })
    
    // StorageInvoiceReport
    .state('app.operations.report.storageinvoicereport', {
        url : '/operations/report/storageInvoiceReport',
        data : {
            title : 'Storage Invoice Report'
        },
        views : {
            "content@app" : {
                controller : 'storageInvoiceReportCtrl',
                templateUrl : 'views/operations/report/storageInvoiceReport',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/storageInvoiceReportCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
        // Portwiseschedules
    .state('app.operations.report.portwiseschedules', {
        url : '/operations/report/portwiseschedules',
        data : {
            title : 'Port-Wise Schedules'
        },
        views : {
            "content@app" : {
                controller : 'portwisescheduleReportCtrl',
                templateUrl : 'views/operations/report/portwisescheduleReport',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/portwisescheduleReportCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
            // Breathdelayschedules
    .state('app.operations.report.berthdelay', {
        url : '/operations/report/berthdelay',
        data : {
            title : 'BerthDelay Report'
        },
        views : {
            "content@app" : {
                controller : 'berthdelayReportCtrl',
                templateUrl : 'views/operations/report/berthdelayReport',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/berthdelayReportCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    //tariff start
     .state('app.operations.transhipment.tariffs', {
        url : '/tariff/list',
        data : {
            title : 'Tariffs'
        },
        views : {
            "content@app" : {
                controller : 'tariffListCtrl',
                templateUrl : 'views/operations/transhipment/tariffList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/trashipment/tariffListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.transhipment.tariffAdd', {
        url : '/tariff/Add',
        data : {
            title : 'tariff Cost'
        },
        views : {
            "content@app" : {
                controller : 'tariffAddCtrl',
                templateUrl : 'views/operations/transhipment/tariffAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/trashipment/tariffCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.transhipment.tariffEdit', {

        url : '/tariff/edit',
        data : {
            title : 'tariff Cost'
        },
        views : {
            "content@app" : {
                controller : 'tariffEditCtrl',
                templateUrl : 'views/operations/transhipment/tariffAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/trashipment/tariffCtrl.js' ])
                    } ]
                }
            }
        }
    })

    .state('app.operations.transhipment.tariffView', {

        url : '/tariff/view/:rateControlCode',
        data : {
            title : 'tariff Cost'
        },
        views : {
            "content@app" : {
                controller : 'tariffViewCtrl',
                templateUrl : 'views/operations/transhipment/tariffView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/trashipment/tariffCtrl.js' ])
                    } ]
                }
            }
        }
    })
    //tariff end
    
    .state('app.operations.loading.bannedPrefixes', {
        url : '/operations/loading/bannedPrefixes',
        data : {
            title : 'Banned Prefixes'
        },
        views : {
            "content@app" : {
                controller : 'banPrefixesCtrl',
                templateUrl : 'views/operations/loading/bannedPrefixes/bannedPrefixes',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/bannedPrefixes/bannedPrefixesListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.loading.bannedPrefixes.add', {
        url : '/operations/loading/bannedPrefixes/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'banPrefixesAddCtrl',
                templateUrl : 'views/operations/loading/bannedPrefixes/bannedPrefixesAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/bannedPrefixes/bannedPrefixesAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.loading.bannedPrefixes.edit', {
        url : '/operations/loading/bannedPrefixes/edit/:bpId',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'banPrefixesEditCtrl',
                templateUrl : 'views/operations/loading/bannedPrefixes/bannedPrefixesAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/bannedPrefixes/bannedPrefixesAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    //Productivity Analysis
      .state('app.operations.report.productivityanalysis', {
        url : '/operations/report/productivityAnalysis',
        data : {
            title : 'Productivity Analysis'
        },
        views : {
            "content@app" : {
                controller : 'productivityAnalysisCtrl',
                templateUrl : 'views/operations/report/productivityAnalysis',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/productivityAnalysisCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
  
    .state('app.miss.invoice.report', {
        url : '/mis/manage/invoicesummaryreport',
        data : {
            title : 'Invoice Summary Report'
        },
        views : {
            "content@app" : {
                controller : 'invoicesummaryreportCtrl',
                templateUrl : 'views/operations/report/invoicesummaryreport',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/invoicesummaryreportCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.miss.invoice.report1', {
        url : '/mis/manage/averaggenratereport',
        data : {
            title : 'Average Rate Report'
        },
        views : {
            "content@app" : {
                controller : 'averaggenratereportCtrl',
                templateUrl : 'views/operations/report/averaggenratereport',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/averaggenratereportCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.operations.vesselreport.weeklyperformanceutilization', {
        url : '/operations/vesselreport/weeklyperformanceutilization',
        data : {
            title : 'Weekly Performance Utilization Report'
        },
        views : {
            "content@app" : {
                controller : 'weeklyPerformanceUtilizationCtrl',
                templateUrl : 'views/operations/vesselreport/weeklyPerformanceReportUtilization',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/weeklyPerformanceReportUtilization.js' ]);
                    } ]
                }
            }
        }
    })
    
    // TDR MLO STARTS
      .state('app.operations.vesselreport.tdrmlo', {
        url : '/Sales/CustomerServiceDepartment/tdrMlo',
        data : {
            title : 'TDR MLO'
        },
        views : {
            "content@app" : {
                controller : 'tdrMloCtrl',
                templateUrl : 'views/operations/vesselreport/tdrMlo',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/tdrMloCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.operations.vesselreport.tdrmlo.view', {
        url : '/operations/vesselreport/tdrMlo/view/:vessel/:voyage/:pol/:pod/:portIsoCode',
        data : {
            title : 'TDR Mlo View'
        },
        views : {
            "content@app" : {
                controller : 'tdrMloViewCtrl',
                templateUrl : 'views/operations/vesselreport/tdrMloView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/tdrMloCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
  //RVC Daily Report
    
    .state('app.operations.report.rvcdailyreport', {
        url : '/operations/report/rvcdailyReport',
        data : {
            title : 'Daily Report'
        },
        views : {
            "content@app" : {
                controller : 'dailyReportCtrl',
                templateUrl : 'views/operations/report/rvcDailyReport',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/report/rvcDailyReportCtrl.js' ]);
                    } ]
                }
            }
        }
    })  
    
    
    //END
    
     // Schedule Simulator

		.state('app.operations.report.scheduleSimulator', {
			url: '/operations/report/schedulesimulator',
			data: {
				title: 'Schedule Simulator'
			},
			views: {
				"content@app": {
					controller: 'scheduleSimulatorCtrl',
					templateUrl: 'views/reports/mis/scheduleSimulator',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/reports/mis/scheduleSimulator.js']);
						}]
					}
				}
			}
		})
		
		// Schedule Simulator list
		.state('app.operations.report.scheduleSimulatorlist', {
			url: '/operations/report/schedulesimulator/list',
			data: {
				title: 'Schedule Simulator List'
			},
			views: {
				"content@app": {
					controller: 'scheduleSimulatorlistCtrl',
					templateUrl: 'views/reports/mis/scheduleSimulatorlist',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/reports/mis/scheduleSimulatorlist.js']);
						}]
					}
				}
			}
		})
		
		// Schedule Simulator edit
		.state('app.operations.report.scheduleSimulatoredit', {
			url: '/operations/report/schedulesimulator/edit',
			data: {
				title: 'Schedule Simulator Edit'
			},
			views: {
				"content@app": {
					controller: 'scheduleSimulatoreditCtrl',
					templateUrl: 'views/reports/mis/scheduleSimulatoredit',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/reports/mis/scheduleSimulatoredit.js']);
						}]
					}
				}
			}
		})
		
	// Holiday calendar
		
		.state('app.operations.holidaycalendar.list', {
        url : '/operations/holidaycalendarList',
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

    .state('app.operations.holidaycalendar.add', {
        url : '/operations/holidaycalendarAdd',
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
    
    .state('app.operations.holidaycalendar.view', {
        url : '/operations/holidaycalendarView',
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
    })
    
     .state('app.operations.loading.provisionreport', {
        url : '/operations/loading/provisionreport',
        data : {
            title : 'Provision Report'
        },
        views : {
            "content@app" : {
                controller : 'provisionreprotCtrl',
                templateUrl : 'views/operations/loading/provisionreport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/provisionreportCtrl.js' ])
                    } ]
                }
            }
        }
    })
    
    
    //worst performance
    
    
    .state('app.operations.report.kpiDashboard', {
        url : '/operations/report/kpiDashboard',
        data : {
            title : 'KPI Dashboard'
        },
        views : {
            "content@app" : {
                controller : 'kpiDashboardCtrl',
                templateUrl : 'views/reports/mis/kpiDashboard',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/mis/kpiDashboardCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
    // worst performance end
    
    // ADDED BY SUNDAR FOR MISCELLANEOUS APPROVE MODULE
    
    .state('app.operations.voyage.miscellaneousapprove', {
        url : '/operations/voyage/miscellaneousapprove',
        data : {
            title : 'Miscellaneous Approve'
        },
        views : {
            "content@app" : {
                controller : 'miscellaneousApproveListCtrl',
                templateUrl : 'views/operations/voyage/miscellaneousapprove/miscellaneousApproveList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/miscellaneousapprove/miscellaneousApproveList.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.operations.voyage.miscellaneousapprove.add', {
        url : '/operations/voyage/miscellaneousapprove/add',
        data : {
            title : 'Miscellaneous Approve Add'
        },
        views : {
            "content@app" : {
                controller : 'miscellaneousApproveAddCtrl',
                templateUrl : 'views/operations/voyage/miscellaneousapprove/miscellaneousApproveAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/miscellaneousapprove/miscellaneousApproveAdd.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.operations.voyage.miscellaneousapprove-View', {
        url : '/operations/voyage/miscellaneousapprove/view',
        data : {
            title : 'Miscellaneous Approve View'
        },
        views : {
            "content@app" : {
                controller : 'miscellaneousApproveViewCtrl',
                templateUrl : 'views/operations/voyage/miscellaneousapprove/miscellaneousApproveView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/miscellaneousapprove/miscellaneousApproveList.js' ]);
                    } ]
                }
            }
        }
    })
    
    
    
    .state('app.miss.invoice.performanceReportWpr', {
        url : '/mis/manage/performanceReportWprreport',
        data : {
            title : 'Performance Report'
        },
        views : {
            "content@app" : {
                controller : 'weeklyPerformanceCtrl',
                templateUrl : 'views/operations/vesselreport/performanceReportWPR',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/performanceReport.js' ]);
                    } ]
                }
            }
        }
    })
    

    .state('app.miss.invoice.performanceReportWprView', {
        url : '/mis/manage/performanceReportWprView/:companyCode/:fromDate/:toDate/:week/:year/:type/:tpFlag?sector',
        data : {
            title : 'Performance Report View'
        },
        views : {
            "content@app" : {
                controller : 'weeklyPerformanceCtrlView',
                templateUrl : 'views/operations/vesselreport/performanceReportWPRView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/performanceReport.js' ]);
                    } ]
                }
            }
        }
    })
    
    // END
    
    
    //Yogesh//
    
	.state('app.operations.report.proformacostandactualvoyagecostcomparison', {
			url: '/operations/report/proformacostandactualvoyagecostcomparison',
			data: {
				title: 'Proforma Cost And ActualVoyage CostComparison'
			},
			views: {
				"content@app": {
					controller: 'proformacostandactualvoyagecostcomparisonCtrl',
					templateUrl: 'views/operations/report/proformacostandactualvoyagecostcomparisonList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/operations/report/proformacostandactualvoyagecostcomparisonCtrl.js']);
						}]
					}
				}
			}
		})
		
	// Voyage Wise Charter Hire Report
	.state('app.operations.opsreports.voyagewiseCHReport', {
        url : '/operations/opsreports/voyagewiseCHReport',
        data : {
            title : 'Voyage Wise C/H Report'
        },
        views : {
            "content@app" : {
                controller : 'voyagewiseCHCtrl',
                templateUrl : 'views/operations/ops Reports/voyagewiseCHReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/opsreports/voyagewiseCHReport.js' ])
                    } ]
                }
            }
        }
    })
    
        // ADDED BY MOHAMED RIYAS FOR reStowCostbudget APPROVE MODULE
    
    .state('app.operations.voyage.reStowCostbudgetapprove', {
        url : '/operations/voyage/reStowCostbudgetapprove',
        data : {
            title : 'ReStowCostbudget Approve'
        },
        views : {
            "content@app" : {
                controller : 'reStowCostbudgetApproveListCtrl',
                templateUrl : 'views/operations/voyage/reStowCostbudget/reStowCostbudgetApproveList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/reStowCostbudget/reStowCostbudgetApproveList.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.operations.voyage.reStowCostbudgetapprove.add', {
        url : '/operations/voyage/reStowCostbudgetapprove/add',
        data : {
            title : 'ReStowCostbudget Approve Add'
        },
        views : {
            "content@app" : {
                controller : 'reStowCostbudgetApproveAddCtrl',
                templateUrl : 'views/operations/voyage/reStowCostbudget/reStowCostbudgetApproveAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/reStowCostbudget/reStowCostbudgetApproveAdd.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.operations.voyage.reStowCostbudgetapprove-View', {
        url : '/operations/voyage/reStowCostbudgetapprove/view',
        data : {
            title : 'ReStowCostbudget Approve View'
        },
        views : {
            "content@app" : {
                controller : 'reStowCostbudgetApproveViewCtrl',
                templateUrl : 'views/operations/voyage/reStowCostbudget/reStowCostbudgetApproveView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/reStowCostbudget/reStowCostbudgetApproveList.js' ]);
                    } ]
                }
            }
        }
    })
		
		
	.state('app.operations.voyage.reStowCostbudgetapprove-reStowCostStatistics', {
        url : '/operations/voyage/reStowCostbudgetapprove/reStowCostStatistics',
        data : {
            title : 'ReStowCostbudget Statistics'
        },
        views : {
            "content@app" : {
                controller : 'reStowCostbudgetStatisticsCtrl',
                templateUrl : 'views/operations/voyage/reStowCostbudget/reStowCostbudgetStatistics',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/voyage/reStowCostbudget/reStowCostbudgetStatistics.js' ]);
                    } ]
                }
            }
        }
    })
    
    // Voyage Lock and Unlock Start
      .state('app.operations.vesselreport.voyageLockUnLock', {
        url : '/operations/vesselreport/voyageLockUnLock',
        data : {
            title : 'Voyage Lock and UnLock'
        },
        views : {
            "content@app" : {
                controller : 'lockAndUnLockCtrl',
                templateUrl : 'views/operations/vesselreport/voyageLockUnLock',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/vesselreport/voyageLockUnLock.js' ]);
                    } ]
                }
            }
        }
    })
    // Voyage Lock and Unlock End
    
		.state('app.operations.report.serviceProfile', {
			url: '/operations/report/serviceProfile',
			data: {
				title: 'serviceProfile'
			},
			views: {
				"content@app": {
					controller: 'serviceProfileCtrl',
					templateUrl: 'views/operations/report/serviceProfile/serviceProfileList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/operations/report/serviceProfile.js']);
						}]
					}
				}
			}
		})

		.state('app.operations.report.serviceProfile-Edit', {
			url: '/operations/report/serviceProfile/Edit',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'serviceProfileEditCtrl',
					templateUrl: 'views/operations/report/serviceProfile/serviceProfileEdit',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/operations/report/serviceProfile.js']);
						}]
					}
				}
			}
		})
		.state('app.operations.report.serviceProfile-Add', {
			url: '/operations/report/serviceProfile/Add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'serviceProfileEditCtrl',
					templateUrl: 'views/operations/report/serviceProfile/serviceProfileEdit',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/operations/report/serviceProfile.js']);
						}]
					}
				}
			}
		})
		
		// FLS for DF View - Start
		.state('app.operations.loading.finalloadingsummarydfview', {
        url : '/operations/loading/fls/DFview',
        data : {
            title : 'DF View'
        },
        params : {
            vessel : null,
            voyage : null,
            pol : null,
            pod : null,
            slot : null,
            stack : null,
            sid : null,
            sec : null,
            fpod : null,
            subslot : null,
            mloshtname : null

        },
        views : {
            "content@app" : {
                controller : 'finalLoadingSummaryDFCtrl',
                templateUrl : 'views/operations/loading/finalloadingsummaryview',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/finalLoadingSummaryViewCtrl.js' ])
                    } ]
                }
            }
        }
    })
    // FLS for DF View - END
    
	// MARSALINER Cargo Incident Summary

		.state('app.operations.opsreports.gfsvesselcargoincidentsummary', {
			url: '/operations/opsreports/gfsvesselcargoincidentsummary',
			data: {
				title: 'MARSALINER Vessel Cargo Incident Summary'
			},
			views: {
				"content@app": {
					controller: 'gfsVesselCargoIncidentSummaryCtrl',
					templateUrl: 'views/operations/opsreports/gfsVesselCargoIncidentSummary',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/operations/opsreports/gfsVesselCargoIncidentSummaryCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.operations.opsreports.gfsvesselcargoincidentsummary-add', {
			url: '/operations/opsreports/gfsvesselcargoincidentsummary/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'gfsVesselCargoIncidentSummaryAdd',
					templateUrl: 'views/operations/opsreports/gfsVesselCargoIncidentSummaryAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/operations/opsreports/gfsVesselCargoIncidentSummaryCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.operations.opsreports.gfsvesselcargoincidentsummary-edit', {
			url: '/operations/opsreports/gfsvesselcargoincidentsummary/edit',
			params: {
				slno: ''  // hide slno from URL
			},
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'gfsVesselCargoIncidentSummaryAdd',
					templateUrl: 'views/operations/opsreports/gfsVesselCargoIncidentSummaryAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/operations/opsreports/gfsVesselCargoIncidentSummaryCtrl.js']);

						}]
					}
				}
			}
		})

	// MARSALINER Cargo Incident Summary
	
	.state('app.operations.report.voyagefinancialreport', {
        url : '/operations/report/voyagefinancialreport',
        data : {
            title : 'Voyage Financial Report'
        },
        views : {
            "content@app" : {
                controller : 'VoyageFinancialReportCtrl',
                templateUrl : 'views/operations/report/voyageFinancialReport',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        // voyageCostingCtrl.js is loaded alongside the merged controller because
                        // the Costing Summary tab's Export-to-Excel chain reuses the cost-list
                        // dialog controllers (VoyageCostingCostCtrl, VoyageCostingCostDraftCtrl,
                        // etc.) defined inside that file. Loading it only registers those
                        // controllers; nothing runs until the dialogs are opened from the export.
                        return $ocLazyLoad.load([
                            'js/app/operations/report/voyageCostingCtrl.js',
                            'js/app/operations/report/voyageFinancialReportCtrl.js'
                        ]);
                    } ]
                }
            }
        }
    })
		
} ]);


