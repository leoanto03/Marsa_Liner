angular.module('app').config([ '$stateProvider', '$urlRouterProvider', function($stateProvider, $urlRouterProvider) {
    $stateProvider.state('app.reports', {
        abstract : true,
        data : {
            title : 'Reports'
        }
    })
    
    // for templtes
     $stateProvider.state('app.templates', {
        abstract : true,
        data : {
            title : 'Document Library'
        }
    })
    
    $stateProvider.state('app.misreport', {
        abstract : true,
        data : {
            title : 'MIS'
        }
    })

    $stateProvider.state('app.reports.finance', {
        abstract : true,
        data : {
            title : 'Finance'
        }
    })
    $stateProvider.state('app.reports.schedule', {
        abstract : true,
        data : {
            title : 'Schedule'
        }
    })
    $stateProvider.state('app.reports.quantity', {
        abstract : true,
    /*
     * data : { title : 'Quantity' }
     */
    })

     $stateProvider.state('app.reports.csr', {
        abstract : true,
        data : {
            title : 'Finance'
        }
    })
    
     $stateProvider.state('app.reports.digital', {
        abstract : true,
        data : {
            title : 'Digital Library'
        }
    })
    
    // for templates
     $stateProvider.state('app.templates.brochures', {
        abstract : true,
        data : {
            title : 'Library'
        }
    })
    
    $stateProvider.state('app.reports.util', {
        abstract : true,
        data : {
            title : 'Utilization'
        }
    })
    
    $stateProvider.state('app.misreport.reports', {
        abstract : true,
        data : {
            title : 'Reports'
        }
    })

  
    
    // for trial balance
    
    .state('app.reports.finance.trailbalance', {
        url : '/reports/finance/trailbalance',
        data : {
            title : 'Trail Balance'
        },
        views : {
            "content@app" : {
                controller : 'trialBalanceCtrl',
                templateUrl : 'views/reports/finance/trialbalance',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/trialbalance.js' ]);
                    } ]
                }
            }
        }
    })
    
        // for profit and loss
    
    .state('app.reports.finance.profitandloss', {
        url : '/reports/finance/profitandloss',
        data : {
            title : 'Profit & Loss'
        },
        views : {
            "content@app" : {
                controller : 'profitAndLossController',
                templateUrl : 'views/reports/finance/profitandloss',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/profitandlossCtrl.js' ]);
                    } ]

                }
            }
        }
    })

    .state('app.reports.finance.voyprofitabilityreport', {
    	url : '/reports/finance/voyprofitabilityreport',
    	data : {
    		title : 'Voyage Profitability Report'
    	},
    	views : {
    		"content@app" : {
    			controller : 'voyprofitabilityreportCtrl',
    			templateUrl : 'views/reports/finance/voyageprofitabilityreport',
    			resolve : {
    				deps : [ '$ocLazyLoad', function($ocLazyLoad) {
    					return $ocLazyLoad.load([ 'js/app/reports/finance/voyageprofitabilityreport.js' ]);
    				} ]
    	
    			}
    		}
    	}
    })
    

//    SOA adv to supplier
    .state('app.reports.finance.soaAdvtoSupp', {
    	url : '/reports/finance/soaAdvtoSupp',
    	data : {
    		title : 'SOA Advance to Supplier'
    	},
    	views : {
    		"content@app" : {
    			controller : 'soaAdvtoSuppCtrl',
    			templateUrl : 'views/reports/finance/soaAdvtoSupp',
    			resolve : {
    				deps : [ '$ocLazyLoad', function($ocLazyLoad) {
    					return $ocLazyLoad.load([ 'js/app/reports/finance/soaAdvtoSupp.js' ]);
    				} ]
    	
    			}
    		}
    	}
    })
    
    
    // MODIFY VOYAGE 
    
    .state('app.reports.finance.modifyvoyage', {
    	url : '/reports/finance/modifyvoyage',
    	data : {
    		title : 'MODIFY VOYAGE'
    	},
    	views : {
    		"content@app" : {
    			controller : 'modifyvoyageCtrl',
    			templateUrl : 'views/reports/finance/modifyvoyage',
    			resolve : {
    				deps : [ '$ocLazyLoad', function($ocLazyLoad) {
    					return $ocLazyLoad.load([ 'js/app/reports/finance/modifyvoyage.js' ]);
    				} ]
    	
    			}
    		}
    	}
    })
    
        // for cash book 
    
    .state('app.reports.finance.cashBook', {
        url : '/reports/finance/cashBook',
        data : {
            title : 'Cash Book'
        },
        views : {
            "content@app" : {
                controller : 'cashBookCtrl',
                templateUrl : 'views/reports/finance/cashBook',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/cashBook.js' ]);
                    } ]

                }
            }
        }
    })
    
       // for journal book 
    
    .state('app.reports.finance.journalBook', {
        url : '/reports/finance/journalBook',
        data : {
            title : 'Journal Book'
        },
        views : {
            "content@app" : {
                controller : 'journalBookCtrl',
                templateUrl : 'views/reports/finance/journalBook',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/journalBook.js' ]);
                    } ]

                }
            }
        }
    })
    
            // for bank book 
    
    .state('app.reports.finance.bankBook', {
        url : '/reports/finance/bankBook',
        data : {
            title : 'Bank Book'
        },
        views : {
            "content@app" : {
                controller : 'BankBookCtrl',
                templateUrl : 'views/reports/finance/BankBook',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/BankBook.js' ]);
                    } ]

                }
            }
        }
    })
    //for loans and advances
    .state('app.reports.schedule.loansandadvances', {
        url : '/reports/schedule/loansandadvances',
        data : {
            title : 'Loans and Advances'
        },
        views : {
            "content@app" : {
                controller : 'loansAndAdvancesController',
                templateUrl : 'views/reports/schedule/loansandadvances',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/schedule/loansandadvancesCtrl.js' ]);
                    } ]

                }
            }
        }
    })

    // for balance sheet
    
    .state('app.reports.finance.balancesheet', {
        url : '/reports/finance/balancesheet',
        data : {
            title : 'Balance Sheet'
        },
        views : {
            "content@app" : {
                controller : 'balanceSheetController',
                templateUrl : 'views/reports/finance/balanceSheet',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/balanceSheetCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
    // for general ledger
    
    .state('app.reports.finance.generalLedger', {
        url : '/reports/finance/generalLedger',
        data : {
            title : 'General Ledger'
        },
        views : {
            "content@app" : {
                controller : 'generalLedgerController',
                templateUrl : 'views/reports/finance/generalLedger',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/generalLedgerCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
     .state('app.reports.finance.generalLedgeraccountgroup', {
        url : '/reports/finance/generalLedgeraccountgroup',
        data : {
            title : 'General Ledger'
        },
        views : {
            "content@app" : {
                controller : 'generalLedgerController1',
                templateUrl : 'views/reports/finance/generalLedgeraccountgroup',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/generalLedgerCtrlaccountgroup.js' ]);
                    } ]

                }
            }
        }
    })
    
     
    
    // code added for sub ledger report
    
     .state('app.reports.finance.subLedger', {
        url : '/reports/finance/subLedger',
        data : {
            title : 'Sub Ledger'
        },
        views : {
            "content@app" : {
                controller : 'subLedgerController',
                templateUrl : 'views/reports/finance/subLedger',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/subLedger.js' ]);
                    } ]

                }
            }
        }
    })

     // code added for Staff ledger report
    
     .state('app.reports.finance.staffLedger', {
        url : '/reports/finance/staffLedger',
        data : {
            title : 'Staff Ledger'
        },
        views : {
            "content@app" : {
                controller : 'staffLedgerController',
                templateUrl : 'views/reports/finance/staffLedger',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/staffLedger.js' ]);
                    } ]

                }
            }
        }
    })
    
    .state('app.reports.finance.staffLedgerEmpStatus', {
        url : '/reports/finance/staffLedgerEmpStatus/:company/:employee/:status',
        data : {
            title : 'Staff Ledger Employee Status'
        },
        views : {
            "content@app" : {
                controller : 'staffLedgerEmpStatusController',
                templateUrl : 'views/reports/finance/staffLedgerEmpStatus',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/staffLedger.js' ]);
                    } ]

                }
            }
        }
    })
    
     // code added for CORG report
    
    .state('app.reports.finance.corg', {
        url : '/reports/finance/corg',
        data : {
            title : 'CORG'
        },
        views : {
            "content@app" : {
                controller : 'corgCtrl',
                templateUrl : 'views/reports/finance/corg',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/corgCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
    // code added for customer card report
    
    .state('app.reports.finance.corgCustomerWise', {
        url : '/reports/finance/corgCustomerWise',
        data : {
            title : 'Customer Card'
        },
        views : {
            "content@app" : {
                controller : 'corgCustomerWiseCtrl',
                templateUrl : 'views/reports/finance/corgCustomerWise',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/corgCustomerWiseCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
    //supplier card
    .state('app.reports.finance.supplierCard', {
        url : '/reports/finance/supplierCard',
        data : {
            title : 'Supplier Card'
        },
        views : {
            "content@app" : {
                controller : 'supplierCardCtrl',
                templateUrl : 'views/reports/finance/supplierCard',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/corgCustomerWiseCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
    //supplier card
    .state('app.reports.finance.rebillSummary', {
        url : '/reports/finance/rebillSummary',
        data : {
            title : 'Rebill Card'
        },
        views : {
            "content@app" : {
                controller : 'rebillSummaryCtrl',
                templateUrl : 'views/reports/finance/rebillSummary',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/corgCustomerWiseCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
    .state('app.reports.finance.emptyladenrev', {
        url : '/reports/finance/emptyladenrev',
        data : {
            title : 'Empty Laden Revenue BreakUp'
        },
        views : {
            "content@app" : {
                controller : 'emptyladenrevCtrl',
                templateUrl : 'views/reports/finance/emptyladenrev',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/emptyladenrevCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
    //CN Request
    .state('app.reports.finance.CNRequest', {
        url : '/reports/finance/CNRequest',
        data : {
            title : 'CN Request'
        },
        views : {
            "content@app" : {
                controller : 'CNRequestCtrl',
                templateUrl : 'views/reports/finance/CNRequest',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/corgCustomerWiseCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
    .state('app.reports.finance.CNRequestAdd', {
        url : '/reports/finance/CNRequestAdd',
        data : {
            title : 'CN Request Add'
        },
        views : {
            "content@app" : {
                controller : 'CNRequestAddCtrl',
                templateUrl : 'views/reports/finance/CNRequestAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/corgCustomerWiseCtrl.js' ]);
                    } ]

                }
            }
        }
    }).state('app.reports.finance.CNRequestView', {
        url : '/reports/finance/CNRequestView/:cnReq',
        data : {
            title : 'CN Request View'
        },
        views : {
            "content@app" : {
                controller : 'CNRequestViewCtrl',
                templateUrl : 'views/reports/finance/CNRequestView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/corgCustomerWiseCtrl.js' ])
                    } ]
                }
            }
        }
    }).state('app.reports.finance.CNRequestEdit', {
        url : '/reports/finance/CNRequestEdit/:cnReq',
        data : {
            title : 'CN Request Edit'
        },
        views : {
            "content@app" : {
                controller : 'CNRequestViewCtrl',
                templateUrl : 'views/reports/finance/CNRequestAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/corgCustomerWiseCtrl.js' ])
                    } ]
                }
            }
        }
    })
    .state('app.reports.finance.CNRequestApprove', {
        url : '/reports/finance/CNRequestApprove/:cnReq',
        data : {
            title : 'CN Request Approve'
        },
        views : {
            "content@app" : {
                controller : 'CNRequestApproveCtrl',
                templateUrl : 'views/reports/finance/CNRequestApprove',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/corgCustomerWiseCtrl.js' ])
                    } ]
                }
            }
        }
    })
    // cash flow statement
    
     .state('app.reports.finance.cashFlowStatement', {
        url : '/reports/finance/cashFlowStatement',
        data : {
            title : 'Cash Flow Statement'
        },
        views : {
            "content@app" : {
                controller : 'cashflowStatementController',
                templateUrl : 'views/reports/finance/cashFlowStatement',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/cashFlowStatementCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
     // Payable Agewise
    
    .state('app.reports.finance.payableAgewise', {
        url : '/reports/finance/payableAgewise',
        data : {
            title : 'Payable Agewise'
        },
        views : {
            "content@app" : {
                controller : 'payableAgewiseCtrl',
                templateUrl : 'views/reports/finance/payableAgeWise',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/payableAgewiseCtrl.js' ]);
                    } ]

                }
            }
        }
    }) 
    
    // Receivable Agewise
    
    .state('app.reports.finance.receivableAgewise', {
        url : '/reports/finance/receivableAgewise',
        data : {
            title : 'Receivable Agewise'
        },
        views : {
            "content@app" : {
                controller : 'receivableAgewiseCtrl',
                templateUrl : 'views/reports/finance/receivableAgewise',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/receivableAgewiseCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    .state('app.reports.finance.receivableAgewise-entry', {
        url : '/reports/finance/receivableAgewise/entry',
        data : {
            title : 'Receivable Agewise Entry'
        },
        views : {
            "content@app" : {
                controller : 'receivableAgewiseEntryCtrl',
                templateUrl : 'views/reports/finance/receivableAgewiseEntry',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/receivableAgewiseCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
    .state('app.reports.quantity.rate', {
        url : '/reports/qtyRateReport',
        data : {
            title : 'Qty Vs Rate'
        },
        views : {
            "content@app" : {
                controller : 'qtyRateReportCtrl',
                templateUrl : 'views/reports/sales/qtyRateReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/qtyRateReportCtrl.js' ]);
                    } ]

                }
            }
        }
    })

    .state('app.reports.quantity.ContainerInvoice', {
        url : '/reports/containerInvoiceReport',
        data : {
            title : 'Invoice Vs Container'
        },
        views : {
            "content@app" : {
                controller : 'containerInvoiceCtrl',
                templateUrl : 'views/reports/sales/containerInvoiceReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/containerInvoiceCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
  
     .state('app.reports.csr.ssfvol', {
        url : '/csr/ssfvol',
        data : {
            title : 'MARSALINER VOL'
        },
        views : {
            "content@app" : {
                controller : 'ssfVolCtrl',
                templateUrl : 'views/reports/csr/ssfVol',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/csr/ssfVolCtrl.js' ]);
                    } ]
                }
            }
        }
    })
   
    .state('app.reports.csr.ssftsmoves', {
        url : '/csr/ssftsmoves',
        data : {
            title : 'SSF T/S Moves'
        },
        views : {
            "content@app" : {
                controller : 'ssfTsMovesCtrl',
                templateUrl : 'views/reports/csr/ssfTsMoves',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/csr/ssfTsMovesCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    .state('app.reports.csr.catabcshare', {
        url : '/csr/catABCShare',
        data : {
            title : 'CAT ABC SHARE'
        },
        views : {
            "content@app" : {
                controller : 'catABCShareCtrl',
                templateUrl : 'views/reports/csr/catABCShare',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/csr/catABCShare.js' ]);
                    } ]
                }
            }
        }
    })
      .state('app.reports.csr.volume', {
        url : '/csr/volume',
        data : {
            title : 'BALAJI/PAY/PERMA VOLUMES (JV AREAS)'
        },
        views : {
            "content@app" : {
                controller : 'volumesCtrl',
                templateUrl : 'views/reports/csr/volumes',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/csr/volumes.js' ]);
                    } ]
                }
            }
        }
    })
     .state('app.reports.csr.toptennvomlo', {
        url : '/csr/toptennvomlo',
        data : {
            title : 'TOP 10 NVO AND MLO'
        },
        views : {
            "content@app" : {
                controller : 'topTenNvoMloCtrl',
                templateUrl : 'views/reports/csr/topTenNvoMlo',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/csr/topTenNvoMloCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
     .state('app.reports.csr.avgWeigthPerTeu', {
        url : '/csr/avgweightperteu',
        data : {
            title : 'AVERAGE WEIGHT PER TEU'
        },
        views : {
            "content@app" : {
                controller : 'avgWeightPerTeuCtrl',
                templateUrl : 'views/reports/csr/avgWeightPerTeu',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/csr/avgWeightPerTeuCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
     .state('app.reports.csr.thirdPartyLoadings', {
        url : '/csr/thirdpartyloadings',
        data : {
            title : 'THIRD PARTY LOADINGS'
        },
        views : {
            "content@app" : {
                controller : 'thirdPartyLoadingCtrl',
                templateUrl : 'views/reports/csr/thirdPartyLoading',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/csr/thirdPartyLoadingCtrl.js' ]);
                    } ]
                }
            }
        }
    })
  
    .state('app.reports.finance.ssf', {
        url : '/reports/ssf',
        data : {
            title : 'Ssf Report pie Chart'
        },
        views : {
            "content@app" : {
                controller : 'ssfreportCtrl',
                templateUrl : 'views/reports/finance/ssfreport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/ssfReportCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
     .state('app.reports.csr.ialvol', {
        url : '/csr/ialvol',
        data : {
            title : 'IAL VOL'
        },
        views : {
            "content@app" : {
                controller : 'ialVolCtrl',
                templateUrl : 'views/reports/csr/ialVol',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/csr/ialVolCtrl.js' ]);
                    } ]
                }
            }
        }
    })
 .state('app.reports.csr.topFifteenCust', {
        url : '/csr/topFifteenCust',
        data : {
            title : 'TOP 15 CUSTOMER'
        },
        views : {
            "content@app" : {
                controller : 'topFifteenCustCtrl',
                templateUrl : 'views/reports/csr/topFifteenCust',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/csr/topFifteenCustCtrl.js' ]);
                    } ]
                }
            }
        }
    })
   
    .state('app.reports.csr.transasiaVolTrend', {
        url : '/csr/transasiaVolTrend',
        data : {
            title : 'TRANSASIA VOL TREND'
        },
        views : {
            "content@app" : {
                controller : 'transasiaVolTrendCtrl',
                templateUrl : 'views/reports/csr/transasiaVolTrend',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/csr/transasiaVolTrendCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.reports.csr.ssfShares', {
        url : '/csr/ssfShares',
        data : {
            title : 'MARSALINER SHARES IN JV'
        },
        views : {
            "content@app" : {
                controller : 'ssfShareCtrl',
                templateUrl : 'views/reports/csr/ssfShares',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/csr/ssfShareCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.reports.digital.view', {
        url : '/digitalLibrary/View',
        data : {
            title : 'Digital Library'
        },
        views : {
            "content@app" : {
                controller : 'digitalLibCtrl',
                templateUrl : 'views/Digital/digitalLibView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/digitalLib/digitalLibCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    // for list 
    .state('app.templates.brochures.list', {
        url : '/templates/brochures/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'documentManagementlistctrl',
                templateUrl : 'views/master/documentManagement/documentManagement',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/master/documentManagement/documentManagementCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    
  
   .state('app.reports.voyagepl', {
       url : '/reports/voyagepl',
       data : {
           title : 'Voyage P & L'
       },
       views : {
           "content@app" : {
               controller : 'voyagePLCtrl',
               templateUrl : 'views/reports/sales/VoyagePl',
               resolve : {
                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/reports/sales/voyagePl.js' ]);
                   } ]
               }
           }
       }
   })
   
    .state('app.reports.reportBuilder', {
        url : '/reports/reportBuilder',
        data : {
            title : 'Report Builder'
        },
        views : {
            "content@app" : {
                controller : 'reportBuilderCtrl',
                templateUrl : 'views/reports/sales/reportBuilder',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/reportBuilder.js' ]);
                    } ]

                }
            }
        }
    })
    
    .state('app.reports.salesRpt', {
        url : '/reports/salesRpt',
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
    
        .state('app.reports.dailysalesRptList', {
        url : '/dailysalesRpt/salesRptlist',
        data : {
            title : 'Performance Tracker Report List'
        },
        views : {
            "content@app" : {
                controller : 'SalesReportListCtrl',
                templateUrl : 'views/reports/sales/dailysalesRptBTLList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/dailysalesRptBTLlist.js' ]);
                    } ]

                }
            }
        }
    })
    
       .state('app.reports.dailysalesRptAdd', {
        url : '/dailysalesRpt/salesRptAdd',
        data : {
            title : 'Performance Tracker Report Add'
        },
        views : {
            "content@app" : {
                controller : 'salesRptCtrl',
                templateUrl : 'views/reports/sales/dailysalesRptBTLAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/dailysalesRptBTLAdd.js' ]);
                    } ]

                }
            }
        }
    })
    
    //Noon Report
      .state('app.reports.noonRptList', {
        url : '/dailysalesRpt/noonReportlist',
        data : {
            title : 'Noon Report List'
        },
        views : {
            "content@app" : {
                controller : 'NoonReportListCtrl',
                templateUrl : 'views/reports/sales/noonreport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/noonreportlist.js' ]);
                    } ]

                }
            }
        }
    })
    
   .state('app.reports.noonRptAdd', {
    url : '/dailysalesRpt/noonRptAdd',
    data : { title : 'Add Noon Report' },
    views : {
        "content@app" : {
            controller : 'noonrptaddctrl',
            templateUrl : 'views/reports/sales/noonReportAdd',
            resolve : {
                deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                    return $ocLazyLoad.load([ 'js/app/reports/sales/noonrptaddctrl.js' ]);
                }]
            }
        }
    }
})

.state('app.reports.noonRptview', {
    url : '/dailysalesRpt/noonRptview/:id',
    data : { title : 'Edit Noon Report' },
    views : {
        "content@app" : {
            controller : 'NoonReportController', 
            templateUrl : 'views/reports/sales/noonReportAdd', 
            resolve : {
                deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                    return $ocLazyLoad.load([ 'js/app/reports/sales/noonrptaddctrl.js' ]);
                }]
            }
        }
    }
})
    
    // ForecastTracker
    
.state('app.reports.agentForecastTracker', {
    url: '/agent-performance-tracker',
    data: {
        title: 'Agent Performance Tracker'
    },
    views: {
        "content@app": {
            controller: 'agentPerformanceTrackerCtrl',
            templateUrl: 'views/reports/sales/agentPerformanceTracker',
            resolve: {
                deps: ['$ocLazyLoad', function($ocLazyLoad) {
                    return $ocLazyLoad.load([
                        'js/app/reports/sales/agentPerformanceTrackerCtrl.js'
                    ]);
                }]
            }
        }
    }
}) 


.state('app.reports.agentForecastTrackerEdit', {
    url: '/agent-performance-trackerEdit/:countryCode/:pol/:flag/:createdBy/:voyageNo',
    data: { title: 'Agent Performance Tracker Edit' },
    views: {
        "content@app": {
            controller: 'agentPerformanceTrackerCtrl',
            templateUrl: 'views/reports/sales/agentPerformanceTracker',
            resolve: {
                deps: ['$ocLazyLoad', function($ocLazyLoad) {
                    return $ocLazyLoad.load([
                        'js/app/reports/sales/agentPerformanceTrackerCtrl.js'
                    ]);
                }]
            }
        }
    }
})


.state('app.reports.agentForecastTrackerView', {
    url: '/agent-performance-trackerView/:countryCode/:pol/:flag/:createdBy',
    data: { title: 'Agent Performance Tracker View' },
    views: {
        "content@app": {
            controller: 'agentPerformanceTrackerCtrl',
            templateUrl: 'views/reports/sales/agentPerformanceTracker',
            resolve: {
                deps: ['$ocLazyLoad', function($ocLazyLoad) {
                    return $ocLazyLoad.load([
                        'js/app/reports/sales/agentPerformanceTrackerCtrl.js'
                    ]);
                }]
            }
        }
    }
})

.state('app.reports.agentForecastHyperEdit', {
	url: '/agent-performance-trackerHyperEdit/:vessel/:voyageNo/:pol/:pod/:fpod/:flag',
    data: { title: 'Agent Performance Tracker Edit' },
    views: {
        "content@app": {
            controller: 'agentPerformanceTrackerCtrl',
            templateUrl: 'views/reports/sales/agentPerformanceTracker',
            resolve: {
                deps: ['$ocLazyLoad', function($ocLazyLoad) {
                    return $ocLazyLoad.load([
                        'js/app/reports/sales/agentPerformanceTrackerCtrl.js'
                    ]);
                }]
            }
        }
    }
})


.state('app.reports.unifiedReport', {
    url : '/dailysalesRpt/unifiedReport?flag',
    data : { title : 'Daily Sales Reports' },
    views : {
        "content@app" : {
            controller : 'unifiedReportCtrl', // New Controller
            templateUrl : 'views/reports/sales/unifiedReportContainer', // New JSP
            resolve : {
                deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                    return $ocLazyLoad.load([ 
                        'js/app/reports/sales/dailysalesRptBTLAdd.js',      // Performance JS
                        'js/app/reports/sales/agentPerformanceTrackerCtrl.js', // Forecast JS
                        'js/app/reports/sales/unifiedReportCtrl.js'        // Container JS
                    ]);
                } ]
            }
        }
    }
})

//    	.state(
//			             'app.reports.dailysalesRptEdit',
//			              {
//				           url: '/dailysalesRpt/salesRptEdit/:vesselName/:serviceId/:voyage/:flag',
//				           data: {
//				           title: 'Edit'
//				          },
//				          views : {
//								"content@app" : {
//				           controller: 'salesRptCtrl',
//				           templateUrl: 'views/reports/sales/dailysalesRptBTLAdd',
//				           resolve: {
//				           deps: [
//						       '$ocLazyLoad',
//						        function($ocLazyLoad) {
//							    return $ocLazyLoad
//								.load(['js/app/reports/sales/dailysalesRptBTLAdd.js'])
//						    }]
//				          }
//								}
//				          }
//				          
//                        })
//                        
//                        
//           //view
//                        .state(
//			             'app.reports.dailysalesRptView',
//			              {
//				           url: '/dailysalesRpt/salesRptView/:vesselName/:serviceId/:voyage/:flag',
//				           data: {
//				           title: 'View'
//				          },
//				          views : {
//								"content@app" : {
//				           controller: 'salesRptCtrl',
//				           templateUrl: 'views/reports/sales/dailysalesRptBTLAdd',
//				           resolve: {
//				           deps: [
//						       '$ocLazyLoad',
//						        function($ocLazyLoad) {
//							    return $ocLazyLoad
//								.load(['js/app/reports/sales/dailysalesRptBTLAdd.js'])
//						    }]
//				          }
//								}
//				          }
//				          
//                        })

.state('app.reports.dailysalesRptEdit', {
    url: '/dailysalesRpt/salesRptEdit/:vesselName/:serviceId/:voyage/:flag',
    data: { title: 'Edit Performance Tracker' },
    views: {
        "content@app": {
            controller: 'unifiedReportCtrl', 
            templateUrl: 'views/reports/sales/unifiedReportContainer',
            resolve: {
                deps: ['$ocLazyLoad', function($ocLazyLoad) {
                    return $ocLazyLoad.load([
                        'js/app/reports/sales/dailysalesRptBTLAdd.js',
                        'js/app/reports/sales/agentPerformanceTrackerCtrl.js',
                        'js/app/reports/sales/unifiedReportCtrl.js'
                    ]);
                }]
            }
        }
    }
})

.state('app.reports.dailysalesRptView', {
    url: '/dailysalesRpt/salesRptView/:vesselName/:serviceId/:voyage/:flag',
    data: { title: 'View Performance Tracker' },
    views: {
        "content@app": {
            controller: 'unifiedReportCtrl', 
            templateUrl: 'views/reports/sales/unifiedReportContainer',
            resolve: {
                deps: ['$ocLazyLoad', function($ocLazyLoad) {
                    return $ocLazyLoad.load([
                        'js/app/reports/sales/dailysalesRptBTLAdd.js',
                        'js/app/reports/sales/agentPerformanceTrackerCtrl.js',
                        'js/app/reports/sales/unifiedReportCtrl.js'
                    ]);
                }]
            }
        }
    }
})
    
    
        .state('app.reports.sailings', {
       url : '/reports/sailings',
       data : {
           title : 'Sailings Report'
       },
       views : {
           "content@app" : {
               controller : 'sailingsReportCtrl',
               templateUrl : 'views/reports/sailingsReport',
               resolve : {
                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/reports/sailingReportCtrl.js' ]);
                   } ]
               }
           }
       }
   })
   
   .state('app.salesmarketing.activities', {
       url : '/salesReport/activities',
       data : {
           title : 'Activities'
       },
       views : {
           "content@app" : {
               controller : 'activitiesCtrl',
               templateUrl : 'views/reports/sales/activities',
               resolve : {

                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/salesmarketing/salesReport/salesReportCtrl.js' ]);
                   } ]
               }
           }
       }
   })
   .state('app.salesmarketing.paPerformance', {
       url : '/salesReport/PAPerformance',
       data : {
           title : 'P/A Performance'
       },
       views : {
           "content@app" : {
               controller : 'PAPerformanceCtrl',
               templateUrl : 'views/reports/sales/PAPerformance',
               resolve : {

                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/salesmarketing/salesReport/salesReportCtrl.js' ]);
                   } ]
               }
           }
       }
   })
   .state('app.salesmarketing.costOfVoyage', {
       url : '/salesReport/costOfVoyage',
       data : {
           title : 'Cost Of Voyage'
       },
       views : {
           "content@app" : {
               controller : 'costOfVoyageCtrl',
               templateUrl : 'views/reports/sales/costOfVoyage',
               resolve : {

                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/salesmarketing/salesReport/salesReportCtrl.js' ]);
                   } ]
               }
           }
       }
   })
   
   
    .state('app.salesmarketing.punctuality', {
       url : '/salesReport/punctuality',
       data : {
           title : 'Punctuality'
       },
       views : {
           "content@app" : {
               controller : 'punctualityCtrl',
               templateUrl : 'views/reports/sales/punctuality',
               resolve : {

                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/salesmarketing/salesReport/salesReportCtrl.js' ]);
                   } ]
               }
           }
       }
   })
   
    .state('app.salesmarketing.cost', {
       url : '/salesReport/cost',
       data : {
           title : 'Cost'
       },
       views : {
           "content@app" : {
               controller : 'costCtrl',
               templateUrl : 'views/reports/sales/cost',
               resolve : {

                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/salesmarketing/salesReport/salesReportCtrl.js' ]);
                   } ]
               }
           }
       }
   })
   
   .state('app.salesmarketing.performance', {
       url : '/salesReport/performance',
       data : {
           title : 'Performance'
       },
       views : {
           "content@app" : {
               controller : 'performanceCtrl',
               templateUrl : 'views/reports/sales/performance',
               resolve : {

                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/salesmarketing/salesReport/salesReportCtrl.js' ]);
                   } ]
               }
           }
       }
   })
   
    .state('app.salesmarketing.sales', {
       url : '/salesReport/sales',
       data : {
           title : 'Sales'
       },
       views : {
           "content@app" : {
               controller : 'salesCtrl',
               templateUrl : 'views/reports/sales/sales',
               resolve : {

                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/salesmarketing/salesReport/salesReport2ctrl.js' ]);
                   } ]
               }
           }
       }
   })
   
    .state('app.salesmarketing.systemupdates', {
       url : '/salesReport/systemupdates',
       data : {
           title : 'System Updates'
       },
       views : {
           "content@app" : {
               controller : 'systemUpdateCtrl',
               templateUrl : 'views/reports/sales/systemUpdates',
               resolve : {

                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/salesmarketing/salesReport/salesReport2ctrl.js' ]);
                   } ]
               }
           }
       }
   })
   

   .state('app.salesmarketing.scoring', {
       url : '/salesReport/scoring',
       data : {
           title : 'Scoring'
       },
       views : {
           "content@app" : {
               controller : 'scoringCtrl',
               templateUrl : 'views/reports/sales/scoring',
               resolve : {

                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/salesmarketing/salesReport/salesReport2ctrl.js' ]);
                   } ]
               }
           }
       }
   })
   
    .state('app.salesmarketing.teus', {
       url : '/salesReport/teus',
       data : {
           title : 'TEUS'
       },
       views : {
           "content@app" : {
               controller : 'teusCtrl',
               templateUrl : 'views/reports/sales/teus',
               resolve : {

                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/salesmarketing/salesReport/salesReport2ctrl.js' ]);
                   } ]
               }
           }
       }
   })

   .state('app.salesmarketing.milaha', {
       url : '/salesReport/utilizationreport',
       data : {
           title : 'Utilization Reports'
       },
       views : {
           "content@app" : {
               controller : 'milahaCtrl',
               templateUrl : 'views/reports/sales/milaha',
               resolve : {

                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/salesmarketing/salesReport/salesReport2ctrl.js' ]);
                   } ]
               }
           }
       }
   })
   
    .state('app.salesmarketing.summaryReport', {
       url : '/salesReport/summaryReport',
       data : {
           title : 'Summary Report'
       },
       views : {
           "content@app" : {
               controller : 'summaryReportCtrl',
               templateUrl : 'views/reports/sales/summaryReport',
               resolve : {

                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/salesmarketing/salesReport/summaryReportCtrl.js' ]);
                   } ]
               }
           }
       }
   })
      .state('app.salesmarketing.wwwReport', {
       url : '/salesReport/wwwReport',
       data : {
           title : 'WWW Report'
       },
       views : {
           "content@app" : {
               controller : 'WWWReportCtrl',      
               templateUrl : 'views/reports/sales/WWWReport',
               resolve : {

                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/salesmarketing/salesReport/WWWReportCtrl.js' ]);
                   } ]
               }
           }
       }
   })
         .state('app.salesmarketing.wwwReport.list', {
       url : '/salesReport/wwwReport/definetimeline',
       data : {
           title : 'WWW Report'
       },
       views : {
           "content@app" : {
               controller : 'WWWReportTimelineCtrl',      
               templateUrl : 'views/reports/sales/WWWReportTimeline',
               resolve : {

                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/salesmarketing/salesReport/WWWReportCtrl.js' ]);
                   } ]
               }
           }
       }
   })
     .state('app.reports.freightReport', {
        url : '/reports/freightReport',
        data : {
            title : 'Freight Report'
        },
        views : {
            "content@app" : {
                controller : 'freightreportCtrl',
                templateUrl : 'views/reports/sales/freightReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/freightReport.js' ]);
                    } ]

                }
            }
        }
    })
    
    .state('app.reports.customerTariffReport', {
        url : '/reports/customerTariffReport',
        data : {
            title : 'Customer Tariff Report'
        },
        views : {
            "content@app" : {
                controller : 'freightreportCtrl',
                templateUrl : 'views/reports/sales/customerTariffReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/customerTariffReport.js' ]);
                    } ]

                }
            }
        }
    })
    
     .state('app.reports.transReport', {
        url : '/reports/transReport',
        data : {
            title : 'T/S Report'
        },
        views : {
            "content@app" : {
                controller : 'transReportCtrl',
                templateUrl : 'views/reports/mis/transreport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/mis/transreport.js' ]);
                    } ]

                }
            }
        }
    })
   
    
     .state('app.reports.csr.customerrateavailability', {
        url : '/mis/customerrateavailability',
        data : {
            title : 'Customer Rate Availability'
        },
        views : {
            "content@app" : {
                controller : 'customerRateAvailableCtrl',
                templateUrl : 'views/reports/csr/customerRateAvailable/customerRateAvailability',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/customerRateAvailablility/customerRateAvailabilityCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
    // for Invoice Information
    
    .state('app.reports.finance.invoiceInformation', {
        url : '/reports/finance/invoiceInformation',
        data : {
            title : 'Invoice Information'
        },
        views : {
            "content@app" : {
                controller : 'invoiceInformationController',
                templateUrl : 'views/reports/finance/invoiceInformation',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/invoiceInformationCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
       // for profit and loss
    
    .state('app.reports.finance.cashflowfinance', {
        url : '/reports/finance/cashflowfinance',
        data : {
            title : 'Cash Flow'
        },
        views : {
            "content@app" : {
                controller : 'cashflowController',
                templateUrl : 'views/reports/finance/cashflowfinance',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/cashflowfinanceCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
     $stateProvider.state('app.reports.finance.budgetactuals', {
        abstract : true,
        data : {
            title : 'Budget Vs Actuals(FI)'
        }
    }).state('app.reports.finance.budgetactuals.list', {
        url : '/reports/finance/budgetactuals/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'vbBudgetActualsCtrl',
                templateUrl : 'views/finance/reports/vesselBudgetActualsList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/finance/reports/vesselBudgetActualsCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
   
    .state('app.reports.finance.budgetactuals.view', {
        url : '/reports/finance/budgetactuals/view/:vesselName/:fromDate/:toDate',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'vbBudgetActualsViewCtrl',
                templateUrl : 'views/finance/reports/vesselBudgetActualsView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/finance/reports/vesselBudgetActualsCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    .state('app.reports.finance.budgetactuals.export', {
        url : '/reports/finance/budgetactuals/export',
        data : {
            title : 'Export'
        },
        views : {
            "content@app" : {
                controller : 'vbBudgetActualsExportCtrl',
                templateUrl : 'views/finance/reports/vesselBudgetActualsFileDownload',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/finance/reports/vesselBudgetActualsCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.reports.util.vesselperf', {
        url : '/reports/vesselperf',
        data : {
            title : 'Vessel Performance'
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
    
    .state('app.reports.util.voyageperf', {
        url : '/reports/voyageperf',
        data : {
            title : 'Voyage Performance'
        },
        views : {
            "content@app" : {
                controller : 'voyagePerformanceCtrl',
                templateUrl : 'views/reports/mis/VoyagePerformance',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/mis/utilization.js' ]);
                    } ]

                }
            }
        }
    })
    
    .state('app.reports.util.vesselutil', {
        url : '/reports/vesselutil',
        data : {
            title : 'Vessel Utilization'
        },
        views : {
            "content@app" : {
                controller : 'vesselUtilizationCtrl',
                templateUrl : 'views/reports/mis/VesselUtilization',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/mis/utilization.js' ]);
                    } ]

                }
            }
        }
    })
    
     .state('app.reports.finance.financereport', {
        url : '/reports/finance/financereport',
        data : {
            title : 'Finance Report'
        },
        views : {
            "content@app" : {
                controller : 'financereportCtrl',
                templateUrl : 'views/reports/finance/financereport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/financereportCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    .state('app.salesmarketing.kycdetails', {
        url : '/salesReport/kycdetail',
        data : {
            title : 'KYC DETAIL'
        },
        views : {
            "content@app" : {
                controller : 'kycdetailCtrl',
                templateUrl : 'views/reports/mis/kycdetail',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/mis/kycdetail.js' ]);
                    } ]
                }
            }
        }
    })
    
     .state(
                'app.misreport.reports.unfinishedvoyage',
                {
                    url : '/misreport/reports/unfinishedvoyage',
                    data : {
                        title : 'Unfinished Voyages Report'
                    },
                    
                    views : {
                        "content@app" : {
                            controller : 'unfinisedvoyagelistCtrl',
                            templateUrl : 'views/reports/mis/Unfinishedvoyagelist',
                            resolve : {
                                deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                                    return $ocLazyLoad.load([ 'js/app/reports/mis/UnfinishedvoyagelistCtrl.js' ])
                                } ]

                            }
                        }
                    }

                  

                })
                
                   .state(
                'app.misreport.reports.unfinishedvoyagepost',
                {
                    url : '/misreport/reports/unfinishedvoyagepost',
                    data : {
                        title : 'Unfinished Voyages Report'
                    },
                    
                    views : {
                        "content@app" : {
                            controller : 'unfinisedvoyagelistpostCtrl',
                            templateUrl : 'views/reports/mis/Unfinishedvoyagepostlist',
                            resolve : {
                                deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                                    return $ocLazyLoad.load([ 'js/app/reports/mis/UnfinishedvoyagepostlistCtrl.js' ])
                                } ]

                            }
                        }
                    }

                  

                })
                
                
                 .state(
                'app.misreport.reports.completevoyage',
                {
                    url : '/misreport/reports/completevoyage',
                    data : {
                        title : 'Completed Voyages Report'
                    },
                    
                    views : {
                        "content@app" : {
                            controller : 'completevoyagelistCtrl',
                            templateUrl : 'views/reports/mis/Completevoyagelist',
                            resolve : {
                                deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                                    return $ocLazyLoad.load([ 'js/app/reports/mis/CompletevoyagelistCtrl.js' ])
                                } ]

                            }
                        }
                    }

                  

                })
    
    .state('app.salesmarketing.consolidatedPL', {
       url : '/salesReport/consolidatedPL',
       data : {
           title : 'consolidated P&L'
       },
       views : {
           "content@app" : {
               controller : 'consolidatedPLCtrl',
               templateUrl : 'views/reports/sales/consolidatedPL',
               resolve : {

                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load(['js/app/salesmarketing/salesReport/consolidatedPL.js']);
                   } ]
               }
           }
       }
   })
   
    //Performance start
   .state('app.salesmarketing.performancereport', {
       url : '/management/performance',
       data : {
           title : 'Performance Report'
       },
       views : {
           "content@app" : {
               controller : 'performanceCtrl',
               templateUrl : 'views/reports/sales/performancereport',
               resolve : {

                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/salesmarketing/salesReport/performancereport.js' ]);
                   } ]
               }
           }
       }
   })
   //Performance end
  
    
     .state('app.reports.finance.disputeCNreAdd', {
        url : '/reports/finance/disputeCNreAdd/:invoiceno/:cnType',
       
        data : {
            title : 'CN Request Add'
        },
        views : {
            "content@app" : {
                controller : 'CNRequestAddCtrl',
                templateUrl : 'views/reports/finance/CNRequestAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/corgCustomerWiseCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
    
    
    //Audit Report
    .state('app.reports.finance.auditReport', {
        url : '/reports/finance/auditReport',
        data : {
            title : 'Audit Report'
        },
        views : {
            "content@app" : {
                controller : 'auditReportCtrl',
                templateUrl : 'views/reports/finance/auditReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/auditReportCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
    //TrialBalanceConsoildated Report
    .state('app.reports.finance.trialbalanceconsoildatedreport', {
        url : '/reports/finance/trialbalanceconsoildatedreport',
        data : {
            title : 'TrialBalance Consoildated Report'
        },
        views : {
            "content@app" : {
                controller : 'trialbalanceconsoildatedreportCtrl',
                templateUrl : 'views/reports/finance/trialbalanceconsoildatedreport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/trialbalanceconsoildatedreportCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
    //BoundWise Utilization
    .state('app.reports.util.boundWiseUtil', {
        url : '/reports/boundwiseutil',
        data : {
            title : 'Bound Wise Utilization'
        },
        views : {
            "content@app" : {
                controller : 'boundWiseUtilCtrl',
                templateUrl : 'views/reports/mis/boundWiseUtil',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/mis/boundWiseUtil.js' ]);
                    } ]

                }
            }
        }
    })
    
    
    .state('app.reports.vesselchartList', {
        url : '/reports/vesselchart',
        data : {
            title : 'Vessel Charter'
        },
        views : {
            "content@app" : {
                controller : 'vesselCharterCtrl',
                templateUrl : 'views/reports/sales/vesselchartList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/vesselchartCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    .state('app.reports.finance.misReport', { 
            url: '/reports/finance/misReport', 
            data: {
                title: 'MIS Report'
            },
            views: {
                "content@app": {
                    controller: 'MisReportController',
                    templateUrl: 'views/reports/finance/misReport',
                    resolve: {
                        deps: ['$ocLazyLoad', function ($ocLazyLoad) {
                            return $ocLazyLoad.load([
                                'js/app/reports/finance/misReportCtrl.js' 
                            ]);
                        }]
                    }
                }
            }
        })
    
    
     .state('app.reports.vesselchartAdd', {
        url : '/reports/vesselchartAdd',
        data : {
            title : 'Vessel Charter'
        },
        views : {
            "content@app" : {
                controller : 'vesselCharterAddCtrl',
                templateUrl : 'views/reports/sales/vesselchartAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/vesselchartCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
    .state('app.reports.vesselchartEdit', {
        url : '/reports/vesselcharedits',
        data : {
            title : 'Vessel Charter - Edit '
        },
        views : {
            "content@app" : {
                controller : 'vesselCharterEditCtrl',
                templateUrl : 'views/reports/sales/vesselchartAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/vesselchartCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
    
    //port memo 
    
    
    .state('app.reports.portMemo', {
        url : '/reports/portMemo',
        data : {
            title : 'Port Memo'
        },
        views : {
            "content@app" : {
                controller : 'portMemoCtrl',
                templateUrl : 'views/reports/sales/portMemo',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/portMemoCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
    
      //proforma schedule report
    
    
    .state('app.reports.proformaSchedule', {
        url : '/reports/proformaSchedule',
        data : {
            title : 'Proforma Schedule'
        },
        views : {
            "content@app" : {
                controller : 'proformaScheduleCtrl',
                templateUrl : 'views/reports/sales/proformaScheduleReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/proformaScheduleReportCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
    
      //TDR on completion timing report
    
    
    .state('app.reports.tdrOnCompletion', {
        url : '/reports/tdrOnCompletion',
        data : {
            title : 'TDR On Time Completion'
        },
        views : {
            "content@app" : {
                controller : 'tdrOnCompletionCtrl',
                templateUrl : 'views/reports/sales/tdrOnCompletion',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/tdrOnCompletionCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
    
     //RVC speedometer
    
    
    .state('app.reports.rvcSpeedometer', {
        url : '/reports/rvcSpeedometer',
        data : {
            title : 'RVC Speedometer'
        },
        views : {
            "content@app" : {
                controller : 'rvcSpeedometerCtrl',
                templateUrl : 'views/reports/sales/rvcSpeedometer',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/rvcSpeedometerCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
    .state('app.reports.chartermissdetail', {
        url : '/reports/chartermissdetail',
        data : {
            title : 'Vessel Charter Detail'
        },
        views : {
            "content@app" : {
                controller : 'chartermissCtrl',
                templateUrl : 'views/reports/sales/chartermissdetail',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/chartermissdetail.js' ]);
                    } ]

                }
            }
        }
    })
    
     .state('app.reports.chartermissdetail-add', {
        url : '/reports/chartermissdetailadd',
        data : {
            title : 'Vessel Charter Detail'
        },
        views : {
            "content@app" : {
                controller : 'chartermissAddCtrl',
                templateUrl : 'views/reports/sales/chartermissdetailadd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/chartermissdetail.js' ]);
                    } ]

                }
            }
        }
    })
    
     .state('app.reports.chartermissdetailedit', {
        url : '/reports/chartermissdetailedit',
        data : {
            title : 'Vessel Charter Detail - Edit '
        },
        views : {
            "content@app" : {
                controller : 'chartermissEditsCtrl',
                templateUrl : 'views/reports/sales/chartermissdetailadd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/chartermissdetail.js' ]);
                    } ]

                }
            }
        }
    })
    
    
   .state('app.reports.finance.profitandlossstate', {
        url : '/reports/finance/profitandlossstate',
        data : {
            title : 'Profit & Loss Statement'
        },
        views : {
            "content@app" : {
                controller : 'profitAndLossStateController',
                templateUrl : 'views/reports/finance/profitandlossstate',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/finance/profitandlossstateCtrl.js' ]);
                   } ]

                }
            }
        }
    })
    
    
     //performa vs actual speed
    
    .state('app.reports.proformaVsActual', {
        url : '/reports/proformaVsActual',
        data : {
            title : 'Performa VS Actual Speed'
        },
        views : {
            "content@app" : {
                controller : 'proformaVsActualCtrl',
                templateUrl : 'views/reports/sales/proformaVsActual',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/proformaVsActualCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
    
   
    
     // Bunker performa vs actual speed
    
    .state('app.reports.bunkerProformaVsActual', {
        url : '/reports/BunkerProformaVsActual',
        data : {
            title : 'Bunker Performa VS Actual Speed'
        },
        views : {
            "content@app" : {
                controller : 'bunkerProformaVsActual',
                templateUrl : 'views/reports/sales/bunkerProformaVsActual',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/bunkerProformaVsActualCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
    // ADDED BY SUNDAR FOR COMPLETED VOYAGE & BILLING PROVISION MODULE
    
    .state('app.misreport.reports.completedvoyagelist', {
      url : '/misreport/reports/completedvoyagelist',
      data : {
         title : 'Completed Voyage List'
      },
       views : {
            "content@app" : {
                controller : 'completedVoyageListCtrl',
                templateUrl : 'views/reports/completedvoyagelist/completedVoyageList',
                resolve : {
                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/reports/completedvoyagelist/completedVoyageList.js' ])
                   } ]

                }
            }
       }
    })
    
    .state('app.misreport.reports.billingprovision', {
      url : '/misreport/reports/billingprovision',
      data : {
         title : 'Billing Provision List'
      },
       views : {
            "content@app" : {
                controller : 'billingProvisionListCtrl',
                templateUrl : 'views/reports/billingprovision/billingProvisionList',
                resolve : {
                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/reports/billingprovision/billingProvisionList.js' ])
                   } ]

                }
            }
       }
    })
    
    .state('app.misreport.reports.billingprovision-Approve', {
      url : '/misreport/reports/billingprovision/approve',
      data : {
         title : 'Billing Provision Approve'
      },
       views : {
            "content@app" : {
                controller : 'billingProvisionApproveCtrl',
                templateUrl : 'views/reports/billingprovision/billingProvisionApprove',
                resolve : {
                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/reports/billingprovision/billingProvisionList.js' ])
                   } ]

                }
            }
       }
    })
    
    // Quotation V/s General Tariff
    
    .state('app.reports.quotvsgentariff', {
        url : '/reports/quotvsgentariff',
        data : {
            title : 'Quotation v/s General Tariff'
        },
        views : {
            "content@app" : {
                controller : 'quotgenreportCtrl',
                templateUrl : 'views/reports/sales/quotvsgentariff',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/quotvsgentariffCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
      .state('app.reports.provisionalVoyageReport', {
        url : '/reports/provisionalVoyageReport',
        data : {
            title : 'ProvisionalVoyageReport'
        },
        views : {
            "content@app" : {
                controller : 'provisionalVoyageReportCtrl',
                templateUrl : 'views/reports/sales/provisionalVoyageReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/provisionalVoyageReport.js' ]);
                    } ]

                }
            }
        }
    })
    
    // Voyages Avg. Sales Report 
    
    .state('app.reports.salesRptWithAvg', {
        url : '/reports/salesRptWithAvg',
        data : {
            title : 'Voyages Avg. Sales Report'
        },
        views : {
            "content@app" : {
                controller : 'salesRptWithAvgCtrl',
                templateUrl : 'views/reports/sales/salesRptWithAvg',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/salesRptWithAvg.js' ]);
                    } ]

                }
            }
        }
    })
    
    // END
    
     .state('app.reports.averageRevenue', {
        url : '/reports/averageRevenue',
        data : {
            title : 'Average Revenue'
        },
        views : {
            "content@app" : {
                controller : 'averageRevenueCtrl',
                templateUrl : 'views/reports/sales/averageRevenue',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/averageRate.js' ]);
                    } ]

                }
            }
        }
    })
    
    // Voyages Avg. Sales Report 
    
    .state('app.reports.balanceToLoad', {
        url : '/reports/balanceToLoad',
        data : {
            title : 'Balance To Load Report'
        },
        views : {
            "content@app" : {
                controller : 'balanceToLoadCtrl',
                templateUrl : 'views/reports/sales/balanceToLoad',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/balanceToLoad.js' ]);
                    } ]

                }
            }
        }
    })
    
    // Sector Wise Rate Report - asked by Nithin
    
     .state('app.salesmarketing.sectorWiseRate', {
       url : '/salesReport/sectorWiseRate',
       data : {
           title : 'Sector Wise Rate Report'
       },
       views : {
           "content@app" : {
               controller : 'sectorWiseRateCtrl',
               templateUrl : 'views/reports/sales/sectorWiseRateReport',
               resolve : {

                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/salesmarketing/salesReport/sectorWiseRateReportCtrl.js' ]);
                   } ]
               }
           }
       }
   })
    
    // END
    
    //New Report
     .state('app.reports.transhipmetReport', {
        url : '/reports/transhipmetReport',
        data : {
            title : 'Through Shipment Report'
        },
        views : {
            "content@app" : {
                controller : 'transhipmetReportCtrl',
                templateUrl : 'views/reports/mis/throughShipmentReport.jsp',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/mis/throughShipmentReport.js' ]);
                    } ]

                }
            }
        }
    })
    
} ]);
