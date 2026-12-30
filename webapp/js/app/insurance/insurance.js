angular.module('app').config([ '$stateProvider', '$urlRouterProvider', function($stateProvider, $urlRouterProvider) {

    $stateProvider.state('app.insurance', {
        abstract : true,
        data : {
            title : 'Insurance'
        }
    })

    .state('app.insurance.master', {
        abstract : true,
        data : {
            title : 'Master'
        }
    })

    .state('app.insurance.ewri', {
        abstract : true,
        data : {
            title : 'EWRI'
        }
    })
    
    .state('app.insurance.hmapproval', {
        url : '/insurance/hmapproval',
        data : {
            title : 'H & M Approval'
        },
        views : {
            "content@app" : {
                controller : 'hmApprovalCtrl',
                templateUrl : 'views/commercial/hmApproval/hmApproval',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/hmApproval/hmApprovalCtrl.js' ]);
                    } ]
                }
            }
        }
    })
     .state('app.insurance.awrapproval', {
        url : '/insurance/awrapproval',
        data : {
            title : 'AWRP Approval'
        },
        views : {
            "content@app" : {
                controller : 'awrApprovalCtrl',
                templateUrl : 'views/commercial/AWRApproval/awrApproval',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/AWRApproval/awrApprovalCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    .state('app.insurance.knrlohapproval', {
        url : '/insurance/knrlohapproval',
        data : {
            title : 'K&R + LOH Approval'
        },
        views : {
            "content@app" : {
                controller : 'awrApprovalCtrl',
                templateUrl : 'views/commercial/KNRLOHApproval/knrlohApproval',                
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/knrlohApproval/knrlohApprovalCtrl.js' ]);
                    } ]
                }
            }
        }
    })
.state('app.insurance.piapproval', {
        url : '/insurance/piapproval',
        data : {
            title : 'P & I Approval'
        },
        views : {
            "content@app" : {
                controller : 'piApprovalCtrl',
                templateUrl : 'views/commercial/piApproval/piApproval',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/piApproval/piApproval.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.insurance.piapprovalApproveList', {
        url : '/insurance/piapprovalApproveList',
        data : {
            title : 'P & I Approved List'
        },
        views : {
            "content@app" : {
                controller : 'piApprovalCtrl',
                templateUrl : 'views/commercial/piApproval/piapprovalApproveList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/commercial/piApproval/piApproval.js' ]);
                    } ]
                }
            }
        }
    })
    // Insurance List
    .state('app.insurance.master.list', {
        url : '/insurance/master',
        data : {
            title : 'Premium List'
        },
        views : {
            "content@app" : {
                controller : 'insuranceMasterListCtrl',
                templateUrl : 'views/insurance/master/insuranceMasterList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/insurance/insuranceMasterCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    // Insurance Add
    .state('app.insurance.master.add', {
        url : '/insurance/master/add',
        data : {
            title : 'Premium Add'
        },
        views : {
            "content@app" : {
                controller : 'insuranceMasterAddCtrl',
                templateUrl : 'views/insurance/master/insuranceMasterAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/insurance/insuranceMasterCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    // Insurance Edit
    .state('app.insurance.master.edit', {
        url : '/insurance/master/edit/:ownerType/:vesselCode',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'insuranceMasterAddCtrl',
                templateUrl : 'views/insurance/master/insuranceMasterAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/insurance/insuranceMasterCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    // Insurance List Others
    .state('app.insurance.master.ot', {
        abstract : true,
        data : {
            title : 'Others'
        }
    })

    .state('app.insurance.master.ot.list', {
        url : '/insurance/masterot',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'insuranceMasterListOtCtrl',
                templateUrl : 'views/insurance/master/insuranceMasterOtList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/insurance/insuranceMasterOtCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    // Insurance Add
    .state('app.insurance.master.ot.add', {
        url : '/insurance/masterot/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'insuranceMasterAddOtCtrl',
                templateUrl : 'views/insurance/master/insuranceMasterOtAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/insurance/insuranceMasterOtCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    // Insurance Edit
    .state('app.insurance.master.ot.edit', {
        url : '/insurance/masterot/edit/:insuranceMasterId/:isView',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'insuranceMasterAddOtCtrl',
                templateUrl : 'views/insurance/master/insuranceMasterOtAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/insurance/insuranceMasterOtCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.insurance.master.report', {
        abstract : true,
        data : {
            title : 'Others'
        }
    })

    .state('app.insurance.master.report.list', {
        url : '/insurance/report',
        data : {
            title : 'Report'
        },
        views : {
            "content@app" : {
                controller : 'insuranceMasterReportCtrl',
                templateUrl : 'views/insurance/master/insuranceMasterReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/insurance/insuranceMasterReportCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.insurance.claim', {
        abstract : true,
        data : {
            title : 'Claim'
        }
    })

    .state('app.insurance.claim.list', {
        url : '/insurance/claim',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'insClaimListCtrl',
                templateUrl : 'views/insurance/master/insClaimList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/insurance/insClaimCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.insurance.claim.add', {
        url : '/insurance/claim/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'insClaimListCtrl',
                templateUrl : 'views/insurance/master/insClaimAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/insurance/insClaimCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.insurance.claim.edit', {
        url : '/insurance/claim/edit/:insClaimRefId',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'insClaimListCtrl',
                templateUrl : 'views/insurance/master/insClaimList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/insurance/insClaimCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.insurance.claim.report', {
        url : '/insurance/claim/report',
        data : {
            title : 'Report'
        },
        views : {
            "content@app" : {
                controller : 'insClaimReportCtrl',
                templateUrl : 'views/insurance/master/insClaimReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/insurance/insClaimReportCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.insurance.claim.claimreport', {
        url : '/insurance/claim/claimreport',
        data : {
            title : 'Claim Report'
        },
        views : {
            "content@app" : {
                controller : 'ClaimReportBuilderCtrl',
                templateUrl : 'views/insurance/claimreport/claimReportBuilder',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/insurance/claimreport/claimReportBuilderCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.insurance.master.lohapproval', {
        abstract : true,
        data : {
            title : 'LOH Approval'
        }
    }).state('app.insurance.master.lohapproval.list', {
        url : '/insurance/lohapproval',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'lohApprovalCtrl',
                templateUrl : 'views/insurance/master/lohApprovalList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/insurance/lohApprovalCtrl.js' ]);
                    } ]
                }
            }
        }
    })


    $stateProvider.state('app.insurance.clCover', {
        abstract : true,
        data : {
            title : 'CL Cover'
        }
    })
    
    //cl
    .state('app.insurance.master.clapproval', {
        url : '/insurance/clapproval',
        data : {
            title : 'Premium Report'
        },
        views : {
            "content@app" : {
                controller : 'clApprovalCtrl',
                templateUrl : 'views/insurance/master/clApprovalList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/insurance/clApprovalCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.insurance.master.clapprovedList', {
        url : '/insurance/clapprovedList',
        data : {
            title : 'CL Approved List'
        },
        views : {
            "content@app" : {
                controller : 'clApprovalCtrl',
                templateUrl : 'views/insurance/master/clApprovalApprovedList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/insurance/clApprovalCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.insurance.clCover.installmentlist', {
        url : '/instalment/list',
        data : {
            title : 'Instalment List'
        },
        views : {
            "content@app" : {
                controller : 'clInstallmentCntrl',
                templateUrl : 'views/insurance/master/clCoverInstallment/clInstallmentList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/insurance/clCover/clInstallmentCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.insurance.clCover.installmentadd', {
        url : '/instalment/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'clInstallmentAddCntrl',
                templateUrl : 'views/insurance/master/clCoverInstallment/clInstallmentAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/insurance/clCover/clInstallmentAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.insurance.clCover.installmentApprovedList', {
        url : '/instalment/instalmentApprovedList',
        data : {
            title : 'CL Approved List'
        },
        views : {
            "content@app" : {
                controller : 'instalmentApproveCtrl',
                templateUrl : 'views/insurance/master/clCoverInstallment/clInstallmentApprovedList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/insurance/clCover/clInstallmentCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    // Class I,II,III Approval
    .state('app.insurance.master.classiapproval', {
        abstract : true,
        data : {
            title : 'Class I, II & III Approval'
        }
    })

    .state('app.insurance.master.classiapproval.list', {
        url : '/insurance/classiapproval',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'classiApprovalCtrl',
                templateUrl : 'views/insurance/master/classiApprovalList.jsp',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/insurance/classiApprovalCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    // Insurer
    
    .state('app.insurance.insurer', {
        url : '/insurance/insurer',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'insurerCtrl',
                templateUrl : 'views/insurance/insurer/insurerAdd.jsp',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/insurance/insurer/insurerCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
     // EWRI Insurance List
    .state('app.insurance.ewri.list', {
        url : '/insurance/ewri/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'ewriListCtrl',
                templateUrl : 'views/insurance/ewri/ewriList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/insurance/ewri/ewriListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    // EWRI Add
     .state('app.insurance.ewri.add', {
        url : '/insurance/ewri/add',
        data : {
            title : 'Details'
        },
        views : {
            "content@app" : {
                controller : 'ewriAddCtrl',
                templateUrl : 'views/insurance/ewri/ewriAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/insurance/ewri/ewriAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    //ewriapproval
    .state('app.insurance.ewri.approval', {
        url : '/insurance/ewriapproval',
        data : {
            title : 'EWRI Approval'
        },
        views : {
            "content@app" : {
                controller : 'ewriApprovalCtrl',
                templateUrl : 'views/insurance/ewriApproval/ewriApprovalList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/insurance/ewriApproval/ewriApprovalCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.insurance.ewri.approvedList', {
        url : '/insurance/ewriapprovedList',
        data : {
            title : 'EWRI Approved List'
        },
        views : {
            "content@app" : {
                controller : 'ewApprovalCtrl',
                templateUrl : 'views/insurance/ewriApproval/ewriApprovalApprovedList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/insurance/ewriApproval/ewriApprovalCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    

} ]);