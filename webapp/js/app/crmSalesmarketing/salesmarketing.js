function config($stateProvider, $urlRouterProvider, $locationProvider) {

	$stateProvider.state('app.sales', {
		abstract : true,
		templateUrl : "views/common",
		data : {
			title : 'Sales'
		}
	})

   
	   $stateProvider.state('app.crm', {
        abstract : true,
        data : {
            title : 'CRM'
        }
    })
	
	$stateProvider.state('app.salesmarketing.booking', {
		abstract : true,
		templateUrl : "views/common",
		url : '/booking',
		data : {
			title : 'Booking'
		}
	})
	
	.state('app.crm.quotation', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Quotation'
				}
			})	
			
			.state('app.operation.CheckImdg', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'IMDG'
				}
			})
			
			 	.state('app.commercial.mrg', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'MRG'
				}
			}).state('app.crm.bldotarget', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'BL DO Target'
				}
			})
			.state('app.crm.icd', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'ICD Tariff'
				}
			})
			 	.state('app.commercial.bookinganalysis', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Booking Analysis'
				}
			})
			.state('app.crm.tariff', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Tariff- Origin/Destination'
				}
			})	
			
			

.state('app.commercial.budgetplan', {
	abstract : true,
	templateUrl : "views/common.jsp",
	data : {
		title : 'Budget Plan'
	}
})	
			.state('app.crm.ratequotation', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Regional Rate Request'
				}
			})	
				.state('app.commercial.ratequotationApprove', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Regional Rate Request Approve'
				}
			})	
			
			.state('app.commercial.ratequotationBackhaulApprove', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Regional Rate Request BackHaul Approve'
				}
			})	
			
			.state('app.crm.ratequotationEnquiry', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'RRR Enquiry'
				}
			})	
			
			.state('app.commercial.rateenquiryBackhaulApprove', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Rate Enquiry BackHaul Approve'
				}
			})	
			
			
			.state('app.rrr.rrsummary', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'RRR Summary'
				}
			})
			
			.state('app.rereport', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'RE'
				}
			})
			.state('app.crm.mrg', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'MRG'
				}
			})	
			.state('app.crm.salesplan', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Sales Plan Entry'
				}
			})
			
			//Booking Forecast Report
			
			.state('app.crm.bookingforecast', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Commercial Forecast'
				}
			})
			
			
			// CF Allocation
			
			.state('app.crm.cfAllocation', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'CF Allocation'
				}
			})
			
			
			// CF Allocation
			
			.state('app.cms.allocationMatrix', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Allocation Matrix'
				}
			})
			
			.state('app.crm.salesforecastentry', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Sales ForeCasting'
				}
			})	
			
			.state('app.commercial.targettool', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Target Tool'
				}
			})	
			
			.state('app.commercial.insurance', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Insurance'
				}
			})	
			
			
			.state('app.commercial.budgettracking', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Budget Tracking'
				}
			})	
			
				.state('app.salesmarketing.budgetforecastentry', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Budget ForeCasting'
				}
			})		
			.state('app.salesmarketing.salesbudget', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Sales Budget'
				}
			})	
			
			

			
			
			
			
				.state('app.crm.salesUpdateEntry', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Sales Support Entry'
				}
			})	
			
				.state('app.crm.salesmeeting', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Sales Meeting'
				}
			})	
			
			
			//Monthly Sales Rep Performance Report
			
			.state('app.rrr.monthlySalesRepReport', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Monthly Sales Rep Performance Report'
				}
			})
			
	.state('app.salesmarketing.quotationApproval', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Quotation Approval'
				}
			})
			.state('app.salesmarketing.tariffApproval', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Tariff Approval'
				}
			})
			.state('app.salesmarketing.ratequotationApproval', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Regional Rate Request Approval'
				}
			})
			
			.state('app.salesmarketing.ratequotationBackhaulApproval', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Regional Rate Request Backhaul Approval'
				}
			})
			
			
	$stateProvider.state('app.salesmarketing.booking.summary', {
		abstract : true,
		templateUrl : "views/common",
		url : '/bookingSummary',
		data : {
			title : 'Booking Summary'
		}
	})
	// Payer
			.state('app.salesmarketing.payer', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Payer'
				}
			})
	
	$stateProvider.state('app.crm.salescall', {
		abstract : true,
		templateUrl : "views/common",
		url : '/salesCall',
		data : {
			title : 'Sales Meeting Entry'
		}
	})
	
	$stateProvider
			.state('app.sales.quotation', {
				abstract : true,
				templateUrl : "views/common",
				url : '/quotation',
				data : {
					title : 'Quotation'
				}
			})
			
			
			
			
			/*.state(
					'app.salesmarketing.booking.list',
					{
						url : '/list',
						data : {
							title : 'List'
						},
						templateUrl : "views/salesmarketing/booking/bookingList",
						controller : 'bookingListCtrl',
						resolve : {
							deps : [
									'$ocLazyLoad',
									function($ocLazyLoad) {
										return $ocLazyLoad
												.load([ 'js/app/salesmarketing/booking/bookingListCtrl.js' ]);
									} ]
						}
					})
			.state(
					'app.salesmarketing.booking.add',
					{
						url : '/add',
						data : {
							title : 'Add'
						},
						templateUrl : "views/salesmarketing/booking/bookingAdd",
						controller : 'bookingAddCtrl',
						resolve : {
							deps : [
									'$ocLazyLoad',
									function($ocLazyLoad) {
										return $ocLazyLoad
												.load([ 'js/app/salesmarketing/booking/bookingAddCtrl.js' ]);
									} ]
						}
					})
			.state(
					'app.salesmarketing.booking.edit',
					{
						url : '/edit',
						data : {
							title : 'Edit'
						},
						templateUrl : "views/salesmarketing/booking/bookingAdd",
						controller : 'bookingAddCtrl',
						resolve : {
							deps : [
									'$ocLazyLoad',
									function($ocLazyLoad) {
										return $ocLazyLoad
												.load([ 'js/app/salesmarketing/booking/bookingAddCtrl.js' ]);
									} ]
						}
					})
					
							.state(
					'app.salesmarketing.booking.view',
					{
						url : '/view',
						data : {
							title : 'View'
						},
						templateUrl : "views/salesmarketing/booking/bookingview",
						controller : 'bookingAddCtrl',
						resolve : {
							deps : [
									'$ocLazyLoad',
									function($ocLazyLoad) {
										return $ocLazyLoad
												.load([ 'js/app/salesmarketing/booking/bookingAddCtrl.js' ]);
									} ]
						}
					})
					
					
			*/		
									
						// payer Master
										
					.state('app.salesmarketing.payer.list',	{
						url : '/payer/List',
						data : {
							title : 'List'
						},
						controller : 'payerMasterCtrl',
						templateUrl : 'views/master/payer/payerList',
						resolve : {
							deps : [
									'$ocLazyLoad',
									function($ocLazyLoad) {
										return $ocLazyLoad.load([ 'js/app/master/payer/payerMasterCtrl.js' ]);
									} ]
						}
					})
					
					
					.state('app.salesmarketing.payer.add', {
						url : '/payer/add',
						data : {
							title : 'Add'
						},
/*						views : {
							"content@app" : {*/
								controller : 'PayerMasterAddCtrl',
								templateUrl : 'views/master/payer/payerMasterAdd',
								resolve : {
									deps : [ '$ocLazyLoad', function($ocLazyLoad) {
										return $ocLazyLoad.load([ 'js/app/master/payer/payerMasterAddCtrl.js' ]);
									} ]
/*								}
							}*/
						}
					})
					
					.state('app.salesmarketing.payer.edit', {
						url : '/payer/edit',
						data : {
							title : 'Edit'
						},
/*						views : {
							"content@app" : {*/
								controller : 'PayerMasterAddCtrl',
								templateUrl : 'views/master/payer/payerMasterAdd',
								resolve : {
									deps : [ '$ocLazyLoad', function($ocLazyLoad) {
										return $ocLazyLoad.load([ 'js/app/master/payer/payerMasterAddCtrl.js' ]);
									} ]
/*								}
							}*/
						}
					})
    
					.state('app.salesmarketing.payer.add-finance', {
						url : '/payer/addFinance',
						data : {
							title : 'Add'
						},
/*						views : {
							"content@app" : {*/
								controller : 'PayerMasterAddCtrl',
								templateUrl : 'views/master/payer/payerMasterAddFinance',
								resolve : {
									deps : [ '$ocLazyLoad', function($ocLazyLoad) {
										return $ocLazyLoad.load([ 'js/app/master/payer/payerMasterAddCtrl.js' ]);
									} ]
								}
/*							}
						}*/
					})     

					.state('app.salesmarketing.payer.view', {
						url : '/payer/view',
						data : {
							title : 'View'
						},
/*						views : {
							"content@app" : {*/
								controller : 'PayerMasterViewCtrl',
								templateUrl : 'views/master/payer/payerMasterViewPage',
								resolve : {
									deps : [ '$ocLazyLoad', function($ocLazyLoad) {
										return $ocLazyLoad.load([ 'js/app/master/payer/payerMasterViewCtrl.js' ]);
									} ]
								}
/*							}
						}*/
					})

					.state('app.salesmarketing.payer.viewactive', {
						url : '/payer/viewactive',
						data : {
							title : 'View'
							},
/*							views : {
								"content@app" : {*/
									controller : 'PayerMasterAddCtrl',
									templateUrl : 'views/master/payer/payeractiveedit',
									resolve : {
										deps : [ '$ocLazyLoad', function($ocLazyLoad) {
											return $ocLazyLoad.load([ 'js/app/master/payer/payerMasterAddCtrl.js' ]);
										} ]
									}
/*								}
							}*/
					})
					
			.state(
					'app.sales.quotation.list',
					{
						url : '/list',
						data : {
							title : 'List'
						},

						controller : 'QuotationListCtrl',
						templateUrl : 'views/sales/quotation/quotationList',
						resolve : {
							deps : [
									'$ocLazyLoad',
									function($ocLazyLoad) {
										return $ocLazyLoad
												.load([ 'js/app/salesmarketing/quotation/quotationCtrl.js' ]);
									} ]
						}

					})
					
					.state(
					'app.sales.quotation.addByBooking',
					{
						url : '/add/:bookingDate/:mloCode/:lolId/:lodId/:bookingId',
						data : {
							title : 'Add'
						},

						controller : 'QuotationAddCtrl',
						templateUrl : 'views/sales/quotation/quotationAdd',
						resolve : {
							deps : [
									'$ocLazyLoad',
									function($ocLazyLoad) {
										return $ocLazyLoad
												.load([ 'js/app/salesmarketing/quotation/quotationCtrl.js' ]);
									} ]
						}

					})
					
					
						.state(
					'app.sales.quotation.add',
					{
						url : '/add',
						data : {
							title : 'Add'
						},

						controller : 'QuotationAddCtrl',
						templateUrl : 'views/sales/quotation/quotationAdd',
						resolve : {
							deps : [
									'$ocLazyLoad',
									function($ocLazyLoad) {
										return $ocLazyLoad
												.load([ 'js/app/salesmarketing/quotation/quotationCtrl.js' ]);
									} ]
						}

					})
					
					
					.state(
					'app.sales.quotation.edit',
					{
						url : '/edit',
						data : {
							title : 'Edit'
						},

						controller : 'QuotationAddCtrl',
						templateUrl : 'views/sales/quotation/quotationAdd',
						resolve : {
							deps : [
									'$ocLazyLoad',
									function($ocLazyLoad) {
										return $ocLazyLoad
												.load([ 'js/app/salesmarketing/quotation/quotationCtrl.js' ]);
									} ]
						}

					})
					
					.state(
					'app.sales.quotation.view',
					{
						url : '/view',
						data : {
							title : 'View'
						},

						controller : 'QuotationAddCtrl',
						templateUrl : 'views/sales/quotation/quotationView',
						resolve : {
							deps : [
									'$ocLazyLoad',
									function($ocLazyLoad) {
										return $ocLazyLoad
												.load([ 'js/app/salesmarketing/quotation/quotationCtrl.js' ]);
									} ]
						}

					}).state(
							'app.salesmarketing.booking.summary.list',
							{
								url : '/list',
								data : {
									title : 'List'
								},
								templateUrl : "/views/salesmarketing/bookingSummary/bookingSummaryList",
								controller : 'bookingSummaryListCtrl',
								resolve : {
									deps : [
											'$ocLazyLoad',
											function($ocLazyLoad) {
												return $ocLazyLoad
														.load([ '/js/app/salesmarketing/bookingSummary/bookingSummaryListCtrl.js' ]);
											} ]
								}
							})
						
							//Sales Call List
						/*	.state(
					'app.crm.salescall.list',
					{
						url : '/list',
						data : {
							title : 'List'
						},
						templateUrl : "views/sales/salescall/salescallList",
						controller : 'salescallListCtrl',
						resolve : {
							deps : [
									'$ocLazyLoad',
									function($ocLazyLoad) {
										return $ocLazyLoad
												.load([ 'js/app/salesmarketing/salescall/salescallListCtrl.js' ]);
									} ]
						}
					})
					//Sales Call Add
							.state(
					'app.crm.salescall.add',
					{
						url : '/add',
						data : {
							title : 'Add'
						},
						templateUrl : "views/sales/salescall/salescallAdd",
						controller : 'salescallAddCtrl',
						resolve : {
							deps : [
									'$ocLazyLoad',
									function($ocLazyLoad) {
										return $ocLazyLoad
												.load([ 'js/app/salesmarketing/salescall/salescallAddCtrl.js' ]);
									} ]
						}
					})
					//Sales Call Edit
							.state(
					'app.crm.salescall.edit',
					{
						url : '/edit',
						data : {
							title : 'Edit'
						},
						templateUrl : "views/sales/salescall/salescallAdd",
						controller : 'salescallAddCtrl',
						resolve : {
							deps : [
									'$ocLazyLoad',
									function($ocLazyLoad) {
										return $ocLazyLoad
												.load([ 'js/app/salesmarketing/salescall/salescallAddCtrl.js' ]);
									} ]
						}
					})
					//Sales Call View
							.state(
					'app.crm.salescall.view',
					{
						url : '/view',
						data : {
							title : 'View'
						},
						templateUrl : "views/sales/salescall/salesCallViewNew",
						controller : 'salescallAddCtrl',
						resolve : {
							deps : [
									'$ocLazyLoad',
									function($ocLazyLoad) {
										return $ocLazyLoad
												.load([ 'js/app/salesmarketing/salescall/salescallAddCtrl.js' ]);
									} ]
						}
					})*/
					
					
					
					//quotation approval
						 .state(
						'app.salesmarketing.quotationApproval.list',
						{
							url : '/master/inventory/quotationApproval/list',
							data : {
								title : 'List'
							},
							controller : 'requestquotationListCtrl',
							templateUrl : 'views/master/inventory/quotationApproval/quotationApprovalList',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/quotation/quotationListCtrl.js' ]);
										} ]
							}
						})
					
						 .state(
						'app.salesmarketing.quotationApproval.view',
						{
							url : '/master/inventory/quotationApproval/view',
							data : {
								title : 'View'
							},
							controller : 'quotationAddCtrl',
							templateUrl : 'views/master/inventory/quotationApproval/quotationApprovalView',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/quotation/quotationAddCtrl.js' ]);
										} ]
							}
						})
							 .state(
						'app.salesmarketing.quotationApproval.review',
						{
							url : '/master/inventory/quotationApproval/review',
							data : {
								title : 'Review'
							},
							controller : 'quotationAddCtrl',
							templateUrl : 'views/master/inventory/quotationApproval/quotationreView',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/quotation/quotationAddCtrl.js' ]);
										} ]
							}
						})
						 .state(
						'app.salesmarketing.quotationApproval.edit',
						{
							url : '/master/inventory/quotationApproval/edit',
							data : {
								title : 'Add'
							},
							controller : 'quotationAddCtrl',
							templateUrl : 'views/master/inventory/quotationApproval/quotationApprovalAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/quotation/quotationAddCtrl.js' ]);
										} ]
							}
						})
						
						
			//booking tool
	/*.state('app.salesmarketing.bookingtool', {
		url : '/master/bookingtool',
		data : {
			title : 'Booking Tool'
		},
		controller : 'bookingToolCtrl',
		templateUrl : "views/salesmarketing/bookingtool/bookingtool",
		resolve : {
			deps : [
					'$ocLazyLoad',
					function($ocLazyLoad) {
						return $ocLazyLoad
								.load([ 'js/app/salesmarketing/bookingtool/bookingtoolCtrl.js' ]);
					} ]
		}
	})	*/
						
					// quotation
					 .state(
						'app.crm.quotation.list',
						{
							url : '/master/inventory/quotation',
							data : {
								title : 'List'
							},
							controller : 'requestquotationListCtrl',
							templateUrl : 'views/master/inventory/quotation/quotationList',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/quotation/quotationListCtrl.js' ]);
										} ]
							}
						})
						
						 .state(
						'app.crm.quotation.add',
						{
							url : '/master/inventory/quotation/Add',
							data : {
								title : 'Add'
							},
							controller : 'quotationAddCtrl',
							templateUrl : 'views/master/inventory/quotation/quotationAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/quotation/quotationAddCtrl.js' ]);
										} ]
							}
						})
						
						 .state(
						'app.crm.quotation.copy',
						{
							url : '/master/inventory/quotation/copy',
							data : {
								title : 'Add'
							},
							controller : 'quotationAddCtrl',
							templateUrl : 'views/master/inventory/quotation/quotationAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/quotation/quotationAddCtrl.js' ]);
										} ]
							}
						})
						
							 .state(
						'app.crm.quotation.edit',
						{
							url : '/master/inventory/quotation/edit',
							data : {
								title : 'Edit'
							},
							controller : 'quotationAddCtrl',
							templateUrl : 'views/master/inventory/quotation/quotationAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/quotation/quotationAddCtrl.js' ]);
										} ]
							}
						})
		

						 .state(
						'app.crm.quotation.view',
						{
							url : '/master/inventory/quotation/view',
							data : {
								title : 'View'
							},
							controller : 'quotationViewCtrl',
							templateUrl : 'views/master/inventory/quotation/quotationView',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/quotation/quotationAddCtrl.js' ]);
										} ]
							}
						})
						
						 .state(
						'app.crm.quotation.editforQuotationDate',
						{
							url : '/master/inventory/quotation/editforQuotationDate',
							data : {
								title : 'Edit'
							},
							controller : 'quotationAddCtrl',
							templateUrl : 'views/master/inventory/quotation/quotationDateExtend',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/quotation/quotationAddCtrl.js' ]);
										} ]
							}
						})
						
						
										
					// Tariff
						
					 .state(
						'app.crm.tariff.list',
						{
							url : '/master/inventory/tariff',
							data : {
								title : 'List'
							},
							controller : 'requesttariffListCtrl',
							templateUrl : 'views/master/inventory/tariff/tariffList',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/tariff/tariffListCtrl.js' ]);
										} ]
							}
						})
						
						 .state(
						'app.crm.tariff.add',
						{
							url : '/master/inventory/tariff/Add',
							data : {
								title : 'Add'
							},
							controller : 'tariffAddCtrl',
							templateUrl : 'views/master/inventory/tariff/tariffAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/tariff/tariffAddCtrl.js' ]);
										} ]
							}
						})
						
						 .state(
						'app.crm.tariff.copy',
						{
							url : '/master/inventory/tariff/copy',
							data : {
								title : 'Add'
							},
							controller : 'tariffAddCtrl',
							templateUrl : 'views/master/inventory/tariff/tariffAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/tariff/tariffAddCtrl.js' ]);
										} ]
							}
						})
						
							 .state(
						'app.crm.tariff.edit',
						{
							url : '/master/inventory/tariff/edit',
							data : {
								title : 'Edit'
							},
							controller : 'tariffAddCtrl',
							templateUrl : 'views/master/inventory/tariff/tariffAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/tariff/tariffAddCtrl.js' ]);
										} ]
							}
						})
						
						 .state(
						'app.crm.tariff.view',
						{
							url : '/master/inventory/tariff/view',
							data : {
								title : 'View'
							},
							
							controller : 'tariffViewCtrl',
							templateUrl : 'views/master/inventory/tariff/tariffView',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/tariff/tariffViewCtrl.js' ]);
										} ]
							}
						})
						
						 .state(
						'app.crm.tariff.editfortariffDate',
						{
							url : '/master/inventory/tariff/editfortariffDate',
							data : {
								title : 'Edit'
							},
							controller : 'tariffAddCtrl',
							templateUrl : 'views/master/inventory/tariff/tariffDateExtend',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/tariff/tariffAddCtrl.js' ]);
										} ]
							}
						})
						
						
						
						 .state(
						'app.crm.tariffApproval.view',
						{
							url : '/master/inventory/tariffApproval/view',
							data : {
								title : 'View'
							},
							controller : 'tariffAddCtrl',
							templateUrl : 'views/master/inventory/tariffApproval/tariffApprovalView',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/tariff/tariffAddCtrl.js' ]);
										} ]
							}
						})
						
						
						///RRR ENQUIRY
						
						 .state(
						'app.crm.ratequotationEnquiry.list',
						{
							url : '/master/inventory/ratequotationEnquiry',
							data : {
								title : 'List'
							},
							controller : 'ratequotationEnquiryListCtrl',
							templateUrl : 'views/master/inventory/ratequotationEnquiry/ratequotationEnquiryList',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/ratequotationEnquiry/ratequotationEnquiryListCtrl.js' ]);
										} ]
							}
						})
						
						
										
					// RateQuotation
						
					 .state(
						'app.commercial.ratequotationApprove.list',
						{
							url : '/master/inventory/ratequotationApprove',
							data : {
								title : 'List'
							},
							controller : 'requestratequotationApprovalListCtrl',
							templateUrl : 'views/master/inventory/ratequotation/ratequotationApproveList',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/ratequotation/rateQuotationApprovalList.js' ]);
										} ]
							}
						})
						
						
						// RateQuotation  BACKHAUL TRADE NEW APPROVER LIST
						
					 .state(
						'app.commercial.ratequotationBackhaulApprove.list',
						{
							url : '/master/inventory/ratequotationBackhaulApprove',
							data : {
								title : 'List'
							},
							controller : 'ratequotationBackhaulApproveListCtrl',
							templateUrl : 'views/master/inventory/ratequotation/ratequotationBackhaulApproveList',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/ratequotation/ratequotationBackhaulApproveList.js' ]);
										} ]
							}
						})
						
						
										
					// RateQuotation
						
					 .state(
						'app.crm.ratequotation.list',
						{
							url : '/master/inventory/ratequotation',
							data : {
								title : 'List'
							},
							controller : 'requestratequotationListCtrl',
							templateUrl : 'views/master/inventory/ratequotation/ratequotationList',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/ratequotation/ratequotationListCtrl.js' ]);
										} ]
							}
						})
						
						 .state(
						'app.crm.ratequotation.add',
						{
							url : '/master/inventory/ratequotation/Add',
							data : {
								title : 'Add'
							},
							controller : 'ratequotationAddCtrl',
							templateUrl : 'views/master/inventory/ratequotation/ratequotationAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/ratequotation/ratequotationAddCtrl.js' ]);
										} ]
							}
						})
						
						 .state(
						'app.crm.ratequotation.copy',
						{
							url : '/master/inventory/ratequotation/copy',
							data : {
								title : 'Add'
							},
							controller : 'ratequotationAddCtrl',
							templateUrl : 'views/master/inventory/ratequotation/ratequotationAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/ratequotation/ratequotationAddCtrl.js' ]);
										} ]
							}
						})
						
							 .state(
						'app.crm.ratequotation.edit',
						{
							url : '/master/inventory/ratequotation/edit',
							data : {
								title : 'Edit'
							},
							controller : 'ratequotationAddCtrl',
							templateUrl : 'views/master/inventory/ratequotation/ratequotationAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/ratequotation/ratequotationAddCtrl.js' ]);
										} ]
							}
						})
						
						 .state(
						'app.crm.ratequotation.view',
						{
							url : '/master/inventory/ratequotation/view',
							data : {
								title : 'View'
							},
							controller : 'ratequotationViewCtrl',
							templateUrl : 'views/master/inventory/ratequotation/ratequotationView',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/ratequotation/ratequotationViewCtrl.js' ]);
										} ]
							}
						})
						
						 .state(
						'app.crm.ratequotation.RHApproveView',
						{
							url : '/master/inventory/ratequotation/RHApproveView',
							data : {
								title : 'RH Approve View'
							},
							controller : 'ratequotationApprovalNewCtrl',
							templateUrl : 'views/master/inventory/ratequotation/ratequotationRHApproveView',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/ratequotation/ratequotationApprovalCtrl.js' ]);
										} ]
							}
						})
						
						 .state(
						'app.crm.ratequotation.editforratequotationDate',
						{
							url : '/master/inventory/ratequotation/editforratequotationDate',
							data : {
								title : 'Edit'
							},
							controller : 'ratequotationAddCtrl',
							templateUrl : 'views/master/inventory/ratequotation/ratequotationDateExtend',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/ratequotation/ratequotationAddCtrl.js' ]);
										} ]
							}
						})
						
						
						
						 .state(
						'app.salesmarketing.ratequotationApproval.view',
						{
							url : '/master/inventory/ratequotationApproval/view',
							data : {
								title : 'View'
							},
							controller : 'ratequotationAddCtrl',
							templateUrl : 'views/master/inventory/ratequotationApproval/ratequotationApprovalView',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/ratequotation/ratequotationAddCtrl.js' ]);
										} ]
							}
						})
						
						
						
						 .state(
						'app.salesmarketing.ratequotationApproval.Approve',
						{
							url : '/master/inventory/ratequotationApprovalNew/view',
							data : {
								title : 'Approve'
							},
							controller : 'ratequotationApprovalNewCtrl',
							templateUrl : 'views/master/inventory/ratequotationApproval/ratequotationApprovalNewView',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/ratequotation/ratequotationApprovalCtrl.js' ]);
										} ]
							}
						})
						
						 .state(
						'app.salesmarketing.ratequotationApproval.ApproveReSubmittedRRR',
						{
							url : '/master/inventory/ratequotationApproval/ReSubmittedRRRView',
							data : {
								title : 'Approve'
							},
							controller : 'ratequotationApprovalResubmitNewCtrl',
							templateUrl : 'views/master/inventory/ratequotationApproval/ratequotationApprovalResubmitView',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/ratequotation/ratequotationApprovalResubmitCtrl.js' ]);
										} ]
							}
						})
						
						
						
						 .state(
						'app.salesmarketing.ratequotationApproval.commercialApprove',
						{
							url : '/master/inventory/ratequotationApprovalNew/commercialApprove',
							data : {
								title : 'View'
							},
							controller : 'ratequotationCommercialApproveCTRL',
							templateUrl : 'views/master/inventory/ratequotationApproval/ratequotationRebateApproval',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/ratequotation/ratequotationApprovalCtrl.js' ]);
										} ]
							}
						})
						
						 .state(
						'app.salesmarketing.ratequotationApproval.financialApprove',
						{
							url : '/master/inventory/ratequotationApprovalNew/financialApprove',
							data : {
								title : 'View'
							},
							controller : 'ratequotationCommercialApproveCTRL',
							templateUrl : 'views/master/inventory/ratequotationApproval/ratequotationRebateFinancialApproval',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/ratequotation/ratequotationApprovalCtrl.js' ]);
										} ]
							}
						})
						
						
						.state(
						'app.crm.ratequotation.resubmitRRR',
						{
							url : '/master/inventory/ratequotation/resubmitRRR',
							data : {
								title : 'Copy to Re-Submit'
							},
							controller : 'ratequotationAddCtrl',
							templateUrl : 'views/master/inventory/ratequotation/ratequotationResubmit',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/ratequotation/ratequotationAddCtrl.js' ]);
										} ]
							}
						})
						
						
							 .state(
						'app.crm.ratequotation.editforadmin',
						{
							url : '/master/inventory/ratequotation/editforadmin',
							data : {
								title : 'Edit'
							},
							controller : 'ratequotationAdminEditCtrl',
							templateUrl : 'views/master/inventory/ratequotation/ratequotationAdminEdit',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/ratequotation/ratequotationAdminEditCtrl.js' ]);
										} ]
							}
						})
						
//						 DRAFT LIST
						
						 .state(
						'app.crm.ratequotation.draft',
						{
							url : '/master/inventory/ratequotation/Draft',
							data : {
								title : 'Draft'
							},
							controller : 'ratequotationDraftCtrl',
							templateUrl : 'views/master/inventory/ratequotation/draftList',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/ratequotation/ratequotationDraftCtrl.js' ]);
										} ]
							}
						})
						
						
						
							 .state(
						'app.crm.ratequotation.editDraft',
						{
							url : '/master/inventory/ratequotation/editDraft',
							data : {
								title : 'Add'
							},
							controller : 'ratequotationEditCtrl',
							templateUrl : 'views/master/inventory/ratequotation/draftEdit',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/ratequotation/ratequotationDraftCtrl.js' ]);
										} ]
							}
						})
						
					///BACK HAUL APPROVAL 
						
						 .state(
						'app.salesmarketing.ratequotationBackhaulApproval.Approve',
						{
							url : '/master/inventory/ratequotationApprovalNew/BackhaulApprovalview',
							data : {
								title : 'Approve'
							},
							controller : 'ratequotationBackhaulApprovalNewCtrl',
							templateUrl : 'views/master/inventory/ratequotationApproval/ratequotationBackhaulApprovalView',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/ratequotation/ratequotationBackhaulApprovalCtrl.js' ]);
										} ]
							}
						})
						
						.state(
						'app.salesmarketing.ratequotationBackhaulApproval.ApproveReSubmittedRRR',
						{
							url : '/master/inventory/ratequotationBackhaulApproval/ReSubmittedRRRView',
							data : {
								title : 'Approve'
							},
							controller : 'ratequotationBackhaulApprovalResubmitNewCtrl',
							templateUrl : 'views/master/inventory/ratequotationApproval/ratequotationBackhaulApprovalResubmitView',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/ratequotation/ratequotationBackhaulApprovalResubmitCtrl.js' ]);
										} ]
							}
						})
						
						
						
						 .state(
									'app.commercial.budgettracking.list',
									{
										url : '/commercial/budgettracking/list',
										data : {
											title : 'List'
										},
										controller : 'bugdettrackingListCtrl',
										templateUrl : 'views/master/inventory/budgetforecastingentry/BugdettrackingList',
										resolve : {
											deps : [
													'$ocLazyLoad',
													function($ocLazyLoad) {
														return $ocLazyLoad
																.load([ 'js/app/master/inventor/budgetforecastingentry/BugdettrackingListCtrl.js' ]);
													} ]
										}
									})
						
						 .state(
									'app.salesmarketing.budgetforecastentry.list',
									{
										url : '/master/inventory/budgetforecastentry',
										data : {
											title : 'List'
										},
										controller : 'budgetforecastentryctrl',
										templateUrl : 'views/master/inventory/budgetforecastingentry/budgetforecastentryList',
										resolve : {
											deps : [
													'$ocLazyLoad',
													function($ocLazyLoad) {
														return $ocLazyLoad
																.load([ 'js/app/master/inventor/budgetforecastingentry/budgetforecastentryListCtrl.js' ]);
													} ]
										}
									})
						//SalesEntry
						 .state(
						'app.crm.salesforecastentry.list',
						{
							url : '/master/inventory/salesforecastentry',
							data : {
								title : 'List'
							},
							controller : 'salesforecastingtreectrl',
							templateUrl : 'views/master/inventory/salesforecastingentry/salesforecastingentryList',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/salesforecastingentry/salesforecastingentryListCtrl.js' ]);
										} ]
							}
						})
						
					
					
					 .state(
								 
						'app.commercial.insurance.List',
						{
							url : '/commercial/InsuranceClaims/InsuranceClaimsList',
							data : {
								title : 'List'
							},
							controller : 'InsuranceClaimsList',
							templateUrl : 'views/master/InsuranceClaims/InsuranceClaimsList',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/InsuranceClaims/InsuranceClaimsList.js' ]);
										} ]
							}
						})	
						 .state(
						'app.commercial.insurance.add',
						{
							url : '/commercial/InsuranceClaims/add',
							data : {
								title : 'Add'
							},
							controller : 'InsuranceClaimsaddCtrl',
							templateUrl : 'views/master/InsuranceClaims/InsuranceClaimsAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/InsuranceClaims/InsuranceClaimsAdd.js' ]);
										} ]
							}
						})
						
						.state(
						'app.commercial.insurance.edit',
						{
							url : '/commercial/insurance/edit',
							data : {
								title : 'Edit'
							},
							controller : 'InsuranceClaimsaddCtrl',
							templateUrl : 'views/master/InsuranceClaims/InsuranceClaimsAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/InsuranceClaims/InsuranceClaimsAdd.js' ]);
										} ]
							}
						})

						
						
						
							.state(
			'app.commercial.insurance.view',
			{
				url: '/commercial/insurance/view',
				data: {
					title: 'View'
				},
				controller: 'InsuranceClaimsaddCtrl',
				templateUrl: 'views/master/InsuranceClaims/InsuranceClaimsView',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/InsuranceClaims/InsuranceClaimsAdd.js'])
						}]
				}

			})
						
						
				    
						
						
                        
                        
                        
                        //SALES Update ENtry
						
						
						
		/*.state('app.crm.salesUpdateEntry.salesUpdateEntryList',
			{
				url: '/crm/salesUpdateEntryList',
				data: {
					title: 'List'
				},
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
			})	
			
			
			.state('app.crm.salesUpdateEntry.salesUpdateEntryAdd',
			{
				url: '/crm/salesUpdateEntryAdd',
				data: {
					title: 'Add'
				},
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
			})	
			
			.state('app.crm.salesUpdateEntry.salesUpdateEntryEdit',
			{
				url: '/crm/salesUpdateEntryEdit/:salesSupportId',
				data: {
					title: 'Edit'
				},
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
			})	

            .state('app.crm.salesUpdateEntry.salesUpdateEntryView',
			{
				url: '/crm/salesUpdateEntryView/:salesSupportId',
				data: {
					title: 'View'
				},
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
			})	*/
						
						//SALES MEETING REPORT
						
						
							 .state(
						'app.crm.salesmeeting.list',
						{
							url : '/master/inventory/salesMeeting',
							data : {
								title : 'List'
							},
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
						})
						
						
							/*//SALES CALL REPORT
						
							.state('app.crm.salescallreport', {
				abstract : true,
				templateUrl : "views/common.jsp",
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
						})*/
						
						
						//Sales Plan Entry
						 .state(
						'app.crm.salesplan.list',
						{
							url : '/master/inventory/salesplan',
							data : {
								title : 'List'
							},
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
						})
						
						 .state(
						'app.crm.salesplan.add',
						{
							url : '/master/inventory/salesplanadd',
							data : {
								title : 'Add'
							},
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
						})
						.state(
						'app.crm.salesplan.edit',
						{
							url : '/master/inventory/salesplanedit',
							data : {
								title : 'List'
							},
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
						})
						
						.state(
						'app.crm.salesplan.view',
						{
							url : '/master/inventory/salesplanview',
							data : {
								title : 'View'
							},
							controller : 'salesplanaddctrl',
							templateUrl : 'views/master/inventory/salesforecastingentry/salesplanview',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/salesforecastingentry/salesplanAddCtrl.js' ]);
										} ]
							}
						})
						
						//Booking Forecast Report
						
						 .state(
						'app.crm.bookingforecast.list',
						{
							url : '/master/inventory/bookingforecastList',
							data : {
								title : 'List'
							},
							controller : 'bookingforecastListCtrl',
							templateUrl : 'views/master/inventory/bookingforecast/bookingforecastList',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/bookingforecast/bookingforecastListCtrl.js' ]);
										} ]
							}
						})
						
						.state(
					'app.crm.bookingforecast.redirect',
					{
						url : '/Bookingforecast/bookingList',
						data : {
							title : 'BookingList'
						},
						controller : 'redirectList',
						templateUrl : 'views/master/inventory/bookingforecast/bookingredirectList',
						resolve : {
							deps : [
									'$ocLazyLoad',
									function($ocLazyLoad) {
										return $ocLazyLoad
												.load([ 'js/app/master/inventor/bookingforecast/bookingforecastListCtrl.js' ]);
									} ]
						}
					})
						
						 .state(
						'app.crm.bookingforecast.add',
						{
							url : '/master/inventory/bookingforecastAdd',
							data : {
								title : 'Add'
							},
							controller : 'bookingforecastAddCtrl',
							templateUrl : 'views/master/inventory/bookingforecast/bookingforecastAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/bookingforecast/bookingforecastAddCtrl.js' ]);
										} ]
							}
						})
						.state(
						'app.crm.bookingforecast.edit',
						{
							url : '/master/inventory/bookingforecastEdit',
							data : {
								title : 'Edit'
							},
							controller : 'bookingforecastAddCtrl',
							templateUrl : 'views/master/inventory/bookingforecast/bookingforecastAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/bookingforecast/bookingforecastAddCtrl.js' ]);
										} ]
							}
						})
						
						.state(
						'app.crm.bookingforecast.view',
						{
							url : '/master/inventory/bookingforecastView',
							data : {
								title : 'View'
							},
							controller : 'bookingforecastAddCtrl',
							templateUrl : 'views/master/inventory/bookingforecast/bookingforecastView',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/bookingforecast/bookingforecastAddCtrl.js' ]);
										} ]
							}
						})
						
						
						// CF Allocation
						
						
						
						 .state('app.crm.cfAllocation.list',
						{
							url : '/master/inventory/cfAllocationList',
							data : {
								title : 'List'
							},
							controller : 'cfAllocationListCtrl',
							templateUrl : 'views/master/inventory/cfAllocation/cfAllocationList',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/cfAllocation/cfAllocationListCtrl.js' ]);
										} ]
							}
						})
						
						
						
						 .state(
						'app.crm.cfAllocation.add',
						{
							url : '/master/inventory/cfAllocationAdd',
							data : {
								title : 'Add'
							},
							controller : 'cfAllocationAddCtrl',
							templateUrl : 'views/master/inventory/cfAllocation/cfAllocationAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/cfAllocation/cfAllocationAddCtrl.js' ]);
										} ]
							}
						})
						.state(
						'app.crm.cfAllocation.edit',
						{
							url : '/master/inventory/cfAllocationEdit',
							data : {
								title : 'Edit'
							},
							controller : 'cfAllocationAddCtrl',
							templateUrl : 'views/master/inventory/cfAllocation/cfAllocationAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/cfAllocation/cfAllocationAddCtrl.js' ]);
										} ]
							}
						})
						
						.state(
						'app.crm.cfAllocation.view',
						{
							url : '/master/inventory/cfAllocationView',
							data : {
								title : 'View'
							},
							controller : 'cfAllocationAddCtrl',
							templateUrl : 'views/master/inventory/cfAllocation/cfAllocationView',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/cfAllocation/cfAllocationAddCtrl.js' ]);
										} ]
							}
						})
				
						
						
						//Allocation Matrix 
						
				
						
						
						
						 .state('app.cms.allocationMatrix.list',
						{
							url : '/master/inventory/allocationMatrixList',
							data : {
								title : 'List'
							},
							controller : 'allocationMatrixListCtrl',
							templateUrl : 'views/master/inventory/allocationMatrix/allocationMatrixList',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/allocationMatrix/allocationMatrixListCtrl.js' ]);
										} ]
							}
						})
						
						
						
						 .state(
						'app.cms.allocationMatrix.add',
						{
							url : '/master/inventory/allocationMatrixAdd',
							data : {
								title : 'Add'
							},
							controller : 'allocationMatrixAddCtrl',
							templateUrl : 'views/master/inventory/allocationMatrix/allocationMatrixAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/allocationMatrix/allocationMatrixAddCtrl.js' ]);
										} ]
							}
						})
						.state(
						'app.cms.allocationMatrix.edit',
						{
							url : '/master/inventory/allocationMatrixEdit',
							data : {
								title : 'Edit'
							},
							controller : 'allocationMatrixAddCtrl',
							templateUrl : 'views/master/inventory/allocationMatrix/allocationMatrixAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/allocationMatrix/allocationMatrixAddCtrl.js' ]);
										} ]
							}
						})
						
						.state(
						'app.cms.allocationMatrix.view',
						{
							url : '/master/inventory/allocationMatrixView',
							data : {
								title : 'View'
							},
							controller : 'allocationMatrixAddCtrl',
							templateUrl : 'views/master/inventory/allocationMatrix/allocationMatrixView',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/allocationMatrix/allocationMatrixAddCtrl.js' ]);
										} ]
							}
						})
				
						
						
						
						 .state(
						'app.commercial.bookinganalysis.list',
						{
							url : '/commercial/bookinganalysis',
							data : {
								title : 'List'
							},
							controller : 'bookinganalysisListCtrl',
							templateUrl : 'views/salesmarketing/booking/bookinganalysisList',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/salesmarketing/booking/bookinganalysisListCtrl.js' ]);
										} ]
							}
						})
						
						
						
						
                /*     .state(
						'app.commercial.mrg.list',
						{
							url : '/marketing/mrg',
							data : {
								title : 'List'
							},
							controller : 'mrgListCtrl',
							templateUrl : 'views/salesmarketing/mrg/mrgList',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/salesmarketing/mrg/mrgListCtrl.js' ]);
										} ]
							}
						})
						
						.state(
						'app.commercial.mrg.add',
						{
							url : '/marketing/mrg/add',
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
													.load([ 'js/app/salesmarketing/mrg/mrgAddCtrl.js' ]);
										} ]
							}
						})
						
						.state(
						'app.commercial.mrg.edit',
						{
							url : '/marketing/mrg/edit?mrgId',
							data : {
								title : 'Edit'
							},
							controller : 'mrgAddCtrl',
							templateUrl : 'views/salesmarketing/mrg/mrgAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/salesmarketing/mrg/mrgAddCtrl.js' ]);
										} ]
							}
						})
						
						.state(
						'app.commercial.mrg.view',
						{
							url : '/marketing/mrg/view?mrgId',
							data : {
								title : 'View'
							},
							controller : 'mrgViewCtrl',
							templateUrl : 'views/salesmarketing/mrg/mrgView',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/salesmarketing/mrg/mrgAddCtrl.js' ]);
										} ]
							}
						})
						
						.state(
						'app.commercial.mrg.copy',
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
													.load([ 'js/app/salesmarketing/mrg/mrgAddCtrl.js' ]);
										} ]
							}
						})
*/						
						//BL DO Target
						
						.state(
						'app.crm.bldotarget.list',
						{
							url : '/crm/bldotargetList',
							data : {
								title : 'List'
							},
							controller : 'bldotargetListCtrl',
							templateUrl : 'views/salesmarketing/bldotarget/bldotargetList',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/salesmarketing/bldotarget/bldotargetListCtrl.js' ]);
										} ]
							}
						})
						
					/*	.state(
						'app.crm.bldotarget.add',
						{
							url : '/crm/bldotarget/add',
							data : {
								title : 'Add'
							},
							controller : 'bldotargetAddCtrl',
							templateUrl : 'views/salesmarketing/bldotarget/bldotargetAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/salesmarketing/bldotarget/bldotargetAddCtrl.js' ]);
										} ]
							}
						})
						
						.state(
						'app.crm.bldotarget.edit',
						{
							url : '/crm/bldotarget/bldotargetEdit',
							data : {
								title : 'Edit'
							},
							controller : 'bldotargetAddCtrl',
							templateUrl : 'views/salesmarketing/bldotarget/bldotargetAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/salesmarketing/bldotarget/bldotargetAddCtrl.js' ]);
										} ]
							}
						})
						
						
						*/
						//Budget Plan
							 .state(
						'app.commercial.budgetplan.list',
						{
							url : '/commercial/budgetplan/list',
							data : {
								title : 'List'
							},
							controller : 'budgetplanctrl',
							templateUrl : 'views/master/inventory/budgetforecastingentry/BugdetplanList',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/budgetforecastingentry/BugdetplanListCtrl.js' ]);
										} ]
							}
						})
						
						 .state(
						'app.commercial.budgetplan.add',
						{
							url : '/commercial/budgetplan/add',
							data : {
								title : 'Add'
							},
							controller : 'budgetplanaddctrl',
							templateUrl : 'views/master/inventory/budgetforecastingentry/BugdetplanAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/budgetforecastingentry/BugdetplanAddCtrl.js' ]);
										} ]
							}
						})
						.state(
						'app.commercial.budgetplan.edit',
						{
							url : '/commercial/budgetplan/edit',
							data : {
								title : 'Edit'
							},
							controller : 'budgetplanaddctrl',
							templateUrl : 'views/master/inventory/budgetforecastingentry/BugdetplanAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/budgetforecastingentry/BugdetplanAddCtrl.js' ]);
										} ]
							}
						})
						
						.state(
						'app.commercial.budgetplan.view',
						{
							url : '/commercial/budgetplan/view',
							data : {
								title : 'View'
							},
							controller : 'budgetplanaddctrl',
							templateUrl : 'views/master/inventory/budgetforecastingentry/BugdetplanView',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/budgetforecastingentry/BugdetplanAddCtrl.js' ]);
										} ]
							}
						})
						
						//Target Tool
						 .state(
								 
						'app.commercial.targettool.list',
						{
							url : '/commercial/targettool/list',
							data : {
								title : 'List'
							},
							controller : 'budgetplanctrl',
							templateUrl : 'views/master/inventory/targettool/TargetToolList',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/targettool/TargetToolListCtrl.js' ]);
										} ]
							}
						})
						
						 .state(
						'app.commercial.targettool.add',
						{
							url : '/commercial/targettool/add',
							data : {
								title : 'Add'
							},
							controller : 'budgetplanaddctrl',
							templateUrl : 'views/master/inventory/targettool/TargetToolAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/targettool/TargetToolAddCtrl.js' ]);
										} ]
							}
						})
						.state(
						'app.commercial.targettool.edit',
						{
							url : '/commercial/targettool/edit',
							data : {
								title : 'Edit'
							},
							controller : 'budgetplanaddctrl',
							templateUrl : 'views/master/inventory/targettool/TargetToolAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/targettool/TargetToolAddCtrl.js' ]);
										} ]
							}
						})
						
						.state(
						'app.commercial.targettool.view',
						{
							url : '/commercial/targettool/view',
							data : {
								title : 'View'
							},
							controller : 'budgetplanaddctrl',
							templateUrl : 'views/master/inventory/targettool/TargetToolView',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/targettool/TargetToolAddCtrl.js' ]);
										} ]
							}
						})
						
						// RR Summary
							
						 .state(
							'app.rrr.rrsummary.list',
							{
								url : '/master/inventory/rrsummary',
								data : {
									title : 'List'
								},
								controller : 'rrsummaryListCtrl',
								templateUrl : 'views/master/inventory/rrsummary/rrsummaryList',
								resolve : {
									deps : [
											'$ocLazyLoad',
											function($ocLazyLoad) {
												return $ocLazyLoad
														.load([ 'js/app/master/inventor/rrsummary/rrsummaryListCtrl.js' ]);
											} ]
								}
							})
								// RR Summary Report
							
						 .state(
							'app.salesmarketing.rrsummary.list1',
							{
								url : '/master/inventory/rrsummaryReport',
								data : {
									title : 'List'
								},
								controller : 'rrsummaryListCtrl',
								templateUrl : 'views/master/inventory/rrsummary/rrsummaryList',
								resolve : {
									deps : [
											'$ocLazyLoad',
											function($ocLazyLoad) {
												return $ocLazyLoad
														.load([ 'js/app/master/inventor/rrsummary/rrsummaryListCtrl.js' ]);
											} ]
								}
							})
							
							
							//Monthly Sales Rep Performance Report
							.state(
							'app.rrr.monthlySalesRepReport.monthlySalesRepReportList',
							{
								url : '/reports/monthlySalesRepReport/monthlySalesRepReportList',
								data : {
									title : 'List'
								},
								controller : 'monthlySalesRepReportCtrl',
								templateUrl : '/views/reports/monthlySalesRepReport/monthlySalesRepReportList',
								resolve : {
									deps : [
											'$ocLazyLoad',
											function($ocLazyLoad) {
												return $ocLazyLoad
														.load([ 'js/app/reports/monthlySalesRepReport/monthlySalesRepReportList.js' ]);
											} ]
								}
							})
							
							
							.state('app.commercial.proformaPnl', {
									abstract : true,
									templateUrl : "views/common",
									data : {
										title : 'POINT TO POINT COSTS'
									}
								})
							
							
							.state(
				'app.commercial.proformaPnl.list',
				{
					url : '/commercial/ProformaPnlProjection/list',
					data : {
						title : 'List'
					},
					controller : 'ProformaPnlListCtrl',
					
					templateUrl : 'views/operation/ProformaPnl/ProformaPnlList',
					resolve : {
						deps : [
								'$ocLazyLoad',
								function($ocLazyLoad) {
									return $ocLazyLoad
											.load([ 'js/app/operation/ProformaPnl/ProformaPnlListCtrl.js' ]);
								} ]
					}
				})
				
				
.state('app.commercial.proformaPnl.viewratepoint',
					{
						url : '/commercial/ProformaPnlProjection/viewratepoints',
						data : {
							title : 'View'
						},
						controller : 'ProformaPnlAddCtrl',
						templateUrl : 'views/operation/slotPurchase/slotPurchaseViewRatePoint',
						resolve : {
							deps : [
									'$ocLazyLoad',
									function($ocLazyLoad) {
										return $ocLazyLoad
												.load([ 'js/app/operation/ProformaPnl/ProformaPnlAddCtrl.js' ]);
									} ]
						}

					})
		.state(
				'app.commercial.proformaPnl.add',
				{
					url : '/commercial/ProformaPnlProjection/add',
					data : {
						title : 'Add'
					},
					controller : 'ProformaPnlAddCtrl',
					templateUrl : 'views/operation/ProformaPnl/ProformaPnlAdd',
					resolve : {
						deps : [
								'$ocLazyLoad',
								function($ocLazyLoad) {
									return $ocLazyLoad
											.load([ 'js/app/operation/ProformaPnl/ProformaPnlAddCtrl.js' ])
								} ]
					}

				})
				.state(
						'app.commercial.proformaPnl.edit',
						{
							url : '/commercial/ProformaPnlProjection/Edit',
							data : {
								title : 'Edit'
							},

							controller : 'ProformaPnlAddCtrl',
							templateUrl : 'views/operation/ProformaPnl/ProformaPnlAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/operation/ProformaPnl/ProformaPnlAddCtrl.js' ]);
										} ]

							}
						})

						.state(
						'app.commercial.proformaPnl.view',
						{
							url : '/commercial/ProformaPnlProjection/View',
							data : {
								title : 'View'
							},

							controller : 'ProformaPnlAddCtrl',
							templateUrl : 'views/operation/ProformaPnl/ProformaPnlView',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/operation/ProformaPnl/ProformaPnlAddCtrl.js' ]);
										} ]

							}
						})

						
						
						
						//P2P -V2
						
						.state('app.commercial.proformaPnlNew', {
									abstract : true,
									templateUrl : "views/common",
									data : {
										title : 'POINT TO POINT COSTS V2'
									}
								})
							
							
							.state(
				'app.commercial.proformaPnlNew.list',
				{
					url : '/commercial/ProformaPnlProjectionNew/list',
					data : {
						title : 'List'
					},
					controller : 'ProformaPnlListNewCtrl',
					
					templateUrl : 'views/operation/ProformaPnlNew/ProformaPnlNewList',
					resolve : {
						deps : [
								'$ocLazyLoad',
								function($ocLazyLoad) {
									return $ocLazyLoad
											.load([ 'js/app/operation/ProformaPnlNew/ProformaPnlNewListCtrl.js' ]);
								} ]
					}
				})
				
						
						//Sales Budget
						.state(
						 		 
						'app.salesmarketing.salesbudget.list',
						{
							url : '/salesmarketing/salesbudget/list',
							data : {
								title : 'List'
							},
							controller : 'salesbudgetctrl',
							templateUrl : 'views/master/inventory/salesbudget/SalesBudgetList',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/salesbudget/SalesBudgetListCtrl.js' ]);
										} ]
							}
						})
						
						 .state(
						'app.salesmarketing.salesbudget.add',
						{
							url : '/salesmarketing/salesbudget/add',
							data : {
								title : 'Add'
							},
							controller : 'salesbudgetaddctrl',
							templateUrl : 'views/master/inventory/salesbudget/SalesBudgetAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/salesbudget/SalesBudgetAddCtrl.js' ]);
										} ]
							}
						})
						.state(
						'app.salesmarketing.salesbudget.edit',
						{
							url : '/salesmarketing/salesbudget/edit',
							data : {
								title : 'Edit'
							},
							controller : 'salesbudgetaddctrl',
							templateUrl : 'views/master/inventory/salesbudget/SalesBudgetAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/salesbudget/SalesBudgetAddCtrl.js' ]);
										} ]
							}
						})
					

						
			/*			// RateQuotation
							
						 .state(
							'app.crm.mrg.list',
							{
								url : '/master/inventory/mrgView',
								data : {
									title : 'List'
								},
								controller : 'mrgListCtrl',
								templateUrl : 'views/salesmarketing/mrg/mrgViewList',
								resolve : {
									deps : [
											'$ocLazyLoad',
											function($ocLazyLoad) {
												return $ocLazyLoad
														.load([ 'js/app/salesmarketing/mrg/mrgListCtrl.js' ]);
											} ]
								}
							})
							*/
							///ICD
							
							
		                     .state(
								'app.crm.icd.list',
								{
									url : '/icd/list',
									data : {
										title : 'List'
									},
									controller : 'ICDListCtrl',
									templateUrl : 'views/salesmarketing/icd/icdList',
									resolve : {
										deps : [
												'$ocLazyLoad',
												function($ocLazyLoad) {
													return $ocLazyLoad
															.load(['js/app/master/ihcmatrixcost/ICDListCtrl.js' ]);
												} ]
									}
								})
								
								    .state(
								'app.crm.icd.view',
								{
									url : '/icd/view',
									data : {
										title : 'View'
									},
									controller : 'ICDViewCtrl',
									templateUrl : 'views/salesmarketing/icd/icdView',
									resolve : {
										deps : [
												'$ocLazyLoad',
												function($ocLazyLoad) {
													return $ocLazyLoad
															.load([ 'js/app/master/ihcmatrixcost/ICDViewCtrls.js' ]);
												} ]
									}
								})
								

						//      Rate Enquiry							
				.state('app.crm.rateenquiry', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Rate Enquiry'
				}
			})
//			rateenquiryApproval
						.state('app.commercial.rateenquiryApprove', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Rate Enquiry Response'
				}
			})
					 .state(
						'app.crm.rateenquiry.list',
						{
							url : '/master/inventory/rateenquiry',
							data : {
								title : 'List'
							},
							controller : 'requestrateenquiryListCtrl',
							templateUrl : 'views/master/inventory/rateenquiry/rateenquiryList',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/rateenquiry/rateenquiryListCtrl.js' ]);
										} ]
							}
						})
						
						 .state(
						'app.crm.rateenquiry.add',
						{
							url : '/master/inventory/rateenquiry/Add',
							data : {
								title : 'Add'
							},
							controller : 'rateenquiryAddCtrl',
							templateUrl : 'views/master/inventory/rateenquiry/rateenquiryAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/rateenquiry/rateenquiryAddCtrl.js' ]);
										} ]
							}
						})
						
						 .state(
						'app.crm.rateenquiry.copy',
						{
							url : '/master/inventory/rateenquiry/copy',
							data : {
								title : 'Add'
							},
							controller : 'rateenquiryAddCtrl',
							templateUrl : 'views/master/inventory/rateenquiry/rateenquiryAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/rateenquiry/rateenquiryAddCtrl.js' ]);
										} ]
							}
						})
						
							 .state(
						'app.crm.rateenquiry.edit',
						{
							url : '/master/inventory/rateenquiry/edit',
							data : {
								title : 'Edit'
							},
							controller : 'rateenquiryAddCtrl',
							templateUrl : 'views/master/inventory/rateenquiry/rateenquiryAdd',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/rateenquiry/rateenquiryAddCtrl.js' ]);
										} ]
							}
						})
						
						 .state(
						'app.crm.rateenquiry.view',
						{
							url : '/master/inventory/rateenquiry/view',
							data : {
								title : 'View'
							},
							controller : 'rateenquiryAddCtrl',
							templateUrl : 'views/master/inventory/rateenquiry/rateenquiryView',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/rateenquiry/rateenquiryAddCtrl.js' ]);
										} ]
							}
						})
						
						 .state(
						'app.crm.rateenquiry.editforrateenquiryDate',
						{
							url : '/master/inventory/rateenquiry/editforrateenquiryDate',
							data : {
								title : 'Edit'
							},
							controller : 'rateenquiryAddCtrl',
							templateUrl : 'views/master/inventory/rateenquiry/rateenquiryDateExtend',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/rateenquiry/rateenquiryAddCtrl.js' ]);
										} ]
							}
						})
						
						
						
						 .state(
						'app.commercial.rateenquiryApprove.view',
						{
							url : '/master/inventory/rateenquiryApproval/view',
							data : {
								title : 'View'
							},
							controller : 'rateenquiryAddCtrl',
							templateUrl : 'views/master/inventory/rateenquiryApproval/rateenquiryApprovalView',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/rateenquiry/rateenquiryAddCtrl.js' ]);
										} ]
							}
						})
						
						
						
						 .state(
						'app.commercial.rateenquiryApprove.Approve',
						{
							url : '/master/inventory/rateenquiryApprovalNew/view',
							data : {
								title : 'View'
							},
							controller : 'rateenquiryApprovalNewCtrl',
							templateUrl : 'views/master/inventory/rateenquiryApproval/rateenquiryApprovalNewView',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/rateenquiry/rateenquiryApprovalCtrl.js' ]);
										} ]
							}
						})
						
						
						
						 .state(
						'app.commercial.rateenquiryApprove.commercialApprove',
						{
							url : '/master/inventory/rateenquiryApprovalNew/commercialApprove',
							data : {
								title : 'View'
							},
							controller : 'rateenquiryCommercialApproveCTRL',
							templateUrl : 'views/master/inventory/rateenquiryApproval/rateenquiryRebateApproval',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/rateenquiry/rateenquiryApprovalCtrl.js' ]);
										} ]
							}
						})
						
						 .state(
						'app.commercial.rateenquiryApprove.financialApprove',
						{
							url : '/master/inventory/rateenquiryApprovalNew/financialApprove',
							data : {
								title : 'View'
							},
							controller : 'rateenquiryCommercialApproveCTRL',
							templateUrl : 'views/master/inventory/rateenquiryApproval/rateenquiryRebateFinancialApproval',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/rateenquiry/rateenquiryApprovalCtrl.js' ]);
										} ]
							}
						})
						
						
						
							 .state(
						'app.crm.rateenquiry.editforadmin',
						{
							url : '/master/inventory/rateenquiry/editforadmin',
							data : {
								title : 'Edit'
							},
							controller : 'rateenquiryAdminEditCtrl',
							templateUrl : 'views/master/inventory/rateenquiry/rateenquiryAdminEdit',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/rateenquiry/rateenquiryAdminEditCtrl.js' ]);
										} ]
							}
						})
						
//						 DRAFT LIST
						
						 .state(
						'app.crm.rateenquiry.draft',
						{
							url : '/master/inventory/rateenquiry/Draft',
							data : {
								title : 'Draft'
							},
							controller : 'rateenquiryDraftCtrl',
							templateUrl : 'views/master/inventory/rateenquiry/draftList',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/rateenquiry/rateenquiryDraftCtrl.js' ]);
										} ]
							}
						})
						
						
						
							 .state(
						'app.crm.rateenquiry.editDraft',
						{
							url : '/master/inventory/rateenquiry/editDraft',
							data : {
								title : 'Add'
							},
							controller : 'rateenquiryEditCtrl',
							templateUrl : 'views/master/inventory/rateenquiry/draftEdit',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/rateenquiry/rateenquiryDraftCtrl.js' ]);
										} ]
							}
						})
						// RateQuotation
						
						 .state(
							'app.commercial.rateenquiryApprove.list',
							{
								url : '/master/inventory/rateenquiryApprove',
								data : {
									title : 'List'
								},
								controller : 'requestrateenquiryApprovalListCtrl',
								templateUrl : 'views/master/inventory/rateenquiry/rateenquiryApproveList',
								resolve : {
									deps : [
											'$ocLazyLoad',
											function($ocLazyLoad) {
												return $ocLazyLoad
														.load([ 'js/app/master/inventor/rateenquiry/rateenquiryApprovalList.js' ]);
											} ]
								}
							})
							
							
							.state(
							'app.commercial.rateenquiryBackhaulApprove.list',
							{
								url : '/master/inventory/rateenquiryBackhaulApprove',
								data : {
									title : 'List'
								},
								controller : 'rateenquiryBackhaulApprovalListCtrl',
								templateUrl : 'views/master/inventory/rateenquiry/rateenquiryBackhaulApproveList',
								resolve : {
									deps : [
											'$ocLazyLoad',
											function($ocLazyLoad) {
												return $ocLazyLoad
														.load([ 'js/app/master/inventor/rateenquiry/rateenquiryBackhaulApprovalList.js' ]);
											} ]
								}
							})
							
							
							
						 .state(
						'app.commercial.rateenquiryBackhaulApprove.Approve',
						{
							url : '/master/inventory/rateenquiryBackhaulApproveNew/view',
							data : {
								title : 'View'
							},
							controller : 'rateenquiryBackhaulApproveNewCtrl',
							templateUrl : 'views/master/inventory/rateenquiryApproval/rateenquiryBackhaulApproveNewView',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/rateenquiry/rateenquiryBackhaulApproveCtrl.js' ]);
										} ]
							}
						})
						
							
					// RE Report
							
						 .state(
							'app.rereport.reportList',
							{
								url : '/master/inventory/REReport',
								data : {
									title : 'RE Report'
								},
								controller : 'reReportList',
								templateUrl : 'views/reports/reReport/reReportList',
								resolve : {
									deps : [
											'$ocLazyLoad',
											function($ocLazyLoad) {
												return $ocLazyLoad
														.load([ 'js/app/master/inventor/reReport/reReportList.js' ]);
											} ]
								}
							})	
							
							
							
							
							
							
							
							.state('app.commercial.detentionWaiverApprove', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Detention Waiver Approve'
				}
			})
							
							
							 .state(
								'app.commercial.detentionWaiverApprove.list',
								{
									url : '/master/commercial/detentionWaiverApprove',
									data : {
										title : 'List'
									},
									controller : 'detentionWaiverApproveListCtrl',
									templateUrl : 'views/master/inventory/detentionWaiverApprove/detentionWaiverApproveList',
									resolve : {
										deps : [
												'$ocLazyLoad',
												function($ocLazyLoad) {
													return $ocLazyLoad
															.load([ 'js/app/master/inventor/detentionWaiverApprove/detentionWaiverApproveList.js' ]);
												} ]
									}
								})
								
								
								
															 .state(
								'app.commercial.detentionWaiverApprove.edit',
								{
									url : '/master/commercial/detentionWaiverApproveEdit',
									data : {
										title : 'Edit'
									},
									controller : 'detentionWaiverApproveEditCtrl',
									templateUrl : 'views/master/inventory/detentionWaiverApprove/detentionWaiverApproveEditList',
									resolve : {
										deps : [
												'$ocLazyLoad',
												function($ocLazyLoad) {
													return $ocLazyLoad
															.load([ 'js/app/master/inventor/detentionWaiverApprove/detentionWaiverApproveEdit.js' ]);
												} ]
									}
								})
								
								
.state(
			'app.commercial.detentionWaiverApprove.view',
			{
				url : '/master/inventory/detentionWaiverApprove/detentionWaiverApproveView',
				data : {
					title : 'View'
				},
				controller : 'detentionwaiverEditCtrl',
				templateUrl : 'views/master/inventory/detentionWaiverApprove/detentionWaiverApproveView',
				resolve : {
					deps : [
							'$ocLazyLoad',
							function($ocLazyLoad) {
								return $ocLazyLoad
										.load([ 'js/app/operation/detentionwaiver/detentionwaiverEditCtrl.js' ]);
							} ]
				}
			})

								
								//Budget Outlook
								
								.state('app.commercial.budgetoutlook', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'budgetoutlook'
				}
			})
								
							 .state(
						'app.commercial.budgetoutlook.list',
						{
							url : '/commercial/budgetoutlook/list',
							data : {
								title : 'List'
							},
							controller : 'budgetoutlookctrl',
							templateUrl : 'views/master/inventory/budgetforecastingentry/BudgetOutlook',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/budgetforecastingentry/BudgetOutlookEditCtrl.js' ]);
										} ]
							}
						})

								
							 .state(
						'app.commercial.budgetoutlook.rfmonthlylist',
						{
							url : '/commercial/budgetoutlook/rfmonthly',
							data : {
								title : 'List'
							},
							controller : 'budgetoutlookrfctrl',
							templateUrl : 'views/master/inventory/budgetforecastingentry/BudgetOutlookRF',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/budgetforecastingentry/BudgetOutlookEditRFCtrl.js' ]);
										} ]
							}
						})
						
						
						//Corrected BL
								
								.state('app.rrr.correctedbl', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'correctedBL'
				}
			})
								
							 .state(
						'app.rrr.correctedbl.list',
						{
							url : '/views/reports/correctedBL/correctedBlList',
							data : {
								title : 'List'
							},
							controller : 'correctedbl',
							templateUrl : '/views/reports/correctedBL/correctedBlList',
							resolve : {
								deps : [
										'$ocLazyLoad',
										function($ocLazyLoad) {
											return $ocLazyLoad
													.load([ 'js/app/master/inventor/correctedBL/correctedBlCtrlList.js' ]);
										} ]
							}
						})
						
						//RRR Perfomance
						
						
						.state('app.rrr.rrrPerfomance', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'RRR Perfomance Report'
					}
			})
			
						
						.state(
						'app.rrr.rrrPerfomance.list',
						{
								url : '/views/reports/rrrPerfomance/rrrPerfomanceList',
								data : {
									title : 'List'
								},
									controller : 'rrrPerfomanceReportCtrl',
									templateUrl : '/views/reports/rrrPerfomance/rrrPerfomanceList',
									resolve : {
										deps : [
											'$ocLazyLoad',
											function($ocLazyLoad) {
												return $ocLazyLoad
												.load([ 'js/app/master/inventor/rrrPerfomance/rrrPerfomanceListCtrl.js' ]);
											} ]
									}
						})
						
						
						
						.state('app.mis.invoiceSummaryReport', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Invoice Summary Report'
					}
			})
			
						
						.state(
						'app.mis.invoiceSummaryReport.list',
						{
								url : '/views/reports/invoiceSummaryReport/invoiceSummaryReportList',
								data : {
									title : 'List'
								},
									controller : 'invoiceSummaryReportCtrl',
									templateUrl : '/views/reports/invoiceSummaryReport/invoiceSummaryReportList',
									resolve : {
										deps : [
											'$ocLazyLoad',
											function($ocLazyLoad) {
												return $ocLazyLoad
												.load([ 'js/app/master/inventor/invoiceSummaryReport/invoiceSummaryReportListCtrl.js' ]);
											} ]
									}
						})

						
					.state('app.mis.longStandingReport', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Long Standing Report'
					}
			})
			
						
						.state(
						'app.mis.longStandingReport.list',
						{
								url : '/views/reports/longStandingReport/longStandingReportList',
								data : {
									title : 'List'
								},
									controller : 'longStandingReportCtrl',
									templateUrl : '/views/reports/longStandingReport/longStandingReportList',
									resolve : {
										deps : [
											'$ocLazyLoad',
											function($ocLazyLoad) {
												return $ocLazyLoad
												.load([ 'js/app/master/inventor/longStandingReport/longStandingReportListCtrl.js' ]);
											} ]
									}
						})
						
				
//RRR Replacement log
						
						
						.state('app.rrr.replacementrrrLog', {
				abstract : true,
				templateUrl : "views/common.jsp",
				data : {
					title : 'Replacement RRR Log'
					}
			})
			
						
						.state(
						'app.rrr.replacementrrrLog.list',
						{
								url : '/views/reports/replacementrrrLog/replacementrrrLog',
								data : {
									title : 'List'
								},
									controller : 'replacementrrrLogCtrl',
									templateUrl : '/views/reports/replacementrrrLog/replacementrrrLog',
									resolve : {
										deps : [
											'$ocLazyLoad',
											function($ocLazyLoad) {
												return $ocLazyLoad
												.load([ 'js/app/master/inventor/replacementrrrLog/replacementrrrLogCtrl.js' ]);
											} ]
									}
						})
						
						
						//imdg check screen 
			
			.state(
			'app.operation.CheckImdg.list',
			{
				url: '/master/imdgCheck/check',
				data: {
					title: 'Check'
				},
				controller: 'imdgAddCtrl',
				templateUrl: 'views/master/imdgCheck/checkIMDG',
				resolve: {
					deps: [
						'$ocLazyLoad',
						function($ocLazyLoad) {
							return $ocLazyLoad
								.load(['js/app/master/imdgCheck/imdgCheckAddctrl.js'])
						}]
				}

			})
						
						
						
}
angular.module('neuboard').config(config).run(function($rootScope, $state) {
	$rootScope.$state = $state;
});
