angular.module('app').config([ '$stateProvider', '$urlRouterProvider', function($stateProvider, $urlRouterProvider) {

    $stateProvider.state('app.danaos', {
        abstract : true,
        data : {
            title : 'Danaos'
        }
    })

    $stateProvider.state('app.danaos.lpo', {
        abstract : true,
        data : {
            title : 'LPO'
        }
    })
    $stateProvider.state('app.danaos.portagebill', {
        abstract : true,
        data : {
            title : 'Portage Bill'
        }
    })
    $stateProvider.state('app.danaos.cashtomaster', {
        abstract : true,
        data : {
            title : 'Cash To Master'
        }
    })
     $stateProvider.state('app.danaos.simadanaosmapping', {
        abstract : true,
        data : {
            title : 'Sima-Danaos Mapping'
        }
    })
    .state('app.danaos.simadanaosmapping.list', {
        url : '/Danaos/danaosMapping',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'danaosctrl',
                templateUrl : 'views/danaos/danaosMapping',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/danaosctrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.danaos.simadanaosmapping.add', {
        url : '/Danaos/danaosMapping/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'danaosaddctrl',
                templateUrl : 'views/danaos/danaosMappingAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/danaosctrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.danaos.danaosMapping.expences.view', {
        url : '/Danaos/expences/add',
        data : {
            title : 'Disbursment Accounting Expences'
        },
        views : {
            "content@app" : {
                controller : 'addexpensesctrl',
                templateUrl : 'views/Danaos/addExpenses',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/expenses.js' ]);
                    } ]
                }
            }
        }
    }).state('app.danaos.lpo.list', {
        url : '/lpo/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'lpoCntrl',
                templateUrl : 'views/danaos/lpo/lpoList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/lpo/lpoCntrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.danaos.lpo.view', {
        url : '/lpo/view/:lpoNo',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'lpoViewCtrl',
                templateUrl : 'views/danaos/lpo/lpoView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/lpo/lpoCntrl.js' ]);
                    } ]
                }
            }
        }
    })

    $stateProvider.state('app.danaos.purchaseinvoice', {
        abstract : true,
        data : {
            title : 'Purchase Invoice'
        }
    })

    .state('app.danaos.purchaseinvoice.list', {
        url : '/purchase/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'purchaseinvoiceCtrl',
                templateUrl : 'views/danaos/purchaseinvoice/purchaseList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/purchaseinvoice/purchaseCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.danaos.purchaseinvoice.view', {
        url : '/purchase/list/view/:inCode',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {

                controller : 'purchaseinvoiceViewCtrl',
                templateUrl : 'views/danaos/purchaseinvoice/purchaseView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/purchaseinvoice/purchaseCtrl.js' ]);
                    } ]
                }
            }
        }
    })
   $stateProvider.state('app.danaos.migratedpurchaseinvoice', {
        abstract : true,
        data : {
            title : 'Migrated Purchase Invoice'
        }
    })

    .state('app.danaos.migratedpurchaseinvoice.list', {
        url : '/Danaos/migratedDanaosPurchaseInvoice',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'danaospurchaseinvoicectrl',
                templateUrl : 'views/danaos/migratedDanaosPurchaseInvoice',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/migratedDanaosPurchaseInvoice.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.danaos.migratedpurchaseinvoice.view', {
        url : '/Danaos/danaosPinView/:invoiceNo',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'danaospurchaseinvoiceviewctrl',
                templateUrl : 'views/danaos/migratedDanaosPurchaseInvoiceview',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/migratedDanaosPurchaseInvoice.js' ]);
                    } ]
                }
            }
        }
    })

   $stateProvider.state('app.danaos.crewallocation', {
        abstract : true,
        data : {
            title : 'Crew Allocation'
        }
    })
    .state('app.danaos.crewallocation.list', {
        url : '/Danaos/crewAllocation',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'crewsallocationctrl',
                templateUrl : 'views/danaos/crewsAllocation',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/crewsAlloction.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.danaos.crewallocation.view', {
        url : '/Danaos/crewAllocationView/:vesselCode/:period/:yearCrew/:vessel/:dateCrew',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'crewsallocationviewctrl',
                templateUrl : 'views/danaos/crewAllocationView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/crewsAlloction.js' ]);
                    } ]
                }
            }
        }
    })
     $stateProvider.state('app.danaos.crewallotment', {
        abstract : true,
        data : {
            title : 'Crew Allotment'
        }
    })
    
    .state('app.danaos.crewallotment.list', {
        url : '/Danaos/crewallotment',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'crewsallotmentctrl',
                templateUrl : 'views/danaos/crewAllotment',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/crewAllotment.js' ]);
                    } ]
                }
            }
        }
    }).state('app.danaos.crewallotment.view', {
        url : '/Danaos/crewAllotmentView/:vesselCode/:period/:yearCrew/:vessel/:dateCrew/:operation/:approvedDate',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'crewAllotmentViewctrl',
                templateUrl : 'views/danaos/crewAllotmentView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/crewAllotment.js' ]);
                    } ]
                }
            }
        }
    })
    
     $stateProvider.state('app.danaos.crewsremittance', {
        abstract : true,
        data : {
            title : 'Crew Remittance'
        }
     })
    .state('app.danaos.crewsremittance.list', {
        url : '/Danaos/crewsremittance',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'crewsremittancectrl',
                templateUrl : 'views/danaos/crewRemittance',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/crewRemittance.js' ]);
                    } ]
                }
            }
        }
    }).state('app.danaos.crewsremittance.view', {
        url : '/Danaos/crewRemittanceView/:vesselCode/:period/:yearCrew/:vessel/:dateCrew',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'crewRemittanceViewctrl',
                templateUrl : 'views/danaos/crewRemittanceView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/crewAllotment.js' ]);
                    } ]
                }
            }
        }
    })
      .state('app.danaos.crewsremittance.export', {
        url : '/crewsremittance/export',
        data : {
            title : 'Export'
        },
        views : {
            "content@app" : {
                controller : 'crewRemittanceExportCtrl',
                templateUrl : 'views/danaos/crewRemittanceFileDownload',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/crewRemittance.js' ]);
                    } ]
                }
            }
        }
    })
    
    $stateProvider.state('app.danaos.danaostosimamigration', {
        abstract : true,
        data : {
            title : 'Danaos To Sima Migration'
        }
    })

    .state('app.danaos.danaostosimamigration.list', {
        url : '/danaosToSimaMigration/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'danaosToSimaMigrationListCtrl',
                templateUrl : 'views/danaos/danaostosimamigration/danaosToSimaMigrationList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/danaostosimamigration/danaosToSimaMigrationCtrl.js' ]);
                    } ]
                }
            }
        }
    })
     .state('app.danaos.danaostosimamigration.lpo-view', {
        url : '/danaosToSimaMigration/lpo/view/:lpoNo',
        data : {
            title : 'LPO View'
        },
        views : {
            "content@app" : {
                controller : 'danaosToSimaMigrationLPOViewCtrl',
                templateUrl : 'views/danaos/danaostosimamigration/danaosToSimaMigrationLpoView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/danaostosimamigration/danaosToSimaMigrationCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
     .state('app.danaos.danaostosimamigration.pin-view', {
        url : '/danaosToSimaMigration/pin/view/:inCode',
        data : {
            title : 'PIN View'
        },
        views : {
            "content@app" : {
                controller : 'danaosToSimaMigrationPINViewCtrl',
                templateUrl : 'views/danaos/danaostosimamigration/danaosToSimaMigrationPIN',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/danaostosimamigration/danaosToSimaMigrationCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    .state('app.danaos.danaostosimamigration.pinedit', {
        url : '/danaosToSimaMigration/pinedit/:purchaseInvoiceNo',
        data : {
            title : 'PIN'
        },
        views : {
            "content@app" : {
                controller : 'danaosPurchaseInvoiceEditCtrl',
                templateUrl : 'views/danaos/danaostosimamigration/DanaosPurchaseInvoiceEdit',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/danaostosimamigration/danaosPurchaseInvoiceEditCtrl.js' ]);
                    } ]
                }
            }
        }
    })
 
    $stateProvider.state('app.danaos.budgetallocation', {
        abstract : true,
        data : {
            title : 'Budget Allocation'
        }
    })

    .state('app.danaos.budgetallocation.list', {
        url : '/budgetallocation/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'budgetAllocationCtrl',
                templateUrl : 'views/danaos/budgetAllocation',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/budgetAllocationCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.danaos.budgetallocation.view', {
        url : '/budgetallocation/view/:vesselName/:fromDate/:toDate',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'budgetAllocationViewCtrl',
                templateUrl : 'views/danaos/budgetAllocationView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/budgetAllocationCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    $stateProvider.state('app.danaos.budgetactuals', {
        abstract : true,
        data : {
            title : 'Budget Vs Actuals'
        }
    }).state('app.danaos.budgetactuals.list', {
        url : '/budgetactuals/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'budgetActualsCtrl',
                templateUrl : 'views/danaos/budgetActualsList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/budgetActualsCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    /*.state('app.danaos.budgetactuals.view', {
        url : '/budgetactuals/view/:vesselName/:fromDate/:toDate/:department/:budgetCode/:budgetDesc/:actualAmount',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'budgetActualsViewCtrl',
                templateUrl : 'views/danaos/budgetActualsView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/budgetActualsCtrl.js' ]);
                    } ]
                }
            }
        }
    })*/
    .state('app.danaos.budgetactuals.view', {
        url : '/budgetactuals/view/:vesselName/:fromDate/:toDate',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'budgetActualsViewCtrl',
                templateUrl : 'views/danaos/budgetActualsView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/budgetActualsCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    .state('app.danaos.budgetactuals.export', {
        url : '/budgetactuals/export',
        data : {
            title : 'Export'
        },
        views : {
            "content@app" : {
                controller : 'budgetActualsExportCtrl',
                templateUrl : 'views/danaos/budgetActualsFileDownload',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/budgetActualsCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    $stateProvider.state('app.danaos.migratedlpo', {
        abstract : true,
        data : {
            title : 'Migrated LPO'
        }
    })

    .state('app.danaos.migratedlpo.list', {
        url : '/migratedlpo/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'migratedlpoCtrl',
                templateUrl : 'views/danaos/migratedlpoList/migratedlpoList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/migratedlpo/migratedlpoCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.danaos.migratedlpo.view', {
        url : '/migratedlpo/list/view/:lpoNo',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {

                controller : 'migratedlpoViewCtrl',
                templateUrl : 'views/danaos/migratedlpoList/migratedlpoView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/migratedlpo/migratedlpoCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.danaos.portagebill.list', {
        url : '/portagebill/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'portagebillCtrl',
                templateUrl : 'views/danaos/portageBillList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/portageBillCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.danaos.portagebill.view', {
        url : '/portagebill/view/:lpoNo/:operation',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'portagebillViewCtrl',
                templateUrl : 'views/danaos/portageBillView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/portageBillCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    .state('app.danaos.cashtomaster.list', {
        url : '/cashtomaster/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'cashToMasterCtrl',
                templateUrl : 'views/danaos/CashToMasterList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/cashToMasterCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    .state('app.danaos.cashtomaster.view', {
        url : '/cashtomaster/view/:vesselCode/:period/:year/:counter/:item/:port/:operation',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'cashToMasterViewCtrl',
                templateUrl : 'views/danaos/CashToMasterView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/danaos/cashToMasterCtrl.js' ]);
                    } ]
                }
            }
        }
    })

} ]);