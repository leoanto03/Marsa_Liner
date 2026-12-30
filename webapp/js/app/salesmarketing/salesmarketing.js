angular.module('app').config([ '$stateProvider', '$urlRouterProvider', function($stateProvider, $urlRouterProvider) {

    $stateProvider.state('app.salesmarketing', {
        abstract : true,
        data : {
            title : 'Sales'
        }
    });

    $stateProvider.state('app.salesmarketing.pricing', {
        abstract : true,
        data : {
            title : 'Trade'
        }
    })
    
      $stateProvider.state('app.salesmarketing.util', {
        abstract : true,
        data : {
            title : 'Utilization'
        }
    })

 $stateProvider.state('app.salesmarketing.operation', {
        abstract : true,
        data : {
            title : 'Operation'
        }
    })

    $stateProvider.state('app.edi', {
        abstract : true,
        data : {
            title : 'EDI'
        }
    })
       $stateProvider.state('app.salesmarketing.report', {
        abstract : true,
        data : {
            title : 'Report'
        }
    })
    
     //Manage Stack...
     $stateProvider.state('app.salesmarketing.stack', {
        abstract : true,
        data : {
            title : 'Stack'
        }
    })
    
    .state('app.salesmarketing.stack.managestack', {
        abstract : true,
        data : {
            title : 'Manage Stack'
        }
    })
    
     
    .state('app.salesmarketing.deadfreight', {
        abstract : true,
        data : {
            title : 'Dead Freight'
        }
    })

    .state('app.salesmarketing.swap', {
        abstract : true,
        data : {
            title : 'Swap'
        }
    })
    
    .state('app.salesmarketing.transhipment', {
        abstract : true,
        data : {
            title : 'THC'
        }
    })
    
    .state('app.salesmarketing.stack.managestack.list', {
        url : '/stack/managestack/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'managestackListCtrl',
                templateUrl : 'views/salesmarketing/pricing/managestack/managestackList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/managestack/managestackListCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
     .state('app.salesmarketing.stack.managestack.add', {
        url : '/stack/managestack/Add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'managestackAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/managestack/managestackAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/managestack/managestackAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
     //Manage Stack...
     

    .state('app.salesmarketing.pricing.quotation', {
        url : '/quotation/list',
        data : {
            title : 'Quotation'
        },
        views : {
            "content@app" : {
                controller : 'QuotationListCtrl',
                templateUrl : 'views/salesmarketing/pricing/quotation/quotationList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/quotationCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.pricing.quotationAdd', {
        url : '/quotation/add',
        data : {
            title : 'Quotation'
        },
        views : {
            "content@app" : {
                controller : 'QuotationAddSeleCtrl',
                templateUrl : 'views/salesmarketing/pricing/quotation/quotationAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/quotationCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.salesmarketing.pricing.quotationview', {
        url : '/quotation/view/:quotationNo',
        data : {
            title : 'Quotation'
        },
        views : {
            "content@app" : {
                controller : 'QuotationViewCtrl',
                templateUrl : 'views/salesmarketing/pricing/quotation/quotationView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/quotationCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.salesmarketing.pricing.quotationedit', {
        url : '/quotation/edit/:quotationNo',
        data : {
            title : 'Quotation'
        },
        views : {
            "content@app" : {
                controller : 'QuotationAddSeleCtrl',
                templateUrl : 'views/salesmarketing/pricing/quotation/quotationAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/quotationCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.salesmarketing.pricing.griSearch', {
        url : '/gri/search',
        data : {
            title : 'GRI'
        },
        views : {
            "content@app" : {
                controller : 'GRISearchCtrl',
                templateUrl : 'views/salesmarketing/pricing/generalRateIncrease/griSearch',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/griCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.pricing.griSubmit', {
        url : '/gri/submit',
        data : {
            title : 'GRI'
        },
        views : {
            "content@app" : {
                controller : 'GRISubmitCtrl',
                templateUrl : 'views/salesmarketing/pricing/generalRateIncrease/griSubmit',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/griCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.pricing.modifyQuotSurchargeSearch', {
        url : '/modifyQuotSurcharge/search',
        data : {
            title : 'Modify Quot Surcharge'
        },
        views : {
            "content@app" : {
                controller : 'ModifyQuotSurchargeSearchCtrl',
                templateUrl : 'views/salesmarketing/pricing/modifyQuotSurcharge/modifyQuotSurchargeSearch',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/modifyQuotSurchargeCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.pricing.modifyQuotSurchargeInsert', {
        url : '/modifyQuotSurcharge/insert',
        data : {
            title : 'Modify Quot Surcharge'
        },
        views : {
            "content@app" : {
                controller : 'ModifyQuotSurchargeInsertCtrl',
                templateUrl : 'views/salesmarketing/pricing/modifyQuotSurcharge/modifyQuotSurchargeSubmit',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/modifyQuotSurchargeCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.pricing.modifyQuotSurchargeModify', {
        url : '/modifyQuotSurcharge/modify',
        data : {
            title : 'Modify Quot Surcharge'
        },
        views : {
            "content@app" : {
                controller : 'ModifyQuotSurchargeModifyCtrl',
                templateUrl : 'views/salesmarketing/pricing/modifyQuotSurcharge/modifyQuotSurchargeSubmit',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/modifyQuotSurchargeCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.edi.ediTemplate', {
        url : '/EDI/List',
        data : {
            title : 'EDI Template'
        },
        views : {
            "content@app" : {
                controller : 'EDITemplateListCtrl',
                templateUrl : 'views/edi/ediList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/ediTemplate.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.edi.ediTemplateAdd', {
        url : '/EDI/Add',
        data : {
            title : 'EDI Template'
        },
        views : {
            "content@app" : {
                controller : 'EDITemplateAddCtrl',
                templateUrl : 'views/edi/ediAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/ediTemplate.js' ]);
                    } ]
                }
            }
        }
    })


    .state('app.edi.ediTemplateEdit', {
        url : '/EDI/Edit/:id',
        data : {
            title : 'EDI Template'
        },
        views : {
            "content@app" : {
                controller : 'EDITemplateEditCtrl',
                templateUrl : 'views/edi/ediAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/ediTemplate.js' ]);
                    } ]
                }
            }
        }
    }).state('app.edi.ediTemplateGeneration', {
        url : '/EDI/input/:id',
        data : {
            title : 'EDI Template'
        },
        views : {
            "content@app" : {
                controller : 'GenerateEdiTemplateController',
                templateUrl : 'views/edi/ediGeneration',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/ediTemplate.js' ]);
                    } ]
                }
            }
        }
    }).state('app.salesmarketing.pricing.flsQuotesReport', {
        url : '/flsQuotesReport/search',
        data : {
            title : 'FLS Quotes Report'
        },
        views : {
            "content@app" : {
                controller : 'FlsQuotesReportCtrl',
                templateUrl : 'views/salesmarketing/pricing/flsQuotesReport',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/flsQuotesReportCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.pricing.quotationForMLOs', {
        url : '/quotationForMLOs/search',
        data : {
            title : 'Quotation For MLOs'
        },
        views : {
            "content@app" : {
                controller : 'QuotationForMLOsSearchCtrl',
                templateUrl : 'views/salesmarketing/pricing/quotationForMLOs',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/quotationForMLOsCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.pricing.purchaseQuote', {
        url : '/purchaseQuote/list',
        data : {
            title : 'Purchase Quote'
        },
        views : {
            "content@app" : {
                controller : 'PurchaseQuoteListCtrl',
                templateUrl : 'views/salesmarketing/pricing/purchaseQuote/purchaseQuoteList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/purchaseQuoteCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.pricing.purchaseQuoteAdd', {
        url : '/purchaseQuote/add',
        data : {
            title : 'Purchase Quote'
        },
        views : {
            "content@app" : {
                controller : 'PurchaseQuoteSelAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/purchaseQuote/purchaseQuoteAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/purchaseQuoteCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.pricing.purchaseQuoteview', {
        url : '/purchaseQuote/view/:quotationNo',
        data : {
            title : 'Purchase Quote'
        },
        views : {
            "content@app" : {
                controller : 'PurchaseQuoteViewCtrl',
                templateUrl : 'views/salesmarketing/pricing/purchaseQuote/purchaseQuoteView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/purchaseQuoteCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.salesmarketing.pricing.purchaseQuoteedit', {
        url : '/purchaseQuote/edit/:quotationNo',
        data : {
            title : 'Purchase Quote'
        },
        views : {
            "content@app" : {
                controller : 'PurchaseQuoteSelAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/purchaseQuote/purchaseQuoteAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/purchaseQuoteCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    
    .state('app.salesmarketing.pricing.purchaseQuoteApproveView', {
        url : '/purchaseQuote/approveView/:quotationNo',
        data : {
            title : 'Purchase Quote'
        },
        views : {
            "content@app" : {
                controller : 'PurchaseQuoteViewCtrl',
                templateUrl : 'views/salesmarketing/pricing/purchaseQuote/purchaseQuoteApproveView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/purchaseQuoteCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    
    //stack casting and usage
     .state('app.salesmarketing.pricing.stackcost', {
        url : '/stackcost/list',
        data : {
            title : 'STACK COST'
        },
        views : {
            "content@app" : {
                controller : 'stackcostCtrl',
                templateUrl : 'views/salesmarketing/pricing/stackcost/stackcostList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/stackcostCtrl.js' ]);
                    } ]
                }
            }
        }
    })

        //stack casting and usage
     .state('app.salesmarketing.pricing.stackusage', {
        url : '/stackusage/list',
        data : {
            title : 'STACK USAGE / FICY'
        },
        views : {
            "content@app" : {
                controller : 'stackusageCtrl',
                templateUrl : 'views/salesmarketing/pricing/stackusage/stackusageList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/stackusageCtrl.js' ]);
                    } ]
                }
            }
        }
    })

     .state('app.salesmarketing.pricing.stackusageCA', {
        url : '/stackusageca/cr',
        data : {
            title : 'Stack Usage CA'
        }, params : {
            stackUsageIdsp : null,
            stackCAMtdsp : null,
        },
        views : {
            "content@app" : {
                controller : 'stackusageCaCrCtrl',
                templateUrl : 'views/salesmarketing/pricing/stackUsageCa/stackUsageCaCorrection',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/stackUsageCa/stackUsageCaCr.js' ]);
                    } ]
                }
            }
        }
    })
    
    //stack casting and usage
    .state('app.salesmarketing.deadfreight.deadFreightQuotation', {
        url : '/deadFreightQuotation/list',
        data : {
            title : 'Dead Freight Quotation'
        },
        views : {
            "content@app" : {
                controller : 'DeadFreightQuotationListCtrl',
                templateUrl : 'views/salesmarketing/pricing/deadFreightQuotation/deadFreightQuotationList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/deadFreightQuotationCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.deadfreight.deadFreightQuotationAdd', {
        url : '/deadFreightQuotation/add',
        data : {
            title : 'Dead Freight Quotation'
        },
        views : {
            "content@app" : {
                controller : 'DeadFreightQuotationAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/deadFreightQuotation/deadFreightQuotationAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/deadFreightQuotationCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.deadfreight.deadFreightQuotationview', {
        url : '/deadFreightQuotation/view/:quotationNo',
        data : {
            title : 'Dead Freight Quotation'
        },
        views : {
            "content@app" : {
                controller : 'DeadFreightQuotationViewCtrl',
                templateUrl : 'views/salesmarketing/pricing/deadFreightQuotation/deadFreightQuotationView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/deadFreightQuotationCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.salesmarketing.deadfreight.deadFreightQuotationedit', {
        url : '/deadFreightQuotation/edit/:quotationNo',
        data : {
            title : 'Dead Freight Quotation'
        },
        views : {
            "content@app" : {
                controller : 'DeadFreightQuotationAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/deadFreightQuotation/deadFreightQuotationAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/deadFreightQuotationCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    .state('app.salesmarketing.deadfreight.deadFreightQuotationcopy', {
        url : '/deadFreightQuotation/copy/:quotationNo',
        data : {
            title : 'Dead Freight Quotation'
        },
        views : {
            "content@app" : {
                controller : 'DeadFreightQuotationCopyCtrl',
                templateUrl : 'views/salesmarketing/pricing/deadFreightQuotation/deadFreightQuotationCopy',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/deadFreightQuotationCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.pricing.transquotation', {
        url : '/transhQuotList/list',
        data : {
            title : 'Transhipment Quotation'
        },
        views : {
            "content@app" : {
                controller : 'TransQuotListCtrl',
                templateUrl : 'views/salesmarketing/pricing/transhipmentQuotationList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/TransQuotListCtrl.js' ]);
                    } ]
                }
            }
        }
    })


    .state('app.salesmarketing.pricing.addtransquotation', {
        url : '/transhQuotList/add',
        data : {
            title : 'Transhipment Quotation'
        },
        views : {
            "content@app" : {
                controller : 'TransQuotAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/transhipmentQuotationadd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/TransQuotAddNewCtrl.js' ]);
                    } ]

                }
            }
        }
    })
    
    .state('app.salesmarketing.pricing.addtransquotationIso', {
        url : '/transhQuotList/addiso',
        data : {
            title : 'Transhipment Quotation'
        },
        views : {
            "content@app" : {
                controller : 'TransQuotAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/transhipmentQuotationaddIso',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/TransQuotAddNewIsoCtrl.js' ]);
                    } ]

                }
            }
        }
    })

    .state('app.salesmarketing.pricing.viewtransquotation', {
        url : '/transhQuotList/view/:quotation',
        data : {
            title : 'Transhipment Quotation'
        },
        views : {
            "content@app" : {
                controller : 'TransQuotViewCtrl',
                templateUrl : 'views/salesmarketing/pricing/transhipmentQuotationView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/TransQuotViewCtrl.js' ]);
                    } ]

                }
            }
        }
    })

    .state('app.salesmarketing.pricing.edittransquotation', {
        url : '/transhQuotList/edit/:quotationId',
        data : {
            title : 'Transhipment Quotation'
        },
        views : {
            "content@app" : {
                controller : 'TransQuotAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/transhipmentQuotationadd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/TransQuotAddNewCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    /** ***** Rate Control Starts ******** */
    .state('app.salesmarketing.pricing.ratecontrol', {
        abstract : true,
        data : {
            title : 'Rate Control'
        }
    })

    .state('app.salesmarketing.pricing.ratecontrol.ratecontrolList', {
        url : '/rateControlList/list',
        data : {
            title : 'Rate Control List'
        },
        views : {
            "content@app" : {
                controller : 'rateControlListCtrl',
                templateUrl : 'views/salesmarketing/pricing/rateControlList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/rateControlListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.pricing.ratecontrol.rateControlAdd', {
        url : '/rateControlList/rateControlAdd',
        data : {
            title : 'Rate Control Add'
        },
        views : {
            "content@app" : {
                controller : 'rateControlAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/rateControlAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/rateControlAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.pricing.ratecontrol.ratecontrolEdit', {

        url : '/rateControlList/rateControladd/edit/:rateControlCode',
        data : {
            title : 'Rate Control Edit'
        },
        views : {
            "content@app" : {
                controller : 'rateControlEditCtrl',
                templateUrl : 'views/salesmarketing/pricing/rateControlAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/rateControlAddCtrl.js' ])
                    } ]
                }
            }
        }
    })

    /** ***** Rate Control Ends ******** */

    .state('app.salesmarketing.pricing.portTariff', {
        url : '/portTariffList/list',
        data : {
            title : 'Port Tariff'
        },
        views : {
            "content@app" : {
                controller : 'PortTariffListCtrl',
                templateUrl : 'views/salesmarketing/pricing/portTariffList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/PortTariffCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.salesmarketing.pricing.addportTariff', {
        url : '/portTariffList/add',
        data : {
            title : 'Port Tariff'
        },
        views : {
            "content@app" : {
                controller : 'PortTariffAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/portTariffAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/PortTariffCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.salesmarketing.pricing.editportTariff', {
        url : '/portTariffList/edit/:porttariffId',
        data : {
            title : 'Port Tariff'
        },
        views : {
            "content@app" : {
                controller : 'PortTariffEditCtrl',
                templateUrl : 'views/salesmarketing/pricing/portTariffAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/PortTariffCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.salesmarketing.pricing.viewportTariff', {
        url : '/portTariffList/view/:porttariffId',
        data : {
            title : 'Port Tariff'
        },
        views : {
            "content@app" : {
                controller : 'PortTariffEditCtrl',
                templateUrl : 'views/salesmarketing/pricing/portTariffViews',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/PortTariffCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.pricing.portTariffdetailstest', {
        url : '/portTariffDetails/test',
        data : {
            title : 'Port Tariff Details'
        },
        views : {
            "content@app" : {
                controller : 'PortTariffDetailTestCtrl',
                templateUrl : 'views/salesmarketing/pricing/portTariffDetailTest',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/portTariffDetailCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.salesmarketing.pricing.portTariffdetailstestold', {
        url : '/portTariffDetails/testold',
        data : {
            title : 'Port Tariff Details'
        },
        views : {
            "content@app" : {
                controller : 'PortTariffDetailTestOldCtrl',
                templateUrl : 'views/salesmarketing/pricing/portTariffDetailTest',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/portTariffDetailCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.salesmarketing.pricing.portTariffdetails', {
        url : '/portTariffDetails/add',
        data : {
            title : 'Port Tariff Details'
        },
        views : {
            "content@app" : {
                controller : 'PortTariffDetailAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/portTariffDetailAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/portTariffDetailCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.salesmarketing.pricing.portTariffdetailsList', {
        url : '/portTariffDetails/List',
        data : {
            title : 'Port Tariff Details'
        },
        views : {
            "content@app" : {
                controller : 'PortTariffDetailListCtrl',
                templateUrl : 'views/salesmarketing/pricing/portTariffDetailList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/portTariffDetailCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.salesmarketing.pricing.portTariffdetailsedit', {
        url : '/portTariffDetails/edit/:tariffcode',
        data : {
            title : 'Port Tariff Details'
        },
        views : {
            "content@app" : {
                controller : 'PortTariffDetailEditCtrl',
                templateUrl : 'views/salesmarketing/pricing/portTariffDetailAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/portTariffDetailCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.salesmarketing.pricing.mlowisequotationsearch', {
        url : '/mlowisequotation/search',
        data : {
            title : 'Mlo Wise Quotation'

        },
        views : {
            "content@app" : {
                controller : 'MloWiseQuotationSearchCtrl',
                templateUrl : 'views/salesmarketing/pricing/mloWiseQuotationSearch',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/mloWiseQuotationCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.salesmarketing.pricing.mlowisequotationview', {
        url : '/mlowisequotation/view',
        data : {
            title : 'Mlo Wise Quotation'

        },
        views : {
            "content@app" : {
                controller : 'MloWiseQuotationViewCtrl',
                templateUrl : 'views/salesmarketing/pricing/mloWiseQuotationView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/mloWiseQuotationCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    /*
     * Vessel Allocation Starts
     *
     */

    .state('app.salesmarketing.vesselallocation', {
        url : '/customerservicedepartment/vesselallocation',
        data : {
            title : 'Vessel Allocation List'
        },
        views : {
            "content@app" : {
                controller : 'vesselAllocationCtrl',
                templateUrl : 'views/salesmarketing/vesselallocation/vesselAllocationList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/vesselallocation/vesselAllocationCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.vesselallocationAdd', {
        url : '/customerservicedepartment/vesselAllocationAdd',
        data : {
            title : 'Vessel Allocation Add'
        },
        views : {
            "content@app" : {
                controller : 'vesselAllocationAddCtrl',
                templateUrl : 'views/salesmarketing/vesselallocation/vesselAllocationAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/vesselallocation/vesselAllocationAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.vesselallocationEdit', {

        url : '/customerservicedepartment/vesselAllocationadd/edit/:vesselUtilCode',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'vesselAllocationEditCtrl',
                templateUrl : 'views/salesmarketing/vesselallocation/vesselAllocationAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/vesselallocation/vesselAllocationAddCtrl.js' ])
                    } ]
                }
            }
        }
    })

    /* Vessel Allocation Ends */

    .state('app.salesmarketing.bookingrequest', {
        abstract : true,
        data : {
            title : 'Booking Request'
        }
    })

    .state('app.salesmarketing.bookingrequest.list', {
        url : '/booking/bookingrequest',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'bookinglistCtrl',
                templateUrl : 'views/salesmarketing/booking/bookingRequestList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/booking/bookingRequest.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.bookingrequest.add', {
        url : '/booking/bookingrequest/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'bookingAddCtrl',
                templateUrl : 'views/salesmarketing/booking/bookingRequestAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/booking/bookingRequestAdd.js' ]);
                    } ]

                }
            }
        }

    })


     .state('app.salesmarketing.bookingrequest.edit', {
        url : '/booking/bookingrequest/edit/:bookingReqId',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'bookingEditCtrl',
                templateUrl : 'views/salesmarketing/booking/bookingRequestAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/booking/bookingRequestAdd.js' ]);
                    } ]

                }
            }
        }

    })
    .state('app.salesmarketing.bookingrequest.view', {
        url : '/booking/bookingrequest/view/:bookingReqId',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'bookingViewCtrl',
                templateUrl : 'views/salesmarketing/booking/BookingRequestView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/booking/bookingRequestAdd.js' ]);
                    } ]

                }
            }
        }

    })
    
    .state('app.salesmarketing.bookingrequest.customerview', {
    url : '/booking/bookingrequest/customerview/:bookingReqId/:mloCode',
    data : {
        title : 'View Customer Booking'
    },
    views : {
        "content@app" : {
            controller : 'bookingViewCtrl',
            templateUrl : 'views/salesmarketing/booking/BookingRequestView',
            resolve : {
                deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                    return $ocLazyLoad.load([ 'js/app/salesmarketing/booking/bookingRequestAdd.js' ]);
                } ]
            }
        }
    }
})
    
    
    .state('app.salesmarketing.bookingrequest.viewbook', {
    url : '/booking/bookingrequest/view/:bookingReqId/:pol/:pod/:flag',
    data : { title : 'View' },
    views : {
        "content@app" : {
            controller : 'bookingViewCtrl',
            templateUrl : 'views/salesmarketing/booking/BookingRequestView',
            resolve : {
                deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                    return $ocLazyLoad.load([ 'js/app/salesmarketing/booking/bookingRequestAdd.js' ]);
                } ]
            }
        }
    }
})



        .state('app.salesmarketing.bookingrequest.editAdd', {
        url : '/booking/bookingrequest/editAdd',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'bookingEditAddCtrl',
                templateUrl : 'views/salesmarketing/booking/bookingRequestEdit',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/booking/bookingRequestAdd.js' ]);
                    } ]

                }
            }
        }

    })
        .state('app.salesmarketing.bookingrequest.delete', {
        url : '/booking/bookingrequest/delete',
        data : {
            title : 'Delete'
        },
        views : {
            "content@app" : {
                controller : 'bookingDeleteCtrl',
                templateUrl : 'views/salesmarketing/booking/bookingRequestDelete',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/booking/bookingRequestDelete.js' ]);
                    } ]

                }
            }
        }

    })

    // transhipment
    .state('app.salesmarketing.transhipmentbooking', {
        abstract : true,
        data : {
            title : 'Transhipment Booking Request'
        }
    })

    .state('app.salesmarketing.transhipmentbooking.list', {
        url : '/booking/transhipmentrequest',
        data : {
            title : ' Transhipment Booking Request List'
        },
        views : {
            "content@app" : {
                controller : 'translistCtrl',
                templateUrl : 'views/salesmarketing/booking/transhipmentRequestList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/booking/transhipmentRequest.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.transhipmentbooking.add', {
        url : '/booking/transhipmentrequest/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'transbookingAddCtrl',
                templateUrl : 'views/salesmarketing/booking/transhipmentRequestAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/booking/transhipmentRequestAdd.js' ]);
                    } ]

                }
            }
        }

    })

    .state('app.salesmarketing.transhipmentbooking.edit', {
        url : '/booking/transhipmentrequest/edit/:bookingReqId',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'transBookingEditCtrl',
                templateUrl : 'views/salesmarketing/booking/transhipmentRequestAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/booking/transhipmentBookingrequestCtrl.js' ]);
                    } ]

                }
            }
        }

    })

        .state('app.salesmarketing.transhipmentbooking.view', {
        url : '/booking/transhipmentrequest/view/:bookingReqId',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'TransbookingViewCtrl',
                templateUrl : 'views/salesmarketing/booking/TranshipmentRequestView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/booking/transhipmentRequestAdd.js' ]);
                    } ]

                }
            }
        }

    })


    .state('app.salesmarketing.transhipmentbooking.editAdd', {
        url : '/booking/transhipmentrequest/editAdd',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'transBookingEditAddCtrl',
                templateUrl : 'views/salesmarketing/booking/transhipmentRequestAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/booking/transhipmentRequestAdd.js' ]);
                    } ]

                }
            }
        }

    })

    // transhipment
    // booking summary

    .state('app.salesmarketing.bookingsummary', {
        abstract : true,
        data : {
            title : 'Booking Summary'
        }
    })

    .state('app.salesmarketing.bookingsummary.search', {
        url : '/booking/bookingsummary/search',
        data : {
            title : 'Booking Summary'
        },
        views : {
            "content@app" : {
                controller : 'bookingsummarySearchCtrl',
                templateUrl : 'views/salesmarketing/booking/bookingSummarySearch',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/booking/bookingSummary.js' ]);
                    } ]
                }
            }
        }
    }).state('app.salesmarketing.bookingsummary.view', {
        url : '/booking/bookingsummary/view',
        data : {
            title : 'Booking Summary View'
        },
        views : {
            "content@app" : {
                controller : 'bookingsummaryViewCtrl',
                templateUrl : 'views/salesmarketing/booking/bookingSummaryView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/booking/bookingSummary.js' ]);
                    } ]
                }
            }
        }
    })
    // End booking summary
        
  
    // Proforma booking summary Start

    .state('app.salesmarketing.proformabookingsummary', {
        abstract : true,
        data : {
            title : 'Proforma Invoice Request'
        }
    })

    .state('app.salesmarketing.proformabookingsummary.search', {
        url : '/booking/proformabookingsummary/search',
        data : {
            title : 'Proforma Invoice Request'
        },
        views : {
            "content@app" : {
                controller : 'bookingsummarySearchCtrl',
                templateUrl : 'views/salesmarketing/booking/proformaBookingSummarySearch',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/booking/proformaBookingSummary.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.proformabookingsummary.view', {
        url : '/booking/proformabookingsummary/view',
        data : {
            title : 'Proforma Invoice Request View'
        },
        views : {
            "content@app" : {
                controller : 'bookingsummaryViewCtrl',
                templateUrl : 'views/salesmarketing/booking/proformaBookingSummaryView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/booking/proformaBookingSummary.js' ]);
                    } ]
                }
            }
        }
    })
    
     .state('app.salesmarketing.proformabookingsummary.dfsearch', {
        url : '/booking/proformabookingsummary/dfsearch',
        data : {
            title : 'DF Proforma Invoice Request'
        },
        views : {
            "content@app" : {
                controller : 'dfbookingsummarySearchCtrl',
                templateUrl : 'views/salesmarketing/booking/dfproformaBookingSummarySearch',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/booking/dfproformaBookingSummary.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.proformabookingsummary.dfview', {
        url : '/booking/proformabookingsummary/dfview',
        data : {
            title : 'DF Proforma Invoice Request View'
        },
        views : {
            "content@app" : {
                controller : 'dfbookingsummaryViewCtrl',
                templateUrl : 'views/salesmarketing/booking/dfproformaBookingSummaryView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/booking/dfproformaBookingSummary.js' ]);
                    } ]
                }
            }
        }
    })
    
    // End Proforma booking summary 

    // Start transhipment summary

    .state('app.salesmarketing.transhipmentbookingsummary', {
        abstract : true,
        data : {
            title : 'Transhipment Booking Summary'
        }
    })

    .state('app.salesmarketing.transhipmentbookingsummary.search', {
        url : '/booking/transhipmentsummary/search',
        data : {
            title : ' Transhipment Booking Summary'
        },
        views : {
            "content@app" : {
                controller : 'transhipmentsummarySearchCtrl',
                templateUrl : 'views/salesmarketing/booking/transhipmentSummarySearch',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/booking/transhipmentSummary.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.transhipmentbookingsummary.view', {
        url : '/booking/transhipmentsummary/view',
        data : {
            title : ' Transhipment Booking Summary View'
        },
        views : {
            "content@app" : {
                controller : 'transhipmentsummaryViewCtrl',
                templateUrl : 'views/salesmarketing/booking/transhipmentSummaryView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/booking/transhipmentSummary.js' ]);
                    } ]
                }
            }
        }
    })

    // End Transhipment summary

    .state('app.salesmarketing.serviceallocation', {
        url : '/customerservice/serviceallocation',
        data : {
            title : 'Service Allocation'
        },
        views : {
            "content@app" : {
                controller : 'serviceAllocationCtrl',
                templateUrl : 'views/salesmarketing/serviceallocation/serviceallocationList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/serviceallocation/serviceallocationCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.salesmarketing.serviceallocation-Add', {
        url : '/customerservice/serviceallocation/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'serviceAllocationAddCtrl',
                templateUrl : 'views/salesmarketing/serviceallocation/serviceallocationAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/serviceallocation/serviceallocationAddCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.salesmarketing.serviceallocation-Edit', {
        url : '/customerservice/serviceallocation/edit',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'serviceAllocationAddCtrl',
                templateUrl : 'views/salesmarketing/serviceallocation/serviceallocationAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/serviceallocation/serviceallocationAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.customerservice', {
        abstract : true,
        data : {
            title : 'Sales - Customer Service Department'
        }
    })

    .state('app.customerservice.tdrmlo', {
        url : '/csd/tdrmlo',
        data : {
            title : 'TDR-MLO'
        },
        views : {
            "content@app" : {
                controller : 'tdrMloCtrl',
                templateUrl : 'views/salesmarketing/csd/tdrMlo',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/csd/tdr-mlo/tdrMloCtrl.js' ]);
                    } ]

                }
            }
        }

    })
    
    
    .state('app.customerservice.tdrmlo.view', {
        url : '/csd/tdrmlo/:vessel/:voyage/:pol/:port/',
        data : {
            title : 'TDR-MLO-View'
        },
        views : {
            "content@app" : {
                controller : 'tdrMloViewCtrl',
                templateUrl : 'views/salesmarketing/csd/tdrMloView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/csd/tdr-mlo/tdrMloCtrl.js' ]);
                    } ]
                }
            }
        }
    })

   
    .state('app.salesmarketing.pricing.averagerate', {
        url : '/averagerate/list',
        data : {
            title : 'Average Rate Master'
        },
        views : {
            "content@app" : {
                controller : 'averagerateCtrl',
                templateUrl : 'views/salesmarketing/pricing/averagerate/averageRateList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/averagerate/averagerateCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.pricing.averagerate-add', {
        url : '/pricing/averagerate/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'averagerateAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/averagerate/averageRateAddPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/averagerate/averagerateAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.pricing.averagerate-edit', {
        url : '/pricing/averagerate/edit',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'averagerateEditCtrl',
                templateUrl : 'views/salesmarketing/pricing/averagerate/averageRateAddPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/averagerate/averagerateEditCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    /* Code added for Cutomer rate request form */

    .state('app.salesmarketing.pricing.custRateRequest', {
        url : '/customerRateRequest/list',
        data : {
            title : 'Customer Rate Request'
        },
        views : {
            "content@app" : {
                controller : 'customerRateReqListCtrl',
                templateUrl : 'views/salesmarketing/pricing/customerRateRequest/customerRateRequestList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/customerRateRequest/customerRateRequestCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.pricing.custRateRequest-add', {
        url : '/customerRateRequest/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'customerRateReqAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/customerRateRequest/customerRateRequestAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/customerRateRequest/customerRateRequestCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.pricing.custRateRequest-custAdd', {
        url : '/customerRateRequest/custAdd',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'customerRateReqCustAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/customerRateRequest/customerRateRequestCustAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/customerRateRequest/customerRateRequestCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.pricing.custRateRequest-edit', {
        url : '/customerRateRequest/edit/:quotationNo',
        data : {
            title : 'Customer Rate Request'
        },
        views : {
            "content@app" : {
                controller : 'customerRateReqCustAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/customerRateRequest/customerRateRequestCustAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/customerRateRequest/customerRateRequestCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.pricing.custRateRequest-view', {
        url : '/customerRateRequest/view/:quotationNo',
        data : {
            title : 'Customer Rate Request'
        },
        views : {
            "content@app" : {
                controller : 'customerRateReqViewCtrl',
                templateUrl : 'views/salesmarketing/pricing/customerRateRequest/customerRateRequestView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/customerRateRequest/customerRateRequestCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.pricing.custRateRequest-resView', {
        url : '/customerRateRequest/resView/:quotationNo',
        data : {
            title : 'Customer Rate Request'
        },
        views : {
            "content@app" : {
                controller : 'customerResposeViewCtrl',
                templateUrl : 'views/salesmarketing/pricing/customerRateRequest/customerRateRequestView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/customerRateRequest/customerRateRequestCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.pricing.custRateRequest-addQuotation', {
        url : '/customerRateRequest/addQuotation/:quotationNo',
        data : {
            title : 'Customer Rate Request'
        },
        views : {
            "content@app" : {
                controller : 'customerQuotationAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/customerRateRequest/customerRateRequestAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/customerRateRequest/customerRateRequestCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
 .state('app.salesmarketing.pricing.custRateRequest-bulkmodify', {
        url : '/customerRateRequest/bulkmodify',
        data : {
            title : 'Customer Rate Request Modify'
        },
        views : {
            "content@app" : {
                controller : 'customerRateReqBulkModifyCtrl',
                templateUrl : 'views/salesmarketing/pricing/customerRateRequest/customerRateRequestModify',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/customerRateRequest/customerRateRequestCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
  .state('app.salesmarketing.emailBankService', {
        url : '/customerservicedepartment/emailBankService',
        data : {
            title : 'Email Bank Service'
        },
        views : {
            "content@app" : {
                controller : 'emailBankServiceCtrl',
                templateUrl : 'views/salesmarketing/emailBank/emailBankService',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/emailBank/emailBankServiceCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.emailBankService-add', {
        url : '/customerservicedepartment/emailBankService/add',
        data : {
            title : 'Email Bank Service'
        },
        views : {
            "content@app" : {
                controller : 'emailBankServiceAddCtrl',
                templateUrl : 'views/salesmarketing/emailBank/emailBankServiceAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/emailBank/emailBankServiceAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.customerEmails', {
        abstract : true,
        data : {
            title : 'Customer Service Department'
        }
    })
    

    .state('app.salesmarketing.customerEmails.list', {
        url : '/customerservicedepartment/customerEmails',
        data : {
            title : 'Customer Emails'
        },
        views : {
            "content@app" : {
                controller : 'customerEmailsCtrl',
                templateUrl : 'views/salesmarketing/customerEmails/customerEmailsList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/customerEmails/customerEmailsCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    .state('app.salesmarketing.customerEmails-edit', {
        url : '/customerservicedepartment/customerEmails/edit',
        data : {
            title : 'Edit Customer Emails'
        },
        views : {
            "content@app" : {
                controller : 'customerEmailsEditCtrl',
                templateUrl : 'views/salesmarketing/customerEmails/customerEmailEdit',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/customerEmails/customerEmailsCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.agentDirectory', {
        abstract : true,
        data : {
            title : 'Customer Service Department'
        }
    })
    

    .state('app.salesmarketing.agentDirectory.list', {
        url : '/customerservicedepartment/agentDirectory',
        data : {
            title : 'Agent Directory'
        },
        views : {
            "content@app" : {
                controller : 'agentDirectoryCtrl',
                templateUrl : 'views/salesmarketing/agentDirectory/agentDirectoryList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/agentDirectory/agentDirectoryCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
        .state('app.salesmarketing.agentDirectory-edit', {
        url : '/customerservicedepartment/agentDirectory/edit',
        data : {
            title : 'Edit Agent Directory'
        },
        views : {
            "content@app" : {
                controller : 'agentDirectoryEditCtrl',
                templateUrl : 'views/salesmarketing/agentDirectory/agentDirectoryEdit',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/agentDirectory/agentDirectoryCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    //-----------------

    .state('app.edi.invoiceEdi', {
        url : '/EDI/invoiceEdi',
        data : {
            title : 'EDI'
        },
        views : {
            "content@app" : {
                controller : 'InvoiceEDICtrl',
                templateUrl : 'views/edi/InvoiceEdi',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/ediTemplate.js' ]);
                    } ]
                }
            }
        }
    })

    
    
     .state('app.edi.coprarEdi', {
        url : '/EDI/coprarEdi',
        data : {
            title : 'CoprarEDI'
        },
        views : {
            "content@app" : {
                controller : 'CopraEDICtrl',
                templateUrl : 'views/edi/coprarEdi',
                 resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/coprarTemplate.js' ]);
                       
                    } ]
                }
            }
        }
    })
    
    .state('app.edi.bapliefile', {
        url : '/EDI/bapliefile',
        data : {
            title : 'BAPLIE'
        },
        views : {
            "content@app" : {
                controller : 'baplieCtrl',
                templateUrl : 'views/edi/bapliefileupload',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/ediTemplate.js' ]);
                    } ]
                }
            }
        }
    })

      .state('app.salesmarketing.shiftBooking', {
        url : '/booking/shiftBooking',
        data : {
            title : 'Customer Service Department Shift Booking List'
        },
        views : {
            "content@app" : {
                controller : 'shiftBookingCtrl',
                templateUrl : 'views/salesmarketing/shiftBooking/shiftBooking',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/shiftBooking/shiftBooking.js' ]);
                    } ]
                }
            }
        }
    })

      .state('app.salesmarketing.shiftBookingArrDpt', {
        url : '/booking/shiftBookingWOArrDptReport',
        data : {
            title : 'Shift Booking w/o Arr/Dpt Report'
        },
        views : {
            "content@app" : {
                controller : 'shiftBookingCtrl',
                templateUrl : 'views/salesmarketing/shiftBooking/shiftBookingwoArrDpt',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/shiftBooking/shiftBookingwoArrDpt.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.report.vesselwiseAudreport', {
        url : '/reports/vesselWiseAuditorsReportSearch',
        data : {
            title : 'Vessel Wise Auditors Report'
        },
        views : {
            "content@app" : {
                controller : 'vesselWiseAuditorsReportSearchCtrl',
                templateUrl : 'views/reports/sales/vesselWiseAuditorsReportSearch',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/vesselWiseAuditorsReportCtrl.js' ]);
                    } ]

                }
            }
        }
    })

       .state('app.salesmarketing.report.vesselwiseAudreportresult', {
        url : '/reports/vesselWiseAuditorsReport',
        data : {
            title : 'Vessel Wise Auditors Report'
        },
        views : {
            "content@app" : {
                controller : 'vesselWiseAuditorsReportSubmitCtrl',
                templateUrl : 'views/reports/sales/vesselWiseAuditorsReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/vesselWiseAuditorsReportCtrl.js' ]);
                    } ]

                }
            }
        }
    })
      .state('app.salesmarketing.report.vesselwiseAudreportInvoiceresult', {
        url : '/reports/vesselWiseAuditorsInvoiceReport',
        data : {
            title : 'Vessel Wise Auditors Report'
        },
        views : {
            "content@app" : {
                controller : 'vesselWiseAuditorsReportInvoiceCtrl',
                templateUrl : 'views/reports/sales/vesselWiseAuditorsReportInvoice',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/vesselWiseAuditorsReportCtrl.js' ]);
                    } ]

                }
            }
        }
    })
         .state('app.edi.bapliefilecompare', {
        url : '/EDI/fileCompare',
        data : {
            title : 'BAPLIE & DPA COMPARE'
        },
        views : {
            "content@app" : {
                controller : 'bapliecompCtrl',
                templateUrl : 'views/edi/bapliefileCompare',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/ediTemplate.js' ]);
                    } ]
                }
            }
        }
    })


    .state('app.salesmarketing.pricing.chargeType', {
        url : '/chargeType/list',
        data : {
            title : 'Charge Type Master'
        },
        views : {
            "content@app" : {
                controller : 'chargeTypeListCtrl',
                templateUrl : 'views/salesmarketing/pricing/chargetype/chargeTypeMasterList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/chargeTypeMaster.js' ]);
                    } ]
                }
            }
        }
    })


        .state('app.salesmarketing.pricing.chargeTypeadd', {
        url : '/chargeType/add',
        data : {
            title : 'Charge Type Master'
        },
        views : {
            "content@app" : {
                controller : 'chargeTypeAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/chargetype/chargeTypeMasterAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/chargeTypeMaster.js' ]);
                    } ]
                }
            }
        }
    })


        .state('app.salesmarketing.pricing.chargeTypeedit', {
        url : '/chargeType/add/:chargeTypeId',
        data : {
            title : 'Charge Type Master'
        },
        views : {
            "content@app" : {
                controller : 'chargeTypeAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/chargetype/chargeTypeMasterAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/chargeTypeMaster.js' ]);
                    } ]
                }
            }
        }
    })



        .state('app.salesmarketing.pricing.chargeTypeview', {
        url : '/chargeType/view/:chargeTypeId',
        data : {
            title : 'Charge Type Master'
        },
        views : {
            "content@app" : {
                controller : 'chargeTypeViewCtrl',
                templateUrl : 'views/salesmarketing/pricing/chargetype/chargeTypeMasterview',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/chargeTypeMaster.js' ]);
                    } ]
                }
            }
        }
    })

        .state('app.salesmarketing.pricing.copytransquotation', {
        url : '/transhQuotList/copy/:quotationId',
        data : {
            title : 'Transhipment Quotation'
        },
        views : {
            "content@app" : {
                controller : 'TransQuotCopyCtrl',
                templateUrl : 'views/salesmarketing/pricing/transhipmentQuotationCopy',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/TransQuotAddNewCtrl.js' ]);
                    } ]

                }
            }
        }
    })

    .state('app.salesmarketing.pricing.quotationcopy', {
        url : '/quotation/copy/:quotationNo',
        data : {
            title : 'Quotation'
        },
        views : {
            "content@app" : {
                controller : 'QuotationCopyCtrl',
                templateUrl : 'views/salesmarketing/pricing/quotation/quotationCopy',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/quotationCtrl.js' ]);
                    } ]
                }
            }
        }
    })
 .state('app.salesmarketing.pricing.bulkmodify', {
        url : '/quotation/bulkmodify',
        data : {
            title : 'Quotation'
        },
        views : {
            "content@app" : {
                controller : 'QuotationBulkModifyCtrl',
                templateUrl : 'views/salesmarketing/pricing/quotation/quotationModify',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/quotationCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.provbookingrequest', {
        abstract : true,
        data : {
            title : 'Provisional Booking Request'
        }
    })
     .state('app.salesmarketing.provbookingrequest.list', {
        url : '/provbooking/provbookingrequest',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'provbookinglistCtrl',
                templateUrl : 'views/salesmarketing/provbooking/provbookingRequestList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/provbooking/provbookingRequest.js' ]);
                    } ]
                }
            }
        }
    })
    .state('app.salesmarketing.provbookingrequest.add', {
        url : '/provbooking/provbookingrequest/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'provbookingAddCtrl',
                templateUrl : 'views/salesmarketing/provbooking/provBookingAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/provbooking/provbookingRequestAdd.js' ]);
                    } ]
                }
            }
        }
    })
    .state('app.salesmarketing.pricing.purchaseQuotecopy', {
        url : '/purchaseQuote/copy/:quotationNo',
        data : {
            title : 'Purchase Quote'
        },
        views : {
            "content@app" : {
                controller : 'PurchaseQuoteCopyCtrl',
                templateUrl : 'views/salesmarketing/pricing/purchaseQuote/purchaseQuoteCopy',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/purchaseQuoteCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    /*.state('app.salesmarketing.provbookingrequest.edit', {
        url : '/provbooking/provbookingrequest/edit',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'provbookingAddCtrl',
                templateUrl : 'views/salesmarketing/provbooking/provbookingAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/provbooking/provbookingRequestAdd.js' ]);
                    } ]
                }
            }
        }
    })*/


    .state('app.salesmarketing.pricing.bulktransquotation', {
       url : '/transhQuotList/bulkmodify',
       data : {
           title : 'Transhipment Quotation'
       },
       views : {
           "content@app" : {
               controller : 'TransQuotbulkmodifyCtrl',
               templateUrl : 'views/salesmarketing/pricing/transhipmentQuotationBulkmod',
               resolve : {

                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/TransQuotAddNewCtrl.js' ]);
                   } ]

               }
           }
       }
   })

     .state('app.salesmarketing.transhipmentbooking.delete', {
        url : '/booking/transhipmentrequest/delete',
        data : {
            title : 'Delete T/S Assigned Voyage'
        },
        params : {

            voyage : null,
            vessel : null
        },
        views : {
            "content@app" : {
                controller : 'transassignvoyageCtrl',
                templateUrl : 'views/salesmarketing/booking/transhipmentRequestDelete',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/booking/transhipmentRequest.js' ]);
                    } ]
                }
            }
        }
    })

 .state('app.salesmarketing.report.ratematrixreport', {
        url : '/reports/ratematrixreport',
        data : {
            title : 'Rate Matrix Report'
        },
        views : {
            "content@app" : {
                controller : 'ratematrixctrl',
                templateUrl : 'views/reports/sales/rateMatrixReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/rateMatrixReport.js' ]);
                    } ]

                }
            }
        }
    })
    .state('app.salesmarketing.pricing.quotationFmview', {
        url : '/quotation/FmQuoteview/:quotationNo',
        data : {
            title : 'Quotation'
        },
        views : {
            "content@app" : {
                controller : 'QuotationViewCtrl',
                templateUrl : 'views/salesmarketing/pricing/quotation/FreightManifestquotationView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/quotationCtrl.js' ]);
                    } ]
                }
            }
        }
    })
     .state('app.edi.tsdatafromagent', {
        url : '/EDI/tsdataagencies',
        data : {
            title : 'T/S Data from Agencies'
        },
        views : {
            "content@app" : {
                controller : 'tsslotMessageCtrl',
                templateUrl : 'views/operations/report/uploadfile',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/loading/tsslotMessageCtrl.js' ]);
                    } ]
                }
            }
        }
    })

     .state('app.salesmarketing.report.pricingreport', {
        url : '/reports/pricingreport',
        data : {
            title : 'Pricing Report'
        },
        views : {
            "content@app" : {
                controller : 'pricingreportCtrl',
                templateUrl : 'views/reports/sales/pricingreport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/pricingreport.js' ]);
                    } ]

                }
            }
        }
    })

	//Include the report based on Sujatha request
     .state('app.salesmarketing.report.loadUnitReport', {
        url : '/reports/loadUnitReport',
        data : {
            title : 'Loading Unit Reports'
        },
        views : {
            "content@app" : {
                controller : 'loadingUnitReportCtrl',
                templateUrl : 'views/reports/sales/loadingUnitReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/loadingUnitReport.js' ]);
                    } ]

                }
            }
        }
    })

      .state('app.salesmarketing.report.rateComparison', {
        url : '/reports/rateComparison',
        data : {
            title : 'RATE COMPARISON'
        },
        views : {
            "content@app" : {
                controller : 'rateComparisonCtrl',
                templateUrl : 'views/reports/sales/rateComparison',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/pricingreport.js' ]);
                    } ]

                }
            }
        }
    })
    
     .state('app.salesmarketing.report.loadingAvgReport', {
        url : '/reports/loadingAvgReport',
        data : {
            title : 'Loading AVG Report'
        },
        views : {
            "content@app" : {
                controller : 'loadingAvgReportCtrl',
                templateUrl : 'views/reports/sales/loadingAvgReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/loadingAvgReport.js' ]);
                    } ]

                }
            }
        }
    })
    
    .state('app.salesmarketing.report.averageRate', {
        url : '/reports/averageRate',
        data : {
            title : 'Average Rate'
        },
        views : {
            "content@app" : {
                controller : 'averageRateCtrl',
                templateUrl : 'views/reports/sales/averageRate',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/averageRate.js' ]);
                    } ]

                }
            }
        }
    })
    
    /*.state('app.salesmarketing.report.averageRevenue', {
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
    })*/
    
         .state('app.salesmarketing.report.dfreport', {
        url : '/reports/dfreport',
        data : {
            title : 'DF Report'
        },
        views : {
            "content@app" : {
                controller : 'dfreportCtrl',
                templateUrl : 'views/reports/sales/dfreport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/dfreport.js' ]);
                    } ]

                }
            }
        }
    })
    
      .state('app.salesmarketing.pricing.stackusageedit', {
        url : '/stackusage/add',
        data : {
            title : 'STACK USAGE'
        },
        views : {
            "content@app" : {
                controller : 'stackusageaddCtrl',
                templateUrl : 'views/salesmarketing/pricing/stackusage/stackusageAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/stackusageCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    .state('app.salesmarketing.pricing.stackusageadd', {
        url : '/stackusage/edit/:stackusageId',
        data : {
            title : 'STACK USAGE'
        },
        views : {
            "content@app" : {
                controller : 'stackusageaddCtrl',
                templateUrl : 'views/salesmarketing/pricing/stackusage/stackusageAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/stackusageCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    
      .state('app.salesmarketing.pricing.stackcostedit', {
        url : '/stackcost/add',
        data : {
            title : 'STACK COST'
        },
        views : {
            "content@app" : {
                controller : 'stackcostaddCtrl',
                templateUrl : 'views/salesmarketing/pricing/stackcost/stackcostAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/stackcostCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    .state('app.salesmarketing.pricing.stackcostadd', {
        url : '/stackcost/edit/:stackcostId',
        data : {
            title : 'STACK COST'
        },
        views : {
            "content@app" : {
                controller : 'stackcostaddCtrl',
                templateUrl : 'views/salesmarketing/pricing/stackcost/stackcostAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/stackcostCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    
      .state('app.salesmarketing.customerEmails.bookingreport', {
        url : '/customerservicedepartment/slotBalanceReport',
        data : {
            title :'Slot Balance Report'
        },
        views : {
            "content@app" : {
                controller : 'bookingReportCtrl',
                templateUrl : 'views/salesmarketing/booking/BookingReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/booking/bookingReport.js' ]);
                    } ]
                }
            }
        }
    })
    
     
    
        //stack casting and usage
     .state('app.salesmarketing.pricing.stackclose', {
        url : '/stackclose/list',
        data : {
            title : 'STACK CLOSE'
        },
        views : {
            "content@app" : {
                controller : 'stackcloseCtrl',
                templateUrl : 'views/salesmarketing/pricing/stackusage/StackClose',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/stackusageCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
     .state('app.salesmarketing.pricing.tscustRateRequest', {
        url : '/tscustRateRequest/list',
        data : {
            title : 'T/S Customer Rate Req'
        },
        views : {
            "content@app" : {
                controller : 'TransCRRListCtrl',
                templateUrl : 'views/salesmarketing/pricing/transcustomerRateRequest/transcustomerRateRequestList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/customerRateRequest/transcustomerRateRequestCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
     .state('app.salesmarketing.pricing.tscustRateRequestAdd', {
        url : '/tscustRateRequest/add',
        data : {
            title : 'T/S Customer Rate Req'
        },
        views : {
            "content@app" : {
                controller : 'TransCRRAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/transcustomerRateRequest/transcustomerRateRequestAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/customerRateRequest/transcustomerRateRequestCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.pricing.tscustRateRequestAddIso', {
        url : '/tscustRateRequest/addiso',
        data : {
            title : 'T/S Customer Rate Req ISO'
        },
        views : {
            "content@app" : {
                controller : 'TransCRRAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/transcustomerRateRequest/transcustomerRateRequestAddIso',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/customerRateRequest/transcustomerRateRequestIsoCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
      .state('app.salesmarketing.pricing.tscustRateRequestEdit', {
        url : '/tscustRateRequest/edit/:quotationId',
        data : {
            title : 'T/S Customer Rate Req'
        },
        views : {
            "content@app" : {
                controller : 'TransCRRAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/transcustomerRateRequest/transcustomerRateRequestAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/customerRateRequest/transcustomerRateRequestCtrl.js' ]);
                    } ]
                }
            }
        }
    })
       .state('app.salesmarketing.pricing.tscustRateRequestView', {
        url : '/tscustRateRequest/view/:quotation',
        data : {
            title : 'T/S Customer Rate Req'
        },
        views : {
            "content@app" : {
                controller : 'TransCRRViewCtrl',
                templateUrl : 'views/salesmarketing/pricing/transcustomerRateRequest/transcustomerRateRequestView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/customerRateRequest/transcustomerRateRequestCtrl.js' ]);
                    } ]
                }
            }
        }
    })
   .state('app.salesmarketing.pricing.tscustRateRequestRes', {
        url : '/tscustRateRequest/viewres/:quotation',
        data : {
            title : 'T/S Customer Rate Req'
        },
        views : {
            "content@app" : {
                controller : 'transCRRResposeViewCtrl',
                templateUrl : 'views/salesmarketing/pricing/transcustomerRateRequest/transcustomerRateRequestView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/customerRateRequest/transcustomerRateRequestCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
      .state('app.salesmarketing.pricing.tscustRateRequestResQuotation', {
        url : '/transCustrateReq/addQuotation/:quotationId',
        data : {
            title : 'T/S Customer Rate Req'
        },
        views : {
            "content@app" : {
                controller : 'TransCRRQuotationCtrl',
                templateUrl : 'views/salesmarketing/pricing/transcustomerRateRequest/transcustomerRateRequestQuotation.jsp',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/customerRateRequest/transcustomerRateRequestCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    //CRR Bulk Modify
       .state('app.salesmarketing.pricing.custRateReqBulkModi', {
        url : '/customerRateRequest/bulkmodified',
        data : {
            title : 'Customer Rate Req Bulk Modify'
        },
        views : {
            "content@app" : {
                controller : 'customerRateReqBulkModifyCtrl',
                templateUrl : 'views/salesmarketing/pricing/customerRateRequest/crrBulkmod',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/customerRateRequest/customerRateRequestCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    //T/S CRR Bulk Modify
    .state('app.salesmarketing.pricing.tscustRateRequestBulkModi', {
     url : '/tscustRateRequest/bulkmodified',
     data : {
         title : 'T/S Customer Rate Req Bulk Modify'
     },
     views : {
         "content@app" : {
             controller : 'transcustomerRateReqBulkModifyCtrl',
             templateUrl : 'views/salesmarketing/pricing/transcustomerRateRequest/transcustomerRateRequestBulkmod',
             resolve : {
                 deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                     return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/customerRateRequest/transcustomerRateRequestCtrl.js' ]);
                 } ]
             }
         } 
     }
 })
    .state('app.salesmarketing.pricing.quotToPur', {
        url : '/purchaseQuote/quottopur/:quotationNo',
        data : {
            title : 'Purchase Quote'
        },
        views : {
            "content@app" : {
                controller : 'PurchaseQuoteconvertCtrl',
                templateUrl : 'views/salesmarketing/pricing/purchaseQuote/purchaseQuoteAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/purchaseQuoteCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
        .state('app.salesmarketing.pricing.stackcostcopy', {
        url : '/stackcost/copy/:stackcostId',
        data : {
            title : 'STACK COST'
        },
        views : {
            "content@app" : {
                controller : 'stackcostcopyCtrl',
                templateUrl : 'views/salesmarketing/pricing/stackcost/stackcostCopy',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/stackcostCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.pricing.mlowiseTransquotview', {
        url : '/mlowiseTransquot/view',
        data : {
            title : 'Mlo Wise T/S Quotation'

        },
        views : {
            "content@app" : {
                controller : 'MloWiseTransQuotViewCtrl',
                templateUrl : 'views/salesmarketing/pricing/mloWiseTransQuotationView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/mloWiseQuotationCtrl.js' ]);
                    } ]
                }
            }
        }
    })
        .state('app.salesmarketing.pricing.checkrate', {
        url : '/checkrate/list',
        data : {
            title : 'Check Rate'
        },
        views : {
            "content@app" : {
                controller : 'RateCheckListCtrl',
                templateUrl : 'views/salesmarketing/pricing/quotation/rateCheck',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/rateCheckCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    .state('app.salesmarketing.report.jvtariffreport', {
        url : '/reports/jvtariffreport',
        data : {
            title : 'JV Tariff Report'
        },
        views : {
            "content@app" : {
                controller : 'jvTariffreportCtrl',
                templateUrl : 'views/reports/sales/jvTariffReport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/jvTariffReport.js' ]);
                    } ]

                }
            }
        }
    })
    
    //tender/contract calendar
     .state('app.salesmarketing.pricing.tendercalendar', {
//            abstract : true,
         data : {
             title : 'T/C Calendar '
         }
          
        })
    .state('app.salesmarketing.pricing.tendercalendar.tendercalendarList', {
        url : '/pricing/tendercalendar/tendercalendarList',
        data : {
            title : '  List'
        },
        views : {
            "content@app" : {
                controller : 'tenderListCtrl',
                templateUrl : 'views/salesmarketing/pricing/tendercalendar/tendercalendarList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/tendercalendar/tendercalendarListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.pricing.tendercalendar.tendercalendarAdd', {
        url : '/pricing/tendercalendar/tendercalendarAdd',
        data : {
            title : ' Add'
        },
        views : {
            "content@app" : {
                controller : 'tenderAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/tendercalendar/tendercalendarAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/tendercalendar/tenderCalendarAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
   .state('app.salesmarketing.pricing.tendercalendar.tendercalendarEdit', {

        url : '/pricing/tendercalendar/tendercalendarEdit/:tenderCalendarId',
        data : {
            title : ' Edit'
        },
        views : {
            "content@app" : {
                controller : 'tenderEditCtrl',
                templateUrl : 'views/salesmarketing/pricing/tendercalendar/tendercalendarAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/tendercalendar/tenderCalendarAddCtrl.js' ])
                    } ]
                }
            }
        }
    })  
    .state(
            'app.salesmarketing.pricing.tendercalendar.tendercalendarView',
            {
                url : '/pricing/tendercalendar/tendercalendarView/:tenderCalendarId',
                data : {
                    title : 'T/C Calendar View'
                },
                views : {
                    "content@app" : {
                controller : 'tenderEditCtrl',
                templateUrl : 'views/salesmarketing/pricing/tendercalendar/tendercalendarView',
                resolve : {
                    deps : [
                            '$ocLazyLoad',
                            function($ocLazyLoad) {
                                return $ocLazyLoad
                                        .load(['js/app/salesmarketing/pricing/tendercalendar/tenderCalendarAddCtrl.js' ]);
                            } ]
                }
                    }
                }
            })
  .state('app.salesmarketing.pricing.ratecheckview', {
        url : '/ratecheck/view/:quotationNo',
        data : {
            title : 'Rate Check'
        },
        views : {
            "content@app" : {
                controller : 'QuotationViewCtrl',
                templateUrl : 'views/salesmarketing/pricing/quotation/rateCheckView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/quotationCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.pricing.viewtransratecheck', {
        url : '/transhratecheck/view/:quotation',
        data : {
            title : 'Rate Check'
        },
        views : {
            "content@app" : {
                controller : 'TransQuotViewCtrl',
                templateUrl : 'views/salesmarketing/pricing/quotation/tsrateCheckView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/TransQuotViewCtrl.js' ]);
                    } ]

                }
            }
        }
    })
.state('app.salesmarketing.pricing.ratecontrol.bulkmodify', {
        url : '/rateControlList/bulkmodify',
        data : {
            title : 'Rate Control'
        },
        views : {
            "content@app" : {
                controller : 'rateControlBulkModifyCtrl',
                templateUrl : 'views/salesmarketing/pricing/rateControlModify',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/rateControlListCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    
         .state('app.salesmarketing.pricing.custRateRequest-copy', {
        url : '/customerRateRequest/copy/:quotationNo',
        data : {
            title : 'Customer Rate Request'
        },
        views : {
            "content@app" : {
                controller : 'customerRateReqCustCopyCtrl',
                templateUrl : 'views/salesmarketing/pricing/customerRateRequest/customerRateRequestCustCopy',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/customerRateRequest/customerRateRequestCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
     .state('app.salesmarketing.pricing.tscustRateRequestCopy', {
        url : '/tscustRateRequest/copy/:quotationId',
        data : {
            title : 'T/S Customer Rate Req'
        },
        views : {
            "content@app" : {
                controller : 'TransCRRCopyCtrl',
                templateUrl : 'views/salesmarketing/pricing/transcustomerRateRequest/transcustomerRateRequestCopy',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/customerRateRequest/transcustomerRateRequestCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
      .state('app.salesmarketing.pricing.tradenotice', {
        url : '/tradenotice/list',
        data : {
            title : 'Trade Notice'
        },
        views : {
            "content@app" : {
                controller : 'tradeNoticectrl',
                templateUrl : 'views/salesmarketing/pricing/TradeNotice',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/tradenotice.js' ]); 
                    } ]
                }
            }
        }
    })
    
    
     .state('app.salesmarketing.pricing.tradenoticedraft', {
        url : '/tradenotice/draft',
        data : {
            title : 'Trade Notice Draft'
        },
        views : {
            "content@app" : {
                controller : 'tradeDraftctrl',
                templateUrl : 'views/salesmarketing/pricing/TradeNoticeDraft',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/tradenoticedraft.js' ]); 
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.pricing.tradenoticelist', {
        url : '/tradenotice/draftList',
        data : {
            title : 'Trade Notice Draft List'
        },
        views : {
            "content@app" : {
                controller : 'tradeNoticeDraftListctrl',
                templateUrl : 'views/salesmarketing/pricing/TradeNoticeList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/tradeNoticeList.js' ]); 
                    } ]
                }
            }
        }
    })
    
    
    .state('app.salesmarketing.pricing.quotratereqview', {
        url : '/quotratereqview/list',
        data : {
            title : 'Quotation & Rate Req View'
        },
        views : {
            "content@app" : {
                controller : 'allQuotationListCtrl',
                templateUrl : 'views/salesmarketing/pricing/allQutation/allQuotationList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/allQutation/allQuotationList.js' ]);
                    } ]
                }
            }
        }
    })
    
       .state('app.salesmarketing.pricing.quotratereqviewpage', {
        url : '/quotratereqview/view/:quotationNo',
        data : {
            title : 'Quotation & Rate Req View'
        },
        views : {
            "content@app" : {
                controller : 'allQuotationViewCtrl',
                templateUrl : 'views/salesmarketing/pricing/allQutation/allQuotationView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/allQutation/allQuotationList.js' ]);
                    } ]
                }
            }
        }
    })
    
    //DF/SS DATA BANK
    //tender/contract calendar
    .state('app.salesmarketing.pricing.databank', {
//           abstract : true,
        data : {
            title : 'DF/SS DATA BANK'
        }
         
       })
   .state('app.salesmarketing.pricing.databank.list', {
       url : '/pricing/databank/databanklist',
       data : {
           title : '  List'
       },
       views : {
           "content@app" : {
               controller : 'dataBankListCtrl',
               templateUrl : 'views/salesmarketing/pricing/databank/databankList',
               resolve : {

                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/databank/dataBankListCtrl.js' ]);
                   } ]
               }
           }
       }
   })

   .state('app.salesmarketing.pricing.databank.add', {
       url : '/pricing/databank/databankadd',
       data : {
           title : ' Add'
       },
       views : {
           "content@app" : {
               controller : 'dataBankAddCtrl',
               templateUrl : 'views/salesmarketing/pricing/databank/databankAdd',
               resolve : {
                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/databank/dataBankAddCtrl.js' ]);
                   } ]
               }
           }
       }
   })
  .state('app.salesmarketing.pricing.databank.edit', {

       url :  '/pricing/databank/databankedit/:dbCode',
       data : {
           title : ' Edit'
       },
       views : {
           "content@app" : {
               controller : 'dataBankEditCtrl',
               templateUrl : 'views/salesmarketing/pricing/databank/databankAdd',
               resolve : {
                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/databank/dataBankAddCtrl.js' ])
                   } ]
               }
           }
       }
   })   .state('app.salesmarketing.pricing.databank.view', {

       url :  '/pricing/databank/databankview/:dbCode',
       data : {
           title : ' Edit'
       },
       views : {
           "content@app" : {
               controller : 'dataBankEditCtrl',
               templateUrl : 'views/salesmarketing/pricing/databank/databankview',
               resolve : {
                   deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                       return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/databank/dataBankAddCtrl.js' ])
                   } ]
               }
           }
       }
   }) 
   //Vessel Utilization
    
   
     .state('app.salesmarketing.util.vesselutil', {
        url : '/salesmarketing/vesselutil',
        data : {
            title : 'Vessel Utilization'
        },
        views : {
            "content@app" : {
                controller : 'vesselUtilizationCtrl',
                templateUrl : 'views/reports/mis/VesselUtilizationSales',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/mis/vesselutilization.js' ]);
                    } ]

                }
            }
        }
    })

     .state('app.salesmarketing.pqreport', {
        url : '/sales/reports/pqrevreport',
        data : {
            title : 'PQ Report'
        },
        views : {
            "content@app" : {
                controller : 'pqReportCtrl',
                templateUrl : 'views/reports/sales/pqreport',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/finance/controlscreen/jvtariff/jvreport.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.pricing.thcdetailsList', {
        url : '/THCDetails/List',
        data : {
            title : 'THC Details'
        },
        views : {
            "content@app" : {
                controller : 'ThcDetailListCtrl',
                templateUrl : 'views/salesmarketing/pricing/THCDetailsAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/THCDetailCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.pricing.othercostdetailsList', {
        url : '/OtherCostDetails/List',
        data : {
            title : 'Other Cost Details'
        },
        views : {
            "content@app" : {
                controller : 'otherCostDetailCtrl',
                templateUrl : 'views/salesmarketing/pricing/OtherCostDetailsAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/THCDetailCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
        .state('app.salesmarketing.pricing.debitQuotation', {
        url : '/debitQuotation/list',
        data : {
            title : 'Supplementary Quote'
        },
        views : {
            "content@app" : {
                controller : 'QuotationListCtrl',
                templateUrl : 'views/salesmarketing/pricing/debitQuotation/debitQuotationList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/debitQuotation/debitQuotationCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
        .state('app.salesmarketing.pricing.debitQuotationAdd', {
        url : '/debitQuotation/add',
        data : {
            title : 'Supplementary Quote'
        },
        views : {
            "content@app" : {
                controller : 'QuotationAddSeleCtrl',
                templateUrl : 'views/salesmarketing/pricing/debitQuotation/debitQuotationAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/debitQuotation/debitQuotationCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.salesmarketing.pricing.debitQuotationView', {
        url : '/debitQuotation/view/:quotationNo',
        data : {
            title : 'Supplementary Quote'
        },
        views : {
            "content@app" : {
                controller : 'QuotationViewCtrl',
                templateUrl : 'views/salesmarketing/pricing/debitQuotation/debitQuotationView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/debitQuotation/debitQuotationCtrl.js' ]);
                    } ]
                }
            }
        }
    }).state('app.salesmarketing.pricing.debitQuotationEdit', {
        url : '/debitQuotation/edit/:quotationNo',
        data : {
            title : 'Supplementary Quote'
        },
        views : {
            "content@app" : {
                controller : 'QuotationAddSeleCtrl',
                templateUrl : 'views/salesmarketing/pricing/debitQuotation/debitQuotationAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/debitQuotation/debitQuotationCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    .state('app.salesmarketing.pricing.debitQuotationcopy', {
        url : '/debitQuotation/copy/:quotationNo',
        data : {
            title : 'Supplementary Quote'
        },
        views : {
            "content@app" : {
                controller : 'QuotationCopyCtrl',
                templateUrl : 'views/salesmarketing/pricing/debitQuotation/debitQuotationCopy',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/debitQuotation/debitQuotationCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
     .state('app.salesmarketing.pricing.QuoteinvAdd', {
        url : '/QuoteinvAdd/add',
        data : {
            title : 'Quotation and invoice'
        },
        views : {
            "content@app" : {
                controller : 'QuoteinvAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/quotation and invoice/quoteinvAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/quoteinvAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    /* --- SFS RATE (customer-wise minimum rate filing, added 2026-08-17) --- */

    .state('app.salesmarketing.pricing.sfsRate', {
        url : '/sfsRate/list',
        data : {
            title : 'SFS Rate'
        },
        views : {
            "content@app" : {
                controller : 'sfsRateListCtrl',
                templateUrl : 'views/salesmarketing/pricing/sfsRate/sfsRateList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/sfsRate/sfsRateCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.pricing.sfsRate-add', {
        url : '/sfsRate/add',
        data : {
            title : 'SFS Rate'
        },
        views : {
            "content@app" : {
                controller : 'sfsRateAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/sfsRate/sfsRateAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/sfsRate/sfsRateCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.pricing.sfsRate-edit', {
        url : '/sfsRate/edit/:sfsNo',
        data : {
            title : 'SFS Rate'
        },
        views : {
            "content@app" : {
                controller : 'sfsRateAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/sfsRate/sfsRateAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/sfsRate/sfsRateCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.pricing.sfsRate-view', {
        url : '/sfsRate/view/:sfsNo',
        data : {
            title : 'SFS Rate'
        },
        views : {
            "content@app" : {
                controller : 'sfsRateAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/sfsRate/sfsRateView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/sfsRate/sfsRateCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.pricing.tariff', {
        url : '/strtariff/list',
        data : {
            title : 'Tariff'
        },
        views : {
            "content@app" : {
                controller : 'TariffListCtrl',
                templateUrl : 'views/salesmarketing/pricing/tariff/tariffList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/tariff/tariffCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.pricing.tariffAdd', {
        url : '/strtariff/add',
        data : {
            title : 'Tariff'
        },
        views : {
            "content@app" : {
                controller : 'TariffAddSeleCtrl',
                templateUrl : 'views/salesmarketing/pricing/tariff/tariffAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/tariff/tariffCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.pricing.tariffview', {
        url : '/strtariff/view/:quotationNo',
        data : {
            title : 'Tariff'
        },
        views : {
            "content@app" : {
                controller : 'TariffViewCtrl',
                templateUrl : 'views/salesmarketing/pricing/tariff/tariffView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/tariff/tariffCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.pricing.tariffedit', {
        url : '/strtariff/edit/:quotationNo',
        data : {
            title : 'Tariff'
        },
        views : {
            "content@app" : {
                controller : 'TariffAddSeleCtrl',
                templateUrl : 'views/salesmarketing/pricing/tariff/tariffAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/tariff/tariffCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.edi.banbapliefile', {
        url : '/EDI/bancontainer',
        data : {
            title : 'Banned Containers'
        },
        views : {
            "content@app" : {
                controller : 'banbaplieCtrl',
                templateUrl : 'views/edi/banfileupload.jsp',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/banediTemplate.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.edi.banbapliefileCheck', {
        url : '/EDI/bancontainercheck',
        data : {
            title : 'Banned Containers Check'
        },
        views : {
            "content@app" : {
                controller : 'bannedContainersCtrl',
                templateUrl : 'views/edi/banContUploadCheck.jsp',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/banContUploadCheckCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
 // Dg Master   
    .state('app.edi.dg', {
        url : '/edi/dgMaster',
        data : {
            title : 'DG Master'
        },
        views : {
            "content@app" : {
                controller : 'dgMasterCtrl',
                templateUrl : 'views/edi/dg/dgMasterPage',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/dg/dgMasterCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.edi.dg.add', {
        url : '/edi/dgMaster/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'dgMasterAddCtrl',
                templateUrl : 'views/edi/dg/dgMasterAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/dg/dgMasterAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.edi.dg.edit', {
        url : '/dgMaster/edit/:dgId',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'dgMasterEditCtrl',
                templateUrl : 'views/edi/dg/dgMasterAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/dg/dgMasterAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.edi.dg.view', {
        url : '/dgMaster/view',
        data : {
            title : 'View'
        },
        views : {
            "content@app" : {
                controller : 'dgMasterViewCtrl',
                templateUrl : 'views/edi/dg/dgMasterView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/dg/dgMasterViewCtrl.js']);
                                                
                    } ]
                }
            }
        }
    })   




//DF MLO Start Port starts
    
    .state('app.salesmarketing.deadfreight.dfmlo', {
        url : '/dfmlo/list',
        data : {
            title : 'Df mlo Start Port'
        },
        views : {
            "content@app" : {
                controller : 'DfMloListCtrl',
                templateUrl : 'views/salesmarketing/pricing/DfMlo/dfmloList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/DfMlo/dfmloListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.deadfreight.dfmloAdd', {
        url : '/dfmlo/add',
        data : {
            title : 'Add'
        },
        views : {
            "content@app" : {
                controller : 'DfMloAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/DfMlo/dfmloAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/DfMlo/dfmloAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.deadfreight.dfmloedit', {
        url : '/dfmlo/edit/:dfId',
        data : {
            title : 'Edit'
        },
        views : {
            "content@app" : {
                controller : 'DfMloEditCtrl',
                templateUrl : 'views/salesmarketing/pricing/DfMlo/dfmloAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/DfMlo/dfmloAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
      //DF MLO Start Port ends
    
    
    // ONE OFF DIRECT RATE TEMPLATE STARTS
    
     .state('app.salesmarketing.pricing.oneOffDirectRate', {
        url : '/oneoffdirectrate/list',
        data : {
            title : 'ONE OFF'
        },
        views : {
            "content@app" : {
                controller : 'OneOffDirectRateListCtrl',
                templateUrl : 'views/salesmarketing/pricing/OneOffDirectRate/oneoffdirectrateList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/OneOffDirectRate/oneoffdirectrateListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.pricing.oneoffdirectrateAdd', {
        url : '/oneoffdirectrate/add',
        data : {
            title : 'ONE OFF Add'
        },
        views : {
            "content@app" : {
                controller : 'OneOffDirectRateAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/OneOffDirectRate/oneoffdirectrateAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/OneOffDirectRate/oneoffdirectrateAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.pricing.oneoffdirectrateAdddraft', {
        url : '/oneoffdirectrate/editdraft/:odrId',
        data : {
            title : 'ONE OFF Draft '
        },
        views : {
            "content@app" : {
                controller : 'OneOffDirectRateEditDraftCtrl',
                templateUrl : 'views/salesmarketing/pricing/OneOffDirectRate/oneoffdirectrateAdddraft',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/OneOffDirectRate/oneoffdirectrateEditDraft.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.pricing.oneoffdirectrateedit', {
        url : '/oneoffdirectrate/edit/:odrId',
        data : {
            title : 'ONE OFF Edit'
        },
        views : {
            "content@app" : {
                controller : 'OneOffDirectRateEditCtrl',
                templateUrl : 'views/salesmarketing/pricing/OneOffDirectRate/oneoffdirectrateAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/OneOffDirectRate/oneoffdirectrateAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.pricing.oneoffdirectrateviewdraft', {
        url : '/oneoffdirectrate/viewdraft/:odrId',
        data : {
            title : 'ONE OFF Approve'
        },
        views : {
            "content@app" : {
                controller : 'OneOffDirectRateViewDraftCtrl',
                templateUrl : 'views/salesmarketing/pricing/OneOffDirectRate/oneoffdirectrateViewdraft',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/OneOffDirectRate/OneOffDirectRateViewCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    //ONE OFF DIRECT RATE TEMPLATE ENDS
    
    // SWAP DECLARATION REPORT STARTS
    
    .state('app.salesmarketing.swap.swapdeclarationreport', {
        url : '/swapdeclarationreport/list',
        data : {
            title : 'Swap declaration Report'
        },
        views : {
            "content@app" : {
                controller : 'SwapdeclarationReportListCtrl',
                templateUrl : 'views/salesmarketing/pricing/swapdeclarationreport/swapdeclarationReportList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/swapdeclarationReportCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    // SWAP DECLARATION REPORT ENDS
        
        //Port Iso Creation start
        .state('app.salesmarketing.report.portiso', {
        url : '/portiso/view',
        data : {
            title : 'Port Iso Creation'
        },
        views : {
            "content@app" : {
                controller : 'portISOListCtrl',
                templateUrl : 'views/salesmarketing/pricing/portIso/portIsoList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/portIso/portIsoCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    
      .state('app.salesmarketing.report.portisoadd', {
        url : '/portiso/add',
        data : {
            title : 'Port Iso Creation'
        },
        views : {
            "content@app" : {
                controller : 'portISOAddtCtrl',
                templateUrl : 'views/salesmarketing/pricing/portIso/portIsoAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/portIso/portIsoCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
 
    .state('app.salesmarketing.deadfreight.dfrobquote', {
        url : '/dfrobquote/list',
        data : {
            title : 'DF Rob Quote list'
        },
        views : {
            "content@app" : {
                controller : 'dfrobquoteCtrl',
                templateUrl : 'views/salesmarketing/pricing/dfrobquote',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/dfrobquote.js' ]);
                    } ]
                }
            }
        }
    }).state('app.salesmarketing.deadfreight.dfrobquoteAdd', {
        url : '/dfrobquote/add',
        data : {
            title : 'DF Rob Quote Add'
        },
        views : {
            "content@app" : {
                controller : 'dfrobquoteAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/dfrobquoteadd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/dfrobquoteaddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    
    .state('app.salesmarketing.swap.swapquote', {
        url : '/swapquote/list',
        data : {
            title : 'Swap Rob Quote list'
        },
        views : {
            "content@app" : {
                controller : 'swaprobquoteCtrl',
                templateUrl : 'views/salesmarketing/pricing/swaprobquote',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/swaprobquote.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.swap.swapquoteAdd', {
        url : '/swapquote/add',
        data : {
            title : 'Swap Rob Quote Add'
        },
        views : {
            "content@app" : {
                controller : 'swaprobquoteAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/swaprobquoteadd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/swaprobquoteadd.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.pricing.tsagcustRateRequest', {
        url : '/tsAGcustRateRequest/list',
        data : {
            title : 'T/S Customer Rate Req'
        },
        views : {
            "content@app" : {
                controller : 'TransAgCRRListCtrl',
                templateUrl : 'views/salesmarketing/pricing/transcustomerRateRequest/transAGcustomerRateRequestList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/customerRateRequest/transAGcustomerRateRequestCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
     .state('app.salesmarketing.pricing.tsagcustRateRequestAdd', {
        url : '/tsAGcustRateRequest/add',
        data : {
            title : 'T/S Customer Rate Req'
        },
        views : {
            "content@app" : {
                controller : 'TransAgCRRAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/transcustomerRateRequest/transAGcustomerRateRequestAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/customerRateRequest/transAGcustomerRateRequestCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.pricing.tsagcustRateRequestEdit', {
        url : '/tsAGcustRateRequest/edit/:quotationId',
        data : {
            title : 'T/S Customer Rate Req'
        },
        views : {
            "content@app" : {
                controller : 'TransAgCRRAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/transcustomerRateRequest/transAGcustomerRateRequestEdit',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/customerRateRequest/transAGcustomerRateRequestCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
       .state('app.salesmarketing.pricing.tsagcustRateRequestView', {
        url : '/tsAGcustRateRequest/view/:quotation',
        data : {
            title : 'T/S Customer Rate Req'
        },
        views : {
            "content@app" : {
                controller : 'TransAgCRRViewCtrl',
                templateUrl : 'views/salesmarketing/pricing/transcustomerRateRequest/transAGcustomerRateRequestView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/customerRateRequest/transAGcustomerRateRequestCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.pricing.tsagcustRateRequestRes', {
        url : '/tsAGcustRateRequest/viewres/:quotation',
        data : {
            title : 'T/S Customer Rate Req'
        },
        views : {
            "content@app" : {
                controller : 'transAgCRRResposeViewCtrl',
                templateUrl : 'views/salesmarketing/pricing/transcustomerRateRequest/transAGcustomerRateRequestView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/customerRateRequest/transAGcustomerRateRequestCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
   

    .state('app.customerservice.tdrmloemail', {
        url : '/csd/tdremailbank',
        data : {
            title : 'TDR-MLO Email Bank'
        },
        views : {
            "content@app" : {
                controller : 'tdrMloEmailListCtrl',
                templateUrl : 'views/salesmarketing/csd/tdrMloEmailView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/csd/tdr-mlo/tdrMloEmailCtrl.js' ]);
                    } ]

                }
            }
        }

    })
    
    .state('app.customerservice.tdrmloemail-add', {
        url : '/csd/tdremailbank/add',
        data : {
            title : 'Email Bank Service'
        },
        views : {
            "content@app" : {
                controller : 'tdrMloEmailADDCtrl',
                templateUrl : 'views/salesmarketing/csd/tdrMloEmailAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/csd/tdr-mlo/tdrMloEmailAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })
     //Audit Trail Report
    .state('app.reports.audittrailreports', {
        url : '/reports/audittrailreport',
        data : {
            title : 'ISO Audit Trail Report'
        },
        views : {
            "content@app" : {
                controller : 'audittrailreportCtrl',
                templateUrl : 'views/reports/mis/audittrailreportsView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/mis/audittrailreportsView.js' ]);
                    } ]

                }
            }
        }
    })
    //one off invoice report
     .state('app.salesmarketing.report.oneoffinvoicereport', {
        url : '/reports/oneoffinvrp',
        data : {
            title : 'One Off Invoice Report'
        },
        views : {
            "content@app" : {
                controller : 'oneoffinvrpCtrl',
                templateUrl : 'views/reports/sales/oneoffinvereport',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/reports/sales/oneoffinvereport.js' ]);
                    } ]

                }
            }
        }
    })
    
    // One Off Direct Rate Report
     .state('app.salesmarketing.pricing.oneOffDirectRateReport', {
        url : '/oneoffrate/report',
        data : {
            title : 'One Off Report'
        },
        views : {
            "content@app" : {
                controller : 'OneOffDirectRateReportCtrl',
                templateUrl : 'views/salesmarketing/pricing/OneOffDirectRate/oneOffDirectRateReport',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/OneOffDirectRate/oneOffDirectRateReport.js' ]);
                    } ]
                }
            }
        }
    })
    
    // Invoice Delay Report
     .state('app.salesmarketing.pricing.invoiceDelayReport', {
        url : '/invoiceDelayReport/report',
        data : {
            title : 'Invoice Delay Report'
        },
        views : {
            "content@app" : {
                controller : 'invoiceDelayReportCtrl',
                templateUrl : 'views/salesmarketing/pricing/invoiceDelay/invoiceDelayReport',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/invoiceDelay/invoiceDelayReport.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.deadfreight.deadFreightProvision', {
        url : '/deadFreightProvision/list',
        data : {
            title : 'Dead Freight Master'
        },
        views : {
            "content@app" : {
                controller : 'DeadFreightProvisionListCtrl',
                templateUrl : 'views/salesmarketing/pricing/deadFreightQuotation/deadFreightProvisionList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/deadFreightProvisionCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
     
    .state('app.salesmarketing.deadfreight.deadFreightProvisionAdd', {
        url : '/deadFreightProvision/add',
        data : {
            title : 'Dead Freight Master Add'
        },
        views : {
            "content@app" : {
                controller : 'DeadFreightProvisionAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/deadFreightQuotation/deadFreightProvisionAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/deadFreightProvisionCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
     .state('app.salesmarketing.deadfreight.deadFreightProvisionAddcopy', {
        url : '/deadFreightProvision/copy/:quotationNo',
        data : {
            title : 'Dead Freight Master'
        },
        views : {
            "content@app" : {
                controller : 'DeadFreightProvisionCopyCtrl',
                templateUrl : 'views/salesmarketing/pricing/deadFreightQuotation/deadFreightProvisionCopy',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/deadFreightProvisionCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.deadfreight.deadFreightProvisionview', {
        url : '/deadFreightProvision/view/:quotationNo',
        data : {
            title : 'Dead Freight Master View'
        },
        views : {
            "content@app" : {
                controller : 'DeadFreightProvisionViewCtrl',
                templateUrl : 'views/salesmarketing/pricing/deadFreightQuotation/deadFreightProvisionView',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/deadFreightProvisionCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.deadfreight.editQuotationDetails', {
        url : '/deadFreightProvision/edit/:quotationNo',
        data : {
            title : 'Dead Freight Master Edit'
        },
        views : {
            "content@app" : {
                controller : 'DeadFreightProvisionAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/deadFreightQuotation/deadFreightProvisionAdd',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/deadFreightProvisionCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.deadfreight.deadFreightQuotationeditExcess', {
        url : '/deadFreightQuotation/editExcess/:quotationNo/:refId',
        data : {
            title : 'Dead Freight Quotation'
        },
        views : {
            "content@app" : {
                controller : 'DeadFreightQuotationAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/deadFreightQuotation/deadFreightQuotationEditExcess',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/deadFreightQuotationCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
 /** ***** TS THC JAKARTA ******** */

    .state('app.salesmarketing.transhipment.tsJakarta', {
        url : '/tsJakarta/list',
        data : {
            title : 'THC AT JAKARTA'
        },
        views : {
            "content@app" : {
                controller : 'tsJakartaListCtrl',
                templateUrl : 'views/operations/transhipment/tsJakartaList',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/trashipment/tsJakartaListCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.transhipment.tsJakartaAdd', {
        url : '/tsJakarta/Add',
        data : {
            title : 'THC AT JAKARTA ADD'
        },
        views : {
            "content@app" : {
                controller : 'tsJakartaAddCtrl',
                templateUrl : 'views/operations/transhipment/tsJakartaAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/trashipment/tsJakartaAddCtrl.js' ]);
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.transhipment.tsJakartaEdit', {

        url : '/tsJakarta/edit/:rateControlCode',
        data : {
            title : 'THC AT JAKARTA EDIT'
        },
        views : {
            "content@app" : {
                controller : 'tsJakartaEditCtrl',
                templateUrl : 'views/operations/transhipment/tsJakartaAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/trashipment/tsJakartaAddCtrl.js' ])
                    } ]
                }
            }
        }
    })

    .state('app.salesmarketing.transhipment.tsJakartaView', {

        url : '/tsJakarta/view/:rateControlCode',
        data : {
            title : 'THC AT JAKARTA VIEW'
        },
        views : {
            "content@app" : {
                controller : 'tsJakartaViewCtrl',
                templateUrl : 'views/operations/transhipment/tsJakartaView',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/trashipment/tsJakartaAddCtrl.js' ])
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.transhipment.tsJakartaCopy', {

        url : '/tsJakarta/copy/:rateControlCode',
        data : {
            title : 'THC AT JAKARTA Copy'
        },
        views : {
            "content@app" : {
                controller : 'tsJakartaCopyCtrl',
                templateUrl : 'views/operations/transhipment/tsJakartaCopy',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/operations/trashipment/tsJakartaAddCtrl.js' ])
                    } ]
                }
            }
        }
    })
    
    // <<<<<<<<<<<<<  DF EDIT for INVOICED QUOTES  >>>>>>>>>>>> //
    
    .state('app.salesmarketing.deadfreight.deadFreightQuotationeditInv', {
        url : '/deadFreightQuotation/editInv/:quotationNo',
        data : {
            title : 'Dead Freight Quotation'
        },
        views : {
            "content@app" : {
                controller : 'DeadFreightQuotationAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/deadFreightQuotation/deadFreightQuotationEditInv',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/deadFreightQuotationCtrl.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.deadfreight.dfDocumentLibe', {
        url : '/dfDocumentLibe/list',
        data : {
            title : 'DF Document Library'
        },
        views : {
            "content@app" : {
                controller : 'dfDocumentLibeCtrl',
                templateUrl : 'views/salesmarketing/pricing/dfDocumentLibe',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/dfDocumentLibe.js' ]);
                    } ]
                }
            }
        }
    })
    
    .state('app.salesmarketing.deadfreight.dfDocumentLibeAdd', {
        url : '/dfDocumentLibe/Add',
        data : {
            title : 'DF Document Library'
        },
        views : {
            "content@app" : {
                controller : 'dfDocumentLibeAddCtrl',
                templateUrl : 'views/salesmarketing/pricing/dfDocumentLibeAdd',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/dfDocumentLibe.js' ]);
                    } ]
                }
            }
        }
    })
    
    // code for general invoice navigation
		.state('app.salesmarketing.deadfreight.dfproformainvoice', {
			url: '/deadfrieght/dfproformainvoice/list',
			data: {
				title: 'DF Proforma Invoice List'
			},
			views: {
				"content@app": {
					controller: 'dfProformaInvoiceCtrl',
					templateUrl: 'views/salesmarketing/pricing/dfProformainvoice',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/salesmarketing/pricing/dfProformainvoiceCtrl.js'])
						}]
					}
				}
			}
		})
		
		.state('app.salesmarketing.deadfreight.dfproformainvoiceadd', {
			url: '/deadfrieght/dfproformainvoice/add',
			data: {
				title: 'DF Proforma Invoice Add'
			},
			views: {
				"content@app": {
					controller: 'dfProformaInvoiceCtrladd',
					templateUrl: 'views/salesmarketing/pricing/dfProformainvoiceAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/salesmarketing/pricing/dfProformainvoiceCtrl.js'])
						}]
					}
				}
			}
		})
		
		.state('app.salesmarketing.deadfreight.dfproformainvoiceview', {
			url: '/invoice/dfproformainvoice/view/:invoiceNo',
			data: {
				title: 'DF Proforma Invoice View'
			},
			views: {
				"content@app": {
					controller: 'dfProformaInvoiceViewCtrl',
					templateUrl: 'views/salesmarketing/pricing/dfProformainvoiceView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/salesmarketing/pricing/dfProformainvoiceCtrl.js'])
						}]
					}
				}
			}
		})
		
		
    .state('app.salesmarketing.pricing.bookingvsratereq', {
        url : '/bookingvsratereq',
        data : {
            title : 'Booking & Rate Details'
        },
        views : {
            "content@app" : {
                controller : 'bookingvsratereqCtrl',
                templateUrl : 'views/salesmarketing/pricing/bookingvsratereq',
                resolve : {

                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/salesmarketing/pricing/bookingvsratereq.js' ]);
                    } ]
                }
            }
        }
    })
    
} ]);
