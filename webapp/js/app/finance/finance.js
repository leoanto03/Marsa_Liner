angular.module('app').config(['$stateProvider', '$urlRouterProvider', function($stateProvider, $urlRouterProvider) {

	$stateProvider.state('app.finance', {
		abstract: true,
		data: {
			title: 'Finance'
		}
	})

		.state('app.finance.invoice', {
			abstract: true,
			data: {
				title: 'Invoice'
			}
		})
		
		.state('app.finance.invoice.einvoice', {
			abstract: true,
			data: {
				title: 'E-Invoice'
			}
		})

		.state('app.finance.invoice.PHCInvoicenew', {
			abstract: true,
			data: {
				title: 'PHC Invoice'
			}
		})
		
		.state('app.finance.invoice.jakartathcInvoice', {
			abstract: true,
			data: {
				title: 'Jakarata THC Invoice'
			}
		})



		.state('app.finance.rfooginvoice', {
			abstract: true,
			data: {
				title: 'RF OOG INVOICE'
			}
		})

		.state('app.finance.transaction', {
			abstract: true,
			data: {
				title: 'Transaction'
			}
		})

		.state('app.finance.tax', {
			abstract: true,
			data: {
				title: 'Tax'
			}
		})

		.state('app.finance.transaction.journalvoucher', {
			abstract: true,
			data: {
				title: 'Journal Voucher'
			}
		})

		.state('app.finance.transaction.jvmodula', {
			abstract: true,
			data: {
				title: 'Joint Venture Accounts'
			}
		})

		.state('app.finance.reports', {
			abstract: true,
			data: {
				title: 'Reports'
			}
		}).state('app.finance.asset', {
			abstract: true,
			data: {
				title: 'Asset'
			}
		}).state('app.finance.inventory', {
			abstract: true,
			data: {
				title: 'Inventory'
			}
		}).state('app.finance.purchase', {
			abstract: true,
			data: {
				title: 'Purchase'
			}
		})

		.state('app.finance.reports.income', {
			abstract: true,
			data: {
				title: 'Income'
			}
		})
		
		.state('app.finance.reports.expense', {
			abstract: true,
			data: {
				title: 'Expense'
			}
		})

		.state('app.finance.reports.receivable', {
			abstract: true,
			data: {
				title: 'Receivable'
			}
		}).state('app.finance.reports.payable', {
			abstract: true,
			data: {
				title: 'Payable'
			}
		})

		.state('app.finance.transaction.freightmanifest', {
			abstract: true,
			data: {
				title: 'Freight Manifest'
			}
		})

		.state('app.finance.transaction.revenuereport', {
			abstract: true,
			data: {
				title: 'Revenue Report'
			}
		})

		.state('app.finance.transaction.freightmanifeststock', {
			abstract: true,
			data: {
				title: 'Stack discharge'
			}
		})

		.state('app.finance.controlscreen', {
			abstract: true,
			data: {
				title: 'Control Screen'
			}
		}).state('app.finance.controlscreen.controltower', {
			url: '/controlscreen/financeControlTower',
			data: {
				title: 'Finance Control Tower'
			},
			views: {
				"content@app": {
					controller: 'financeControlTowerCtrl',
					templateUrl: 'views/finance/controlscreen/controltower/financeControlTower',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/controltower/financeControlTowerCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.controlscreen.tariff', {
			abstract: true,
			data: {
				title: 'Tariff'
			}
		}).state('app.finance.controlscreen.swap', {
			abstract: true,
			data: {
				title: 'Swap'
			}
		})

		.state('app.finance.controlscreen.accounting', {
			abstract: true,
			data: {
				title: 'Accounting year close'
			}
		}).state('app.finance.reports.jointvoucher', {
			abstract: true,
			data: {
				title: 'Joint Venture'
			}
		})
		.state('app.finance.controlscreen.tariffticket', {
		       abstract : true,
		       data : {
		       title : 'Tariff Update Request'
		    }
		})
		
		.state('app.finance.transaction.openBalanceUpload', {
				abstract : true, 
				data : {
					title : 'Opening Balance'
				}
			})
		// currency

		// Slot Swap Accounting starts...

		.state('app.finance.transaction.slotswapaccounting', {
			abstract: true,
			data: {
				title: 'Slot Swap Accounting'
			}
		})
		.state('app.finance.transaction.stackrebilled', {
			abstract: true,
			data: {
				title: 'Stack Usage - Rebill Summary'
			}
		})

		.state('app.finance.transaction.slotswapaccounting.list', {
			url: '/finance/transaction/slotswapaccounting/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'slotswapaccountingListCtrl',
					templateUrl: 'views/salesmarketing/pricing/slotswapaccounting/slotswapaccountingList',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/salesmarketing/pricing/slotswapaccounting/slotswapaccountingListCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.slotswapaccounting.add', {
			url: '/finance/transaction/slotswapaccounting/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'slotswapacctAddCtrl',
					templateUrl: 'views/finance/transaction/slotswapacct/slotswapacctAdd',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/slotswapacct/slotswapacctCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.slotswapaccounting.edit', {
			url: '/finance/transaction/slotswapaccounting/edit',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'slotswapacctAddCtrl',
					templateUrl: 'views/finance/transaction/slotswapacct/slotswapacctAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/slotswapacct/slotswapacctCtrl.js']);
						}]
					}
				}
			}
		})

		// Slot Swap Accounting Ends...

		.state('app.finance.controlscreen.currency', {
			url: '/controlscreen/currency',
			data: {
				title: 'Currency View'
			},
			views: {
				"content@app": {
					controller: 'currencyController',
					templateUrl: 'views/finance/currency/currencyList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/currency/currencyListCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.currency.add', {
			url: '/controlscreen/currency/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'currencyAddCtrl',
					templateUrl: 'views/finance/currency/currencyAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/currency/currencyAddCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.currency.view', {
			url: '/controlscreen/currency/view',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'currencyAddCtrl',
					templateUrl: 'views/finance/currency/currencyView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/currency/currencyAddCtrl.js'])
						}]
					}
				}
			}
		})
		// Account Head
		.state('app.finance.controlscreen.accounthead', {
			url: '/controlscreen/accounthead/AccountHeadList',
			data: {
				title: 'Account Head'
			},
			views: {
				"content@app": {
					controller: 'AccountHeadListCtrl',
					templateUrl: 'views/finance/controlscreen/accounthead/AccountHeadList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/accounthead/AccountHeadListCtrl.js']);
						}]
					}
				}
			}
		})

		// Account attributes
		.state('app.finance.controlscreen.attributes', {
			url: '/controlscreen/attributes/attributesList',
			data: {
				title: 'Account attributes'
			},
			views: {
				"content@app": {
					controller: 'attributesListCtrl',
					templateUrl: 'views/finance/controlscreen/attributes/attributesList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/attributes/attributesCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.attributesadd', {
			url: '/controlscreen/attributes/attributesAdd',
			data: {
				title: 'Add Account attributes'
			},
			views: {
				"content@app": {
					controller: 'attributesAddCtrl',
					templateUrl: 'views/finance/controlscreen/attributes/attributesAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/attributes/attributesCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.attributesedit', {
			url: '/controlscreen/attributes/attributesEdit/:attributeId',
			data: {
				title: 'Account attributes'
			},
			views: {
				"content@app": {
					controller: 'attributesEditCtrl',
					templateUrl: 'views/finance/controlscreen/attributes/attributesAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/attributes/attributesCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.accounthead-add', {
			url: '/controlscreen/accounthead/AccountHeadAdd',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'AccountHeadAddCtrl',
					templateUrl: 'views/finance/controlscreen/accounthead/AccountHeadAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/accounthead/AccountHeadAddCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.accounthead-add1', {
			url: '/controlscreen/accounthead/AccountHeadView',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'AccountHeadAddCtrl',
					templateUrl: 'views/finance/controlscreen/accounthead/AccountHeadView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/accounthead/AccountHeadAddCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.SendMailInvoice', {
			abstract: true,
			data: {
				title: 'Send Mail'
			}
		})

		.state('app.finance.invoice.SendMailInvoice.list', {
			url: '/invoice/SendMailInvoice',
			data: {
				title: 'Send Mail'
			},
			views: {
				"content@app": {
					controller: 'invoiceViewController',
					templateUrl: 'views/finance/invoice/invoiceSendMail',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/invoiceView.js'])
						}]
					}
				}
			}
		})

		// list
		.state('app.finance.invoice.view', {
			url: '/invoice/invoiceview',
			data: {
				title: 'Invoice View'
			},
			views: {
				"content@app": {
					controller: 'invoiceController',
					templateUrl: 'views/finance/invoice/invoiceView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/invoiceCtrl.js']);
						}]
					}
				}
			}
		})
		// add
		.state('app.finance.invoice.invoiceadd', {
			url: '/invoice/invoiceAdd',
			data: {
				title: 'Invoice View'
			},
			views: {
				"content@app": {
					controller: 'invoiceAddController',
					templateUrl: 'views/finance/invoice/invoiceAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/invoiceAddCtrl.js']);
						}]
					}
				}
			}
		})

		// view
		// Express Sync (26-Nov-2026): one single invoice and its approved credit notes to Marsa Express
		.state('app.finance.invoice.expresssync', {
			url: '/invoice/expressSync?invoiceNo',
			data: {
				title: 'Express Sync'
			},
			views: {
				"content@app": {
					controller: 'expressSyncCtrl',
					templateUrl: 'views/finance/invoice/expressSync/expressSync',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/expressSync/expressSyncCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.viewsingleinvoice', {
			url: '/invoice/singleInvoiceView/:invoiceNo',
			data: {
				title: 'View Single Invoice '
			},
			views: {
				"content@app": {
					controller: 'singleInvoiceViewController',
					templateUrl: 'views/finance/invoice/singleinvoiceview',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/invoiceCtrl.js', 'js/app/finance/invoice/expressSync/expressSyncCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.invoice.viewsingleinvoice1', {
			url: '/invoice/singleInvoiceView1/:invoiceNo1',
			data: {
				title: 'View Single Invoice '
			},
			views: {
				"content@app": {
					controller: 'singleInvoiceViewController',
					templateUrl: 'views/finance/invoice/singleinvoiceview',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/invoiceCtrl.js', 'js/app/finance/invoice/expressSync/expressSyncCtrl.js']);
						}]
					}
				}
			}
		})

		// ReverseView



		.state('app.finance.invoice.invoiceReverseView', {
			url: '/invoice/invoiceReverseView/:invoiceNo',
			data: {
				title: 'Invoice Reverse View'
			},
			views: {
				"content@app": {
					controller: 'invoiceReverseViewController',
					templateUrl: 'views/finance/invoice/invoiceReverseView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/invoiceCtrl.js']);
						}]
					}
				}
			}
		})

		/*
		 * .state('app.finance.invoice.viewinvoice', { url :
		 * '/invoice/viewinvoice/', data : { title : 'View Invoice ' }, params: {
		 * invoiceNo: null, },
		 * 
		 * views : { "content@app" : { controller : 'invoiceViewController',
		 * templateUrl : 'views/finance/invoice/viewinvoice', resolve : { deps : [
		 * '$ocLazyLoad', function($ocLazyLoad) { return $ocLazyLoad.load([
		 * 'js/app/finance/invoice/invoiceCtrl.js' ]); } ] } } } })
		 */

		//journal start

		.state('app.finance.transaction.journalvoucher.list', {
			url: '/transaction/journalvoucher/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'journalVoucherCtrl',
					templateUrl: 'views/finance/transaction/journalVoucherpage',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/journalVoucherCtrl.js'])
						}]
					}
				}
			}
		})
		.state('app.finance.transaction.journalvoucher-draft', {
			url: '/transaction/journalvoucher/draft',
			data: {
				title: 'Journal Voucher Drafts'
			},
			views: {
				"content@app": {
					controller: 'journalVoucherDraftCtrl',
					templateUrl: 'views/finance/transaction/journalVoucherpageDraft',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/journalVoucherCtrl.js']);
						}]
					}
				}
			}
		})
		.state('app.finance.transaction.journalvoucher-pendingApprovalList', {
			url: '/transaction/journalvoucher/pendingApprovalList',
			data: {
				title: 'Journal Voucher PendingApprovalList'
			},
			views: {
				"content@app": {
					controller: 'journalVoucherPendingApprovalCtrl',
					templateUrl: 'views/finance/transaction/PendingApprovalList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/journalVoucherCtrl.js']);
						}]
					}
				}
			}
		})
		.state('app.finance.transaction.journalvoucher-closurejv', {
			url: '/transaction/journalvoucher/closurejv',
			data: {
				title: 'Journal Voucher Closure JV'
			},
			views: {
				"content@app": {
					controller: 'closureJVApprovalCtrl',
					templateUrl: 'views/finance/transaction/closureJVApprovalList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/journalVoucherCtrl.js']);
						}]
					}
				}
			}
		})


		.state('app.finance.transaction.journalvoucher.add', {
			url: '/transaction/journalvoucher/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'journalVoucherCtrlAdd',
					templateUrl: 'views/finance/transaction/journalVoucheradd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/journalVoucherCtrlAdd.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.journalvoucher.edit', {
			url: '/transaction/journalvoucher/edit/:jvNumber',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'journalVoucherCtrlAdd',
					templateUrl: 'views/finance/transaction/journalVoucheradd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/journalVoucherCtrlAdd.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.journalvoucher.edit1', {
			url: '/transaction/journalvoucher/editTemp/:jvNumber1',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'journalVoucherCtrlAdd',
					templateUrl: 'views/finance/transaction/journalVoucheradd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/journalVoucherCtrlAdd.js'])
						}]
					}
				}
			}
		})

		//journal start
		.state('app.finance.transaction.journalvoucher.Approvel', {
			url: '/transaction/journalvoucher/Approvel/:jvNumber1',
			data: {
				title: 'Approval'
			},
			views: {
				"content@app": {
					controller: 'journalVoucherCtrlAdd',
					templateUrl: 'views/finance/transaction/journalvoucherApprovel',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/journalVoucherCtrlAdd.js'])
						}]
					}
				}
			}
		})

		//journal end 
		.state('app.finance.transaction.journalvoucher.copyJournalVoucher', {
			url: '/transaction/journalvoucher/copyJournalVoucher/:jvNumber',
			data: {
				title: 'Copy'
			},
			views: {
				"content@app": {
					controller: 'journalVoucherCtrlAdd',
					templateUrl: 'views/finance/transaction/journalVoucheradd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/journalVoucherCtrlAdd.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.journalvoucher.view', {
			url: '/transaction/journalvoucher/view/:jvNumber',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'journalVoucherViewCtrl',
					templateUrl: 'views/finance/transaction/journalVoucherView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/journalVoucherCtrlAdd.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.journalvoucher.view1', {
			url: '/transaction/journalvoucher/view1/:jvNumber1',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'journalVoucherViewCtrl',
					templateUrl: 'views/finance/transaction/journalVoucherView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/journalVoucherCtrlAdd.js'])
						}]
					}
				}
			}
		})

		//journal end

		// Debit Note

		.state('app.finance.transaction.debitnote', {
			url: '/transaction/debitnote',
			data: {
				title: 'Debit Note'
			},
			views: {
				"content@app": {
					controller: 'debitNoteController',
					templateUrl: 'views/finance/transaction/debitNoteList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/debitNoteListCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.debitnoteAdd', {
			url: '/transaction/debitnote/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'debitNoteAddCtrl',
					templateUrl: 'views/finance/transaction/debitNoteAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/debitNoteAddCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.debitnoteEdit', {
			url: '/transaction/debitnote/edit',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'debitNoteAddCtrl',
					templateUrl: 'views/finance/transaction/debitNoteAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/debitNoteAddCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.debitnoteView', {
			url: '/transaction/debitnote/view',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'debitNoteViewCtrl',
					templateUrl: 'views/finance/transaction/debitNoteView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/debitNoteAddCtrl.js'])
						}]
					}
				}
			}
		})

		// Payment Order
		.state('app.finance.transaction.paymentorder', {
			url: '/transaction/paymentorder',
			data: {
				title: 'Payment Order'
			},
			views: {
				"content@app": {
					controller: 'paymentOrderController',
					templateUrl: 'views/finance/transaction/paymentOrderList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/paymentOrderListCtrl.js']);
						}]
					}
				}
			}
		})

		// payment information List

		.state('app.finance.transaction.paymentInformationList', {
			url: '/transaction/paymentInformationList',
			data: {
				title: 'Payment Order List'
			},
			views: {
				"content@app": {
					controller: 'paymentInformationController',
					templateUrl: 'views/finance/transaction/paymentInformationList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/paymentInformationCtrl.js']);
						}]
					}
				}
			}
		})

		// payment information Add

		.state('app.finance.transaction.paymentInformationAdd', {
			url: '/transaction/paymentInformationAdd',
			data: {
				title: 'Add Payment Order'
			},
			views: {
				"content@app": {
					controller: 'paymentInformationControllerAdd',
					templateUrl: 'views/finance/transaction/paymentInformationAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/paymentInformationCtrl.js']);
						}]
					}
				}
			}
		})

		// payment Order edit

		.state('app.finance.transaction.paymentOrderEdit', {
			url: '/transaction/paymentOrderEdit/:paymentOrderNo',
			data: {
				title: 'Edit Payment Order'
			},
			views: {
				"content@app": {
					controller: 'paymentOrderControllerEdit',
					templateUrl: 'views/finance/transaction/paymentOrderEdit',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/paymentInformationCtrl.js']);
						}]
					}
				}
			}
		})

		// payment Order view

		.state('app.finance.transaction.paymentOrderView', {
			url: '/transaction/paymentOrderView/:paymentOrderNo',
			data: {
				title: 'View Payment Order'
			},
			views: {
				"content@app": {
					controller: 'paymentOrderControllerView',
					templateUrl: 'views/finance/transaction/paymentOrderView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/paymentInformationCtrl.js']);
						}]
					}
				}
			}
		})

		/*
		 * Freight Manifest
		 */

		.state('app.finance.transaction.freightmanifest.search', {
			url: '/transaction/freightmanifest/search',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'freightManifestCtrl',
					templateUrl: 'views/finance/transaction/FreightManifestSearch',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/FreightManifestCtrl.js'])
						}]
					}
				}
			}
		})


//revenue report
		.state('app.finance.transaction.revenuereport.search', {
			url: '/transaction/revenuereport/search',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'revenuereportCtrl',
					templateUrl: 'views/finance/transaction/RevenuereportSearch',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/RevenuereportCtrl.js'])
						}]
					}
				}
			}
		})





		.state('app.finance.transaction.freightmanifest.view', {
			url: '/transaction/freightmanifest/view',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'freightManifestReportCtrl',
					templateUrl: 'views/finance/transaction/FreightManifestView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/FreightManifestCtrl.js'])
						}]
					}
				}
			}
		})

		//Pending WPR  freight  manifest


		.state('app.finance.transaction.freightmanifest.pendingWprView', {
			url: '/transaction/freightmanifest/pendingWprview',
			data: {
				title: 'Freight Manifest View'
			},
			params: {
				vessel: null,
				voyage: null,
				pol: null,
				pod: null,
				slot: null,
				company: null,
				fromDate: null,
				toDate: null
			},
			views: {
				"content@app": {
					controller: 'pendingWprfreightReportCtrl',
					templateUrl: 'views/finance/transaction/FreightManifestViewPendingWpr',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/operations/vesselreport/pendingWeeklyPerformanceReport.js']);
						}]
					}
				}
			}
		})



		//BL freight  manifest view


		.state('app.finance.transaction.freightmanifest.pendingWprbLView', {
			url: '/transaction/freightmanifest/pendingWprbLview',
			data: {
				title: 'Freight Manifest View'
			},
			params: {
				vessel: null,
				voyage: null,
				pol: null,
				pod: null,
				slot: null,
				company: null,
				fromDate: null,
				toDate: null
			},
			views: {
				"content@app": {
					controller: 'pendingWprBlfreightformatReportCtrl',
					templateUrl: 'views/finance/transaction/BlPendingFreightManifestViewPendingWpr',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/operations/vesselreport/pendingWeeklyPerformanceReport.js']);
						}]
					}
				}
			}
		})


		//Pending WPR voyage costing

		.state('app.finance.transaction.freightmanifest.voyageCostingpendingWprView', {
			url: '/transaction/freightmanifest/voyageCostingpendingWprview',
			data: {
				title: 'Voyage Costing View'
			},
			params: {
				vessel: null,
				voyage: null,
				pol: null,
				pod: null,
				slot: null,
				company: null,
				fromDate: null,
				toDate: null
			},
			views: {
				"content@app": {
					controller: 'voyageCostingWPRCtrl',
					templateUrl: 'views/finance/transaction/voyageCostingViewPendingWpr',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/operations/vesselreport/pendingWeeklyPerformanceReport.js']);
						}]
					}
				}
			}
		})

		/**
		 * Charter Hire Master
		 */

		.state('app.operations.voyage.charterhiremasterlist', {
			url: '/operations/voyage/charterHireMasterList',
			data: {
				title: ' JV CharterHire'
			},
			views: {
				"content@app": {
					controller: 'charterHireMasterController',
					templateUrl: 'views/finance/controlscreen/CharterHireMaster/charterHireMasterList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/CharterHireMaster/charterHireMasterListCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.operations.voyage.charterhiremasteradd', {
			url: '/operations/voyage/charterHireMasterAdd',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'charterHireMasterAddCtrl',
					templateUrl: 'views/finance/controlscreen/CharterHireMaster/charterHireMasterAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/CharterHireMaster/charterHireMasterAddCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.charterhiremasteredit', {
			url: '/operations/voyage/charterHireMasterEdit/:charterHireCode',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'charterHireMasterEditCtrl',
					templateUrl: 'views/finance/controlscreen/CharterHireMaster/charterHireMasterAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/CharterHireMaster/charterHireMasterAddCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.charterhiremasterView', {
			url: '/operations/voyage/charterHireMasterView/:charterHireCode',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'charterHireMasterEditCtrl',
					templateUrl: 'views/finance/controlscreen/CharterHireMaster/charterHireMasterView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/CharterHireMaster/charterHireMasterAddCtrl.js'])
						}]
					}
				}
			}
		})
		/*
		 * Tax View
		 */
		.state('app.finance.tax.taxAdd', {
			url: '/tax/taxAdd',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'taxController',
					templateUrl: 'views/finance/taxAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/tax/taxformCtrl.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.controlscreen.subgroupaccount', {
			url: '/controlscreen/subgroupaccount/SubGroupList',
			data: {
				title: 'SubGroup Account'
			},
			views: {
				"content@app": {
					controller: 'SubGroupListCtrl',
					templateUrl: 'views/finance/controlscreen/subgroupaccount/SubGroupList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/subgroupaccount/SubGroupListCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.subgroupaccount-add', {
			url: '/controlscreen/subgroupaccount/SubGroupAdd',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'SubGroupAddCtrl',
					templateUrl: 'views/finance/controlscreen/subgroupaccount/SubGroupAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/subgroupaccount/SubGroupAddCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.subgroupaccount-add1', {
			url: '/controlscreen/subgroupaccount/SubGroupView',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'SubGroupAddCtrl',
					templateUrl: 'views/finance/controlscreen/subgroupaccount/SubGroupView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/subgroupaccount/SubGroupAddCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.reports.receivable.soaCustomer', {
			url: '/reports/receivable/soaCustomer',
			data: {
				title: 'SOA Customer'
			},
			views: {
				"content@app": {
					controller: 'soaCustomerController',
					templateUrl: 'views/finance/reports/SOACustomernew',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/soaCustomerCtrl.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.reports.receivable.agentSoa', {
			url: '/reports/receivable/agentSoa',
			data: {
				title: 'Agent SOA'
			},
			views: {
				"content@app": {
					controller: 'agentSoaCtrl',
					templateUrl: 'views/finance/reports/agentSoa',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/agentSoaCtrl.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.reports.receivable.collectionforecast', {
			url: '/reports/collectionforecast/collectionforecastlist',
			data: {
				title: 'Collection Forecast'
			},
			views: {
				"content@app": {
					controller: 'collectionforecastCtrl',
					templateUrl: 'views/finance/reports/collectionforecast/collectionforecastview',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/collectionforecast/collectionforecastView.js'])
						}]

					}
				}
			}
		})


		//     PROFORMA SOA- 01-05-2019 SHAKTHI
		.state('app.finance.reports.receivable.soaCustomerProforma', {
			url: '/reports/receivable/ProformaSoaCustomer',
			data: {
				title: 'Proforma SOA'
			},
			views: {
				"content@app": {
					controller: 'proformaCustomerController',
					templateUrl: 'views/finance/reports/SOACustomerproforma',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/soaCustomerProformaCtrl.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.reports.receivable.customerOutstandingReport', {
			url: '/reports/receivable/CustomerOutstandingReport',
			data: {
				title: 'Customer Outstanding Report'
			},
			views: {
				"content@app": {
					controller: 'customerOutstandingReportController',
					templateUrl: 'views/finance/reports/customerOutstandingReport',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/customerOutstandingReportCtrl.js'])
						}]

					}
				}
			}
		})


		.state('app.finance.reports.bankreconcillation', {
			url: '/reports/bankreconcillation',
			data: {
				title: 'Bank Reconciliation'
			},
			views: {
				"content@app": {
					controller: 'bankReconcillationCtrl',
					templateUrl: 'views/reports/bankReconcillation',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/bankReconcillationCtrl.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.reports.bankreconcillationDraft', {
			url: '/reports/bankreconcillation/draft',
			data: {
				title: 'Bank Reconciliation'
			},
			views: {
				"content@app": {
					controller: 'bankReconcillationDraftCtrl',
					templateUrl: 'views/reports/bankReconcillationDraft',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/bankReconcillationCtrl.js'])
						}]

					}
				}
			}
		})

		// Bank Statement Reconciliation: upload the bank's own file, match by date and amount
		.state('app.finance.reports.bankStatementRecon', {
			url: '/reports/bankStatementRecon',
			data: {
				title: 'Bank Statement Reconciliation'
			},
			views: {
				"content@app": {
					controller: 'bankStatementReconCtrl',
					templateUrl: 'views/reports/bankStatementRecon',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/bankStatementReconCtrl.js'])
						}]
					}
				}
			}
		})

		//
		.state('app.finance.reports.manualreconcillation', {
			url: '/reports/manualreconcillation',
			data: {
				title: 'Manual Reconciliation'
			},
			views: {
				"content@app": {
					controller: 'manualReconcillationCtrl',
					templateUrl: 'views/reports/manualReconcillation',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/manualReconcillationCtrl.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.reports.analytical', {
			abstract: true,
			data: {
				title: 'Analytical'
			}
		})

		.state('app.finance.reports.analytical.operationbudget', {
			url: '/reports/analytical/operationbudget',
			data: {
				title: 'Operation Budget and Projection'
			},
			views: {
				"content@app": {
					controller: 'operationBudgetAndProjectionCtrl',
					templateUrl: 'views/reports/analytical/operationBudgetAndProjectionList',

					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/operationBudgetAndProjectionCtrl.js'])
						}]

					}
				}
			}
		}).state('app.finance.reports.analytical.operationbudget.add', {
			url: '/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'operationBudgetAndProjectionAddCtrl',
					templateUrl: 'views/reports/analytical/operationBudgetAndProjection',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/operationBudgetAndProjectionCtrl.js'])
						}]

					}
				}
			}
		}).state('app.finance.reports.analytical.revenurregister', {
			url: '/reports/analytical/revenueregister',
			data: {
				title: 'Revenue Register'
			},
			views: {
				"content@app": {
					controller: 'revenueregisterCtrl',
					templateUrl: 'views/reports/analytical/registerrevenuelist',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/revenueregister.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.reports.analytical.arregister', {
			url: '/views/reports/arregister/arregister',
			data: {
				title: 'AR Register'
			},
			views: {
				"content@app": {
					controller: 'ARregisterCtrl',
					templateUrl: 'views/reports/analytical/ARregisterlist',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/ARregisterCtrl.js'])
						}]

					}
				}
			}
		}).state('app.finance.reports.analytical.adminbudget', {
			url: '/reports/analytical/adminbudget',
			data: {
				title: 'Admin Budget And Projection'
			},
			views: {
				"content@app": {
					controller: 'adminBudgetAndProjectionCtrl',
					templateUrl: 'views/reports/analytical/adminBudgetAndProjectionList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/adminBudgetAndProjectionCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.reports.analytical.adminbudget.add', {
			url: '/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'adminBudgetAndProjectionAddCtrl',
					templateUrl: 'views/reports/analytical/adminBudgetAndProjection',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/adminBudgetAndProjectionCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.reports.analytical.operatingExpenses', {
			url: '/reports/analytical/operatingExpenses',
			data: {
				title: 'Operating Income/Expenses'
			},
			views: {
				"content@app": {
					controller: 'operatingExpensesCtrl',
					templateUrl: 'views/reports/analytical/operatingExpensesList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/operatingExpensesCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.assetmaster', {
			url: '/controlscreen/asset',
			data: {
				title: 'Asset Master'
			},
			views: {
				"content@app": {
					controller: 'AssetMasterCtrl',
					templateUrl: 'views/finance/controlscreen/Asset/AssetMasterListPage',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/Asset/AssetMasterCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.assetmaster-add', {
			url: '/controlscreen/asset/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'AssetMasterAddCtrl',
					templateUrl: 'views/finance/controlscreen/Asset/AssetMasterAddPage',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/Asset/AssetMasterAddCtrl.js']);
						}]
					}
				}
			}
		})

		// code for general invoice navigation
		.state('app.finance.invoice.generalinvoice', {
			url: '/invoice/generalinvoice/list',
			data: {
				title: 'General Invoice List'
			},
			views: {
				"content@app": {
					controller: 'generalInvoiceCtrl',
					templateUrl: 'views/finance/invoice/generalInvoice/generalInvoice',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/generalInvoiceCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.generalinvoiceadd', {
			url: '/invoice/generalinvoice/add',
			data: {
				title: 'General Invoice'
			},
			views: {
				"content@app": {
					controller: 'generalInvoiceCtrladd',
					templateUrl: 'views/finance/invoice/generalInvoice/generalInvoiceAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/generalInvoiceCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.invoice.generalinvoiceedit', {
			url: '/invoice/generalinvoice/edit/:InvoiceNo',
			data: {
				title: 'General Invoice Edit'
			},
			views: {
				"content@app": {
					controller: 'generalInvoiceCtrladd',
					templateUrl: 'views/finance/invoice/generalInvoice/generalInvoiceAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/generalInvoiceCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.invoice.generalinvoiceView', {
			url: '/invoice/generalinvoice/view/:invoiceNo',
			data: {
				title: 'General Invoice View'
			},
			views: {
				"content@app": {
					controller: 'generalInvoiceViewCtrl',
					templateUrl: 'views/finance/invoice/generalInvoice/generalInvoiceView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/generalInvoiceCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.invoice.generalinvoiceView1', {
			url: '/invoice/generalinvoice/view1/:invoiceNo1',
			data: {
				title: 'General Invoice View'
			},
			views: {
				"content@app": {
					controller: 'generalInvoiceViewCtrl',
					templateUrl: 'views/finance/invoice/generalInvoice/generalInvoiceView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/generalInvoiceCtrl.js'])
						}]
					}
				}
			}
		})

		// code for general invoice navigation
		.state('app.finance.invoice.myrinvoice', {
			url: '/invoice/generalinvoice/myrinvoicelist',
			data: {
				title: 'General Invoice List'
			},
			views: {
				"content@app": {
					controller: 'myrinvoiceInvoiceCtrl',
					templateUrl: 'views/finance/invoice/generalInvoice/myrinvoiceInvoiceList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/myrinvoiceInvoiceCtrl.js'])
						}]
					}
				}
			}
		})

		// code for E-Purchase Credit Note
			.state('app.finance.invoice.myrdebitnote', {
				url: '/invoice/debitNote',
				data: {
					title: 'E-Debit Note'
				},
				views: {
					"content@app": {
						controller: 'eDebitnoteCtrl', 
						templateUrl: 'views/finance/invoice/einvoice/eDebitNote', 
						resolve: {
							deps: ['$ocLazyLoad', function($ocLazyLoad) {
								return $ocLazyLoad.load(['js/app/finance/invoice/einvoice/eDebitNoteCtrl.js'])
							}]
						}
					}
				}
			})
			
			
			// code for E-Purchase Credit Note
			.state('app.finance.invoice.myrcreditnote', {
				url: '/invoice/creditNote',
				data: {
					title: 'E-Credit Note'
				},
				views: {
					"content@app": {
						controller: 'eCreditNoteCtrl', 
						templateUrl: 'views/finance/invoice/einvoice/eCreditNote', 
						resolve: {
							deps: ['$ocLazyLoad', function($ocLazyLoad) {
								return $ocLazyLoad.load(['js/app/finance/invoice/einvoice/eCreditNoteCtrl.js'])
							}]
						}
					}
				}
			})

		.state('app.finance.invoice.myrcreditnote.view', {
			url: '/invoice/creditnotehdr/view/:creditCode',
			data: {
				title: 'Credit Note Account View'
			},
			views: {
				"content@app": {
					controller: 'creditNoteCtrlView',
					templateUrl: 'views/finance/invoice/einvoice/ecreditNoteView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/einvoice/ecreditNoteCtrl.js'])
						}]
					}
				}
			}
		})


		.state('app.finance.invoice.stackinvoiceView', {
			url: '/invoice/stackinvoice/view/:invoiceNo',
			data: {
				title: 'Stack Invoice View'
			},
			views: {
				"content@app": {
					controller: 'generalInvoiceViewCtrl',
					templateUrl: 'views/finance/invoice/generalInvoice/stackInvoiceView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/generalInvoiceCtrl.js'])
						}]
					}
				}
			}
		})

		//Storage Invoice Start//

		.state('app.finance.invoice.storageInvoice', {
			url: '/invoice/storageInvoice/storageinvoiceList',
			data: {
				title: 'Storage Invoice'
			},
			views: {
				"content@app": {
					controller: 'storageInvoiceCtrl',
					templateUrl: 'views/finance/invoice/storageInvoice/storageInvoiceList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/storageInvoice/storageInvoiceListCtrl.js']);
						}]
					}
				}
			}
		})

		//Storage Invoice End//

		// code for general miscellaneousinvoice navigation
		.state('app.finance.invoice.miscellaneousinvoice', {
			url: '/invoice/miscellaneousinvoice/list',
			data: {
				title: 'Miscellaneous Invoice List'
			},
			views: {
				"content@app": {
					controller: 'miscellaneousInvoiceCtrl',
					templateUrl: 'views/finance/invoice/miscellaneousInvoice/miscellaneousInvoice',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/miscellaneousInvoiceCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.miscellaneousinvoiceadd', {
			url: '/invoice/miscellaneousinvoice/add',
			data: {
				title: 'Miscellaneous Invoice'
			},
			views: {
				"content@app": {
					controller: 'miscellaneousInvoiceCtrladd',
					templateUrl: 'views/finance/invoice/miscellaneousInvoice/miscellaneousInvoiceAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/miscellaneousInvoiceCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.invoice.miscellaneousinvoiceedit', {
			url: '/invoice/miscellaneousinvoice/edit/:InvoiceNo',
			data: {
				title: 'Miscellaneous Invoice Edit'
			},
			views: {
				"content@app": {
					controller: 'miscellaneousInvoiceCtrladd',
					templateUrl: 'views/finance/invoice/miscellaneousInvoice/miscellaneousInvoiceAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/miscellaneousInvoiceCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.invoice.miscellaneousinvoiceView', {
			url: '/invoice/miscellaneousinvoice/view/:invoiceNo',
			data: {
				title: 'Miscellaneous Invoice View'
			},
			views: {
				"content@app": {
					controller: 'miscellaneousInvoiceViewCtrl',
					templateUrl: 'views/finance/invoice/miscellaneousInvoice/miscellaneousInvoiceView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/miscellaneousInvoiceCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.invoice.miscellaneousinvoiceView1', {
			url: '/invoice/miscellaneousinvoice/view1/:invoiceNo1',
			data: {
				title: 'Miscellaneous Invoice View'
			},
			views: {
				"content@app": {
					controller: 'miscellaneousInvoiceViewCtrl',
					templateUrl: 'views/finance/invoice/miscellaneousInvoice/miscellaneousInvoiceView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/miscellaneousInvoiceCtrl.js'])
						}]
					}
				}
			}
		})

		// General Invoice For Woner
		.state('app.finance.invoice.invoiceForOwner', {
			url: '/invoice/invoiceForOwner/list',
			data: {
				title: 'General Invoice For Owner'
			},
			views: {
				"content@app": {
					controller: 'invoiceForOwnerCtrl',
					templateUrl: 'views/finance/invoice/invoiceForOwner/invoiceForOwnerList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/invoiceForOwner/invoiceForOwnerCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.invoice.invoiceForOwnerAdd', {
			url: '/invoice/invoiceForOwner/add',
			data: {
				title: 'General Invoice For Owner'
			},
			views: {
				"content@app": {
					controller: 'invoiceForOwnerAddCtrl',
					templateUrl: 'views/finance/invoice/invoiceForOwner/invoiceForOwnerAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/invoiceForOwner/invoiceForOwnerCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.invoice.invoiceForOwnerView', {
			url: '/invoice/invoiceForOwner/view/:invoiceNo',
			data: {
				title: 'General Invoice For Woner View'
			},
			views: {
				"content@app": {
					controller: 'invoiceForOwnerViewCtrl',
					templateUrl: 'views/finance/invoice/invoiceForOwner/invoiceForOwnerView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/invoiceForOwner/invoiceForOwnerCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.assetmaster-edit', {
			url: '/controlscreen/asset/edit',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'AssetMasterEditCtrl',
					templateUrl: 'views/finance/controlscreen/Asset/AssetMasterAddPage',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/Asset/AssetMasterEditCtrl.js']);
						}]
					}
				}
			}
		})

		/*
		 * Exchange Rate
		 */

		.state('app.finance.controlscreen.exchangerate', {
			url: '/controlscreen/exchangeRateList',
			data: {
				title: 'Exchange Rate List'
			},
			views: {
				"content@app": {
					controller: 'exchangeRateCtrl',
					templateUrl: 'views/finance/controlscreen/exchangerate/exchangeRateList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/exchangerate/exchangeRateCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.exchangerate.exchangeRateAdd', {
			url: '/controlscreen/exchangeRateAdd',
			data: {
				title: 'Exchange Rate Add'
			},
			views: {
				"content@app": {
					controller: 'exchangeRateAddCtrl',
					templateUrl: 'views/finance/controlscreen/exchangerate/exchangeRateAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/exchangerate/exchangeRateAddCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.exchangerate.exchangeRateEdit', {
			url: '/controlscreen/exchangeRateEdit/:exchangeRateCode',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'exchangeRateAddCtrl',
					templateUrl: 'views/finance/controlscreen/exchangerate/exchangeRateAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/exchangerate/exchangeRateAddCtrl.js']);
						}]
					}
				}
			}
		})

		// -------------------TaX CharGes------------------------------------
		.state('app.finance.controlscreen.taxcharges', {
			url: '/controlscreen/taxcharges',
			data: {
				title: 'Tax Charges'
			},
			views: {
				"content@app": {
					controller: 'taxchargelistctrl',
					templateUrl: 'views/finance/controlscreen/taxcharges/taxchargeslist',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/taxchargesjs/taxchargeslistctrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.taxcharges.taxchargesAdd', {
			url: '/controlscreen/taxcharges/taxchargesAdd',
			data: {
				title: 'Tax Charges Add'
			},
			views: {
				"content@app": {
					controller: 'taxchargesaddctrl',
					templateUrl: 'views/finance/controlscreen/taxcharges/taxchargesadd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/taxchargesjs/taxchargesaddctrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.taxcharges.taxchargesview', {
			url: '/controlscreen/taxchargesView',
			data: {
				title: 'Tax Charges View'
			},
			views: {
				"content@app": {
					controller: 'taxchargesaddctrl',
					templateUrl: 'views/finance/controlscreen/taxcharges/taxchargesview',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/taxchargesjs/taxchargesaddctrl.js']);
						}]
					}
				}
			}
		})

		// ------------------------------------Tax Charges
		// ENDs------------------------------------------

		/*
		 * Document Info
		 */

		.state('app.finance.controlscreen.documentinfo', {
			url: '/controlscreen/documentInfoSearch',
			data: {
				title: 'Document Information'
			},
			views: {
				"content@app": {
					controller: 'documentInfoCtrl',
					templateUrl: 'views/finance/controlscreen/documentinfo/documentInfoSearch',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/documentinfo/documentInfoCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.documentinfo.view', {
			url: '/controlscreen/documentInfoSearch/view/:documentTypeCode/:year/:locationName',
			data: {
				title: 'Document Information View'
			},
			views: {
				"content@app": {
					controller: 'documentInfoViewCtrl',
					templateUrl: 'views/finance/controlscreen/documentinfo/documentInfoSearchView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/documentinfo/documentInfoCtrl.js']);
						}]
					}
				}
			}
		})

		/*
		 * Vendor Master
		 */

		.state('app.finance.controlscreen.vendormaster', {
			url: '/controlscreen/vendorMaster',
			data: {
				title: 'Vendor Master List'
			},
			views: {
				"content@app": {
					controller: 'vendorMasterController',
					templateUrl: 'views/finance/controlscreen/VendorMaster/VendorMasterList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/VendorMaster/vendorMasterListCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.vendormasteradd', {
			url: '/controlscreen/vendorMasterAdd',
			data: {
				title: 'Vendor Master Add'
			},
			views: {
				"content@app": {
					controller: 'vendorMasterAddCtrl',
					templateUrl: 'views/finance/controlscreen/VendorMaster/VendorMasterAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/VendorMaster/vendormasterAddCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.vendormasteredit', {
			url: '/controlscreen/vendorMasterEdit/:vendorCode',
			data: {
				title: 'Vendor Master Edit'
			},
			views: {
				"content@app": {
					controller: 'vendorMasterEditCtrl',
					templateUrl: 'views/finance/controlscreen/VendorMaster/VendorMasterAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/VendorMaster/vendormasterAddCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.vendormasterview', {
			url: '/controlscreen/vendorMasterView',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'vendorMasterViewCtrl',
					templateUrl: 'views/finance/controlscreen/VendorMaster/VendorMasterView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/VendorMaster/vendormasterViewCtrl.js']);

						}]
					}
				}
			}
		})

		/////vendor agent mapping


		.state('app.finance.controlscreen.vendoragentmapping', {
			url: '/controlscreen/vendoragentmapping',
			data: {
				title: 'Vendor Agent Mapping List'
			},
			views: {
				"content@app": {
					controller: 'vendorAgentMappingController',
					templateUrl: 'views/finance/controlscreen/VendorAgentMapping/VendorAgentMappingList',

					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/vendoragentmapping/vendorAgentMappingListCtrl.js']);

						}]
					}
				}
			}
		})


		.state('app.finance.controlscreen.vendoragentmappingadd', {
			url: '/controlscreen/vendoragentmappingAdd',
			data: {
				title: 'Vendor Agent Mapping Add'
			},
			views: {
				"content@app": {
					controller: 'vendorAgentMappingAddCtrl',
					templateUrl: 'views/finance/controlscreen/VendorAgentMapping/VendorAgentMappingAdd',

					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/vendoragentmapping/vendorAgentMappingAddCtrl.js'])





						}]
					}
				}
			}
		})


      // Petra PIN
		
			.state('app.finance.invoice.petrapurchaseinvoice', {
			url: '/invoice/purchaseinvoice/PetraPurchaseInvoiceList',
			data: {
				title: 'Purchase Invoice'
			},
			views: {
				"content@app": {
					controller: 'purchaseInvoiceListCtrl',
					templateUrl: 'views/finance/invoice/purchaseinvoice/PetraPurchaseInvoiceList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/purchaseinvoice/PetrapurchaseInvoiceListCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.invoice.petrapurchaseinvoiceView', {
			url: '/invoice/purchaseinvoice/PetraPurchaseInvoiceView/:purchaseInvoiceNo',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'petrapurchaseInvoiceViewCtrl',
					templateUrl: 'views/finance/invoice/purchaseinvoice/PetraPurchaseInvoiceView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/purchaseinvoice/PetrapurchaseInvoiceListCtrl.js']);
						}]
					}
				}
			}
		})	







		// Purchase Invoice

		.state('app.finance.invoice.purchaseinvoice', {
			url: '/invoice/purchaseinvoice/PurchaseInvoiceList',
			data: {
				title: 'Purchase Invoice'
			},
			views: {
				"content@app": {
					controller: 'purchaseInvoiceListCtrl',
					templateUrl: 'views/finance/invoice/purchaseinvoice/PurchaseInvoiceList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/purchaseinvoice/purchaseInvoiceListCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.invoice.purchaseinvoice.PurchasePendingInvoiceList', {
			url: '/invoice/purchaseinvoice/PurchasePendingInvoiceList/:formCodeId',
			data: {
				title: 'Purchase Invoice Pending List'
			},
			views: {
				"content@app": {
					controller: 'purchaseInvoiceListCtrl',
					templateUrl: 'views/finance/invoice/purchaseinvoice/PurchaseInvoiceList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/purchaseinvoice/purchaseInvoiceListCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.invoice.purchaseinvoice-draft', {
			url: '/invoice/purchaseinvoice/PurchaseInvoiceDraftList',
			data: {
				title: 'Purchase Invoice Drafts'
			},
			views: {
				"content@app": {
					controller: 'purchaseInvoiceListDraftCtrl',
					templateUrl: 'views/finance/invoice/purchaseinvoice/PurchaseInvoiceDraftList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/purchaseinvoice/purchaseInvoiceListCtrl.js']);
						}]
					}
				}
			}
		})
		.state('app.finance.invoice.purchaseinvoice-pending', {
			url: '/invoice/purchaseinvoice/PurchaseInvoicePendingList',
			data: {
				title: 'Pending List'
			},
			views: {
				"content@app": {
					controller: 'purchaseInvoicePending1ListCtrl',
					templateUrl: 'views/finance/invoice/purchaseinvoice/PurchaseInvoicePendingList.jsp',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/purchaseinvoice/purchaseInvoiceListCtrl.js']);
						}]
					}
				}
			}
		})
		.state('app.finance.invoice.purchaseinvoice-add', {
			url: '/invoice/purchaseinvoice/PurchaseInvoiceAdd',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'purchaseInvoiceAddCtrl',
					templateUrl: 'views/finance/invoice/purchaseinvoice/PurchaseInvoiceAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/purchaseinvoice/purchaseInvoiceAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.invoice.purchaseinvoice-edit', {
			url: '/invoice/purchaseinvoice/PurchaseInvoiceEdit/:purchaseInvoiceNo',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'purchaseInvoiceAddCtrl',
					templateUrl: 'views/finance/invoice/purchaseinvoice/PurchaseInvoiceAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/purchaseinvoice/purchaseInvoiceAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.invoice.purchaseinvoice-edit1', {
			url: '/invoice/purchaseinvoice/PurchaseInvoiceEditTemp/:purchaseInvoiceNo1',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'purchaseInvoiceAddCtrl',
					templateUrl: 'views/finance/invoice/purchaseinvoice/PurchaseInvoiceAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/purchaseinvoice/purchaseInvoiceAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.invoice.purchaseinvoice-edit2', {
			url: '/invoice/purchaseinvoice/PurchaseInvoiceEditSOP/:purchaseInvoiceNo',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'purchaseInvoiceAddCtrl',
					templateUrl: 'views/finance/invoice/purchaseinvoice/PurchaseInvoiceAddSOP',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/purchaseinvoice/purchaseInvoiceAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.invoice.purchaseinvoiceView', {
			url: '/invoice/purchaseinvoice/PurchaseInvoiceView/:purchaseInvoiceNo1',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'purchaseInvoiceViewCtrl',
					templateUrl: 'views/finance/invoice/purchaseinvoice/PurchaseInvoiceView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/purchaseinvoice/purchaseInvoiceAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.invoice.purchaseinvoicePendingView', {
			url: '/invoice/purchaseinvoice/purchaseinvoicePendingView/:purchaseInvoiceNo',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'purinvPendingViewCtrl',
					templateUrl: 'views/finance/invoice/purchaseinvoice/purchaseinvoicePendingView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/purchaseinvoice/purchaseInvoiceAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.invoice.purchaseinvoiceView1', {
			url: '/invoice/purchaseinvoice/PurchaseInvoiceView1/:purchaseInvoiceNo1',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'purchaseInvoiceViewCtrl',
					templateUrl: 'views/finance/invoice/purchaseinvoice/PurchaseInvoiceView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/purchaseinvoice/purchaseInvoiceAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.invoice.purchaseinvoice-copy', {
			url: '/invoice/purchaseinvoice/PurchaseInvoiceCopy/:purchaseInvoiceNo',
			data: {
				title: 'Copy'
			},
			views: {
				"content@app": {
					controller: 'purchaseInvoiceAddCtrl',
					templateUrl: 'views/finance/invoice/purchaseinvoice/PurchaseInvoiceAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/purchaseinvoice/purchaseInvoiceAddCtrl.js']);
						}]
					}
				}
			}
		})

		// LPO
		.state('app.finance.invoice.lpo', {
			url: '/invoice/lpo/LPOList',
			data: {
				title: 'LPO'
			},
			views: {
				"content@app": {
					controller: 'lpoListCtrl',
					templateUrl: 'views/finance/invoice/lpo/LPOList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/lpo/LPOListCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.invoice.lpo-add', {
			url: '/invoice/lpo/lpoAdd',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'lpoAddCtrl',
					templateUrl: 'views/finance/invoice/lpo/LPOAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/lpo/LPOAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.invoice.lpo-edit', {
			url: '/invoice/lpo/lpoEdit/:lpoNo',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'lpoAddCtrl',
					templateUrl: 'views/finance/invoice/lpo/LPOAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/lpo/LPOAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.invoice.lpoView', {
			url: '/invoice/lpo/lpoView/:lpoNo',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'lpoAddCtrl',
					templateUrl: 'views/finance/invoice/lpo/LPOView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/lpo/LPOAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.invoice.copyLPO', {
			url: '/invoice/lpo/copyLPO/:reverseLpoNo',
			data: {
				title: 'Copy'
			},
			views: {
				"content@app": {
					controller: 'lpoAddCtrl',
					templateUrl: 'views/finance/invoice/lpo/LPOAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/lpo/LPOAddCtrl.js'])
						}]
					}
				}
			}
		})

		//dfstart
		.state('app.finance.invoice.df', {
			url: '/invoice/df/dfList',
			data: {
				title: 'DF exclusion'
			},
			views: {
				"content@app": {
					controller: 'dfListCtrl',
					templateUrl: 'views/finance/invoice/df/dfList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/df/dfListCtrl.js']);
						}]
					}
				}
			}
		})
		//dfend
		/**
		 * Credit Note
		 * ************************************************************************
		 * Start *********
		 */
		.state('app.finance.transaction.creditnotehdr', {
			abstract: true,
			data: {
				title: 'Credit Note'
			}
		}).state('app.finance.transaction.creditnotehdr.list', {
			url: '/transaction/creditnotehdr/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'creditNoteCtrl',
					templateUrl: 'views/finance/transaction/creditNotepage',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/creditNoteCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.creditnotehdr.add', {
			url: '/transaction/creditnotehdr/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'creditNoteCtrlAdd',
					templateUrl: 'views/finance/transaction/creditNoteForm',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/creditNoteCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.creditnotehdr.edit', {
			url: '/transaction/creditnotehdr/edit',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'creditNoteCtrlAdd',
					templateUrl: 'views/finance/transaction/creditNoteForm',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/creditNoteCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.creditnotehdr.view', {
			url: '/transaction/creditnotehdr/view/:creditCode',
			data: {
				title: 'Credit Note Account View'
			},
			views: {
				"content@app": {
					controller: 'creditNoteCtrlView',
					templateUrl: 'views/finance/transaction/creditNoteView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/creditNoteCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.creditnotehdr.view1', {
			url: '/transaction/creditnotehdr/view1',
			data: {
				title: 'Credit Note Account View'
			},
			views: {
				"content@app": {
					controller: 'creditNoteCtrlView',
					templateUrl: 'views/finance/transaction/creditNoteView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/creditNoteCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.creditnotehdr.pending', {
			url: '/transaction/creditnotehdr/pending',
			data: {
				title: 'Credit Node Account Pending'
			},
			views: {
				"content@app": {
					controller: 'creditNoteCtrlView',
					templateUrl: 'views/finance/transaction/creditNoteView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/creditNoteCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.creditnotehdr.pendingApprovalList', {
			url: '/transaction/creditnotehdr/pendingApprovalList',
			data: {
				title: 'Pending Approval List'
			},
			views: {
				"content@app": {
					controller: 'creditNotePendingApprovalCtrl',
					templateUrl: 'views/finance/transaction/creditNotePendingList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/creditNoteCtrl.js'])
						}]
					}
				}
			}
		})

		/**
		 * Credit Note
		 * *********************************************************************************
		 * End
		 */
		// Customer Master
		.state('app.finance.controlscreen.customer', {
			url: '/controlscreen/customer',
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

		.state('app.finance.controlscreen.customer-add', {
			url: '/controlscreen/customer/add',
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

		.state('app.finance.controlscreen.customer-addactive', {
			url: '/controlscreen/customer/addactive',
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
		// Customer Master - Credit Control Updating
		.state('app.finance.controlscreen.customerCredCont', {
			url: '/controlscreen/customer/creditcontrolupdation',
			data: {
				title: 'Customer - Credit Control Team Update'
			},
			views: {
				"content@app": {
					controller: 'customerMasterCCCtrl',
					templateUrl: 'views/finance/controlscreen/customerCC/customerCCList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/customerCC/customerMasterCCCtrl.js']);
						}]
					}
				}
			}
		})
		.state('app.finance.controlscreen.customerCredCont-edit', {
			url: '/controlscreen/customer/creditcontrolupdationedit',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'CustomerMasterCCEditCtrl',
					templateUrl: 'views/finance/controlscreen/customerCC/customerMasterCCEdit',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/customerCC/customerMasterCCEditCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.tariff.agencytariff.edit', {
			url: '/controlscreen/tariff/agencytariff/edit/:agentCode/:agentName/:editAgent',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'agencyTariffAddCtrl',
					templateUrl: 'views/finance/controlscreen/tariff/agencyTariffAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/tariff/agencyTariffAddCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.customer-view', {
			url: '/controlscreen/customer/view',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'CustomerMasterViewCtrl',
					templateUrl: 'views/finance/controlscreen/customer/customerMasterViewPage',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/customer/customerMasterViewCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.tariff.agencytariff', {
			url: '/controlscreen/tariff/agencytariff',
			data: {
				title: 'Agency Tariff List'
			},
			views: {
				"content@app": {
					controller: 'agencyTariffCtrl',
					templateUrl: 'views/finance/controlscreen/tariff/agencyTariffList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/tariff/agencyTariffCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.tariff.agencytariff.add', {
			url: '/controlscreen/tariff/agencytariff/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'agencyTariffAddCtrl',
					templateUrl: 'views/finance/controlscreen/tariff/agencyTariffAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/tariff/agencyTariffAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.controlscreen.tariff.agencytariff.generate', {
			url: '/controlscreen/tariff/agencytariff/generate',
			data: {
				title: 'Generate'
			},
			params: {
				agencyView: null
			},
			views: {
				"content@app": {
					controller: 'agencyTariffGenerate',
					templateUrl: 'views/finance/controlscreen/tariff/agencyGenerateTariff',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/tariff/agencyTariffAddCtrl.js']);
						}]
					}
				}
			}
		})
		.state('app.finance.controlscreen.tariff.agencytariff.generatemos', {
			url: '/controlscreen/tariff/agencytariff/generatemos',
			data: {
				title: 'Generate'
			},
			params: {
				agencyView: null
			},
			views: {
				"content@app": {
					controller: 'agencyTariffGenerateMOS',
					templateUrl: 'views/finance/controlscreen/tariff/agencyGenerateTariffMos',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/tariff/agencyTariffAddCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.tariff.agencytariff.view', {
			url: '/controlscreen/tariff/agencytariff/view/:agentCode/:agentName',
			data: {
				title: 'Agency Tariff View'
			},
			views: {
				"content@app": {
					controller: 'agencyTariffViewCtrl',
					templateUrl: 'views/finance/controlscreen/tariff/agencyTariffView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/tariff/agencyTariffCtrl.js']);
						}]
					}
				}
			}
		})

		// ----------------------------------------------------------------------


		.state('app.finance.controlscreen.tariffticket.tariffticketrequest', {
			url: '/controlscreen/tariffticket/tariffticketlist',
			data: {
				title: 'Tariff Requests'
			},
			views: {
				"content@app": {
					controller: 'tariffTicketListCtrl',
					templateUrl: 'views/finance/controlscreen/tariffticket/tariffticketrequestlist',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/tariffticket/tariffTicketRequestCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.tariffticket.tariffticketrequest-new', {
			url: '/controlscreen/tariffticket/newRequest',
			data: {
				title: 'New Tariff Request'
			},
			views: {
				"content@app": {
					controller: 'tariffTicketNewTicketCtrl',
					templateUrl: 'views/finance/controlscreen/tariffticket/tariffNewRequest',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/tariffticket/tariffTicketRequestCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.tariffticket.tariffticketrequest-edit', {
			url: '/controlscreen/tariffticket/editRequest/:ticketNo',
			data: {
				title: 'Edit Tariff Request'
			},
			views: {
				"content@app": {
					controller: 'tariffTicketEditCtrl',
					templateUrl: 'views/finance/controlscreen/tariffticket/tariffticketrequestadd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/tariffticket/tariffTicketRequestCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.tariffticket.tariffticketrequest-approve', {
			url: '/controlscreen/tariffticket/approveRequest/:ticketNo',
			data: {
				title: 'Approve Tariff Request'
			},
			views: {
				"content@app": {
					controller: 'tariffTicketEditCtrl',
					templateUrl: 'views/finance/controlscreen/tariffticket/tariffticketrequestadd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/tariffticket/tariffTicketRequestCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.tariffticket.tariffticketrequest-amend', {
			url: '/controlscreen/tariffticket/amendRequest/:ticketNo',
			data: {
				title: 'Amend Tariff Request'
			},
			views: {
				"content@app": {
					controller: 'tariffTicketEditCtrl',
					templateUrl: 'views/finance/controlscreen/tariffticket/tariffticketrequestadd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/tariffticket/tariffTicketRequestCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.tariffticket.tariffticketrequest-view', {
			url: '/controlscreen/tariffticket/view/:ticketNo',
			data: {
				title: 'View Tariff Request'
			},
			views: {
				"content@app": {
					controller: 'tariffTicketEditCtrl',
					templateUrl: 'views/finance/controlscreen/tariffticket/tariffticketrequestadd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/tariffticket/tariffTicketRequestCtrl.js']);
						}]
					}
				}
			}
		})


		// --------------------------------------------------------------------

		/*
		 * Account Payable Di
		 */
		.state('app.finance.transaction.accountpayables', {
			abstract: true,
			data: {
				title: 'Account Payables'
			}
		}).state('app.finance.transaction.accountpayables.disbursementaccounting', {
			abstract: true,
			data: {
				title: 'Disbursement Accounting'
			}
		}).state('app.finance.transaction.accountpayables.disbursementaccounting.list', {
			url: '/transaction/accountpayables/disbursementaccountingt/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'disbursementAccountingListCtrl',
					templateUrl: 'views/finance/transaction/accountpayables/disbursementAccountingList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/accountpayables/disbursementAccountingCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.accountpayables.disbursementaccounting.add', {
			url: '/transaction/accountpayables/disbursementaccountingt/add/:isedit',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'disbursementAccountingAddCtrl',
					templateUrl: 'views/finance/transaction/accountpayables/disbursementAccountingAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/accountpayables/disbursementAccountingCtrl.js'])
						}]
					}
				}
			}
		})

		// ADDED BY SUGAND
		.state('app.finance.transaction.accountpayables.disbursementaccounting.submit', {
			url: '/transaction/accountpayables/disbursementaccountingt/submit/:supplierCode/:companyCode/:month/:year/:vesselCode/:voyage/:port/:status/:type/:isedit',
			data: {
				title: 'Submit'
			},
			views: {
				"content@app": {
					controller: 'disbursementAccountingSubmitCtrl',
					templateUrl: 'views/finance/transaction/accountpayables/disbursementAccountingSubmit',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/accountpayables/disbursementAccountingSubmitCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.accountpayables.disbursementaccounting.submitPostponed', {
			url: '/transaction/accountpayables/disbursementaccountingt/submit/:supplierCode/:companyCode/:month/:year/:vesselCode/:voyage/:port/:status/:type/:isedit',
			data: {
				title: 'Submit'
			},
			views: {
				"content@app": {
					controller: 'disbursementAccountingSubmitCtrl',
					templateUrl: 'views/finance/transaction/accountpayables/disbursementAccountingSubmit',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/accountpayables/disbursementAccountingSubmitCtrl.js'])
						}]
					}
				}
			}
		})


		.state('app.finance.transaction.accountpayables.disbursementaccounting.subedit', {
			url: '/transaction/accountpayables/disbursementaccounting/edit/:disbursementAcctCode/:type/:isedit/:mdastatus',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'disbursementAccountingSubmitCtrl',
					templateUrl: 'views/finance/transaction/accountpayables/disbursementAccountingSubmit',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/accountpayables/disbursementAccountingSubmitCtrl.js'])
						}]
					}
				}
			}
		})

		// New Add 13/04/2021

		/*.state('app.finance.transaction.accountpayables.disbursementaccounting.add', {
			url : '/transaction/accountpayables/disbursementaccountingt/add/:isedit/:supplierCode/:month/:year/:portCode/:companyCode/:voyage',
			data : {
				title : 'Add'
			},
			views : {
				"content@app" : {
					controller : 'disbursementAccountingAddCtrl',
					templateUrl : 'views/finance/transaction/accountpayables/disbursementAccountingAdd',
					resolve : {
						deps : [ '$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load([ 'js/app/finance/transaction/accountpayables/disbursementAccountingCtrl.js' ])
						} ]
					}
				}
			}
		})*/

		.state('app.finance.transaction.accountpayables.disbursementaccounting.edit', {
			url: '/transaction/accountpayables/disbursementaccountingt/edit/:disbursementAcctCode/:isedit',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'disbursementAccountingAddCtrl',
					templateUrl: 'views/finance/transaction/accountpayables/disbursementAccountingAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/accountpayables/disbursementAccountingCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.accountpayables.disbursementaccounting.view', {
			url: '/transaction/accountpayables/disbursementaccountingt/view/:disbursementAcctCode/:isedit/:operation',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'disbursementAccountingAddCtrl',
					templateUrl: 'views/finance/transaction/accountpayables/disbursementAccountingView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/accountpayables/disbursementAccountingCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.accountpayables.disbursementaccounting.addExpences', {
			url: '/transaction/accountpayables/disbursementaccountingt/addExpences',
			data: {
				title: 'Expenses'
			},
			views: {
				"content@app": {
					controller: 'addexpensesctrl',
					templateUrl: 'views/finance/transaction/accountpayables/addExpenses',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/accountpayables/expenses.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.accountpayables.disbursementaccounting.editExpences', {
			url: '/transaction/accountpayables/disbursementaccountingt/editExpences/:exDescCode/:exDesc/:exTypeName',
			data: {
				title: 'Expenses'
			},
			views: {
				"content@app": {
					controller: 'editexpensesctrl',
					templateUrl: 'views/finance/transaction/accountpayables/addExpenses',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/accountpayables/expenses.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.accountpayables.disbursementaccounting.ExpensesList', {
			url: '/transaction/accountpayables/disbursementaccountingt/ExpensesList',
			data: {
				title: 'Expenses List'
			},
			views: {
				"content@app": {
					controller: 'expenseviewctrl',
					templateUrl: 'views/finance/transaction/accountpayables/expensesList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/accountpayables/expenses.js'])
						}]
					}
				}
			}
		})



		.state('app.finance.transaction.cashflowLedger', {
			abstract: true,
			data: {
				title: 'Cash Flow Ledger'
			}
		})

		.state(
			'app.finance.transaction.cashflowLedger.list',
			{
				url: '/transaction/cashflowLedger/list',
				data: {
					title: 'List'
				},
				views: {
					"content@app": {
						controller: 'cashflowLedgerCtrl',
						templateUrl: 'views/finance/transaction/cashflowLedger/cashflowLedgerList',
						resolve: {
							deps: ['$ocLazyLoad', function($ocLazyLoad) {
								return $ocLazyLoad.load(['js/app/finance/transaction/cashflowLedger/cashflowLedgerListCtrl.js'])
							}]
						}
					}
				}

			})

		.state(
			'app.finance.transaction.cashflowLedger-add',
			{
				url: '/transaction/cashflowLedger/add',
				data: {
					title: 'Add'
				},

				views: {
					"content@app": {
						controller: 'cashflowLedgerAddCtrl',
						templateUrl: 'views/finance/transaction/cashflowLedger/cashflowLedgerAdd',
						resolve: {
							deps: ['$ocLazyLoad', function($ocLazyLoad) {
								return $ocLazyLoad.load(['js/app/finance/transaction/cashflowLedger/cashflowLedgerAddCtrl.js'])
							}]
						}
					}
				}

			})

		.state(
			'app.finance.transaction.cashflowLedger-edit',
			{
				url: '/transaction/cashflowLedger/edit',
				data: {
					title: 'Edit'
				},

				views: {
					"content@app": {
						controller: 'cashflowLedgerAddCtrl',
						templateUrl: 'views/finance/transaction/cashflowLedger/cashflowLedgerAdd',
						resolve: {
							deps: ['$ocLazyLoad', function($ocLazyLoad) {
								return $ocLazyLoad.load(['js/app/finance/transaction/cashflowLedger/cashflowLedgerAddCtrl.js'])
							}]
						}
					}
				}
			})

		.state(
			'app.finance.transaction.cashflowLedger-view',
			{
				url: '/transaction/cashflowLedger/view',
				data: {
					title: 'View'
				},

				views: {
					"content@app": {
						controller: 'cashflowLedgerAddCtrl',
						templateUrl: 'views/finance/transaction/cashflowLedger/cashflowLedgerView',
						resolve: {
							deps: ['$ocLazyLoad', function($ocLazyLoad) {
								return $ocLazyLoad.load(['js/app/finance/transaction/cashflowLedger/cashflowLedgerAddCtrl.js'])
							}]
						}
					}
				}
			})



		// Cash Bank Receipt

		.state('app.finance.transaction.cashbankreceipt', {
			url: '/transaction/cashbankreceipt/list',
			data: {
				title: 'Cash Bank Receipts'
			},
			views: {
				"content@app": {
					controller: 'cashBankReceiptListCtrl',
					templateUrl: 'views/finance/transaction/cashbankreceipt/cashBankReceiptList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptListCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.cashbankreceipt-draft', {
			url: '/transaction/cashbankreceipt/draft',
			data: {
				title: 'Cash Bank Drafts'
			},
			views: {
				"content@app": {
					controller: 'cashBankReceiptListDraftCtrl',
					templateUrl: 'views/finance/transaction/cashbankreceipt/cashBankReceiptDraftList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptListCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.agencyreceipt', {
			url: '/transaction/agencyreceipt/list',
			data: {
				title: 'Agency Receipts'
			},
			views: {
				"content@app": {
					controller: 'agencyReceiptListCtrl',
					templateUrl: 'views/finance/transaction/cashbankreceipt/AgencyReceiptList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptListCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.agencyreceipt-add', {
			url: '/transaction/agencyreceipt/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'cashBankReceiptAddCtrl',
					templateUrl: 'views/finance/transaction/cashbankreceipt/AgencyReceipt',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptAddCtrl.js']);
						}]
					}
				}
			}
		})
		//Overdue form
		.state('app.finance.transaction.overduefreight', {
			url: '/transaction/overduefreight/list',
			data: {
				title: 'Overdue freight collection'
			},
			views: {
				"content@app": {
					controller: 'overduefreightListCtrl',
					templateUrl: 'views/finance/transaction/cashbankreceipt/overduefreightList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptListCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.overduefreight-add', {
			url: '/transaction/overduefreight/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'overduefreightAddCtrl',
					templateUrl: 'views/finance/transaction/cashbankreceipt/overduefreight',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptAddCtrl.js']);
						}]
					}
				}
			}
		})

		//Overdue form end


		.state('app.finance.transaction.cashbankreceipt-add', {
			url: '/transaction/cashbankreceipt/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'cashBankReceiptAddCtrl',
					templateUrl: 'views/finance/transaction/cashbankreceipt/cashBankReceiptAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptAddCtrl.js']);
						}]
					}
				}
			}
		})
		//agent profrma
		.state('app.finance.transaction.agentreceipt-proformainvoiceAllocation', {
			url: '/transaction/agentreceipt/proformainvoiceAllocation',
			data: {
				title: 'Proforma Invoice Allocation'
			},
			views: {
				"content@app": {
					controller: 'agentReceiptProformaInvoiceAllocationCtrl',
					templateUrl: 'views/finance/transaction/cashbankreceipt/cbProformaInvoiceAllocationAgent',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptAddCtrl.js']);
						}]
					}
				}
			}
		})
		.state('app.finance.transaction.cashbankreceipt-edit1', {
			url: '/transaction/cashbankreceipt/editTemp/:voucherNo1',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'cashBankReceiptAddCtrl',
					templateUrl: 'views/finance/transaction/cashbankreceipt/cashBankReceiptAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.cashbankreceipt-view', {
			url: '/transaction/cashbankreceipt/view/:voucherNo',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'cashBankReceiptViewCtrl',
					templateUrl: 'views/finance/transaction/cashbankreceipt/cashBankReceiptView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.agencyreceipt-view', {
			url: '/transaction/agencyreceipt/view/:voucherNo',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'agencyReceiptViewCtrl',
					templateUrl: 'views/finance/transaction/cashbankreceipt/AgencyReceiptView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptAddCtrl.js']);
						}]
					}
				}
			}
		})
		.state('app.finance.transaction.overduefreight-view', {
			url: '/transaction/overduefreight/view/:voucherNo',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'OverReceiptViewCtrl',
					templateUrl: 'views/finance/transaction/cashbankreceipt/OverReceiptView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptAddCtrl.js']);
						}]
					}
				}
			}
		})
		.state('app.finance.transaction.cashbankreceipt-view1', {
			url: '/transaction/cashbankreceipt/view1/:voucherNo1',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'cashBankReceiptViewCtrl',
					templateUrl: 'views/finance/transaction/cashbankreceipt/cashBankReceiptView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.cashbankreceipt-invoiceAllocation', {
			url: '/transaction/cashbankreceipt/invoiceAllocation',
			data: {
				title: 'Invoice Allocation'
			},
			views: {
				"content@app": {
					controller: 'cashBankReceiptInvoiceAllocationCtrl',
					templateUrl: 'views/finance/transaction/cashbankreceipt/cbInvoiceAllocation',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.agentreceipt-invoiceAllocation', {
			url: '/transaction/agentreceipt/invoiceAllocation',
			data: {
				title: 'Invoice Allocation'
			},
			views: {
				"content@app": {
					controller: 'agentReceiptInvoiceAllocationCtrl',
					templateUrl: 'views/finance/transaction/cashbankreceipt/cbInvoiceAllocationAR',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.cashbankreceipt-copy', {
			url: '/transaction/cashbankreceipt/copy/:voucherNo',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'cashBankReceiptAddCtrl',
					templateUrl: 'views/finance/transaction/cashbankreceipt/cashBankReceiptAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptAddCtrl.js']);
						}]
					}
				}
			}
		})

		//Code added for proforma invoice allocation

		.state('app.finance.transaction.cashbankreceipt-proformaInvoiceAllocation', {
			url: '/transaction/cashbankreceipt/proformaInvoiceAllocation',
			data: {
				title: 'Proforma Invoice Allocation'
			},
			views: {
				"content@app": {
					controller: 'cbrProformaInvoiceAllocationCtrl',
					templateUrl: 'views/finance/transaction/cashbankreceipt/cbProformaInvoiceAllocation',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptAddCtrl.js']);
						}]
					}
				}
			}
		})

		/* =====================================================================
		 * Cash Receipt / Bank Receipt modules - reuse the shared cashbankreceipt
		 * controllers & templates (via thin JSP wrappers for distinct form_codes).
		 * data.paymentType ('C'/'B') drives the type-only list filtering + default.
		 * ===================================================================== */
		.state('app.finance.transaction.cashreceipt', {
			url: '/transaction/cashreceipt/list',
			data: { title: 'Cash Receipt', paymentType: 'C' },
			views: { "content@app": {
				controller: 'cashBankReceiptListCtrl',
				templateUrl: 'views/finance/transaction/cashbankreceipt/cashReceiptList',
				resolve: { deps: ['$ocLazyLoad', function($ocLazyLoad) {
					return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptListCtrl.js']); }] }
			} }
		}).state('app.finance.transaction.cashreceipt-draft', {
			url: '/transaction/cashreceipt/draft',
			data: { title: 'Cash Drafts', paymentType: 'C' },
			views: { "content@app": {
				controller: 'cashBankReceiptListDraftCtrl',
				templateUrl: 'views/finance/transaction/cashbankreceipt/cashBankReceiptDraftList',
				resolve: { deps: ['$ocLazyLoad', function($ocLazyLoad) {
					return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptListCtrl.js']); }] }
			} }
		}).state('app.finance.transaction.cashreceipt-add', {
			url: '/transaction/cashreceipt/add',
			data: { title: 'Add', paymentType: 'C' },
			views: { "content@app": {
				controller: 'cashBankReceiptAddCtrl',
				templateUrl: 'views/finance/transaction/cashbankreceipt/cashReceiptAdd',
				resolve: { deps: ['$ocLazyLoad', function($ocLazyLoad) {
					return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptAddCtrl.js']); }] }
			} }
		}).state('app.finance.transaction.cashreceipt-edit1', {
			url: '/transaction/cashreceipt/editTemp/:voucherNo1',
			data: { title: 'Add', paymentType: 'C' },
			views: { "content@app": {
				controller: 'cashBankReceiptAddCtrl',
				templateUrl: 'views/finance/transaction/cashbankreceipt/cashReceiptAdd',
				resolve: { deps: ['$ocLazyLoad', function($ocLazyLoad) {
					return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptAddCtrl.js']); }] }
			} }
		}).state('app.finance.transaction.cashreceipt-view', {
			url: '/transaction/cashreceipt/view/:voucherNo',
			data: { title: 'View', paymentType: 'C' },
			views: { "content@app": {
				controller: 'cashBankReceiptViewCtrl',
				templateUrl: 'views/finance/transaction/cashbankreceipt/cashReceiptView',
				resolve: { deps: ['$ocLazyLoad', function($ocLazyLoad) {
					return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptAddCtrl.js']); }] }
			} }
		}).state('app.finance.transaction.cashreceipt-view1', {
			url: '/transaction/cashreceipt/view1/:voucherNo1',
			data: { title: 'View', paymentType: 'C' },
			views: { "content@app": {
				controller: 'cashBankReceiptViewCtrl',
				templateUrl: 'views/finance/transaction/cashbankreceipt/cashReceiptView',
				resolve: { deps: ['$ocLazyLoad', function($ocLazyLoad) {
					return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptAddCtrl.js']); }] }
			} }
		}).state('app.finance.transaction.cashreceipt-copy', {
			url: '/transaction/cashreceipt/copy/:voucherNo',
			data: { title: 'Add', paymentType: 'C' },
			views: { "content@app": {
				controller: 'cashBankReceiptAddCtrl',
				templateUrl: 'views/finance/transaction/cashbankreceipt/cashReceiptAdd',
				resolve: { deps: ['$ocLazyLoad', function($ocLazyLoad) {
					return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptAddCtrl.js']); }] }
			} }
		}).state('app.finance.transaction.cashreceipt-invoiceAllocation', {
			url: '/transaction/cashreceipt/invoiceAllocation',
			data: { title: 'Invoice Allocation', paymentType: 'C' },
			views: { "content@app": {
				controller: 'cashBankReceiptInvoiceAllocationCtrl',
				templateUrl: 'views/finance/transaction/cashbankreceipt/cbInvoiceAllocation',
				resolve: { deps: ['$ocLazyLoad', function($ocLazyLoad) {
					return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptAddCtrl.js']); }] }
			} }
		}).state('app.finance.transaction.cashreceipt-proformaInvoiceAllocation', {
			url: '/transaction/cashreceipt/proformaInvoiceAllocation',
			data: { title: 'Proforma Invoice Allocation', paymentType: 'C' },
			views: { "content@app": {
				controller: 'cbrProformaInvoiceAllocationCtrl',
				templateUrl: 'views/finance/transaction/cashbankreceipt/cbProformaInvoiceAllocation',
				resolve: { deps: ['$ocLazyLoad', function($ocLazyLoad) {
					return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptAddCtrl.js']); }] }
			} }
		})

		.state('app.finance.transaction.bankreceipt', {
			url: '/transaction/bankreceipt/list',
			data: { title: 'Bank Receipt', paymentType: 'B' },
			views: { "content@app": {
				controller: 'cashBankReceiptListCtrl',
				templateUrl: 'views/finance/transaction/cashbankreceipt/bankReceiptList',
				resolve: { deps: ['$ocLazyLoad', function($ocLazyLoad) {
					return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptListCtrl.js']); }] }
			} }
		}).state('app.finance.transaction.bankreceipt-draft', {
			url: '/transaction/bankreceipt/draft',
			data: { title: 'Bank Drafts', paymentType: 'B' },
			views: { "content@app": {
				controller: 'cashBankReceiptListDraftCtrl',
				templateUrl: 'views/finance/transaction/cashbankreceipt/cashBankReceiptDraftList',
				resolve: { deps: ['$ocLazyLoad', function($ocLazyLoad) {
					return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptListCtrl.js']); }] }
			} }
		}).state('app.finance.transaction.bankreceipt-add', {
			url: '/transaction/bankreceipt/add',
			data: { title: 'Add', paymentType: 'B' },
			views: { "content@app": {
				controller: 'cashBankReceiptAddCtrl',
				templateUrl: 'views/finance/transaction/cashbankreceipt/bankReceiptAdd',
				resolve: { deps: ['$ocLazyLoad', function($ocLazyLoad) {
					return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptAddCtrl.js']); }] }
			} }
		}).state('app.finance.transaction.bankreceipt-edit1', {
			url: '/transaction/bankreceipt/editTemp/:voucherNo1',
			data: { title: 'Add', paymentType: 'B' },
			views: { "content@app": {
				controller: 'cashBankReceiptAddCtrl',
				templateUrl: 'views/finance/transaction/cashbankreceipt/bankReceiptAdd',
				resolve: { deps: ['$ocLazyLoad', function($ocLazyLoad) {
					return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptAddCtrl.js']); }] }
			} }
		}).state('app.finance.transaction.bankreceipt-view', {
			url: '/transaction/bankreceipt/view/:voucherNo',
			data: { title: 'View', paymentType: 'B' },
			views: { "content@app": {
				controller: 'cashBankReceiptViewCtrl',
				templateUrl: 'views/finance/transaction/cashbankreceipt/bankReceiptView',
				resolve: { deps: ['$ocLazyLoad', function($ocLazyLoad) {
					return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptAddCtrl.js']); }] }
			} }
		}).state('app.finance.transaction.bankreceipt-view1', {
			url: '/transaction/bankreceipt/view1/:voucherNo1',
			data: { title: 'View', paymentType: 'B' },
			views: { "content@app": {
				controller: 'cashBankReceiptViewCtrl',
				templateUrl: 'views/finance/transaction/cashbankreceipt/bankReceiptView',
				resolve: { deps: ['$ocLazyLoad', function($ocLazyLoad) {
					return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptAddCtrl.js']); }] }
			} }
		}).state('app.finance.transaction.bankreceipt-copy', {
			url: '/transaction/bankreceipt/copy/:voucherNo',
			data: { title: 'Add', paymentType: 'B' },
			views: { "content@app": {
				controller: 'cashBankReceiptAddCtrl',
				templateUrl: 'views/finance/transaction/cashbankreceipt/bankReceiptAdd',
				resolve: { deps: ['$ocLazyLoad', function($ocLazyLoad) {
					return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptAddCtrl.js']); }] }
			} }
		}).state('app.finance.transaction.bankreceipt-invoiceAllocation', {
			url: '/transaction/bankreceipt/invoiceAllocation',
			data: { title: 'Invoice Allocation', paymentType: 'B' },
			views: { "content@app": {
				controller: 'cashBankReceiptInvoiceAllocationCtrl',
				templateUrl: 'views/finance/transaction/cashbankreceipt/cbInvoiceAllocation',
				resolve: { deps: ['$ocLazyLoad', function($ocLazyLoad) {
					return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptAddCtrl.js']); }] }
			} }
		}).state('app.finance.transaction.bankreceipt-proformaInvoiceAllocation', {
			url: '/transaction/bankreceipt/proformaInvoiceAllocation',
			data: { title: 'Proforma Invoice Allocation', paymentType: 'B' },
			views: { "content@app": {
				controller: 'cbrProformaInvoiceAllocationCtrl',
				templateUrl: 'views/finance/transaction/cashbankreceipt/cbProformaInvoiceAllocation',
				resolve: { deps: ['$ocLazyLoad', function($ocLazyLoad) {
					return $ocLazyLoad.load(['js/app/finance/transaction/cashbankreceipt/cashBankReceiptAddCtrl.js']); }] }
			} }
		})

		// code added for contra entry

		.state('app.finance.transaction.contraEntry', {
			url: '/transaction/contraEntry/contraEntryList',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'ContraEntryCtrl',
					templateUrl: 'views/finance/transaction/contraEntry/contraEntryList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/ContraEntryCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.contraEntryAdd', {
			url: '/transaction/contraEntry/contraEntryAdd',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'ContraEntryAddCtrl',
					templateUrl: 'views/finance/transaction/contraEntry/contraEntryAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/ContraEntryCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.contraEntryView', {
			url: '/transaction/contraEntry/contraEntryView/:voucherNo',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'ContraEntryViewCtrl',
					templateUrl: 'views/finance/transaction/contraEntry/contraEntryView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/ContraEntryCtrl.js']);
						}]
					}
				}
			}
		})

		// Code added for setoff

		.state('app.finance.transaction.setoffEntry', {
			url: '/transaction/setOff/setOffList',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'setOffCtrl',
					templateUrl: 'views/finance/transaction/setOff/setOffList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/setOffCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.setoffEntryAdd', {
			url: '/transaction/setOff/setOffAdd',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'setOffAddCtrl',
					templateUrl: 'views/finance/transaction/setOff/setOffAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/setOffCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.setoffEntryView', {
			url: '/transaction/setOff/setOffView/:voucherNo',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'setOffViewCtrl',
					templateUrl: 'views/finance/transaction/setOff/setOffView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/setOffCtrl.js']);
						}]
					}
				}
			}
		})

		// GroupHead
		.state('app.finance.controlscreen.grouphead', {
			url: '/controlscreen/grouphead/groupheadList',
			data: {
				title: 'Group Head'
			},
			views: {
				"content@app": {
					controller: 'groupHeadMasterListCtrl',
					templateUrl: 'views/finance/controlscreen/grouphead/groupheadList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/grouphead/groupHeadMasterListCtrl.js']);
						}]
					}
				}
			}
		})


		//Proforma Invoice Generate

		.state('app.finance.invoice.proformaInvoiceGenerate', {
			url: '/invoice/proformaInvoiceGenerate',
			data: {
				title: 'Proforma Invoice Generate'
			},
			views: {
				"content@app": {
					controller: 'proformaInvoiceGenerateCtrl',
					templateUrl: 'views/finance/invoice/proformaInvoice/proformaInvoiceGenerate',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/proformaInvoice/proformaInvoiceGenerate.js']);
						}]
					}
				}
			}
		}).state('app.finance.invoice.proformaInvoicePendingList', {
			url: '/invoice/proformaInvoicePendingList',
			data: {
				title: 'Proforma Invoice Generate'
			},
			views: {
				"content@app": {
					controller: 'proformaInvoiceGenerateListCtrl',
					templateUrl: 'views/finance/invoice/proformaInvoice/proformaInvoiceGenerateList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/proformaInvoice/proformaInvoiceGenerate.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.proformaInvoiceSavedList', {
			url: '/invoice/proformaInvoiceSavedList',
			data: {
				title: 'Proforma Invoice List'
			},
			views: {
				"content@app": {
					controller: 'proformaInvoiceSavedListCtrl',
					templateUrl: 'views/finance/invoice/proformaInvoice/proformaInvoiceSavedList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/proformaInvoice/proformaInvoiceGenerate.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.proformaInvoiceList', {
			url: '/invoice/proformaInvoiceList',
			data: {
				title: 'Proforma Invoice'
			},
			views: {
				"content@app": {
					controller: 'proformaInvoiceListCtrl',
					templateUrl: 'views/finance/invoice/proformaInvoice/proformaInvoiceList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/proformaInvoice/proformaInvoiceCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.proformaInvoiceView', {
			url: '/invoice/proformaInvoiceView/:invoiceNo',
			data: {
				title: 'View Proforma Invoice '
			},
			views: {
				"content@app": {
					controller: 'proformaInvoiceViewCtrl',
					templateUrl: 'views/finance/invoice/proformaInvoice/proformaInvoiceView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/proformaInvoice/proformaInvoiceCtrl.js']);
						}]
					}
				}
			}
		})

		//End

		.state('app.finance.invoice.invoiceGenerate', {
			url: '/invoice/invoiceGenerate',
			data: {
				title: 'Invoice Generate'
			},
			views: {
				"content@app": {
					controller: 'invoiceGenerateController',
					templateUrl: 'views/finance/invoice/InvoiceGenerate',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/invoiceGenerate.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.invoiceReasonCheck', {
			url: '/invoice/invoiceReasonCheck',
			data: {
				title: 'Invoice Reason Check'
			},
			views: {
				"content@app": {
					controller: 'invoiceReasonCheckController',
					templateUrl: 'views/finance/invoice/invoiceReasonCheck',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/invoiceReasonCheck.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.invoiceView', {
			url: '/invoice/invoiceView',
			data: {
				title: 'Invoice View'
			},
			views: {
				"content@app": {
					controller: 'invoiceViewController',
					templateUrl: 'views/finance/invoice/invoiceGenerateView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/invoiceGenerate.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.invoiceBulkView', {
			url: '/invoice/invoiceBulkView',
			data: {
				title: 'Invoice View'
			},
			views: {
				"content@app": {
					controller: 'invoiceBulkViewController',
					templateUrl: 'views/finance/invoice/invoiceBulkViewList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/invoiceGenerate.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.invoiceList', {
			url: '/invoice/invoiceList',
			data: {
				title: 'Invoice List'
			},
			views: {
				"content@app": {
					controller: 'invoiceListController',
					templateUrl: 'views/finance/invoice/invoiceList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/invoiceGenerate.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.invoiceSummary', {
			url: '/invoice/invoiceSummary',
			data: {
				title: 'Invoice Summary'
			},
			views: {
				"content@app": {
					controller: 'invoiceSummaryController',
					templateUrl: 'views/finance/invoice/invoiceSummary',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/invoiceGenerate.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.pcsInvoiceView', {
			url: '/invoice/pcsInvoiceView',
			data: {
				title: 'PCS Invoice View'
			},
			views: {
				"content@app": {
					controller: 'pcsInvoiceViewController',
					templateUrl: 'views/finance/invoice/pcsInvoice/pcsInvoiceGenerateView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/pcsInvoice/pcsInvoiceGenerate.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.cashbankpaymenthdr', {
			abstract: true,
			data: {
				title: 'Cash Bank Payment'
			}
		}).state('app.finance.transaction.cashbankpaymenthdr.list', {
			url: '/transaction/cashbankpaymenthdr/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'cashbankPaymentCtrl',
					templateUrl: 'views/finance/transaction/cashbankPaymentList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.cashbankpaymenthdr.add', {
			url: '/transaction/cashbankpaymenthdr/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'cashbankPaymentAddCtrl',
					templateUrl: 'views/finance/transaction/cashbankPaymentForm',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.cashbankpaymenthdr.edit', {
			url: '/transaction/cashbankpayment/edit/:voucherNo',
			data: {
				title: 'Cash/Bank Payment'
			},
			views: {
				"content@app": {
					controller: 'cashbankPaymentAddCtrl',
					templateUrl: 'views/finance/transaction/cashbankPaymentForm',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.cashbankpaymenthdr.edit1', {
			url: '/transaction/cashbankpayment/editTemp/:voucherNo1',
			data: {
				title: 'Cash/Bank Payment'
			},
			views: {
				"content@app": {
					controller: 'cashbankPaymentAddCtrl',
					templateUrl: 'views/finance/transaction/cashbankPaymentForm',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.cashbankpaymenthdr-copy', {
			url: '/transaction/cashbankpayment/copy/:voucherNo',
			data: {
				title: 'Copy'
			},
			views: {
				"content@app": {
					controller: 'cashbankPaymentAddCtrl',
					templateUrl: 'views/finance/transaction/cashbankPaymentForm',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.cashbankpaymenthdr.view', {
			url: '/transaction/cashbankpayment/view/:voucherNo',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'cashbankPaymentViewCtrl',
					templateUrl: 'views/finance/transaction/cashbankPaymentView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.cashbankpaymenthdr.view1', {
			url: '/transaction/cashbankpayment/view1/:voucherNo1',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'cashbankPaymentViewCtrl',
					templateUrl: 'views/finance/transaction/cashbankPaymentView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.cashbankpayment-draft', {
			url: '/transaction/cashbankpayment/draft',
			data: {
				title: 'Cash Bank Drafts'
			},
			views: {
				"content@app": {
					controller: 'cashBankPaymentListDraftCtrl',
					templateUrl: 'views/finance/transaction/cashBankPaymentDraftList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.cashbankpaymenthdr.manualAllocation', {
			url: '/transaction/cashbankpaymenthdr/manualAllocation',
			data: {
				title: 'Manual Allocation'
			},
			views: {
				"content@app": {
					controller: 'cashBankpaymentManualAllocationCtrl',
					templateUrl: 'views/finance/transaction/cbpManualAllocation',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.cashbankpaymenthdr.unallocated', {
			url: '/transaction/cashbankpaymenthdr/unallocated',
			data: {
				title: 'UnAllocation'
			},
			views: {
				"content@app": {
					controller: 'cbpUnAllocatedCtrl',
					templateUrl: 'views/finance/transaction/cbpUnAllocated',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js'])
						}]
					}
				}
			}
		})

		/* =====================================================================
		 * Cash Payment module - reuses the shared cashbankPayment controllers &
		 * templates (via thin JSP wrappers for distinct form_codes). data.paymentType
		 * = 'C' drives the Cash-only list filtering and the Cash default on Add.
		 * ===================================================================== */
		.state('app.finance.transaction.cashpaymenthdr', {
			abstract: true,
			data: {
				title: 'Cash Payment',
				paymentType: 'C'
			}
		}).state('app.finance.transaction.cashpaymenthdr.list', {
			url: '/transaction/cashpaymenthdr/list',
			data: {
				title: 'List',
				paymentType: 'C'
			},
			views: {
				"content@app": {
					controller: 'cashbankPaymentCtrl',
					templateUrl: 'views/finance/transaction/cashPaymentList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.cashpaymenthdr.add', {
			url: '/transaction/cashpaymenthdr/add',
			data: {
				title: 'Add',
				paymentType: 'C'
			},
			views: {
				"content@app": {
					controller: 'cashbankPaymentAddCtrl',
					templateUrl: 'views/finance/transaction/cashPaymentForm',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.cashpaymenthdr.edit', {
			url: '/transaction/cashpayment/edit/:voucherNo',
			data: {
				title: 'Cash Payment',
				paymentType: 'C'
			},
			views: {
				"content@app": {
					controller: 'cashbankPaymentAddCtrl',
					templateUrl: 'views/finance/transaction/cashPaymentForm',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.cashpaymenthdr.edit1', {
			url: '/transaction/cashpayment/editTemp/:voucherNo1',
			data: {
				title: 'Cash Payment',
				paymentType: 'C'
			},
			views: {
				"content@app": {
					controller: 'cashbankPaymentAddCtrl',
					templateUrl: 'views/finance/transaction/cashPaymentForm',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.cashpaymenthdr-copy', {
			url: '/transaction/cashpayment/copy/:voucherNo',
			data: {
				title: 'Copy',
				paymentType: 'C'
			},
			views: {
				"content@app": {
					controller: 'cashbankPaymentAddCtrl',
					templateUrl: 'views/finance/transaction/cashPaymentForm',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.cashpaymenthdr.view', {
			url: '/transaction/cashpayment/view/:voucherNo',
			data: {
				title: 'View',
				paymentType: 'C'
			},
			views: {
				"content@app": {
					controller: 'cashbankPaymentViewCtrl',
					templateUrl: 'views/finance/transaction/cashPaymentView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.cashpaymenthdr.view1', {
			url: '/transaction/cashpayment/view1/:voucherNo1',
			data: {
				title: 'View',
				paymentType: 'C'
			},
			views: {
				"content@app": {
					controller: 'cashbankPaymentViewCtrl',
					templateUrl: 'views/finance/transaction/cashPaymentView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.cashpayment-petrasync', {
				url: '/transaction/cashpayment/petrasync',
				data: {
					title: 'Petra Sync',
					paymentType: 'C'
				},
				views: {
					"content@app": {
						controller: 'cashBankPaymentPetraSyncCtrl',
						templateUrl: 'views/finance/transaction/cashPaymentPetraSync',
						resolve: {
							deps: ['$ocLazyLoad', function($ocLazyLoad) {
								return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js']);
							}]
						}
					}
				}
			}).state('app.finance.transaction.cashpayment-draft', {
			url: '/transaction/cashpayment/draft',
			data: {
				title: 'Cash Drafts',
				paymentType: 'C'
			},
			views: {
				"content@app": {
					controller: 'cashBankPaymentListDraftCtrl',
					templateUrl: 'views/finance/transaction/cashPaymentDraftList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js']);
						}]
					}
				}
			}
		})

		/* =====================================================================
		 * Bank Payment module - reuses the shared cashbankPayment controllers &
		 * templates (via thin JSP wrappers for distinct form_codes). data.paymentType
		 * = 'B' drives the Bank-only list filtering and the Bank default on Add.
		 * ===================================================================== */
		.state('app.finance.transaction.bankpaymenthdr', {
			abstract: true,
			data: {
				title: 'Bank Payment',
				paymentType: 'B'
			}
		}).state('app.finance.transaction.bankpaymenthdr.list', {
			url: '/transaction/bankpaymenthdr/list',
			data: {
				title: 'List',
				paymentType: 'B'
			},
			views: {
				"content@app": {
					controller: 'cashbankPaymentCtrl',
					templateUrl: 'views/finance/transaction/bankPaymentList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.bankpaymenthdr.add', {
			url: '/transaction/bankpaymenthdr/add',
			data: {
				title: 'Add',
				paymentType: 'B'
			},
			views: {
				"content@app": {
					controller: 'cashbankPaymentAddCtrl',
					templateUrl: 'views/finance/transaction/bankPaymentForm',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.bankpaymenthdr.edit', {
			url: '/transaction/bankpayment/edit/:voucherNo',
			data: {
				title: 'Bank Payment',
				paymentType: 'B'
			},
			views: {
				"content@app": {
					controller: 'cashbankPaymentAddCtrl',
					templateUrl: 'views/finance/transaction/bankPaymentForm',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.bankpaymenthdr.edit1', {
			url: '/transaction/bankpayment/editTemp/:voucherNo1',
			data: {
				title: 'Bank Payment',
				paymentType: 'B'
			},
			views: {
				"content@app": {
					controller: 'cashbankPaymentAddCtrl',
					templateUrl: 'views/finance/transaction/bankPaymentForm',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.bankpaymenthdr-copy', {
			url: '/transaction/bankpayment/copy/:voucherNo',
			data: {
				title: 'Copy',
				paymentType: 'B'
			},
			views: {
				"content@app": {
					controller: 'cashbankPaymentAddCtrl',
					templateUrl: 'views/finance/transaction/bankPaymentForm',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.bankpaymenthdr.view', {
			url: '/transaction/bankpayment/view/:voucherNo',
			data: {
				title: 'View',
				paymentType: 'B'
			},
			views: {
				"content@app": {
					controller: 'cashbankPaymentViewCtrl',
					templateUrl: 'views/finance/transaction/bankPaymentView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.bankpaymenthdr.view1', {
			url: '/transaction/bankpayment/view1/:voucherNo1',
			data: {
				title: 'View',
				paymentType: 'B'
			},
			views: {
				"content@app": {
					controller: 'cashbankPaymentViewCtrl',
					templateUrl: 'views/finance/transaction/bankPaymentView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.bankpayment-petrasync', {
				url: '/transaction/bankpayment/petrasync',
				data: {
					title: 'Petra Sync',
					paymentType: 'B'
				},
				views: {
					"content@app": {
						controller: 'cashBankPaymentPetraSyncCtrl',
						templateUrl: 'views/finance/transaction/bankPaymentPetraSync',
						resolve: {
							deps: ['$ocLazyLoad', function($ocLazyLoad) {
								return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js']);
							}]
						}
					}
				}
			}).state('app.finance.transaction.bankpayment-draft', {
			url: '/transaction/bankpayment/draft',
			data: {
				title: 'Bank Drafts',
				paymentType: 'B'
			},
			views: {
				"content@app": {
					controller: 'cashBankPaymentListDraftCtrl',
					templateUrl: 'views/finance/transaction/bankPaymentDraftList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.cashpaymenthdr.manualAllocation', {
			url: '/transaction/cashpaymenthdr/manualAllocation',
			data: { title: 'Manual Allocation', paymentType: 'C' },
			views: {
				"content@app": {
					controller: 'cashBankpaymentManualAllocationCtrl',
					templateUrl: 'views/finance/transaction/cbpManualAllocation',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.cashpaymenthdr.unallocated', {
			url: '/transaction/cashpaymenthdr/unallocated',
			data: { title: 'UnAllocation', paymentType: 'C' },
			views: {
				"content@app": {
					controller: 'cbpUnAllocatedCtrl',
					templateUrl: 'views/finance/transaction/cbpUnAllocated',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.bankpaymenthdr.manualAllocation', {
			url: '/transaction/bankpaymenthdr/manualAllocation',
			data: { title: 'Manual Allocation', paymentType: 'B' },
			views: {
				"content@app": {
					controller: 'cashBankpaymentManualAllocationCtrl',
					templateUrl: 'views/finance/transaction/cbpManualAllocation',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.bankpaymenthdr.unallocated', {
			url: '/transaction/bankpaymenthdr/unallocated',
			data: { title: 'UnAllocation', paymentType: 'B' },
			views: {
				"content@app": {
					controller: 'cbpUnAllocatedCtrl',
					templateUrl: 'views/finance/transaction/cbpUnAllocated',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/cashbankPaymentCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.jvaccounts', {
			abstract: true,
			data: {
				title: 'Joint Venture Accounts'
			}
		}).state('app.finance.transaction.jvaccounts.jvagreement', {
			abstract: true,
			data: {
				title: 'JV Agreement'
			}
		}).state('app.finance.transaction.jvaccounts.jvagreement.list', {
			url: '/transaction/jvaccounts/jvagreement/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'jvAgreementListCtrl',
					templateUrl: 'views/finance/transaction/jvaccounts/jvAgreementList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/jvaccounts/jvAgreementCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.jvaccounts.jvagreement.add', {
			url: '/transaction/jvaccounts/jvagreement/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'jvAgreementAddCtrl',
					templateUrl: 'views/finance/transaction/jvaccounts/jvAgreementForm',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/jvaccounts/jvAgreementCtrl.js'])
						}]
					}
				}
			}
		})

		// Swap Accounting..........

		.state('app.finance.transaction.jvaccounts.jvswapping', {
			abstract: true,
			data: {
				title: 'JV SwapAccounting'
			}
		}).state('app.finance.transaction.jvaccounts.jvswapping.list', {
			url: '/transaction/jvaccounts/jvswapping/list',
			data: {
				title: 'Swap List'
			},
			views: {
				"content@app": {
					controller: 'jvSwapListCtrl',
					templateUrl: 'views/finance/transaction/jvaccounts/jvSwapAccountList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/jvaccounts/jvSwapAccountCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.jvaccounts.jvswapping.add', {
			url: '/transaction/jvaccounts/jvswapping/add',
			data: {
				title: 'Swap Add'
			},
			views: {
				"content@app": {
					controller: 'jvSwapAddCtrl',
					templateUrl: 'views/finance/transaction/jvaccounts/jvSwapAccountForm',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/jvaccounts/jvSwapAccountingAdd.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.jvaccounts.jvswapping.edit', {
			url: '/transaction/jvaccounts/jvswapping/edit',
			data: {
				title: 'Swap Edit'
			},
			views: {
				"content@app": {
					controller: 'jvSwapAddCtrl',
					templateUrl: 'views/finance/transaction/jvaccounts/jvSwapAccountForm',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/jvaccounts/jvSwapAccountCtrl.js'])
						}]
					}
				}
			}
		})

		// code for navigate the JV Accounting

		.state('app.finance.transaction.jvaccounts.jvaccounting', {
			abstract: true,
			data: {
				title: 'JV Accounts'
			}
		})

		.state('app.finance.transaction.jvaccounts.jvaccounting.list', {
			url: '/transaction/jvaccounts/jvaccounting/list',
			data: {
				title: 'JV Accounting List'
			},
			views: {
				"content@app": {
					controller: 'jvaccountingListctrl',
					templateUrl: 'views/finance/transaction/jvaccounts/jvAccountList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/jvaccounts/jvAccountCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.jvaccounts.jvaccounting.view', {
			url: '/transaction/jvaccounts/jvaccounting/view/:JvAccountNo',
			data: {
				title: 'JV Accounting View'
			},
			views: {
				"content@app": {
					controller: 'jvaccountingViewctrl',
					templateUrl: 'views/finance/transaction/jvaccounts/jvAccountView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/jvaccounts/jvAccountCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.jvaccounts.jvaccounting.edit', {
			url: '/transaction/jvaccounts/jvaccounting/edit/:JvAccountNo',
			data: {
				title: 'JV Accounting'
			},
			views: {
				"content@app": {
					controller: 'jvaccountingctrlAdd',
					templateUrl: 'views/finance/transaction/jvaccounts/jvAccountAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/jvaccounts/jvAccountCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.jvaccounts.jvaccounting.add', {
			url: '/transaction/jvaccounts/jvaccounting/add',
			data: {
				title: 'Add JV Accounting'
			},
			views: {
				"content@app": {
					controller: 'jvaccountingctrlAdd',
					templateUrl: 'views/finance/transaction/jvaccounts/jvAccountAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/jvaccounts/jvAccountCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.controlscreen.estimates', {
			url: '/controlscreen/estimateList',
			data: {
				title: 'Cost Validation'
			},
			views: {
				"content@app": {
					controller: 'estimateListCtrl',
					templateUrl: 'views/finance/controlscreen/estimates/EstimatesList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/estimates/EstimatesListCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.controlscreen.estimatesthirdparty', {
			url: '/controlscreen/estimateThirdPartyList',
			data: {
				title: 'Estimates Third Party'
			},
			views: {
				"content@app": {
					controller: 'estimateThirdPartyListCtrl',
					templateUrl: 'views/finance/controlscreen/estimates/EstimatesThirdPartyList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/estimates/EstimatesThirdPartyListCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.controlscreen.estimates-add', {
			url: '/controlscreen/estimateAdd/:vesselName/:vesselCode/:voyageId/:vesselOwner/:voyageCostingStatus/:voyageClose',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'estimatesAddCtrl',
					templateUrl: 'views/finance/controlscreen/estimates/EstimatesAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/estimates/EstimatesAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.controlscreen.estimates-thirdparty-add', {
			url: '/controlscreen/estimateThirdPartyAdd/:vesselName/:vesselCode/:voyageId/:vesselOwner/:voyageCostingStatus/:voyageClose',
			data: {
				title: 'Third Party Add'
			},
			views: {
				"content@app": {
					controller: 'estimatesThirdPartyAddCtrl',
					templateUrl: 'views/finance/controlscreen/estimates/EstimatesThirdPartyAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/estimates/EstimatesThirdPartyAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.controlscreen.estimates-edit', {
			url: '/controlscreen/estimateEdit/:estimateCode/:vesselOwner/:voyageCostingStatus/:voyageClose/:voyageParam/:vesselParam',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'estimatesAddCtrl',
					templateUrl: 'views/finance/controlscreen/estimates/EstimatesAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/estimates/EstimatesAddCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.controlscreen.estimates-thirdparty-edit', {
			url: '/controlscreen/estimateThirdpartyEdit/:estimateCode/:vesselOwner/:voyageCostingStatus/:voyageClose',
			data: {
				title: 'Third Party Edit'
			},
			views: {
				"content@app": {
					controller: 'estimatesThirdPartyAddCtrl',
					templateUrl: 'views/finance/controlscreen/estimates/EstimatesThirdPartyAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/estimates/EstimatesThirdPartyAddCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.controlscreen.estimates-view', {
			url: '/controlscreen/estimateView/:estimateCode/:operation/:vesselOwner/:voyageCostingStatus',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'estimatesViewCtrl',
					templateUrl: 'views/finance/controlscreen/estimates/EstimatesView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/estimates/EstimatesAddCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.controlscreen.estimates-thirdparty-view', {
			url: '/controlscreen/estimateThirdPartyView/:estimateCode/:operation/:vesselOwner/:voyageCostingStatus',
			data: {
				title: 'Third Party View'
			},
			views: {
				"content@app": {
					controller: 'estimatesThirdPartyAddCtrl',
					templateUrl: 'views/finance/controlscreen/estimates/EstimatesThirdPartyView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/estimates/EstimatesThirdPartyAddCtrl.js'])
						}]
					}
				}
			}
		})
		// code added for mda
		// .state('app.finance.controlscreen.mdalist', {
		// url : '/controlscreen/mdalist',
		// data : {
		// title : 'MDA Agent List'
		// },
		// views : {
		// "content@app" : {
		// controller : 'mdaListCtrl',
		// templateUrl :
		// 'views/finance/controlscreen/mdaaccounting/mdaaccountinglist',
		// resolve : {
		// deps : [ '$ocLazyLoad', function($ocLazyLoad) {
		// return $ocLazyLoad.load([
		// 'js/app/finance/controlscreen/mdaaccounting/mdaaccounting.js' ]);
		// } ]
		// }
		// }
		// }
		// })

		.state('app.finance.transaction.disbursementaccounting', {
			abstract: true,
			data: {
				title: 'Disbursement Accounting'
			}
		})

		.state('app.finance.transaction.disbursementaccounting.mda', {
			url: '/controlscreen/mda',
			data: {
				title: 'MSA'
			},
			views: {
				"content@app": {
					controller: 'mdaCtrl',
					templateUrl: 'views/finance/controlscreen/mdaaccounting/mdaaccounting',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/mdaaccounting/mdaaccounting.js']);
						}]
					}
				}
			}

		})

		.state('app.finance.transaction.disbursementaccounting.mdaAgentYear', {
			url: '/controlscreen/mdaYear/:agentCode/:companyCode',
			data: {
				title: 'MSA'
			},
			views: {
				"content@app": {
					controller: 'mdaCtrlAdd',
					templateUrl: 'views/finance/controlscreen/mdaaccounting/mdaaccountingYear',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/mdaaccounting/mdaaccounting.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.disbursementaccounting.mdaAgentMonth', {
			url: '/controlscreen/mdaMonth/:agentCode/:year/:companyCode',
			data: {
				title: 'MSA'
			},
			views: {
				"content@app": {
					controller: 'mdaCtrlAdd1',
					templateUrl: 'views/finance/controlscreen/mdaaccounting/mdaaccountingMonth',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/mdaaccounting/mdaaccounting.js']);
						}]
					}
				}
			}
		})
		.state('app.finance.transaction.disbursementaccounting.mdaAdd', {
			url: '/controlscreen/mdaadd/:agentCode/:month/:year/:agentName/:monYear/:companyCode/:companyName',
			data: {
				title: 'MSA Add'
			},
			views: {
				"content@app": {
					controller: 'mdaCtrlAdd',
					templateUrl: 'views/finance/controlscreen/mdaaccounting/mdaaccountingadd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/mdaaccounting/mdaaccounting.js']);
						}]
					}
				}
			}
		})

		//ADDED BY SUGAND FOR NON AGENT VIEW

		.state('app.finance.transaction.disbursementaccounting.mdaAddNonAgent', {
			url: '/controlscreen/mdaviewnonagent/:agentCode/:month/:year/:agentName/:monYear/:companyCode/:companyName',
			data: {
				title: 'MSA View'
			},
			views: {
				"content@app": {
					controller: 'mdaCtrlAdd',
					templateUrl: 'views/finance/controlscreen/mdaaccounting/mdaaccountingNonAgentView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/mdaaccounting/mdaaccounting.js']);
						}]
					}
				}
			}
		})
		//

		.state('app.finance.transaction.disbursementaccounting.mdaSubmitNil', {
			url: '/controlscreen/mdasubmitNil/:agentCode/:month/:year/:agentName/:monYear/:companyCode/:companyName',
			data: {
				title: 'MSA Add'
			},
			views: {
				"content@app": {
					controller: 'mdaCtrlAdd',
					templateUrl: 'views/finance/controlscreen/mdaaccounting/mdaaccountingSubmitNil',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/mdaaccounting/mdaaccounting.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.disbursementaccounting.mdaView', {
			url: '/controlscreen/mdaView/:agentCode/:month/:year/:companyCode/:companyName/:submitStatus/:status',
			data: {
				title: 'MSA Report'
			},
			views: {
				"content@app": {
					controller: 'mdaCtrlView',
					templateUrl: 'views/finance/controlscreen/mdaaccounting/mdaaccountingview',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/mdaaccounting/mdaaccounting.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.disbursementaccounting.mdaEdit', {
			url: '/controlscreen/mdaEdit/:agentCode/:month/:year/:companyCode/:companyName/:submitStatus',
			data: {
				title: 'MSA Edit'
			},
			views: {
				"content@app": {
					controller: 'mdaCtrlEdit',
					templateUrl: 'views/finance/controlscreen/mdaaccounting/mdaaccountingedit',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/mdaaccounting/mdaaccounting.js']);
						}]
					}
				}
			}
		})

		// ADDED BY SUGAND FOR OTHER COST AND FCM

		.state('app.finance.transaction.disbursementaccounting.mdaOtherCostApprov', {
			url: '/controlscreen/mdaOtherCostApprov/:agentCode/:month/:year/:companyCode/:companyName/:submitStatus/:status/:approveClaimId',
			data: {
				title: ''
			},
			views: {
				"content@app": {
					controller: 'mdaCtrlView',
					templateUrl: 'views/finance/controlscreen/mdaaccounting/mdaapproveothercost',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/mdaaccounting/mdaaccounting.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.disbursementaccounting.mdaFreightCollectionApprov', {
			url: '/controlscreen/mdaFreightCollectionApprov/:agentCode/:month/:year/:companyCode/:companyName/:submitStatus/:status/:weekNo',
			data: {
				title: ''
			},
			views: {
				"content@app": {
					controller: 'mdaCtrlView',
					templateUrl: 'views/finance/controlscreen/mdaaccounting/mdaapprovefreightcollection',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/mdaaccounting/mdaaccounting.js'])
						}]
					}
				}
			}
		})

		// END

		// ADDED FOR OTHER CREDITS

		.state('app.finance.transaction.disbursementaccounting.mdaOtherCreditsApprov', {
			url: '/controlscreen/mdaOtherCreditsApprov/:agentCode/:month/:year/:companyCode/:companyName/:submitStatus/:status/:selectedIndex/:weekNoForOtherCredits/:tcAmount/:bcAmount/:exchangeRate',
			data: {
				title: ''
			},
			views: {
				"content@app": {
					controller: 'otherCreditsCtrl',
					templateUrl: 'views/finance/controlscreen/mdaaccounting/mdaapproveothercredits',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/mdaaccounting/mdaaccounting.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.disbursementaccounting.mdaOtherCreditsNewApprov', {
			url: '/controlscreen/mdaOtherCreditsNewApprov/:agentCode/:month/:year/:companyCode/:companyName/:submitStatus/:status/:selectedIndex/:weekNoForOtherCredits',
			data: {
				title: ''
			},
			views: {
				"content@app": {
					controller: 'mdaCtrlView',
					templateUrl: 'views/finance/controlscreen/mdaaccounting/mdaapproveothercreditsnew',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/mdaaccounting/mdaaccounting.js'])
						}]
					}
				}
			}
		})

		// END

		.state('app.finance.transaction.disbursementaccounting.mdaProAllo', {
			url: '/controlscreen/mdaProAllo',
			data: {
				title: ''
			},
			views: {
				"content@app": {
					controller: 'mdaProvAllocation',
					templateUrl: 'views/finance/controlscreen/mdaaccounting/mdaaccountingProAllocation',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/accountpayables/disbursementAccountingCtrl.js'])
						}]
					}
				}
			}
		})

		// Reconciliation
		.state('app.finance.controlscreen.reconciliationList', {
			url: '/controlscreen/reconciliationList',
			params: {
				accountCode: null,
				voyage: null,
				port: null,
				daExchangeRate: null,
				daTCAmt: null,
				daBCAmt: null,
				vpaExchangeRate: null,
				vpaTCAmt: null,
				vpaBCAmt: null,
				remarks: null
			},
			data: {
				title: 'Reconciliation List'
			},
			views: {
				"content@app": {
					controller: 'reconciliationListCtrl',
					templateUrl: 'views/finance/controlscreen/reconciliation/reconciliationList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/reconciliation/reconciliationCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.controlscreen.reconciliationEdit', {
			url: '/controlscreen/reconciliationEdit',
			data: {
				title: 'Reconciliation Edit'
			},
			views: {
				"content@app": {
					controller: 'reconciliationEditCtrl',
					templateUrl: 'views/finance/controlscreen/reconciliation/reconciliationAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/reconciliation/reconciliationCtrl.js']);
						}]
					}
				}
			}
		})
		// added for proviosnal accounting

		/*
		 * .state('app.finance.controlscreen.provisionalAllocation', { url :
		 * '/controlscreen/provisionalAccounts', data : { title : 'Provisional
		 * Allocation List' }, views : { "content@app" : { controller :
		 * 'provisionalAccountCtrl', templateUrl :
		 * 'views/finance/controlscreen/provisionalAllocation/provisionalAccList',
		 * resolve : { deps : [ '$ocLazyLoad', function($ocLazyLoad) { return
		 * $ocLazyLoad.load([
		 * 'js/app/finance/controlscreen/provisionalAccounts/provisionalAccountCtrl.js'
		 * ]); } ] } } } })
		 */
		.state('app.finance.controlscreen.provisionalAllocation', {
			url: '/controlscreen/provisionalAccounts',
			data: {
				title: 'Disbursement Agent List'
			},
			views: {
				"content@app": {
					controller: 'provisionalAccountCtrl',
					templateUrl: 'views/finance/controlscreen/provisionalAllocation/disbursementAgentList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/provisionalAccounts/provisionalAccountCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.controlscreen.provisionalAllocationMontly', {
			url: '/controlscreen/provisionalAccounts/monthly/:agent',
			data: {
				title: 'Disbursement Monthly List'
			},
			views: {
				"content@app": {
					controller: 'provisionalAccountMonthlyCtrl',
					templateUrl: 'views/finance/controlscreen/provisionalAllocation/disbursementMonthlyProvisionalList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/provisionalAccounts/provisionalAccountCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.provisionalAllocationVoyage', {
			url: '/controlscreen/provisionalAccounts/voyagewise/:agent/:month',
			data: {
				title: 'Disbursement Monthly Voyge List'
			},
			views: {
				"content@app": {
					controller: 'provisionalAccountMonthlyVoyageCtrl',
					templateUrl: 'views/finance/controlscreen/provisionalAllocation/disbursementMonthlyProvisionalVoyageList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/provisionalAccounts/provisionalAccountCtrl.js']);
						}]
					}
				}
			}
		})

		/*
		 * .state('app.finance.controlscreen.provisionalAllocationAdd', { url :
		 * '/controlscreen/provisionalAccountsAdd', data : { title : 'Provisional
		 * Allocation Add' }, views : { "content@app" : { controller :
		 * 'provisionalAccountAddCtrl', templateUrl :
		 * 'views/finance/controlscreen/provisionalAllocation/provisionalAccAdd',
		 * resolve : { deps : [ '$ocLazyLoad', function($ocLazyLoad) { return
		 * $ocLazyLoad.load([
		 * 'js/app/finance/controlscreen/provisionalAccounts/provisionalAccountCtrl.js'
		 * ]); } ] } } } })
		 */

		.state('app.finance.controlscreen.provisionalAllocationAdd', {
			url: '/controlscreen/provisionalAccountsAdd',
			data: {
				title: 'Disbursement Allocation Add'
			},
			views: {
				"content@app": {
					controller: 'provisionalAccountAddCtrl',
					templateUrl: 'views/finance/controlscreen/provisionalAllocation/provisionalAccAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/provisionalAccounts/provisionalAccountCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.provisionalAllocationView', {
			url: '/controlscreen/provisionalAccountsView/:disbursementNo',
			data: {
				title: 'Provisional Allocation View'
			},
			views: {
				"content@app": {
					controller: 'provisionalAccountViewCtrl',
					templateUrl: 'views/finance/controlscreen/provisionalAllocation/provisionalAccView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/provisionalAccounts/provisionalAccountCtrl.js']);
						}]
					}
				}
			}
		})
		// code added for Disbursement invoice allocation
		.state('app.finance.controlscreen.disbursementInvoice', {
			url: '/controlscreen/voyageProvisonalAllocation',
			data: {
				title: 'Voyage Provisional Allocation'
			},
			views: {
				"content@app": {
					controller: 'disbursementInvoiceCtrl',
					templateUrl: 'views/finance/controlscreen/estimates/disbursementInvoiceList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/estimates/disbursementInvoiceCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.controlscreen.disbursementInvoiceAdd', {
			url: '/controlscreen/voyageProvisonalAllocationAdd',
			data: {
				title: 'Voyage Provisional Allocation'
			},
			views: {
				"content@app": {
					controller: 'disbursementInvoiceAddCtrl',
					templateUrl: 'views/finance/controlscreen/estimates/disbursementInvoiceAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/estimates/disbursementInvoiceCtrl.js']);
						}]
					}
				}
			}
		})    // code added for Disbursement invoice allocation
		.state('app.finance.controlscreen.disbursementInvoiceList', {
			url: '/controlscreen/voyageProvisonalUnAllocation',
			data: {
				title: 'Voyage Provisional Allocation'
			},
			views: {
				"content@app": {
					controller: 'disbursementInvoiceVoyageUnallocatedCtrl',
					templateUrl: 'views/finance/controlscreen/estimates/disbursementInvoiceUnallocateVoyageList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/estimates/disbursementInvoiceCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.controlscreen.disbursementInvoiceView', {
			url: '/controlscreen/voyageProvisonalAllocationView/:disbursementNo',
			data: {
				title: 'Voyage Provisional Allocation'
			},
			views: {
				"content@app": {
					controller: 'disbursementInvoiceViewCtrl',
					templateUrl: 'views/finance/controlscreen/estimates/disbursementInvoiceView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/estimates/disbursementInvoiceCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.controlscreen.disbursementInvoiceEdit', {
			url: '/controlscreen/voyageProvisonalAllocationEdit/:disbursementNo',
			data: {
				title: 'Voyage Provisional Allocation'
			},
			views: {
				"content@app": {
					controller: 'disbursementInvoiceEditCtrl',
					templateUrl: 'views/finance/controlscreen/estimates/disbursementInvoiceEdit',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/estimates/disbursementInvoiceCtrl.js']);
						}]
					}
				}
			}
		})

		/*
		 * TDS Nature
		 */
		.state('app.finance.tax.tds', {
			abstract: true,
			data: {
				title: 'TDS'
			}
		})

		.state('app.finance.tax.tds.tdsnature', {
			abstract: true,
			data: {
				title: 'TDS Nature'
			}
		}).state('app.finance.tax.tds.vendornature', {
			abstract: true,
			data: {
				title: 'Vendor Nature'
			}
		}).state('app.finance.tax.tds.tdstax', {
			abstract: true,
			data: {
				title: 'TDS Tax'
			}
		}).state('app.finance.tax.tds.tdsnature.list', {
			url: '/tds/tdsnature/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'tdsNatureListCtrl',
					templateUrl: 'views/finance/tax/tds/TdsNatureList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/tax/tds/tdsNatureCtrl.js']);
						}]
					}
				}
			}

		})

		.state('app.finance.tax.tds.tdsnature.add', {
			url: '/tds/tdsnature/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'tdsNatureAddCtrl',
					templateUrl: 'views/finance/tax/tds/TdsNatureAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/tax/tds/tdsNatureCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.tax.tds.tdsnature.edit', {
			url: '/tds/tdsnature/edit/:natureCode',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'tdsNatureEditCtrl',
					templateUrl: 'views/finance/tax/tds/TdsNatureAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/tax/tds/tdsNatureCtrl.js']);
						}]
					}
				}
			}
		})
		/*
		 * venodr nature
		 */
		.state('app.finance.tax.tds.vendornature.list', {
			url: '/tds/vendornature/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'vendorNatureListCtrl',
					templateUrl: 'views/finance/tax/tds/VendorNatureList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/tax/tds/vendorNatureCtrl.js']);
						}]
					}
				}
			}

		})

		.state('app.finance.tax.tds.vendornature.add', {
			url: '/tds/vendornature/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'vendorNatureAddCtrl',
					templateUrl: 'views/finance/tax/tds/VendorNatureAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/tax/tds/vendorNatureCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.tax.tds.vendornature.edit', {
			url: '/tds/vendornature/edit/:natureCode',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'vendorNatureEditCtrl',
					templateUrl: 'views/finance/tax/tds/VendorNatureAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/tax/tds/vendorNatureCtrl.js']);
						}]
					}
				}
			}
		})
		/*
		 * Tds Tax
		 */
		.state('app.finance.tax.tds.tdstax.list', {
			url: '/tds/tdstax/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'tdsTaxListCtrl',
					templateUrl: 'views/finance/tax/tds/TdsTaxList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/tax/tds/tdsTaxCtrl.js']);
						}]
					}
				}
			}

		})

		.state('app.finance.tax.tds.tdstax.add', {
			url: '/tds/tdstax/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'tdsTaxAddCtrl',
					templateUrl: 'views/finance/tax/tds/TdsTaxAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/tax/tds/tdsTaxCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.tax.tds.tdstax.edit', {
			url: '/tds/tdstax/edit/:natureCode',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'tdsTaxEditCtrl',
					templateUrl: 'views/finance/tax/tds/TdsTaxAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/tax/tds/tdsTaxCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.tax.vesselreturn', {
			abstract: true,
			data: {
				title: 'Vessel Return'
			}
		}).state('app.finance.tax.vesselreturn.freighttax', {
			abstract: true,
			data: {
				title: 'Freight Tax'
			}
		})
		/*
		 * Freight Tax
		 */
		.state('app.finance.tax.vesselreturn.freighttax.list', {
			url: '/tax/freighttax/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'freightTaxListCtrl',
					templateUrl: 'views/finance/tax/vesselreturn/FreightTaxList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/tax/vesselreturn/freightTaxCtrl.js']);
						}]
					}
				}
			}

		})

		.state('app.finance.tax.vesselreturn.freighttax.add', {
			url: '/tax/freighttax/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'freightTaxAddCtrl',
					templateUrl: 'views/finance/tax/vesselreturn/FreightTaxAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/tax/vesselreturn/freightTaxCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.tax.vesselreturn.freighttax.edit', {
			url: '/tax/freighttax/edit/:freightTaxCode',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'freightTaxEditCtrl',
					templateUrl: 'views/finance/tax/vesselreturn/FreightTaxAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/tax/vesselreturn/freightTaxCtrl.js']);
						}]
					}
				}
			}
		})

		/*
		 * Tax Payment
		 */
		.state('app.finance.tax.taxpayment', {
			abstract: true,
			data: {
				title: 'Tax Payment'
			}
		}).state('app.finance.tax.taxpayment.list', {
			url: '/tax/taxpayment/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'taxPaymentListCtrl',
					templateUrl: 'views/finance/tax/TaxPaymentList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/tax/taxPaymentCtrl.js']);
						}]
					}
				}
			}

		})

		.state('app.finance.tax.taxpayment.add', {
			url: '/tax/taxpayment/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'taxPaymentAddCtrl',
					templateUrl: 'views/finance/tax/TaxPaymentList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/tax/taxPaymentCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.tax.taxpayment.edit', {
			url: '/tax/taxpayment/edit/:taxPaymentCode',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'taxPaymentEditCtrl',
					templateUrl: 'views/finance/tax/TaxPaymentList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/tax/taxPaymentCtrl.js']);
						}]
					}
				}
			}
		})

		/*
		 * chartofaccounts
		 */
		.state('app.finance.controlscreen.chartofaccounts', {
			url: '/controlscreen/chartofaccounts/chartOfAccounts',
			data: {
				title: 'Chart Of Accounts'
			},
			views: {
				"content@app": {
					controller: 'ChartOfAccountsTreeCtrl',
					templateUrl: 'views/finance/controlscreen/chartofaccounts/chartOfAccounts',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/chartofaccounts/chartOfAccountsCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.presentation', {
			abstract: true,
			data: {
				title: 'Cheque Presentation'
			}
		}).state('app.finance.transaction.presentation.list', {
			url: '/transaction/presentation/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'presentationCtrl',
					templateUrl: 'views/finance/transaction/chqPresentation',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/chqPresentationCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.presentation.add', {
			url: '/transaction/presentation/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'presentationAddCtrl',
					templateUrl: 'views/finance/transaction/chqPresentationForm',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/chqPresentationCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.presentation.view', {
			url: '/transaction/presentation/view/:prCode',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'presentationCtrlview',
					templateUrl: 'views/finance/transaction/print/chqPresentationView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/chqPresentationCtrl.js'])
						}]
					}
				}
			}


		}).state('app.finance.transaction.realisation', {
			abstract: true,
			data: {
				title: 'Cheque Realisation'
			}
		}).state('app.finance.transaction.realisation.list', {
			url: '/transaction/realisation/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'realisationCtrl',
					templateUrl: 'views/finance/transaction/chqRealisation',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/chqRealisationCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.realisation.add', {
			url: '/transaction/realisation/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'realisationAddCtrl',
					templateUrl: 'views/finance/transaction/chqRealisationForm',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/chqRealisationCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.invoiceConsolidation', {
			url: '/invoice/invoiceConsolidation',
			data: {
				title: 'Invoice Consolidation'
			},
			views: {
				"content@app": {
					controller: 'invoiceConsolidationCtrl',
					templateUrl: 'views/finance/invoice/invoiceConsolidation',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/invoiceConsolidationCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.invoiceConsolidation-list', {
			url: '/invoice/invoiceConsolidation/list',
			data: {
				title: 'Invoice Consolidation List'
			},
			views: {
				"content@app": {
					controller: 'invoiceConsolidationListCtrl',
					templateUrl: 'views/finance/invoice/invoiceConsolidationList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/invoiceConsolidationCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.invoiceConsolidation-view', {
			url: '/invoice/invoiceConsolidation/view',
			data: {
				title: 'Invoice Consolidation View'
			},
			views: {
				"content@app": {
					controller: 'invoiceConsolidationViewCtrl',
					templateUrl: 'views/finance/invoice/invoiceConsolidationView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/invoiceConsolidationCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.splitInvoice', {
			url: '/invoice/splitInvoice',
			data: {
				title: 'Split Invoice'
			},
			views: {
				"content@app": {
					controller: 'splitInvoiceCtrl',
					templateUrl: 'views/finance/invoice/splitInvoice',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/splitInvoiceCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.closingaccounts', {
			url: '/controlscreen/closingAccount/List',
			data: {
				title: 'Closing Accounts'
			},
			views: {
				"content@app": {
					controller: 'closingAccountCtrl',
					templateUrl: 'views/finance/controlscreen/closingaccounts/closingaccountslist',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/closingaccounts/closingAccountsList.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.closingaccounts.add', {
			url: '/controlscreen/closingAccount/add',
			data: {
				title: ' Closing Accounts'
			},
			views: {
				"content@app": {
					controller: 'closingAccountCntrlAdd',
					templateUrl: 'views/finance/controlscreen/closingaccounts/closingaccountsadd',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/closingaccounts/closingAccountsList.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.accountingyearcloseadd', {
			url: '/controlscreen/accountingyearclose/add',
			data: {
				title: 'Accounting Period Close'
			},
			views: {
				"content@app": {
					controller: 'accountingyearcloseCtrl',
					templateUrl: 'views/finance/controlscreen/accountingyearclose/accountingyearcloseadd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/accountingyearclose/accountingyearclose.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.deadfreight', {
			url: '/invoice/deadfreight/add',
			data: {
				title: 'Dead Freight Add'
			},
			views: {
				"content@app": {
					controller: 'deadFreightAddCtrl',
					templateUrl: 'views/finance/invoice/deadfreight/deadfreightadd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/deadfreight/deadFreightAddCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.PHCInvoice', {
			url: '/invoice/phcinvoice/list',
			data: {
				title: 'phc invoice'
			},
			views: {
				"content@app": {
					controller: 'phcinvoiceCtrl',
					templateUrl: 'views/finance/invoice/phcinvoice/phcinvoicelist',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/phcinvoice/phcinvoicectrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.PHCInvoice.add', {
			url: '/invoice/phcinvoice/add',
			data: {
				title: 'phc invoice Add'
			},
			views: {
				"content@app": {
					controller: 'phcinvoiceCtrlAdd',
					templateUrl: 'views/finance/invoice/phcinvoice/phcinvoiceadd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/phcinvoice/phcinvoicectrl.js'])
						}]
					}
				}
			}

		}).state('app.finance.invoice.PHCInvoicenew.search', {
			url: '/invoice/phcinvoicenew/search',
			data: {
				title: 'phc invoice'
			},
			views: {
				"content@app": {
					controller: 'phcInvoiceSearchCtrl',
					templateUrl: 'views/finance/invoice/phcinvoice/phcInvoiceNewSearch',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/phcinvoice/phcinvoicenewctrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.invoice.PHCInvoicenew.pendingList', {
			url: '/invoice/phcinvoicenew/pendingList',
			params: {
				voyage: null,
				pol: null,
				pod: null,
				blNo: null,
				customerCode: null,
				payer: null

			},
			data: {
				title: 'phc invoice'
			},
			views: {
				"content@app": {
					controller: 'pendingPhcCtrl',
					templateUrl: 'views/finance/invoice/phcinvoice/phcInvoicePendingList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/phcinvoice/phcinvoicenewctrl.js'])
						}]
					}
				}
			}
		})

		//Safeen PHC Invoice
		.state('app.finance.invoice.safeenPHCInvoice', {
			abstract: true,
			data: {
				title: 'Safeen PHC Invoice'
			}
		})
		.state('app.finance.invoice.safeenPHCInvoice.list', {
			url: '/invoice/safeenphcinvoice/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'safeenphcInvoiceSearchCtrl',
					templateUrl: 'views/finance/invoice/safeenphcinvoice/safeenphcInvoiceSearch',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/safeenphcinvoice/safeenphcinvoicectrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.invoice.safeenPHCInvoice.pendingList', {
			url: '/pendingList',
			params: {
				voyage: null,
				pol: null,
				pod: null,
				blNo: null,
				customerCode: null,
				payer: null

			},
			data: {
				title: 'Pending Invoice'
			},
			views: {
				"content@app": {
					controller: 'safeenpendingPhcCtrl',
					templateUrl: 'views/finance/invoice/safeenphcinvoice/safeenphcInvoicePendingList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/safeenphcinvoice/safeenphcinvoicectrl.js'])
						}]
					}
				}
			}
		})
		.state('app.finance.invoice.safeenPHCInvoice.add', {
			url: '/invoice/safeenphcinvoice/confirm/:blNo/:flag/:bookdtl/:slNo/:pr/:sp/:qn',
			data: {
				title: 'Safeen PHC Invoice Add'
			},
			views: {
				"content@app": {
					controller: 'safeenphcinvoiceCtrlAdd',
					templateUrl: 'views/finance/invoice/safeenphcinvoice/safeenphcinvoiceadd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/safeenphcinvoice/safeenphcinvoicectrl.js'])
						}]
					}
				}
			}

		})
		.state('app.finance.invoice.safeenPHCInvoice.view', {
			url: '/invoice/safeenphcinvoice/view/:safeenphcinvoiceNo',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'safeenphcInvoiceViewCtrl',
					templateUrl: 'views/finance/invoice/safeenphcinvoice/safeenphcInvoiceView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/safeenphcinvoice/safeenphcinvoicectrl.js'])
						}]
					}
				}
			}
		})

		// PHC Invoice abbas
		.state('app.finance.invoice.PHCInvoicenew.list', {
			url: '/invoice/phcinvoicenew/list',
			data: {
				title: 'phc invoice'
			},
			views: {
				"content@app": {
					controller: 'phcinvoiceCtrl',
					templateUrl: 'views/finance/invoice/phcinvoice/phcinvoicenewlist',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/phcinvoice/phcinvoicenewctrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.PHCInvoicenew.add', {
			url: '/invoice/phcinvoicenew/add',
			data: {
				title: 'phc invoice Add'
			},
			views: {
				"content@app": {
					controller: 'phcinvoiceCtrlAdd',
					templateUrl: 'views/finance/invoice/phcinvoice/phcinvoicenewadd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/phcinvoice/phcinvoicenewctrl.js'])
						}]
					}
				}
			}

		}).state('app.finance.invoice.PHCInvoicenew-add', {
			url: '/invoice/phcinvoicenew/confirm/:blNo/:flag/:bookdtl/:slNo/:pr/:sp/:qn',
			data: {
				title: 'phc invoice Add'
			},
			views: {
				"content@app": {
					controller: 'phcinvoiceCtrlAddNew',
					templateUrl: 'views/finance/invoice/phcinvoice/phcinvoicenewadd1',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/phcinvoice/phcinvoicenewctrl.js'])
						}]
					}
				}
			}

		}).state('app.finance.invoice.PHCInvoicenew.view', {
			url: '/invoice/PHCInvoicenew/view/:phcinvoiceNo',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'phcInvoiceViewCtrl',
					templateUrl: 'views/finance/invoice/phcinvoice/phcInvoiceNewView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/phcinvoice/phcinvoicenewctrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.invoice.PHCInvoicenew.tempview', {
			url: '/invoice/PHCInvoicenewtemp/tempview/:phcinvoiceNo',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'phcInvoicetempViewCtrl',
					templateUrl: 'views/finance/invoice/phcinvoice/phcInvoiceNewView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/phcinvoice/phcinvoicenewctrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.invoice.PHCInvoicenew.view1', {
			url: '/invoice/PHCInvoicenew/view1/:phcinvoiceNo1',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'phcInvoiceViewCtrl',
					templateUrl: 'views/finance/invoice/phcinvoice/phcInvoiceNewView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/phcinvoice/phcinvoicenewctrl.js'])
						}]
					}
				}
			}
		})

		// Groupgroup
		.state('app.finance.controlscreen.creditgroup', {
			abstract: true,
			data: {
				title: 'Credit Group'
			}
		}).state('app.finance.controlscreen.creditgroup.list', {
			url: '/creditgroup/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'creditgroupListCtrl',
					templateUrl: 'views/finance/controlscreen/creditgroup/creditgroupList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/creditgroup/creditgroupListCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.controlscreen.creditgroup.add', {
			url: '/creditgroup/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'creditgroupAddCtrl',
					templateUrl: 'views/finance/controlscreen/creditgroup/creditGroupAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/creditgroup/creditgroupAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.controlscreen.creditgroup.edit', {
			url: '/creditgroup/edit/:groupId',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'creditgroupEditCtrl',
					templateUrl: 'views/finance/controlscreen/creditgroup/creditGroupAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/creditgroup/creditgroupAddCtrl.js']);
						}]
					}
				}
			}
		})

		// safeen payer master
		.state('app.finance.controlscreen.safeenpayer', {
			url: '/controlscreen/Agentpayer',
			data: {
				title: 'Safeen Payer View'
			},
			views: {
				"content@app": {
					controller: 'safeenpayerMasterCtrl',
					templateUrl: 'views/finance/controlscreen/payer/safeenpayerList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/payer/safeenpayerMasterAddCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.safeenpayer-add', {
			url: '/controlscreen/payer/Agentadd',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'safeenPayerMasterAddCtrl',
					templateUrl: 'views/finance/controlscreen/payer/safeenpayerMasterAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/payer/safeenpayerMasterAddCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.safeenpayer-view', {
			url: '/controlscreen/payer/Agentview',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'safeenPayerMasterViewCtrl',
					templateUrl: 'views/finance/controlscreen/payer/safeenpayerMasterViewPage',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/payer/safeenpayerMasterAddCtrl.js']);
						}]
					}
				}
			}
		})

		// payer master
		.state('app.finance.controlscreen.payer', {
			url: '/controlscreen/payer',
			data: {
				title: 'Payer View'
			},
			views: {
				"content@app": {
					controller: 'payerMasterCtrl',
					templateUrl: 'views/finance/controlscreen/payer/payerList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/payer/payerMasterCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.payer-add', {
			url: '/controlscreen/payer/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'PayerMasterAddCtrl',
					templateUrl: 'views/finance/controlscreen/payer/payerMasterAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/payer/payerMasterAddCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.payer-add-finance', {
			url: '/controlscreen/payer/addFinance',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'PayerMasterAddCtrl',
					templateUrl: 'views/finance/controlscreen/payer/payerMasterAddFinance',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/payer/payerMasterAddCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.payer-view', {
			url: '/controlscreen/payer/view',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'PayerMasterViewCtrl',
					templateUrl: 'views/finance/controlscreen/payer/payerMasterViewPage',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/payer/payerMasterViewCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.payer-viewactive', {
			url: '/controlscreen/payer/viewactive',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'PayerMasterAddCtrl',
					templateUrl: 'views/finance/controlscreen/payer/payeractiveedit',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/payer/payerMasterAddCtrl.js']);
						}]
					}
				}
			}
		})

		// payer master - credit control team update
		.state('app.finance.controlscreen.payerCredCont', {
			url: '/controlscreen/payerCreditControlUpdate',
			data: {
				title: 'Payer - Credit Control Team Update'
			},
			views: {
				"content@app": {
					controller: 'payerMasterCCCtrl',
					templateUrl: 'views/finance/controlscreen/payerCC/payerListCC',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/payerCC/payerMasterCCCtrl.js']);
						}]
					}
				}
			}
		})
		.state('app.finance.controlscreen.payerCredCont-Edit', {
			url: '/controlscreen/payerCreditControlUpdate/Edit',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'PayerMasterCCEditCtrl',
					templateUrl: 'views/finance/controlscreen/payerCC/payerMasterCCEdit',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/payerCC/payerMasterCCEditCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.reports.receivable.accountSettledInvoices', {
			url: '/reports/receivable/accountSettledInvoices',
			data: {
				title: 'Account Receivables - Settled Invoice List'
			},
			views: {
				"content@app": {
					controller: 'accountSettledInvoicesCtrl',
					templateUrl: 'views/finance/reports/accountSettledInvoices',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/accountSettledInvoices.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.reports.payable.accountSettledInvoicePayable', {
			url: '/reports/payable/accountSettledInvoices',
			data: {
				title: 'Account Payable - Settled Invoice List'
			},
			views: {
				"content@app": {
					controller: 'accountPayableSettledInvoicesCtrl',
					templateUrl: 'views/finance/reports/accountPayableSettledInvoices',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/accountPayableSettledInvoices.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.reports.income.revecompletClosuresearch', {
			url: '/reports/income/revecompletClosuresearch',
			data: {
				title: 'Revenue Completion & Closure'
			},
			views: {
				"content@app": {
					controller: 'revecompletClosureSearchCtrl',
					templateUrl: 'views/finance/reports/Income/revenueCompletionClosureSearch',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/income/revecompletClosureCtrl.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.reports.income.revecompletClosureadd', {
			url: '/reports/income/revecompletClosure/add',
			data: {
				title: 'Revenue Completion & Closure'
			},
			views: {
				"content@app": {
					controller: 'revecompletClosureAddCtrl',
					templateUrl: 'views/finance/reports/Income/revenueCompletionClosureAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/income/revecompletClosureCtrl.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.reports.income.revecompletClosureview', {
			url: '/reports/income/revecompletClosure/view',
			data: {
				title: 'Revenue Completion & Closure'
			},
			views: {
				"content@app": {
					controller: 'revecompletClosureAddCtrl',
					templateUrl: 'views/finance/reports/Income/revenueCompletionClosureView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/income/revecompletClosureCtrl.js'])
						}]

					}
				}
			}
		})

		// Inventory
		.state('app.finance.reports.inventory', {
			abstract: true,
			data: {
				title: 'Inventory'
			}
		}).state('app.finance.reports.inventory.list', {
			url: '/inventry/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'inventoryCtrl',
					templateUrl: 'views/finance/reports/schedule/inventory/inventorySearch',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/schedule/inventry/inventoryCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.purchasecreditNotelist', {
			abstract: true,
			data: {
				title: 'Purchase Credit Note'
			}
		})

		.state('app.finance.transaction.purchasecreditNotelist.list', {
			url: '/transaction/purchasecreditNotelist/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'purchaseCreditNoteCtrl',
					templateUrl: 'views/finance/transaction/purchasecreditNoteListPage',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {

							return $ocLazyLoad.load(['js/app/finance/transaction/purchaseCreditNoteCtrl.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.transaction.purchasecreditNotelist.add', {
			url: '/transaction/purchasecreditNotelist/add/:companyCode',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'purchaseCreditNoteCtrlAdd',
					templateUrl: 'views/finance/transaction/purchaseCreditNoteForm',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {

							return $ocLazyLoad.load(['js/app/finance/transaction/purchaseCreditNoteCtrl.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.transaction.purchasecreditNotelist.view', {
			url: '/transaction/purchasecreditNotelist/view',
			data: {
				title: 'Purchase Credit Note View'
			},
			views: {
				"content@app": {
					controller: 'purchasecreditNoteCtrlView',
					templateUrl: 'views/finance/transaction/purchasecreditNoteView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {

							return $ocLazyLoad.load(['js/app/finance/transaction/purchaseCreditNoteCtrl.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.transaction.purchasecreditNotelist.edit', {
			url: '/transaction/purchasecreditNotelist/edit',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'purchaseCreditNoteCtrlAdd',
					templateUrl: 'views/finance/transaction/purchaseCreditNoteForm',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {

							return $ocLazyLoad.load(['js/app/finance/transaction/purchaseCreditNoteCtrl.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.controlscreen.tariff.agencytariffdetail', {
			url: '/controlscreen/tariff/agencytariffdetail',
			data: {
				title: 'Agency Tariff Detail'
			},
			views: {
				"content@app": {
					controller: 'agencyTariffDetailCtrl',
					templateUrl: 'views/finance/controlscreen/tariff/agencyTariffDetail',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/tariff/agencyTariffDetail.js']);
						}]
					}
				}
			}
		}).state('app.finance.controlscreen.tariff.agencytariffdetail.view', {
			url: '/controlscreen/tariff/agencytariffdetailview/:agencyTariffCode',
			data: {
				title: 'Agency Tariff Detail'
			},
			views: {
				"content@app": {
					controller: 'agencyTariffDetailViewCtrl',
					templateUrl: 'views/finance/controlscreen/tariff/agencyTariffAmountView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/tariff/agencyTariffDetail.js']);
						}]
					}
				}
			}
		}).state('app.finance.controlscreen.tariff.agencytariffdetail.view1', {
			url: '/controlscreen/tariff/agencytariffbreakupCalc/:agencyTariffCode',
			data: {
				title: 'Agency Tariff Break Up'
			},
			views: {
				"content@app": {
					controller: 'agencyTariffBreakUpCtrl',
					templateUrl: 'views/finance/controlscreen/tariff/agencyTariffSpclAmount',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/tariff/agencyTariffDetail.js']);
						}]
					}
				}
			}
		}).state('app.finance.controlscreen.tariff.agencyCommission', {
			url: '/controlscreen/tariff/agencyCommission',
			data: {
				title: 'Agency Tariff Commission'
			},
			views: {
				"content@app": {
					controller: 'agencyTariffCommissionCtrl',
					templateUrl: 'views/finance/controlscreen/tariff/agencyTariffCommission',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/tariff/agencyTariffDetail.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.pendingBL', {
			url: '/transaction/pendingBL/list',
			data: {
				title: 'Pending BL'
			},
			views: {
				"content@app": {
					controller: 'pendingBLCtrl',
					templateUrl: 'views/finance/transaction/pendingBLListPage',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {

							return $ocLazyLoad.load(['js/app/finance/transaction/pendingBLCtrl.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.transaction.pendingBLView', {
			url: '/finance/transaction/pendingBL/View',
			data: {
				title: 'Pending BL'
			},
			params: {
				vessel: null,
				voyage: null,
				pol: null,
				pod: null,
				slot: null,
				company: null,
				fromDate: null,
				toDate: null
			},
			views: {
				"content@app": {
					controller: 'pendingBlViewctrl',
					templateUrl: 'views/finance/transaction/pendingBLView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/pendingBlViewctrl.js']);
						}]
					}
				}
			}
		})


		.state('app.finance.transaction.pendingBLViewPendindWpr', {
			url: '/finance/transaction/pendingBL/ViewPending',
			data: {
				title: 'Pending BL'
			},
			params: {
				vessel: null,
				voyage: null,
				pol: null,
				pod: null,
				slot: null,
				company: null,
				fromDate: null,
				toDate: null
			},
			views: {
				"content@app": {
					controller: 'pendingBlViewctrl',
					templateUrl: 'views/finance/transaction/pendingBLViewPendingWpr',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/pendingBlViewctrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.pendingPHCView', {
			url: '/finance/transaction/pendingBL/pendingPHC/View',
			data: {
				title: 'Pending BL'
			},
			params: {
				vessel: null,
				voyage: null,
				pol: null,
				pod: null,
				slot: null,
				company: null,
				fromDate: null,
				toDate: null
			},
			views: {
				"content@app": {
					controller: 'pendingPHCViewctrl',
					templateUrl: 'views/finance/transaction/pendingPHCView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/pendingBlViewctrl.js']);
						}]
					}
				}
			}
		})
		/**
		 * Charter Hire Statement
		 */
		.state('app.finance.reports.charterhirestatement', {
			abstract: true,
			data: {
				title: 'Charter Hire Statement'
			}
		}).state('app.finance.reports.charterhirestatement.list', {
			url: '/reports/charterHireStatement',
			data: {
				title: ''
			},
			views: {
				"content@app": {
					controller: 'CharterHireStatementCtrl',
					templateUrl: 'views/finance/reports/charterHireStatement',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/charterHireStatementCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.reports.charterhirestatement.view', {
			url: '/reports/charterHireStatement/view',
			params: {
				vesselCode: null,
				chFromDate: null,
				chToDate: null
			},
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'CharterHireStatementViewCtrl',
					templateUrl: 'views/finance/reports/charterHireStmtReport',
					// templateUrl :
					// 'views/finance/reports/charterHireStatementView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/charterHireStatementCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.reports.charterhirestatement.viewsoa', {
			url: '/reports/charterHireStatement/viewsoa',
			params: {
				vesselCode: null,
				chFromDate: null,
				chToDate: null
			},
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'CharterHireStatementViewCtrl',
					templateUrl: 'views/finance/reports/charterHireSOA',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/charterHireStatementCtrl.js']);
						}]
					}
				}
			}
		})

		/*
		 * .state('app.finance.transaction.accountpayables.monthlydisbursement', {
		 * abstract : true, data : { title : 'Monthly Disbursement' } })
		 * .state('app.finance.transaction.accountpayables.monthlydisbursement.list', {
		 * url : '/reports/receivable/accountSettledInvoices', data : { title :
		 * 'List' }, views : { "content@app" : { controller :
		 * 'monthlyDisbursementCtrl', templateUrl :
		 * 'views/finance/transaction/accountpayables/monthlyDisbursementSearch',
		 * resolve : { deps : [ '$ocLazyLoad', function($ocLazyLoad) { return
		 * $ocLazyLoad.load([
		 * 'js/app/finance/transaction/accountpayables/monthlyDisbursementCtrl.js' ]) } ] } } } })
		 */

		.state('app.finance.transaction.jvmodula.jvtariff', {
			url: '/jvtariff/list',
			data: {
				title: 'JV Tariff'
			},
			views: {
				"content@app": {
					controller: 'jvtariffList',
					templateUrl: 'views/finance/controlscreen/jvtariff/jvtarifflist',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/jvtariff/jvtariffCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.jvmodula.jvtariffAdd', {
			url: '/jvtariff/add',
			data: {
				title: 'JV Tariff'
			},
			views: {
				"content@app": {
					controller: 'jvtariffAdd',
					templateUrl: 'views/finance/controlscreen/jvtariff/jvtariffadd',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/jvtariff/jvtariffCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.jvmodula.jvtariffView', {
			url: '/jvtariff/view/:jvTariffNo',
			data: {
				title: 'JV Tariff'
			},
			views: {
				"content@app": {
					controller: 'jvtariffView',
					templateUrl: 'views/finance/controlscreen/jvtariff/jvtariffview',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/jvtariff/jvtariffCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.jvmodula.jvtariffEdit', {
			url: '/jvtariff/edit/:jvTariffNo',
			data: {
				title: 'JV Tariff'
			},
			views: {
				"content@app": {
					controller: 'jvtariffAdd',
					templateUrl: 'views/finance/controlscreen/jvtariff/jvtariffadd',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/jvtariff/jvtariffCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.jvmodula.jvtariffcate', {
			url: '/jvtariffcategory/list',
			data: {
				title: 'JV Tariff Category'
			},
			views: {
				"content@app": {
					controller: 'jvtariffcategoryList',
					templateUrl: 'views/finance/controlscreen/jvtariff/jvtariffcategorylist',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/jvtariff/jvtariffcategoryCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.jvmodula.jvtariffcateAdd', {
			url: '/jvtariffcategory/add',
			data: {
				title: 'JV Tariff Category'
			},
			views: {
				"content@app": {
					controller: 'jvtariffcategoryAdd',
					templateUrl: 'views/finance/controlscreen/jvtariff/jvtariffcategoryadd',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/jvtariff/jvtariffcategoryCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.jvmodula.jvtariffcateView', {
			url: '/jvtariffcategory/view/:jvTariffNo',
			data: {
				title: 'JV Tariff Category'
			},
			views: {
				"content@app": {
					controller: 'jvtariffcategoryView',
					templateUrl: 'views/finance/controlscreen/jvtariff/jvtariffcategoryview',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/jvtariff/jvtariffcategoryCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.jvmodula.jvtariffcateEdit', {
			url: '/jvtariffcategory/edit/:jvTariffNo',
			data: {
				title: 'JV Tariff Category'
			},
			views: {
				"content@app": {
					controller: 'jvtariffcategoryAdd',
					templateUrl: 'views/finance/controlscreen/jvtariff/jvtariffcategoryadd',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/jvtariff/jvtariffcategoryCtrl.js']);
						}]
					}
				}
			}
		})

		/**
		 * Asset
		 */
		.state('app.finance.asset.managelocation', {
			abstract: true,
			data: {
				title: 'Manage Asset Location'
			}
		})

		.state('app.finance.asset.managelocation.list', {
			url: '/finance/asset/managelocation/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'manageLocationListCtrl',
					templateUrl: 'views/finance/asset/managelocation/manageLocationList',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/inventory/manageLocation/manageLocationCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.asset.managelocation.add', {
			url: '/finance/asset/managelocation/add',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'manageLocationAddCtrl',
					templateUrl: 'views/finance/asset/managelocation/manageLocationAdd',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/inventory/manageLocation/manageLocationAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.asset.managelocation.edit', {
			url: '/finance/asset/managelocation/edit',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'manageLocationEditCtrl',
					templateUrl: 'views/finance/asset/managelocation/manageLocationAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/inventory/manageLocation/manageLocationAddCtrl.js']);
						}]
					}
				}
			}
		})

		// asset category

		.state('app.finance.asset.assetCategory', {
			abstract: true,
			data: {
				title: 'Asset Category'
			}
		})

		.state('app.finance.asset.assetCategory.list', {
			url: '/finance/asset/assetCategory/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'assetCategoryListCtrl',
					templateUrl: 'views/finance/asset/assetCategory/assetCategoryList',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/asset/assetCategory/assetCategoryListCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.asset.assetCategory.add', {
			url: '/finance/asset/assetCategory/add',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'assetCategoryAddCtrl',
					templateUrl: 'views/finance/asset/assetCategory/assetCategoryAdd',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/asset/assetCategory/assetCategoryAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.asset.assetCategory.edit', {
			url: '/finance/asset/assetCategory/edit/:assetCategoryId',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'assetCategoryEditCtrl',
					templateUrl: 'views/finance/asset/assetCategory/assetCategoryAdd',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/asset/assetCategory/assetCategoryAddCtrl.js']);
						}]
					}
				}
			}
		})

		// Asset Valuation
		.state('app.finance.asset.assetvaluation', {
			abstract: true,
			data: {
				title: 'Asset Valuation'
			}
		})

		.state('app.finance.asset.assetvaluation.list', {
			url: '/finance/asset/assetvaluation/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'assetValuationListCtrl',
					templateUrl: 'views/finance/asset/assetvaluation/assetvaluationList',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/asset/assetvaluation/assetvaluationListCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.asset.assetvaluation.add', {
			url: '/finance/asset/assetvaluation/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'assetValuationAddCtrl',
					templateUrl: 'views/finance/asset/assetvaluation/assetvaluationAdd',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/asset/assetvaluation/assetvaluationAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.asset.assetvaluation.nextpage', {
			url: '/finance/asset/assetvaluation/assetvaluation',
			data: {
				title: 'Asset Valuation'
			},
			views: {
				"content@app": {
					controller: 'nextassetvaluationlistCtrl',
					templateUrl: 'views/finance/asset/assetvaluation/nextassetValuation',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/asset/assetvaluation/nextassetValuationAddCtrl.js']);
						}]
					}
				}
			}
		})

		// Asset Valuation Ends

		// Asset purchase

		.state('app.finance.asset.assetPurchase', {
			abstract: true,
			data: {
				title: 'Asset Purchase'
			}
		})

		.state('app.finance.asset.assetPurchase.list', {
			url: '/finance/asset/assetPurchase/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'assetPurchaseListCtrl',
					templateUrl: 'views/finance/asset/assetPurchase/assetPurchaseList',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/asset/assetPurchase/assetPurchaseCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.asset.assetPurchase.add', {
			url: '/finance/asset/assetPurchase/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'assetPurchaseAddCtrl',
					templateUrl: 'views/finance/asset/assetPurchase/assetPurchaseAdd',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/asset/assetPurchase/assetPurchaseCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.asset.assetsale', {
			abstract: true,
			data: {
				title: 'Asset Sale'
			}
		})

		.state('app.finance.asset.assetsale.list', {
			url: '/finance/asset/assetsale/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'assetSaleListCtrl',
					templateUrl: 'views/finance/asset/assetsale/assetSaleList',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/asset/assetsale/assetSaleListCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.asset.assetsale.add', {
			url: '/finance/asset/assetsale/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'assetSaleAddCtrl',
					templateUrl: 'views/finance/asset/assetsale/assetSaleAdd',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/asset/assetsale/assetSaleAddCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.asset.asset', {
			abstract: true,
			data: {
				title: 'Manage Asset'
			}
		}).state('app.finance.asset.asset.list', {
			url: '/finance/asset/asset/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'assetListCtrl',
					templateUrl: 'views/finance/asset/asset/assetList',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/asset/asset/assetListCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.asset.asset.add', {
			url: '/finance/asset/asset/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'assetAddCtrl',
					templateUrl: 'views/finance/asset/asset/assetAdd',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/asset/asset/assetAddCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.asset.asset.edit', {
			url: '/finance/asset/asset/edit',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'assetEditCtrl',
					templateUrl: 'views/finance/asset/asset/assetAdd',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/asset/asset/assetAddCtrl.js']);
						}]
					}
				}
			}
		})
		/**
		 * Inventory
		 */

		.state('app.finance.inventory.ggrn', {
			abstract: true,
			data: {
				title: 'General GRN'
			}
		})
		// General GRN

		.state('app.finance.inventory.ggrn.list', {
			url: '/finance/inventory/grn/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'ggrnListCtrl',
					templateUrl: 'views/finance/inventory/ggrn/ggrnList',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/inventory/ggrn/ggrnListCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.inventory.ggrn.add', {
			url: '/finance/inventory/ggrn/add',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'ggrnAddCtrl',
					templateUrl: 'views/finance/inventory/ggrn/ggrnAdd',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/inventory/ggrn/ggrnAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.inventory.ggrn.view', {
			url: '/finance/inventory/ggrn/view',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'ggrnAddCtrl',
					templateUrl: 'views/finance/inventory/ggrn/ggrnView',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/inventory/ggrn/ggrnAddCtrl.js']);
						}]
					}
				}
			}
		})

		/** ********** Inventory Report ************* */
		.state('app.finance.inventory.inventoryRpt', {
			abstract: true,
			data: {
				title: 'Inventory Report'
			}
		}).state('app.finance.inventory.inventoryRpt.list', {
			url: '/finance/inventory/inventoryRpt/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'inventoryRptCtrl',
					templateUrl: 'views/finance/inventory/inventoryRpt/inventoryRptList',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/inventory/inventoryRpt/inventoryRptCtrl.js']);
						}]
					}
				}
			}
		})

		/**
		 * Purchase
		 */

		.state('app.finance.purchase.purchaseOrder', {
			abstract: true,
			data: {
				title: 'Purchase Order'
			}
		}).state('app.finance.purchase.purchaseOrder.list', {
			url: '/finance/purchase/purchaseOrder/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'purchaseOrderListCtrl',
					templateUrl: 'views/finance/purchase/purchaseOrder/AssetPurchaseOrderList',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/purchase/purchaseOrder/assetPurchaseOrderListCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.purchase.purchaseOrder.add', {
			url: '/finance/purchase/purchaseOrder/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'purchaseOrderAddCtrl',
					templateUrl: 'views/finance/purchase/purchaseOrder/AssetPurchaseOrderAdd',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/purchase/purchaseOrder/assetPurchaseOrderAddCtrl.js']);
						}]
					}
				}
			}
		})

		// code for navigating JV Master

		.state('app.finance.transaction.jvaccounts.jvtype', {
			abstract: true,
			data: {
				title: 'JV Type'
			}
		})

		.state('app.finance.transaction.jvaccounts.jvtype.list', {
			url: '/transaction/jvaccounts/jvtype/list',
			data: {
				title: 'JV Type List'
			},
			views: {
				"content@app": {
					controller: 'jvtypeListctrl',
					templateUrl: 'views/finance/transaction/jvaccounts/jvTypeList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/jvaccounts/jvTypeCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.jvaccounts.jvtype.view', {
			url: '/transaction/jvaccounts/jvtype/view/:JvAccountNo',
			data: {
				title: 'JV Type View'
			},
			views: {
				"content@app": {
					controller: 'jvtypeViewctrl',
					templateUrl: 'views/finance/transaction/jvaccounts/jvTypeView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/jvaccounts/jvTypeCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.jvaccounts.jvtype.edit', {
			url: '/transaction/jvaccounts/jvtype/edit/:jvTypeCode',
			data: {
				title: 'JV Type'
			},
			views: {
				"content@app": {
					controller: 'jvtypectrlAdd',
					templateUrl: 'views/finance/transaction/jvaccounts/jvTypeAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/jvaccounts/jvTypeCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.jvaccounts.jvtype.add', {
			url: '/transaction/jvaccounts/jvtype/add',
			data: {
				title: 'Add JV Type'
			},
			views: {
				"content@app": {
					controller: 'jvtypectrlAdd',
					templateUrl: 'views/finance/transaction/jvaccounts/jvTypeAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/jvaccounts/jvTypeCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.jvaccounts.jvtypedefn', {
			abstract: true,
			data: {
				title: 'JV Type Definition'
			}
		}).state('app.finance.transaction.jvaccounts.jvtypedefn.list', {
			url: '/transaction/jvaccounts/jvtypedefn/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'jvtypeDefnListctrl',
					templateUrl: 'views/finance/transaction/jvaccounts/jvTypeDefinition/jvTypeDefinitionList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/jvaccounts/jvTypeDefinition/jvTypeDefinitionCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.jvaccounts.jvtypedefn.add', {
			url: '/transaction/jvaccounts/jvtypedefn/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'jvtypeDefnAddctrl',
					templateUrl: 'views/finance/transaction/jvaccounts/jvTypeDefinition/jvTypeDefinitionForm',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/jvaccounts/jvTypeDefinition/jvTypeDefinitionCtrl.js'])
						}]
					}
				}
			}
		}).state('app.finance.transaction.jvaccounts.jvtypedefn.edit', {
			url: '/transaction/jvaccounts/jvtypedefn/edit',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'jvtypeDefnEditctrl',
					templateUrl: 'views/finance/transaction/jvaccounts/jvTypeDefinition/jvTypeDefinitionForm',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/jvaccounts/jvTypeDefinition/jvTypeDefinitionCtrl.js'])
						}]
					}
				}
			}
		}).state('app.master.financeControl', {
			abstract: true,
			data: {
				title: 'Finance Control'
			}
		}).state('app.master.financeControl.cashandBank', {
			url: '/financeControl/cashandBank',
			data: {
				title: 'Cash and Bank'
			},
			views: {
				"content@app": {
					controller: 'cashandBankMasterCtrl',
					templateUrl: 'views/master/financeControl/cashAndBank',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/master/financeControl/cashandBankCtrl.js']);
						}]
					}

				}

			}
		}).state('app.master.financeControl.cashandBankAdd', {
			url: '/financeControl/cashandBank/Add',
			data: {
				title: 'Cash and Bank'
			},
			views: {
				"content@app": {
					controller: 'cashandBankAddCtrl',
					templateUrl: 'views/master/financeControl/cashAndBankAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/master/financeControl/cashandBankAddCtrl.js']);
						}]
					}

				}

			}
		}).state('app.master.financeControl.costCentre', {
			url: '/financeControl/costCentre',
			data: {
				title: 'Cost Center'
			},
			views: {
				"content@app": {
					controller: 'costCentreCtrl',
					templateUrl: 'views/master/financeControl/costCentre',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/master/financeControl/costCentreCtrl.js']);
						}]
					}

				}

			}
		})

		.state('app.master.financeControl.costCentre-Add', {
			url: '/financeControl/costCentre/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'costCentreAddCtrl',
					templateUrl: 'views/master/financeControl/costCentreAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/master/financeControl/costCentreAddCtrl.js']);
						}]
					}

				}

			}
		})

		.state('app.finance.transaction.jvmodula.jvreport', {
			url: '/jvreport/list',
			data: {
				title: 'JV Report'
			},
			views: {
				"content@app": {
					controller: 'jvReportCtri',
					templateUrl: 'views/finance/controlscreen/jvtariff/jvreport',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/jvtariff/jvreport.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.asset.assetaccount', {
			abstract: true,
			data: {
				title: 'Asset Accounting'
			}
		}).state('app.finance.asset.assetaccount.assetScrappinglist', {
			url: '/assetScrapping/list',
			data: {
				title: 'Scrapping of Asset'
			},
			views: {
				"content@app": {
					controller: 'assetScrappingListCtrl',
					templateUrl: 'views/finance/asset/assetScrapping/assetScrappingList',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/asset/assetScrapping/assetScrappingCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.asset.assetaccount.assetScrappingadd', {
			url: '/assetScrapping/add',
			data: {
				title: 'Scrapping of Asset'
			},
			views: {
				"content@app": {
					controller: 'assetScrappingAddCtrl',
					templateUrl: 'views/finance/asset/assetScrapping/assetScrappingAdd',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/asset/assetScrapping/assetScrappingCtrl.js']);
						}]
					}
				}
			}
		})
		// Off Invoice list
		.state('app.finance.invoice.offinvoice', {
			url: '/invoice/offinvoice',
			data: {
				title: 'Off Invoice'
			},
			views: {
				"content@app": {
					controller: 'invoiceController',
					templateUrl: 'views/finance/invoice/offInvoice/offInvoiceList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/offInvoice/offInvoiceCtrl.js']);
						}]
					}
				}
			}
		})

		// view
		.state('app.finance.invoice.offinvoiceview', {
			url: '/invoice/offInvoiceView/:invoiceNo',
			data: {
				title: 'View Off Invoice '
			},
			views: {
				"content@app": {
					controller: 'singleInvoiceViewController',
					templateUrl: 'views/finance/invoice/offInvoice/offinvoiceview',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/offInvoice/offInvoiceCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.reports.auditTrial', {
			abstract: true,
			data: {
				title: 'Audit Trial'
			}
		})

		.state('app.finance.reports.auditTrial.quotation', {
			url: '/reports/auditTrial/quotation',
			data: {
				title: 'Quotation Audit Trial'
			},
			views: {
				"content@app": {
					controller: 'quotationAuditTrialCtrl',
					templateUrl: 'views/reports/auditTrial/quotationAuditTrial',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/auditTrial/quotationAuditTrialCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.reports.auditTrial.crr', {
			url: '/reports/auditTrial/crr',
			data: {
				title: 'CRR Audit Trial'
			},
			views: {
				"content@app": {
					controller: 'crrAuditTrialCtrl',
					templateUrl: 'views/reports/auditTrial/crrAuditTrial',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/auditTrial/crrAuditTrialCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.reports.auditTrial.singleInvoice', {
			url: '/reports/auditTrial/singleInvoice',
			data: {
				title: 'Invoice Audit Trial'
			},
			views: {
				"content@app": {
					controller: 'siAuditTrialCtrl',
					templateUrl: 'views/reports/auditTrial/siAuditTrial',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/auditTrial/siAuditTrialCtrl.js']);
						}]
					}
				}
			}
		})

		// freight manifest invoice view
		// view
		.state('app.finance.invoice.viewFmsingleinvoice', {
			url: '/invoice/singleInvoiceFmView/:invoiceNo',
			data: {
				title: 'View Single Invoice '
			},
			views: {
				"content@app": {
					controller: 'singleInvoiceViewController',
					templateUrl: 'views/finance/invoice/freightManifestInvoiceView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/invoiceCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.jvmodula.jvtariffCopy', {
			url: '/jvtariff/copy/:jvTariffNo',
			data: {
				title: 'JV Tariff'
			},
			views: {
				"content@app": {
					controller: 'jvtariffCopy',
					templateUrl: 'views/finance/controlscreen/jvtariff/jvtariffcopy',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/jvtariff/jvtariffCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.controlscreen.payersuppliermapping', {
			abstract: true,
			data: {
				title: 'Payer Supplier Mapping'
			}
		}).state('app.finance.controlscreen.payersuppliermapping.list', {
			url: '/controlscreen/payersuppliermapping/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'payerSupplierMappingListCtrl',
					templateUrl: 'views/finance/controlscreen/payersuppliermapping/PayerSupplierMappingList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/payersuppliermapping/payerSupplierMappingCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.controlscreen.payersuppliermapping.add', {
			url: '/controlscreen/payersuppliermapping/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'payerSupplierMappingAddCtrl',
					templateUrl: 'views/finance/controlscreen/payersuppliermapping/PayerSupplierMappingForm',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/payersuppliermapping/payerSupplierMappingCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.controlscreen.payersuppliermappingedit', {
			url: '/controlscreen/payersuppliermapping/edit',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'payerSupplierMappingAddCtrl',
					templateUrl: 'views/finance/controlscreen/payersuppliermapping/PayerSupplierMappingForm',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/payersuppliermapping/payerSupplierMappingCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.approvals', {
			abstract: true,
			data: {
				title: 'Approvals'
			}
		}).state('app.finance.transaction.approvals.ownerexpensesList', {
			url: '/transaction/approvals/ownerexpensesList',
			data: {
				title: 'DA List'
			},
			views: {
				"content@app": {
					controller: 'ownerExpensesListCtrl',
					templateUrl: 'views/finance/approvals/ownerExpensesList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/approvals/ownerExpenses.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.approvals.ownerexpenses', {
			url: '/transaction/approvals/ownerexpenses',
			data: {
				title: 'Owner Expenses'
			},
			views: {
				"content@app": {
					controller: 'ownerExpensesCtrl',
					templateUrl: 'views/finance/approvals/ownerExpenses',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/approvals/ownerExpenses.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.approvals.ownerexpensesAdd', {
			url: '/transaction/approvals/ownerexpensesAdd',
			data: {
				title: 'Owner Expenses Allocation'
			},
			views: {
				"content@app": {
					controller: 'ownerExpensesAddCtrl',
					templateUrl: 'views/finance/approvals/ownerExpensesAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/approvals/ownerExpenses.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.approvals.interestcalculation', {
			url: '/transaction/approvals/interestcalculation',
			data: {
				title: 'Interest Calculation'
			},
			views: {
				"content@app": {
					controller: 'interestCalculationCtrl',
					templateUrl: 'views/finance/approvals/interestCalculation',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/approvals/interestCalculation.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.approvals.prepaidexpenses', {
			url: '/transaction/approvals/prepaidexpenses',
			data: {
				title: 'Prepaid Expenses'
			},
			views: {
				"content@app": {
					controller: 'prepaidExpensesCtrl',
					templateUrl: 'views/finance/approvals/prepaidExpenses',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/approvals/prepaidExpenses.js']);
						}]
					}
				}
			}
		}).state('app.finance.controlscreen.prepaidExpenseAccounting', {
			url: '/controlscreen/prepaidexpensesmapping/prepaidexpensesmapping',
			data: {
				title: 'Prepaid Expenses Mapping'
			},
			views: {
				"content@app": {
					controller: 'prepaidExpensesMappingListCtrl',
					templateUrl: 'views/finance/controlscreen/prepaidExpensesMapping/prepaidExpensesMappingList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/prepaidExpensesMapping/prepaidExpensesMapping.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.approvals.assetDepreciation', {
			url: '/transaction/approvals/assetDepreciation',
			data: {
				title: 'Asset Depreciation'
			},
			views: {
				"content@app": {
					controller: 'assetDepreciationCtrl',
					templateUrl: 'views/finance/approvals/assetDepreciation',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/approvals/assetDepreciation.js']);
						}]
					}
				}
			}
		}).state('app.finance.controlscreen.prepaidExpenseAccounting.add', {
			url: '/controlscreen/prepaidexpensesmapping/prepaidexpensesmapping/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'prepaidExpensesMappingCtrl',
					templateUrl: 'views/finance/controlscreen/prepaidExpensesMapping/prepaidExpensesMapping',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/prepaidExpensesMapping/prepaidExpensesMapping.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.stackinvoice', {
			url: '/invoice/stackinvoice/list',
			data: {
				title: 'Stack Invoice'
			},
			views: {
				"content@app": {
					controller: 'stackInvoiceCtrl',
					templateUrl: 'views/finance/invoice/stackinvoice/stackinvoice',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/stackInvoice.js'])
						}]
					}
				}
			}
		}).state('app.finance.reports.customeranalysis', {
			url: '/reports/customeranalysis/search',
			data: {
				title: 'Customer Analysis'
			},
			views: {
				"content@app": {
					controller: 'customeranalysisCtrl',
					templateUrl: 'views/finance/reports/customerAnalysisReport',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/customerAnalysisCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.jvmodula.bulkmodify', {
			url: '/jvtariff/bulkmodify',
			data: {
				title: 'JV Tariff'
			},
			views: {
				"content@app": {
					controller: 'jvtariffBulkModificationList',
					templateUrl: 'views/finance/controlscreen/jvtariff/jvtariffmodify',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/jvtariff/jvtariffCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.reports.receivable.chequeDepositCollection', {
			url: '/reports/receivable/chequeDepoCollection',
			data: {
				title: 'Cheque Deposit Collection'
			},
			views: {
				"content@app": {
					controller: 'ChequeDepoCollectionCtrl',
					templateUrl: 'views/finance/reports/receivables/chequeDepositCollectionPage',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/receivables/chequeDepoCollectionCtrl.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.reports.receivable.chequeDepositCollectionView', {
			url: '/reports/receivable/chequeDepositCollection/view/:pdcamount',
			data: {
				title: 'Cheque Deposit Collection View'
			},
			views: {
				"content@app": {
					controller: 'ChequeDepoCollectionViewCtrl',
					templateUrl: 'views/finance/reports/receivables/chequeDepositCollectionViewPage',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/receivables/chequeDepoCollectionCtrl.js'])
						}]
					}
				}
			}

		})

		.state('app.finance.reports.receivable.chequeDepositCollectionRemarkView', {
			url: '/reports/receivable/chequeDepositCollection/saveRemarks',
			data: {
				title: 'Cheque Deposit Collection RemarkView'
			},
			views: {
				"content@app": {
					controller: 'ChequeDepoCollectionCtrl',
					templateUrl: 'views/finance/reports/receivables/chequeDepositCollectionRemarksviewPage',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/receivables/ChequeDepoCollectionCtrl.js'])
						}]
					}
				}
			}

		})

		//// PIN MANUAL POSTING - APPROVAL FROM COMMERCIAL
		.state('app.finance.transaction.approvals.pinapproval', {
			url: '/transaction/approvals/pinapproval/List',
			data: {
				title: 'PIN - Insurance Approval'
			},
			views: {
				"content@app": {
					controller: 'PinApprovalList',
					templateUrl: 'views/finance/approvals/pinApprovalList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/approvals/pinApprovalListCtrl.js']);
						}]
					}
				}
			}
		})
		.state('app.finance.reports.jointvoucher.jvcost', {
			url: '/reports/jvcost',
			data: {
				title: 'JV Cost'
			},
			views: {
				"content@app": {
					controller: 'jvcostCtri',
					templateUrl: 'views/finance/reports/jvcost',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/jvcost.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.reports.jointvoucher.costflow', {
			url: '/reports/costflow',
			data: {
				title: 'Cost Flow'
			},
			views: {
				"content@app": {
					controller: 'costflowCtri',
					templateUrl: 'views/finance/reports/costflow',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/costflow.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.reports.stackutilization', {
			url: '/reports/stackutilization',
			data: {
				title: 'Stack Utilization'
			},
			views: {
				"content@app": {
					controller: 'stackutilizationCtrl',
					templateUrl: 'views/finance/reports/stackutilization',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/stackInvoice.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.reports.stackvsinvoice', {
			url: '/reports/stackvsinvoice',
			data: {
				title: 'Stack Usage Vs Invoice Report'
			},
			views: {
				"content@app": {
					controller: 'stackvsinvoiceCtrl',
					templateUrl: 'views/finance/reports/stackusagevsinvoice',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/stackInvoice.js'])
						}]

					}
				}
			}
		}).state('app.finance.transaction.approvals.companyReconciliation', {
			url: '/transaction/approvals/companyReconciliation',
			data: {
				title: 'Manage Company Reconciliation'
			},
			views: {
				"content@app": {
					controller: 'companyReconciliationCtrl',
					templateUrl: 'views/finance/approvals/companyReconciliation',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/approvals/companyReconciliation.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.loanMaster', {
			url: '/controlscreen/loanMaster',
			data: {
				title: 'Loan Master'
			},
			views: {
				"content@app": {
					controller: 'loanMasterCtrl',
					templateUrl: 'views/finance/controlscreen/loan/loanMaster',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/loan/loanMasterCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.controlscreen.loanMaster-add', {
			url: '/controlscreen/loanMaster/add',
			data: {
				title: 'Loan Master Add'
			},
			views: {
				"content@app": {
					controller: 'loanMasterAddCtrl',
					templateUrl: 'views/finance/controlscreen/loan/loanMasterAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/loan/loanMasterCtrl.js']);
						}]
					}
				}
			}
		})

		//Claim Approver Mapping
		.state('app.finance.controlscreen.claimapprovermapping', {
			url: '/controlscreen/claimapprovermapping',
			data: {
				title: 'Claim Approver Mapping'
			},
			views: {
				"content@app": {
					controller: 'claimapprovermappingCtrl',
					templateUrl: 'views/finance/controlscreen/claimapprovermapping/claimapprovermapping',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/claimapprovermapping/claimapprovermappingCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.approvals.charteroutaproval', {
			url: '/transaction/approvals/charteroutaproval',
			data: {
				title: 'Charter Out Approval'
			},
			views: {
				"content@app": {
					controller: 'charterOutApprovalCtrl',
					templateUrl: 'views/finance/approvals/charterOutApproval',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/approvals/charterOutApproval.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.approvals.charteroutaprovalView', {
			url: '/transaction/approvals/charteroutaproval/view/:invoiceNo',
			data: {
				title: 'Charter Out Approval View'
			},
			views: {
				"content@app": {
					controller: 'charteroutaprovalViewCtrl',
					templateUrl: 'views/finance/approvals/charterOutAprovalView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/approvals/charterOutApproval.js'])
						}]
					}
				}
			}
		})

		// CORG BY SECTOR WISE
		.state('app.finance.reports.corgBySector', {
			url: '/reports/corgBySector',
			data: {
				title: 'CORG By Sector'
			},
			views: {
				"content@app": {
					controller: 'corgBySectorCtrl',
					templateUrl: 'views/finance/reports/corgBySectorList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/corgBySectorCtrl.js'])
						}]

					}
				}
			}
		}).state('app.finance.transaction.disbursementaccounting.mdaapprove', {
			url: '/controlscreen/mdaApprove/:agentCode/:month/:year/:companyCode/:companyName/:submitStatus',
			data: {
				title: 'MDA Approve'
			},
			views: {
				"content@app": {
					controller: 'mdaApproveCtrl',
					templateUrl: 'views/finance/controlscreen/mdaaccounting/mdaapprove',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/mdaaccounting/mdaaccounting.js']);
						}]
					}
				}
			}
		}).state('app.finance.reports.auditTrial.jvtariff', {
			url: '/reports/auditTrial/jvtariff',
			data: {
				title: 'JvTariff Audit Trial'
			},
			views: {
				"content@app": {
					controller: 'JvtariffAuditTrialCtrl',
					templateUrl: 'views/reports/auditTrial/jvTariffAuditTrial',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/auditTrial/jvtariffAuditTrialCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.reports.auditTrial.purseQuot', {
			url: '/reports/auditTrial/purseQuot',
			data: {
				title: 'Purchase Quot Audit Trial'
			},
			views: {
				"content@app": {
					controller: 'PurQuotAuditTrialCtrl',
					templateUrl: 'views/reports/auditTrial/purchasequotAuditTrial',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/auditTrial/purchaseQuotAuditTrialCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.accountingyearclose', {
			url: '/controlscreen/accountingyearclose/list',
			data: {
				title: 'Accounting Period Close'
			},
			views: {
				"content@app": {
					controller: 'accountingyearcloselistCtrl',
					templateUrl: 'views/finance/controlscreen/accountingyearclose/accountingyearcloselist',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/accountingyearclose/accountingyearclose.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.dnrequest', {
			abstract: true,
			data: {
				title: 'DN Request'
			}
		}).state('app.finance.transaction.dnrequest.list', { //List
			url: '/finance/transaction/dnrequest/List',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'dnrequestCtrl',
					templateUrl: 'views/reports/finance/dnrequest/dnrequestList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/dnrequest/dnrequestListCtrl.js']);
						}]
					}
				}
			}
		})
		.state('app.finance.transaction.dnrequest.add', { //add
			url: '/finance/transaction/dnrequest/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'dnrequestAddCtrl',
					templateUrl: 'views/reports/finance/dnrequest/dnrequestAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/dnrequest/dnrequestAddCtrl.js']);
						}]
					}
				}
			}
		})
		.state('app.finance.transaction.dnrequest.edit', { //edit
			url: '/finance/transaction/dnrequest/edit/:cnReq',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'dnrequestEditCtrl',
					templateUrl: 'views/reports/finance/dnrequest/dnrequestAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/dnrequest/dnrequestEditCtrl.js']);
						}]
					}
				}
			}
		})
		.state('app.finance.transaction.dnrequest.view', { //view
			url: '/finance/transaction/dnrequest/view/:cnReq',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'DNRequestViewCtrl',
					templateUrl: 'views/reports/finance/dnrequest/dnrequestView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/dnrequest/dnrequestViewCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.dnrequest.approval', { //approval
			url: '/finance/transaction/dnrequest/approval/:cnReq',
			data: {
				title: 'Approve'
			},
			views: {
				"content@app": {
					controller: 'dnrequestAspprovalCtrl',
					templateUrl: 'views/reports/finance/dnrequest/dnrequestApprove',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/dnrequest/dnrequestApproveCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.approvals.disputeCorrection', {
			url: '/transaction/approvals/disputeCorrection/List',
			data: {
				title: 'Dispute Correction'
			},
			views: {
				"content@app": {
					controller: 'DisputeCorrectionListController',
					templateUrl: 'views/finance/approvals/disputeCorrectionList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/approvals/disputeCorrectionCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.approvals.disputeCorrectionAdd', {
			url: '/transaction/approvals/disputeCorrection/Add',
			data: {
				title: 'Dispute Correction'
			},
			views: {
				"content@app": {
					controller: 'DisputeCorrectionController',
					templateUrl: 'views/finance/approvals/disputeCorrection',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/approvals/disputeCorrectionCtrl.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.transaction.approvals.disputeCorrectionEdit', {
			url: '/transaction/approvals/disputeCorrection/Edit/:disputeId',
			data: {
				title: 'Dispute Correction'
			},
			views: {
				"content@app": {
					controller: 'DisputeCorrectionController',
					templateUrl: 'views/finance/approvals/disputeCorrectionEdit',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/approvals/disputeCorrectionCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.jvmodula.tsjvtariff', {
			url: '/tsjvtariff/list',
			data: {
				title: 'T/S JV Tariff'
			},
			views: {
				"content@app": {
					controller: 'tsjvtariffList',
					templateUrl: 'views/finance/controlscreen/jvtariff/tsjvtarifflist',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/jvtariff/tsJvtariffCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.jvmodula.tsjvtariffadd', {
			url: '/tsjvtariff/add',
			data: {
				title: 'T/S JV Tariff'
			},
			views: {
				"content@app": {
					controller: 'transjvtariffAdd',
					templateUrl: 'views/finance/controlscreen/jvtariff/tsjvtariffadd',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/jvtariff/tsJvtariffCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.jvmodula.tsjvtariffedit', {
			url: '/tsjvtariff/edit/:jvTariffNo',
			data: {
				title: 'T/S JV Tariff'
			},
			views: {
				"content@app": {
					controller: 'transjvtariffAdd',
					templateUrl: 'views/finance/controlscreen/jvtariff/tsjvtariffadd',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/jvtariff/tsJvtariffCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.jvmodula.tsjvtariffview', {
			url: '/tsjvtariff/view/:jvTariffNo',
			data: {
				title: 'T/S JV Tariff'
			},
			views: {
				"content@app": {
					controller: 'tsjvtariffView',
					templateUrl: 'views/finance/controlscreen/jvtariff/tsjvtariffview',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/jvtariff/tsJvtariffCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.jvmodula.tsjvtariffcopy', {
			url: '/tsjvtariff/copy/:jvTariffNo',
			data: {
				title: 'T/S JV Tariff'
			},
			views: {
				"content@app": {
					controller: 'tsjvtariffCopy',
					templateUrl: 'views/finance/controlscreen/jvtariff/tsjvtariffcopy',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/jvtariff/tsJvtariffCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.agentExpenseType', {
			abstract: true,
			data: {
				title: 'Agent Expense Type'
			}
		})
		// agentExpenseType

		.state('app.finance.controlscreen.agentExpenseType.list', {
			url: '/controlscreen/agentExpenseType/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'agentExpenseTypeListCtrl',
					templateUrl: 'views/finance/controlscreen/agentExpenseType/agentExpenseTypeList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/agentExpenseType/agentExpenseTypeCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.agentExpenseType.add', {
			url: '/controlscreen/agentExpenseType/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'agentExpenseTypeAddCtrl',
					templateUrl: 'views/finance/controlscreen/agentExpenseType/agentExpenseTypeAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/agentExpenseType/agentExpenseTypeCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.agentExpenseType.edit', {
			url: '/controlscreen/agentExpenseType/edit/:agentExpenseTypeId',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'agentExpenseTypeAddCtrl',
					templateUrl: 'views/finance/controlscreen/agentExpenseType/agentExpenseTypeAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/agentExpenseType/agentExpenseTypeCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.jvmodula.tsbulkmodify', {
			url: '/tsjvtariff/bulkmodify',
			data: {
				title: 'T/S JV Tariff'
			},
			views: {
				"content@app": {
					controller: 'tsjvtariffBulkModificationList',
					templateUrl: 'views/finance/controlscreen/jvtariff/jvtariffmodify',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/jvtariff/tsJvtariffCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.voyageClosing', {
			abstract: true,
			data: {
				title: 'Voyage Closing'
			}
		}).state('app.finance.transaction.voyageClosing.list', {
			url: '/transaction/voyageClosing/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'voyageClosingCtrl',
					templateUrl: 'views/finance/transaction/voyageClosing',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/voyageClosingCtrl.js'])
						}]
					}
				}
			}
		})


		.state('app.finance.transaction.disbursementaccounting.agentCorrectionexcelpage', {
			url: '/transaction/approvals/agentCorrection/excelList',
			data: {
				title: 'Claims for Unbudgeted cost Excel List'
			},
			views: {
				"content@app": {
					controller: 'AgentCorrectionExcelController',
					templateUrl: 'views/finance/approvals/agentCorrectionExcelList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/approvals/agentCorrectionCtrl.js']);
						}]
					}
				}
			}
		})
		.state('app.finance.transaction.disbursementaccounting.agentCorrection', {
			url: '/transaction/approvals/agentCorrection/List',
			data: {
				title: 'Claims for Unbudgeted cost List'
			},
			views: {
				"content@app": {
					controller: 'AgentCorrectionListController',
					templateUrl: 'views/finance/approvals/agentCorrectionList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/approvals/agentCorrectionCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.disbursementaccounting.agentCorrectionAdd', {
			url: '/transaction/approvals/agentCorrection/Add',
			data: {
				title: 'Claims for Unbudgeted cost Add'
			},
			views: {
				"content@app": {
					controller: 'AgentCorrectionController',
					templateUrl: 'views/finance/approvals/agentCorrection',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/approvals/agentCorrectionCtrl.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.transaction.disbursementaccounting.agentCorrectionEdit', {
			url: '/transaction/approvals/agentCorrecion/edit/:agentCorrectionId',
			data: {
				title: 'Claims for Unbudgeted cost Edit'
			},
			views: {
				"content@app": {
					controller: 'AgentCorrectionViewController',
					templateUrl: 'views/finance/approvals/agentCorrection',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/approvals/agentCorrectionCtrl.js'])
						}]

					}
				}
			}
		})



		.state('app.finance.transaction.disbursementaccounting.agentCorrectionEditapprove', {
			url: '/transaction/approvals/agentCorrecion/editapprove/:agentCorrectionId',
			data: {
				title: 'Claims for Unbudgeted cost Edit Approve'
			},
			views: {
				"content@app": {
					controller: 'AgentCorrectionViewController',
					templateUrl: 'views/finance/approvals/agentCorrectionapprove',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/approvals/agentCorrectionCtrl.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.transaction.disbursementaccounting.agentCorrectionView', {
			url: '/transaction/approvals/agentCorrection/view/:agentCorrectionId',
			data: {
				title: 'Claims for Unbudgeted cost View'
			},
			views: {
				"content@app": {
					controller: 'AgentCorrectionViewController',
					templateUrl: 'views/finance/approvals/agentCorrectionView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/approvals/agentCorrectionCtrl.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.transaction.disbursementaccounting.agentCorrectionApprove', {
			url: '/transaction/approvals/agentCorrection/approve/:agentCorrectionId',
			data: {
				title: 'Claims for Unbudgeted cost approve'
			},
			views: {
				"content@app": {
					controller: 'AgentCorrectionViewController',
					templateUrl: 'views/finance/approvals/aggentCorrectionApproveAndSave',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/approvals/agentCorrectionCtrl.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.transaction.disbursementaccounting.agentCorrectionSecondApprove', {
			url: '/transaction/approvals/agentCorrection/secondapprove/:agentCorrectionId',
			data: {
				title: 'Claims for Unbudgeted cost approve'
			},
			views: {
				"content@app": {
					controller: 'AgentCorrectionViewController',
					templateUrl: 'views/finance/approvals/agentcorrectionsecondapprove',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/approvals/agentCorrectionCtrl.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.transaction.disbursementaccounting.agentCorrectionApproveClaim', {
			url: '/transaction/approvals/agentCorrection/approveclaim/:agentCorrectionId',
			data: {
				title: 'Claims for Unbudgeted cost approve'
			},
			views: {
				"content@app": {
					controller: 'AgentCorrectionViewController',
					templateUrl: 'views/finance/approvals/agentcorrectionclaim',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/approvals/agentCorrectionCtrl.js'])
						}]

					}
				}
			}
		})


		.state('app.finance.controlscreen.consortiumcycle', {
			url: '/controlscreen/conscyclecostsList',
			data: {
				title: 'Consortium Cycle Costs'
			},
			views: {
				"content@app": {
					controller: 'conscyclecostsListCtrl',
					templateUrl: '/views/finance/controlscreen/conscyclecosts/conscyclecostsList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/conscyclecosts.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.consortiumcycleAdd', {
			url: '/controlscreen/conscyclecostsAdd',
			data: {
				title: 'Consortium Cycle Costs'
			},
			views: {
				"content@app": {
					controller: 'conscyclecostsAddCtrl',
					templateUrl: '/views/finance/controlscreen/conscyclecosts/conscyclecostsAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/conscyclecosts.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.consortiumcycleEdit', {
			url: '/controlscreen/conscyclecostsEdit/:cycleno',
			data: {
				title: 'Consortium Cycle Costs'
			},
			views: {
				"content@app": {
					controller: 'conscyclecostsAddCtrl',
					templateUrl: '/views/finance/controlscreen/conscyclecosts/conscyclecostsAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/conscyclecosts.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.tax.einvoice', {
			abstract: true,
			data: {
				title: 'E-Invoice Export'
			}
		}).state('app.finance.tax.einvoice.list', {
			url: '/tax/einvoice/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'eInvoiceCtrl',
					templateUrl: 'views/finance/tax/eInvoice/eInvoiceList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/tax/eInvoice/eInvoiceCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.tax.vatreturn', {
			abstract: true,
			data: {
				title: 'VAT Return'
			}
		}).state('app.finance.tax.vatreturn.list', {
			url: '/tax/vatreturn/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'vatReturnCtrl',
					templateUrl: 'views/finance/tax/vatReturn/vatReturnList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/tax/vatReturn/vatReturnCtrl.js']);
						}]
					}
				}
			}

		})
		
		
		.state('app.finance.tax.vat', {
			abstract: true,
			data: {
				title: 'VAT'
			}
		}).state('app.finance.tax.vat.list', {
			url: '/tax/vat/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'vatCtrl',
					templateUrl: 'views/finance/tax/vat/vatList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/tax/vat/vatCtrl.js']);
						}]
					}
				}
			}

		}).state('app.finance.tax.vat.add', {
			url: '/tax/vat/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'vatAddCtrl',
					templateUrl: 'views/finance/tax/vat/vatAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/tax/vat/vatCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.tax.vat.view', {
			url: '/tax/vat/view/:docNo',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'vatViewCtrl',
					templateUrl: 'views/finance/tax/vat/vatView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/tax/vat/vatCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.tax.vat.payment', {
			url: '/tax/vat/payment/:docNo',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'vatPaymentCtrl',
					templateUrl: 'views/finance/tax/vat/VatPayment',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/tax/vat/vatPaymentCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.tax.vat.receipt', {
			url: '/tax/vat/receipt/:docNo',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'vatReceiptCtrl',
					templateUrl: 'views/finance/tax/vat/VatReceipt',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/tax/vat/vatReceiptCtrl.js']);
						}]
					}
				}
			}
		})
		

		.state('app.finance.tax.sstreport', {
			abstract: true,
			data: {
				title: 'SST Report'
			}
		}).state('app.finance.tax.sstreport.list', {
			url: '/tax/sstreport/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'sstreportCtrl',
					templateUrl: 'views/finance/tax/vatReturn/sstreportList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/tax/vatReturn/sstreportCtrl.js']);
						}]
					}
				}
			}

		})

		.state('app.finance.reports.receivable.agentCollection', {
			url: '/reports/receivable/agentCollection',
			data: {
				title: 'Agent Collection - List'
			},
			views: {
				"content@app": {
					controller: 'agentCollectionCtrl',
					templateUrl: 'views/finance/reports/agentCollection',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/agentCollection.js'])
						}]

					}
				}
			}
		})


		/* .state('app.finance.transaction.outStandingCustomerReport', {
			url : '/reports/receivable/outStandingCustomerReport',
			data : {
				title : 'Outstanding Customer Report'
			},
			views : {
				"content@app" : {
					controller : 'soaCustomerController',
					templateUrl : 'views/finance/transaction/outStandingCustomerReport',
					resolve : {
						deps : [ '$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load([ 'js/app/finance/reports/outStandingCustomerReportCtrl.js' ])
						} ]
	
					}
				}
			}
		})*/

		.state('app.finance.reports.corgBySectorQty', {
			url: '/reports/corgBySectorQty',
			data: {
				title: 'CORG By Sector Teus'
			},
			views: {
				"content@app": {
					controller: 'corgBySectorQtyCtrl',
					templateUrl: 'views/finance/reports/corgBySectorQty',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/corgBySectorQtyCtrl.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.reports.soatobank', {
			url: '/reports/receivable/soatobank',
			data: {
				title: 'SOA TO BANK'
			},
			views: {
				"content@app": {
					controller: 'soaToBankCtrl',
					templateUrl: 'views/finance/reports/soatobank',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/soatobankCtrl.js'])
						}]

					}
				}
			}
		})

		//////Pending Proforma///

		.state('app.finance.transaction.pendingproforma', {
			abstract: true,
			data: {
				title: 'Pending Proforma'
			}
		})

		.state('app.finance.transaction.pendingproforma.search', {
			url: '/transaction/pendingproforma/search',
			data: {
				title: 'Pending Proforma Search'
			},
			views: {
				"content@app": {
					controller: 'pendingProformaSearchCtrl',
					templateUrl: 'views/finance/transaction/pendingproformaSummarySearch',


					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/pendingproformaSummaryCtrl.js']);



						}]
					}
				}
			}
		})

		/*.state('app.finance.transaction.pendingproforma.view', {
			url : '/transaction/pendingproforma/search',
			data : {
				title : 'Pending Proforma View'
			},
			views : {
				"content@app" : {
					controller : 'pendingProformaViewCtrl',
					templateUrl : 'views/finance/transaction/pendingproformaSummaryView',
					resolve : {
						deps : [ '$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load([ 'js/app/finance/transaction/pendingproformaSummaryCtrl.js' ]);
						} ]
					}
				}
			}
		})
		*/


		.state('app.finance.transaction.freightmanifeststock.list', {
			url: '/transaction/freightmanifest/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'freightManifeststockCtrl',
					templateUrl: 'views/finance/transaction/freightmanifeststock',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/freightManifeststockCtrl.js'])
						}]
					}
				}
			}
		})



		.state('app.finance.transaction.freightmanifeststocknew', {
			abstract: true,
			data: {
				title: 'Freight Manifest- Stack Usage'
			}
		})
		.state('app.finance.transaction.freightmanifeststocknew.list', {
			url: '/transaction/freightmanifestdtack/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'freightmanifeststocknewCtrl',
					templateUrl: 'views/finance/transaction/freightmanifeststocknew',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/freightmanifeststocknewCtrl.js'])
						}]
					}
				}
			}
		})









		.state('app.finance.invoice.pendingapproval', {
			url: '/invoice/pendingapproval/list',
			data: {
				title: 'Pending PIA Approval'
			},
			views: {
				"content@app": {
					controller: 'pendingapprovalCtrl',
					templateUrl: 'views/finance/invoice/pendingapproval/pendingapproval',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/pendingapprovalCtrl.js'])
						}]
					}
				}
			}
		})

		//Rebilled Stack Usage

		.state('app.finance.transaction.stackrebilled.list', {
			url: '/transaction/stackrebilled',
			data: {
				title: ' Stack Rebilled '
			},
			views: {
				"content@app": {
					controller: 'stackrebilledListCtrl',
					templateUrl: 'views/finance/transaction/stackrebilled/stackrebilledList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/stackrebilled.js']);
						}]

					}
				}
			}
		})


		//Other Port Cost
		.state('app.finance.controlscreen.otherPortCost', {
			url: '/controlscreen/list',
			data: {
				title: 'Other Port Cost'
			},
			views: {
				"content@app": {
					controller: 'otherPortCostListCtrl',
					templateUrl: 'views/operations/transhipment/otherPortCost',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/operations/trashipment/otherPortCostListCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.otherPortCostAdd', {
			url: '/controlscreen/Add',
			data: {
				title: 'Other Port Cost'
			},
			views: {
				"content@app": {
					controller: 'otherPortCostAddCtrl',
					templateUrl: 'views/operations/transhipment/otherPortCostAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/operations/trashipment/otherPortCostCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.otherPortCostEdit', {

			url: '/otherPortCost/edit/:rateControlCode',
			data: {
				title: 'Other Port Cost'
			},
			views: {
				"content@app": {
					controller: 'otherPortCostEditCtrl',
					templateUrl: 'views/operations/transhipment/otherPortCostAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/operations/trashipment/otherPortCostCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.otherPortCostView', {

			url: '/otherPortCost/view/:rateControlCode',
			data: {
				title: 'Other Port Cost'
			},
			views: {
				"content@app": {
					controller: 'otherPortCostViewCtrl',
					templateUrl: 'views/operations/transhipment/otherPortCostView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/operations/trashipment/otherPortCostCtrl.js'])
						}]
					}
				}
			}
		})

		//Misc Costs

		//Other Port Cost
		.state('app.finance.controlscreen.monitorinftariff', {
			url: '/controlscreen/misccharges/list',
			data: {
				title: 'Misc Charges List'
			},
			views: {
				"content@app": {
					controller: 'miscchargesListCtrl',
					templateUrl: 'views/finance/controlscreen/misccharges/miscchargesList',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/misccharges/miscchargesListCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.monitorinftariffAdd', {
			url: '/controlscreen/misccharges/Add',
			data: {
				title: 'Misc Charges Add'
			},
			views: {
				"content@app": {
					controller: 'miscchargesAddCtrl',
					templateUrl: 'views/finance/controlscreen/misccharges/miscchargesAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/misccharges/miscchargesAddCtrl.js']);
						}]
					}
				}
			}
		})
		.state('app.finance.controlscreen.monitorinftariffEdit', {
			url: '/controlscreen/misccharges/edit/:id',
			data: {
				title: 'Misc Charges Edit'
			},
			views: {
				"content@app": {
					controller: 'miscchargesEditCtrl',
					templateUrl: 'views/finance/controlscreen/misccharges/miscchargesAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/misccharges/miscchargesAddCtrl.js']);
						}]
					}
				}
			}
		})
		.state('app.finance.controlscreen.monitorinftariffView', {
			url: '/controlscreen/misccharges/view/:id',
			data: {
				title: 'Misc Charges View'
			},
			views: {
				"content@app": {
					controller: 'miscchargesEditCtrl',
					templateUrl: 'views/finance/controlscreen/misccharges/miscchargesView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/misccharges/miscchargesAddCtrl.js']);
						}]
					}
				}
			}
		})
		//RF OOG INVOICE
		.state('app.finance.rfooginvoice.list', {
			url: '/invoice/rfooginvoice/list',
			data: {
				title: 'RF OOG Invoice'
			},
			views: {
				"content@app": {
					controller: 'rfoogInvoiceCtrl',
					templateUrl: 'views/finance/invoice/rfoog/rfoogInvoiceList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/rfoogInvoiceCtrl.js'])
						}]
					}
				}
			}
		})

		//Misc Invoice Request
		.state('app.finance.invoice.miscinvoicerequest', {
			url: '/invoice/miscinvoice/miscinvoiceList',
			data: {
				title: 'Misc Invoice Request'
			},
			views: {
				"content@app": {
					controller: 'miscInvoiceCtrl',
					templateUrl: 'views/finance/invoice/miscRequest/miscRequestList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/miscRequest/miscRequestListCtrl.js']);
						}]
					}
				}
			}
		})
		.state('app.finance.invoice.drydock', {
			//      abstract : true,
			data: {
				title: 'Dry Dock'
			}

		})
		.state('app.finance.invoice.drydock.list', {
			url: '/invoice/drydock/drydocklist',
			data: {
				title: '  List'
			},
			views: {
				"content@app": {
					controller: 'drydockListCtrl',
					templateUrl: 'views/finance/invoice/drydock/drydockList',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/drydock/drydockListCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.drydock.add', {
			url: '/invoice/drydock/drydockadd',
			data: {
				title: ' Add'
			},
			views: {
				"content@app": {
					controller: 'drydockAddCtrl',
					templateUrl: 'views/finance/invoice/drydock/drydockAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/drydock/drydockAddCtrl.js']);
						}]
					}
				}
			}
		})
		.state('app.finance.invoice.drydock.edit', {

			url: '/invoice/drydock/drydockedit/:code',
			data: {
				title: ' Edit'
			},
			views: {
				"content@app": {
					controller: 'drydockEditCtrl',
					templateUrl: 'views/finance/invoice/drydock/drydockAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/drydock/drydockAddCtrl.js'])
						}]
					}
				}
			}
		})




		///Remittance Received///

		.state('app.finance.transaction.remittancercpt', {
			url: '/transaction/remittancercpt/list',
			data: {
				title: 'Remittance Received'
			},
			views: {
				"content@app": {
					controller: 'remittanceRcptListCtrl',
					templateUrl: 'views/finance/transaction/remittancercpt/remittanceRcptList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/remittancercpt/remittanceRcptListCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.remittancercpt-draft', {
			url: '/transaction/remittancercpt/draft',
			data: {
				title: 'Remittance Received Drafts'
			},
			views: {
				"content@app": {
					controller: 'remittanceRcptDraftCtrl',
					templateUrl: 'views/finance/transaction/remittancercpt/remittanceRcptDraftList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/remittancercpt/remittanceRcptListCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.remittancercpt-add', {
			url: '/transaction/remittancercpt/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'remittanceRcptAddCtrl',
					templateUrl: 'views/finance/transaction/remittancercpt/remittanceRcptAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/remittancercpt/remittanceRcptAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.remittancercpt-view', {
			url: '/transaction/remittancercpt/view/:voucherNo',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'cashBankReceiptViewCtrl',
					templateUrl: 'views/finance/transaction/remittancercpt/remittanceRcptView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/remittancercpt/remittanceRcptAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.remittancercpt-edit1', {
			url: '/transaction/remittancercpt/editTemp/:voucherNo1',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'remittanceRcptAddCtrl',
					templateUrl: 'views/finance/transaction/remittancercpt/remittanceRcptAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/remittancercpt/remittanceRcptAddCtrl.js'])
						}]
					}
				}
			}
		})

		///Remittance Paid///

		.state('app.finance.transaction.remittancepaid', {
			url: '/transaction/remittancepaid/list',
			data: {
				title: 'Remittance Paid'
			},
			views: {
				"content@app": {
					controller: 'remittancePaidListCtrl',
					templateUrl: 'views/finance/transaction/remittancepaid/remittancePaidList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/remittancepaid/remittancePaidListCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.remittancepaid-draft', {
			url: '/transaction/remittancepaid/draft',
			data: {
				title: 'Remittance Paid Drafts'
			},
			views: {
				"content@app": {
					controller: 'remittancePaidDraftCtrl',
					templateUrl: 'views/finance/transaction/remittancepaid/remittancePaidDraftList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/remittancepaid/remittancePaidListCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.remittancepaid-add', {
			url: '/transaction/remittancepaid/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'remittancePaidAddCtrl',
					templateUrl: 'views/finance/transaction/remittancepaid/remittancePaidAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/remittancepaid/remittancePaidAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.remittancepaid-view', {
			url: '/transaction/remittancepaid/view/:voucherNo',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'cashBankReceiptViewCtrl',
					templateUrl: 'views/finance/transaction/remittancepaid/remittancePaidView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/remittancepaid/remittancePaidAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.transaction.remittancepaid-edit1', {
			url: '/transaction/remittancepaid/editTemp/:voucherNo1',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'remittancePaidAddCtrl',
					templateUrl: 'views/finance/transaction/remittancepaid/remittancePaidAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/remittancepaid/remittancePaidAddCtrl.js'])
						}]
					}
				}
			}
		})

		//China-Other Port Cost
		.state('app.finance.controlscreen.chinaotherPortCost', {
			url: '/controlscreen/chinaotherPortCost/list',
			data: {
				title: 'China-Other Port Cost'
			},
			views: {
				"content@app": {
					controller: 'chinaotherPortCostListCtrl',
					templateUrl: 'views/operations/transhipment/chinaotherPortCost',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/operations/trashipment/chinaotherPortCostListCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.chinaotherPortCostAdd', {
			url: '/controlscreen/chinaotherPortCostAdd/Add',
			data: {
				title: 'China-Other Port Cost'
			},
			views: {
				"content@app": {
					controller: 'chinaotherPortCostAddCtrl',
					templateUrl: 'views/operations/transhipment/chinaotherPortCostAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/operations/trashipment/chinaotherPortCostCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.chinaotherPortCostEdit', {

			url: '/chinaotherPortCost/edit/:rateControlCode',
			data: {
				title: 'China-Other Port Cost'
			},
			views: {
				"content@app": {
					controller: 'chinaotherPortCostEditCtrl',
					templateUrl: 'views/operations/transhipment/chinaotherPortCostAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/operations/trashipment/otherPortCostCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.chinaotherPortCostView', {

			url: '/chinaotherPortCost/view/:rateControlCode',
			data: {
				title: 'China-Other Port Cost'
			},
			views: {
				"content@app": {
					controller: 'chinaotherPortCostViewCtrl',
					templateUrl: 'views/operations/transhipment/chinaotherPortCostView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/operations/trashipment/chinaotherPortCostCtrl.js'])
						}]
					}
				}
			}
		})

		/// DA Additional Charge

		.state('app.finance.transaction.disbursementaccounting.additionalCharge', {
			url: '/controlscreen/additionalCharge',
			data: {
				title: 'DA Additional Charges'
			},
			views: {
				"content@app": {
					controller: 'additionalChargeListCtrl',
					templateUrl: 'views/finance/controlscreen/additionalCharges/additionalCharge',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/additionalCharges/additionalCharge.js']);
						}]
					}
				}
			}

		})

		.state('app.finance.transaction.disbursementaccounting.additionalCharge.add', {
			url: '/controlscreen/additionalCharge',
			data: {
				title: 'DA Additional Charges'
			},
			views: {
				"content@app": {
					controller: 'additionalChargeCtrl',
					templateUrl: 'views/finance/controlscreen/additionalCharges/additionalChargeAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/additionalCharges/additionalCharge.js']);
						}]
					}
				}
			}

		})


		.state('app.finance.transaction.disbursementaccounting.additionalCharge.edit', {
			url: '/controlscreen/additionalCharge/edit/:acId/:isedit',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'additionalChargeEditCtrl',
					templateUrl: 'views/finance/controlscreen/additionalCharges/additionalChargeAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/additionalCharges/additionalCharge.js'])
						}]
					}
				}
			}
		})



		.state('app.finance.transaction.disbursementaccounting.additionalCharge.view', {
			url: '/controlscreen/additionalCharge/view/:acId/:isview   ',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'additionalChargeEditCtrl',
					templateUrl: 'views/finance/controlscreen/additionalCharges/additionalChargeView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/additionalCharges/additionalCharge.js']);
						}]
					}
				}
			}

		})





		//DIRECT BILLING MISC INVOICE


		.state('app.finance.invoice.directmiscinvoicerequest', {
			url: '/invoice/directmiscinvoice/directmiscinvoiceList',
			data: {
				title: 'Direct Billing Misc Invoice'
			},
			views: {
				"content@app": {
					controller: 'directmiscInvoiceCtrl',
					templateUrl: 'views/finance/invoice/miscRequest/directmiscRequestList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/miscRequest/directmiscRequestListCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.DebitInvoiceGenerate', {
			url: '/invoice/DebitInvoiceGenerate',
			data: {
				title: 'Auto Debit Note'
			},
			views: {
				"content@app": {
					controller: 'debitInvoiceGenerateCtrl',
					templateUrl: 'views/finance/invoice/debitInvoice/debitInvoiceGenerate',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/debitInvoice/debitInvoiceGenerate.js']);
						}]
					}
				}
			}
		})

		// list
		.state('app.finance.invoice.DebitInvoiceGenerate.view', {
			url: '/invoice/DebitInvoiceGenerateview',
			data: {
				title: 'Auto Debit Note View'
			}, params: {
				dnvobj: null,
			},
			views: {
				"content@app": {
					controller: 'DebitInvoiceGenerateViewCtrl',
					templateUrl: 'views/finance/invoice/debitInvoice/debitInvoiceGenerateView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/debitInvoice/debitInvoiceGenerate.js']);
						}]
					}
				}
			}
		})


		.state('app.finance.reports.receivable.alloctedinvoicelist', {
			url: '/reports/receivable/alloctedinvoicelist',
			data: {
				title: 'Invoice Allocated List'
			},
			views: {
				"content@app": {
					controller: 'invoiceListCtrl',
					templateUrl: 'views/finance/reports/alloctedinvoicelist',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/reports/alloctedinvoicelistCtrl.js'])
						}]

					}
				}
			}
		})


		// Vessel Disbursement Account

		.state('app.finance.transaction.disbursementaccounting.vesselDisbursementAccount', {
			url: '/transaction/accountpayables/VesselDisbursementAccount/List',
			data: {
				title: 'Vessel Disbursement Account'
			},
			views: {
				"content@app": {
					controller: 'VesselDisbursementAccountCtrl',
					templateUrl: 'views/finance/transaction/vesselDisbursementAccount/vesselDisbursementAccount',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/vesselDisbursementAccount/vesselDisbursementAccount.js']);
						}]
					}
				}
			}
		})


		.state('app.finance.invoice.dfInvoiceGenerate', {
			url: '/invoice/dfInvoiceGenerate',
			data: {
				title: 'DF Invoice Generate'
			},
			views: {
				"content@app": {
					controller: 'dfInvoiceGenerateCtrl',
					templateUrl: 'views/finance/invoice/dfInvoice/dfInvoiceGenerate',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/dfInvoice/dfInvoiceGenerate.js']);
						}]
					}
				}
			}
		}).state('app.finance.invoice.dfInvoicePendingList', {
			url: '/invoice/dfInvoicePendingList',
			data: {
				title: 'DF Invoice Generate'
			},
			views: {
				"content@app": {
					controller: 'dfInvoiceGenerateListCtrl',
					templateUrl: 'views/finance/invoice/dfInvoice/dfInvoiceGenerateList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/dfInvoice/dfInvoiceGenerate.js']);
						}]
					}
				}
			}
		})


		// Df Excess Invoice Generate
		.state('app.finance.invoice.dfExcessInvoiceGenerate', {
			url: '/invoice/dfExcessInvoiceGenerate',
			data: {
				title: 'DF Excess Invoice Generate'
			},
			views: {
				"content@app": {
					controller: 'dfExcessInvoiceGenerateCtrl',
					templateUrl: 'views/finance/invoice/dfExcessInvoice/dfExcessInvoiceGenerate',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/dfExcessInvoice/dfExcessInvoiceGenerate.js']);
						}]
					}
				}
			}
		})


		// HAP GROUP Invoice Generate
		.state('app.finance.invoice.hapInvoiceGenerate', {
			url: '/invoice/hapInvoiceGenerate',
			data: {
				title: 'HAP Invoice Generate'
			},
			views: {
				"content@app": {
					controller: 'hapInvoiceGenerateCtrl',
					templateUrl: 'views/finance/invoice/hapGroupInvoice/hapGroupInvoiceGenerate',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/hapGroupInvoice/hapGroupInvoiceGenerate.js']);
						}]
					}
				}
			}
		})


		//DF-Exrate Starts
		.state('app.finance.invoice.exrateview', {
			url: '/exrate/exrateview',
			data: {
				title: 'DF Excess Rate'
			},
			views: {
				"content@app": {
					controller: 'exrateCtrl',
					templateUrl: 'views/finance/invoice/exrateview',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/exrateCtrl.js']);
						}]
					}
				}
			}
		})
		// add
		.state('app.finance.invoice.exrateadd', {
			url: '/exrate/exrateAdd',
			data: {
				title: 'DF Excess Rate Add'
			},
			views: {
				"content@app": {
					controller: 'exrateAddCtrl',
					templateUrl: 'views/finance/invoice/exrateAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/exrateAddCtrl.js']);
						}]
					}
				}
			}
		})
		.state('app.finance.invoice.exrateadd-edit', {
			url: '/exrate/exrateEdit/:dfID',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'exrateEditCtrl',
					templateUrl: 'views/finance/invoice/exrateAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/exrateAddCtrl.js']);
						}]
					}
				}
			}
		}).state('app.finance.invoice.exrateQuotView', {
			url: '/exrate/exrateQuotView/:dfID',
			data: {
				title: 'DF Excess Rate View'
			},
			views: {
				"content@app": {
					controller: 'exrateViewCtrl',
					templateUrl: 'views/finance/invoice/dfExrateView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/exrateAddCtrl.js']);
						}]
					}
				}
			}
		})

		//DF-Exrate Ends

		//Tracking Voucher
		.state(
			'app.finance.reports.tracking',
			{
				url: '/reports/Invoice/list',
				data: {
					title: 'Invoice Allocated List'
				},

				views: {
					"content@app": {
						controller: 'invoiceListCtrl',
						templateUrl: 'views/finance/reports/Invoice',
						resolve: {
							deps: ['$ocLazyLoad', function($ocLazyLoad) {
								return $ocLazyLoad.load(['js/app/finance/invoice/invoiceListCtrl.js'])
							}]

						}
					}
				}



			})

		//Company wise and Date wise start


		.state(
			'app.finance.reports.compdatelist',
			{
				url: '/reports/compdatelist/list',
				data: {
					title: 'Company/Datewise List'
				},

				views: {
					"content@app": {
						controller: 'compdatewiselistCtrl',
						templateUrl: 'views/finance/reports/compdatewiselist',
						resolve: {
							deps: ['$ocLazyLoad', function($ocLazyLoad) {
								return $ocLazyLoad.load(['js/app/finance/invoice/compdatewiselistCtrl.js'])
							}]

						}
					}
				}



			})

		//Company wise and Date wise start


		//Company wise and Date wise start


		.state(
			'app.finance.reports.collectionforcast',
			{
				url: '/reports/collectionforcast/list',
				data: {
					title: 'Collection Forecast'
				},

				views: {
					"content@app": {
						controller: 'collectionforcastlistCtrl',
						templateUrl: 'views/finance/reports/schedule/collectionforcastlist',
						resolve: {
							deps: ['$ocLazyLoad', function($ocLazyLoad) {
								return $ocLazyLoad.load(['js/app/finance/invoice/collectionforcastlistCtrl.js'])
							}]

						}
					}
				}



			})

		//Company wise and Date wise start

		// PURCHASE CREDIT NOTE PENDING PAGE 

		.state('app.finance.transaction.purchasecreditNotelist-pending', {
			url: '/transaction/purchasecreditNotelist/pendingDraftList/:formCodeId',
			data: {
				title: 'Pending List'
			},
			views: {
				"content@app": {
					controller: 'purchaseCreditNotePendingDraftCtrl',
					templateUrl: 'views/finance/transaction/purchasecreditNotePendingDraftPage',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/purchaseCreditNoteCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.purchasecreditNotelist.pendingDraftView', {
			url: '/transaction/purchasecreditNotelist/pendingDraftView/:creditNoteNo',
			data: {
				title: 'Pending List View'
			},
			views: {
				"content@app": {
					controller: 'purchaseCreditNotePendingDraftViewCtrl',
					templateUrl: 'views/finance/transaction/purchasecreditNotePendingDraftView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {

							return $ocLazyLoad.load(['js/app/finance/transaction/purchaseCreditNoteCtrl.js'])
						}]

					}
				}
			}
		})

		// END  

		// PURCHASE CREDIT NOTE DRAFT PAGE 

		.state('app.finance.transaction.purchasecreditNotelist-draft', {
			url: '/transaction/purchasecreditNotelist/draft',
			data: {
				title: 'Purchase Invoice Drafts'
			},
			views: {
				"content@app": {
					controller: 'purchasecreditDraftCtrl',
					templateUrl: 'views/finance/transaction/PurchaseCreditDraftList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/purchaseCreditNoteCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.transaction.purchasecreditNotelist-edit', {
			url: '/transaction/purchasecreditNotelisttemp/:creditNoteCode',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'purchasecreditEditDraftCtrl',
					templateUrl: 'views/finance/transaction/PurchaseCreditDraftEdittemp',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/purchaseCreditNoteCtrl.js']);
						}]
					}
				}
			}
		})

		// END

		// ADDED BY SUNDAR FOR VENDOR PORT MAPPING

		.state('app.finance.controlscreen.vendorportmapping', {
			url: '/controlscreen/vendorportmapping',
			data: {
				title: 'Vendor Port Mapping'
			},
			views: {
				"content@app": {
					controller: 'portMappingController',
					templateUrl: 'views/finance/portmapping/portMappingList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/portmapping/portMappingListCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.vendorportmapping.add', {
			url: '/controlscreen/vendorportmapping/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'portMappingAddCtrl',
					templateUrl: 'views/finance/portmapping/portMappingAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/portmapping/portMappingAddCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.vendorportmapping-Edit', {
			url: '/controlscreen/vendorportmapping/edit',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'portMappingEditCtrl',
					templateUrl: 'views/finance/portmapping/portMappingAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/portmapping/portMappingAddCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.vendorportmapping-View', {
			url: '/controlscreen/vendorportmapping/view',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'portMappingEditCtrl',
					templateUrl: 'views/finance/portmapping/portMappingView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/portmapping/portMappingAddCtrl.js']);
						}]
					}
				}
			}
		})

		// END


		.state('app.finance.invoice.dfPurchaseLoadingReport', {
			url: '/invoice/dfPurchaseLoadingReport',
			data: {
				title: 'DF Purchase Loading Report'
			},
			views: {
				"content@app": {
					controller: 'dfPurchaseLoadingReportCtrl',
					templateUrl: 'views/finance/invoice/dfExLoadingReport/dfPurchaseLoadingReport',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/dfExLoadingReport/dfPurchaseLoadingReportCtrl.js']);
						}]
					}
				}
			}
		})

		// Df Excess Loading Report
		.state('app.finance.invoice.dfExcessLoadingReport', {
			url: '/invoice/dfExcessLoadingReport',
			data: {
				title: 'Df Pending Loading Report'
			},
			views: {
				"content@app": {
					controller: 'dfExcessLoadingReportCtrl',
					templateUrl: 'views/finance/invoice/dfExLoadingReport/dfExcessLoadingReport',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/dfExLoadingReport/dfExcessLoadingReportCtrl.js']);
						}]
					}
				}
			}
		})

		// ADDED FOR CONSOLIDATED MSA SUMMARY

		.state('app.finance.transaction.disbursementaccounting.consolidatedMsaSummary', {
			url: '/transaction/accountpayables/disbursementaccounting/consolidatedmsasummary',
			data: {
				title: 'Consolidated MSA Summary'
			},
			views: {
				"content@app": {
					controller: 'consolidatedmsasummarylistCtrl',
					templateUrl: 'views/finance/approvals/consolidatedMsaSummary',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/approvals/consolidatedMsaSummaryListCtrl.js'])
						}]

					}
				}
			}
		})

		// END

		// ADDED FOR CONSOLIDATED DA SUMMARY

		.state('app.finance.transaction.disbursementaccounting.consolidatedDaSummary', {
			url: '/transaction/accountpayables/disbursementaccounting/consolidateddasummary',
			data: {
				title: 'Consolidated DA Summary'
			},
			views: {
				"content@app": {
					controller: 'consolidateddasummarylistCtrl',
					templateUrl: 'views/finance/approvals/consolidatedDaSummary',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/approvals/consolidatedDaSummaryListCtrl.js'])
						}]

					}
				}
			}
		})

		// END

		// ADDED FOR MSA PAGE FILTERING

		.state('app.finance.transaction.disbursementaccounting.msaPageFiltering', {
			url: '/transaction/accountpayables/disbursementaccounting/msapagefiltering',
			data: {
				title: 'MSA Page Filtering'
			},
			views: {
				"content@app": {
					controller: 'msapagefilteringlistctrl',
					templateUrl: 'views/finance/approvals/msaPageFiltering',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/approvals/msaPageFilteringListCtrl.js'])
						}]

					}
				}
			}
		})

		// END

		// ADDED BY GOKUL FOR DA Restriction Mapping

		.state('app.finance.controlscreen.darestrictionmapping', {
			url: '/controlscreen/darestrictionmapping',
			data: {
				title: 'DA Restriction Mapping'
			},
			views: {
				"content@app": {
					controller: 'daRestrictionController',
					templateUrl: 'views/finance/darestriction/daRestrictionList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/darestriction/daRestrictionListCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.darestrictionmapping.add', {
			url: '/controlscreen/darestrictionmapping/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'daRestrictionAddCtrl',
					templateUrl: 'views/finance/darestriction/daRestrictionAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/darestriction/daRestrictionAddCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.darestrictionmapping-Edit', {
			url: '/controlscreen/darestrictionmapping/edit',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'daRestrictionEditCtrl',
					templateUrl: 'views/finance/darestriction/daRestrictionAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/darestriction/daRestrictionAddCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.darestrictionmapping-View', {
			url: '/controlscreen/darestrictionmapping/view',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'daRestrictionEditCtrl',
					templateUrl: 'views/finance/darestriction/daRestrictionView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/darestriction/daRestrictionAddCtrl.js']);
						}]
					}
				}
			}
		})

		// END


		/*   // Df Excess Loading Invoice Generate
		 .state('app.finance.invoice.dfExcessLoadingInvGenerate', {
			 url : '/invoice/dfExcessLoadingInvGenerate',
			 data : {
				 title : 'DF Excess Loading Invoice Generate'
			 },
			 views : {
				 "content@app" : {
					 controller : 'dfExcessLoadingInvGenCtrl',
					 templateUrl : 'views/finance/invoice/dfExLoadingReport/dfExcessLoadingInvGenerate',
					 resolve : {
						 deps : [ '$ocLazyLoad', function($ocLazyLoad) {
							 return $ocLazyLoad.load([ 'js/app/finance/invoice/dfExLoadingReport/dfExcessLoadingInvGenerateCtrl.js' ]);
						 } ]
					 }
				 }
			 }
		 }) */

		// changes made 31-10-2023 by Sathiya for Swap Module from pricing to finance.

		// Swap Master
		.state('app.finance.controlscreen.swap.swapmaster', {
			url: '/swapmaster',
			data: {
				title: 'Swap Master'
			},
			views: {
				"content@app": {
					controller: 'swapMasterListCtrl',
					templateUrl: 'views/salesmarketing/pricing/swapmaster/swapmasterlist',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/salesmarketing/pricing/swapmaster/swapMasterListCtrl.js']);
						}]
					}
				}
			}
		})

		// Swap Master ADD
		.state('app.finance.controlscreen.swap.swapmasteradd', {
			url: '/swapmaster/add',
			data: {
				title: 'Swap Master ADD'
			},
			views: {
				"content@app": {
					controller: 'SwapmasterAddCtrl',
					templateUrl: 'views/salesmarketing/pricing/swapmaster/swapmaster',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/salesmarketing/pricing/swapmaster/swapMasterAddCtrl.js']);
						}]
					}
				}
			}
		})

		// Swap Master Edit
		.state('app.finance.controlscreen.swap.swapmasteredit', {
			url: '/swapmaster/edit',
			data: {
				title: 'Swap Master Edit'
			},
			views: {
				"content@app": {
					controller: 'swapMasterEditCtrl',
					templateUrl: 'views/salesmarketing/pricing/swapmaster/swapmaster',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/salesmarketing/pricing/swapmaster/swapMasterAddCtrl.js']);
						}]
					}
				}
			}
		})
		
		// Swap Master View
		.state('app.finance.controlscreen.swap.swapmasterview', {
			url: '/swapmaster/view',
			data: {
				title: 'Swap Master View'
			},
			views: {
				"content@app": {
					controller: 'swapMasterEditCtrl',
					templateUrl: 'views/salesmarketing/pricing/swapmaster/swapmasterview',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/salesmarketing/pricing/swapmaster/swapMasterAddCtrl.js']);
						}]
					}
				}
			}
		})

		// Swap Decelaration
		.state('app.finance.controlscreen.swap.swapdeclaration', {
			url: '/swapdeclaration/list',
			data: {
				title: 'Swap declaration'
			},
			views: {
				"content@app": {
					controller: 'SwapdeclarationListCtrl',
					templateUrl: 'views/salesmarketing/pricing/swapdeclaration/swapDeclarationListNew',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/salesmarketing/pricing/swapdeclarationCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.swap.swapdeclarationAdd', {
			url: '/swapdeclaration/add/:swapId/:swapType',
			data: {
				title: 'Swap declaration Add'
			},
			views: {
				"content@app": {
					controller: 'SwapdeclarationAddCtrl',
					templateUrl: 'views/salesmarketing/pricing/swapdeclaration/swapDecleration',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/salesmarketing/pricing/swapdeclarationCtrl.js']);
						}]
					}
				}
			}
		})
		.state('app.finance.controlscreen.swap.swapdeclarationedit', {
			url: '/swapdeclaration/edit/:swapNo',
			data: {
				title: 'Swap declaration Edit'
			},
			views: {
				"content@app": {
					controller: 'SwapdeclarationEditCtrl',
					templateUrl: 'views/salesmarketing/pricing/swapdeclaration/swapDecleration',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/salesmarketing/pricing/swapdeclarationCtrl.js']);
						}]
					}
				}
			}
		})
		
		.state('app.finance.controlscreen.swap.swapdeclarationview', {
			url: '/swapdeclaration/view/:swapNo',
			data: {
				title: 'Swap declaration View'
			},
			views: {
				"content@app": {
					controller: 'SwapdeclarationEditCtrl',
					templateUrl: 'views/salesmarketing/pricing/swapdeclaration/swapDeclerationView',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/salesmarketing/pricing/swapdeclarationCtrl.js']);
						}]
					}
				}
			}
		})

		// Swap Excess Rate
		.state('app.finance.controlscreen.swap.swapexcessrateadd', {
			url: '/swapexcessrate/add/:swapNo/:swapDec/:swapType',
			data: {
				title: 'Swap Excess Rate ADD'
			},
			views: {
				"content@app": {
					controller: 'swapExcessRateAddCtrl',
					templateUrl: 'views/salesmarketing/pricing/swapmaster/swapExcessRateAdd',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/salesmarketing/pricing/swapmaster/swapExcessRateAddCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.swap.swapexcessrateedit', {
			url: '/swapexcessrate/edit/:swapNo',
			data: {
				title: 'Swap Excess Rate Edit'
			},
			views: {
				"content@app": {
					controller: 'swapExcessRateEditCtrl',
					templateUrl: 'views/salesmarketing/pricing/swapmaster/swapExcessRateAdd',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/salesmarketing/pricing/swapmaster/swapExcessRateAddCtrl.js']);
						}]
					}
				}
			}
		})

		// Swap Excess Rate Report
		.state('app.finance.controlscreen.swap.swapexcessreport', {
			url: '/swapexcessreport',
			data: {
				title: 'Swap Excess Report'
			},
			views: {
				"content@app": {
					controller: 'swapExcessReportNewCtrl',
					templateUrl: 'views/salesmarketing/pricing/swapExcessReport/SwapExcessReportNew',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/salesmarketing/pricing/swapExcessReport/SwapExcessReportNew.js']);
						}]
					}
				}
			}
		})

		//Freight tax Tariff
		.state('app.finance.controlscreen.freighttax', {
			url: '/controlscreen/freighttaxlist',
			data: {
				title: 'Freight tax Tariff'
			},
			views: {
				"content@app": {
					controller: 'freighttaxListCtrl',
					templateUrl: 'views/operations/transhipment/freighttaxList',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/operations/trashipment/freighttaxListCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.freighttaxAdd', {
			url: '/controlscreen/freighttaxAdd',
			data: {
				title: 'Freight tax Tariff'
			},
			views: {
				"content@app": {
					controller: 'freighttaxAddCtrl',
					templateUrl: 'views/operations/transhipment/freighttaxAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/operations/trashipment/freighttaxCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.freighttaxEdit', {

			url: '/freighttaxlist/freighttaxedit/:rateControlCode',
			data: {
				title: 'Freight tax Tariff'
			},
			views: {
				"content@app": {
					controller: 'freighttaxEditCtrl',
					templateUrl: 'views/operations/transhipment/freighttaxAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/operations/trashipment/freighttaxCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.freighttaxView', {

			url: '/freighttaxlist/freighttaxview/:rateControlCode',
			data: {
				title: 'Freight tax Tariff'
			},
			views: {
				"content@app": {
					controller: 'freighttaxViewCtrl',
					templateUrl: 'views/operations/transhipment/freighttaxView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/operations/trashipment/freighttaxCtrl.js'])
						}]
					}
				}
			}
		})

		//end

		//AQABA Tariff
		.state('app.finance.controlscreen.aqabatariff', {
			url: '/controlscreen/aqabatarifflist',
			data: {
				title: 'AQABA Tariff'
			},
			views: {
				"content@app": {
					controller: 'aqabatariffListCtrl',
					templateUrl: 'views/operations/transhipment/aqabatariffList',
					resolve: {

						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/operations/trashipment/aqabatariffListCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.aqabatariffAdd', {
			url: '/controlscreen/aqabatariffAdd',
			data: {
				title: 'AQABA Tariff'
			},
			views: {
				"content@app": {
					controller: 'aqabatariffAddCtrl',
					templateUrl: 'views/operations/transhipment/aqabatariffAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/operations/trashipment/aqabatariffCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.aqabatariffEdit', {

			url: '/aqabatarifflist/aqabatariffedit/:rateControlCode',
			data: {
				title: 'AQABA Tariff'
			},
			views: {
				"content@app": {
					controller: 'aqabatariffEditCtrl',
					templateUrl: 'views/operations/transhipment/aqabatariffAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/operations/trashipment/aqabatariffCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.aqabatariffView', {

			url: '/aqabatarifflist/aqabatariffview/:rateControlCode',
			data: {
				title: 'AQABA Tariff'
			},
			views: {
				"content@app": {
					controller: 'aqabatariffViewCtrl',
					templateUrl: 'views/operations/transhipment/aqabatariffView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/operations/trashipment/aqabatariffCtrl.js'])
						}]
					}
				}
			}
		})

		//end

		//Safeen Invoice
		.state('app.finance.invoice.safeenInvoiceView', {
			url: '/invoice/safeeninvoiceview',
			data: {
				title: 'Safeen Invoice View'
			},
			views: {
				"content@app": {
					controller: 'safeeninvoiceController',
					templateUrl: 'views/finance/invoice/safeenInvoiceView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/safeenInvoiceCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.safeenInvoiceDraft', {
			url: '/invoice/invoicedraftview',
			data: {
				title: 'Safeen Invoice Draft List'
			},
			views: {
				"content@app": {
					controller: 'safeeninvoiceDraftController',
					templateUrl: 'views/finance/invoice/safeenInvoiceDraftList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/safeenInvoiceCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.safeenInvoiceDraftAdd', {
			url: '/invoice/invoicedraftadd/:InvoiceNo',
			data: {
				title: 'Safeen Invoice Draft Add'
			},
			views: {
				"content@app": {
					controller: 'safeeninvoiceDraftAddController',
					templateUrl: 'views/finance/invoice/safeenInvoiceDraftAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/safeenInvoiceCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.safeenInvoiceViewPage', {
			url: '/invoice/safeenInvoiceView/:invoiceNo',
			data: {
				title: 'Safeen Invoice View '
			},
			views: {
				"content@app": {
					controller: 'safeeninvoiceController',
					templateUrl: 'views/finance/invoice/safeenInvoiceViewPage',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/safeenInvoiceCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.safeenInvoiceCnList', {
			url: '/invoice/CNView',
			data: {
				title: 'Safeen Invoice Credit Note List'
			},
			views: {
				"content@app": {
					controller: 'safeeninvoiceCNController',
					templateUrl: 'views/finance/invoice/safeenInvoiceCNList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/safeenInvoiceCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.safeenCreditNoteInvoiceView', {
			url: '/invoice/safeenCNInvoiceView/:creditnoteno',
			data: {
				title: 'Safeen Credit Note Account View'
			},
			views: {
				"content@app": {
					controller: 'safeeninvoiceCNController',
					templateUrl: 'views/finance/invoice/safeenCreditNoteInvoiceViewPage',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/safeenInvoiceCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.safeenCreditNoteInvoiceAdd', {
			url: '/invoice/safeenCNInvoiceView/:creditnoteno',
			data: {
				title: 'Safeen Credit Note Add'
			},
			views: {
				"content@app": {
					controller: 'safeeninvoiceCNAddCtrl',
					templateUrl: 'views/finance/invoice/safeenInvoiceCreditNoteAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/safeenInvoiceCtrl.js']);
						}]
					}
				}
			}
		})


		//Safeen SIN Invoice
		.state('app.finance.invoice.safeenSINInvoiceView', {
			url: '/invoice/safeenSINinvoiceview',
			data: {
				title: 'Singapore Safeen Invoice View'
			},
			views: {
				"content@app": {
					controller: 'safeeninvoiceSINController',
					templateUrl: 'views/finance/invoice/safeenSINInvoiceView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/safeenSINInvoiceCtrl.js']);
						}]
					}
				}
			}
		})


		.state('app.finance.invoice.safeenSINInvoiceDraft', {
			url: '/invoice/invoiceSINdraftview',
			data: {
				title: 'Singapore Safeen Invoice Draft List'
			},
			views: {
				"content@app": {
					controller: 'safeeninvoiceSINDraftController',
					templateUrl: 'views/finance/invoice/safeenInvoiceSINDraftList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/safeenSINInvoiceCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.safeenGeneralSinInvoiceDraft', {
			url: '/invoice/safeenGeneralSinInvoiceDraft',
			data: {
				title: 'Singapore Safeen General Invoice Draft List'
			},
			views: {
				"content@app": {
					controller: 'safeenGeneralSinInvoiceDraftController',
					templateUrl: 'views/finance/invoice/safeenGeneralSinInvoiceDraft',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/safeenGeneralSinInvoiceCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.safeenGeneralSinInvoiceList', {
			url: '/invoice/safeenGeneralSinInvoiceList',
			data: {
				title: 'Singapore General Safeen Invoice List'
			},
			views: {
				"content@app": {
					controller: 'safeenGeneralSinInvoiceController',
					templateUrl: 'views/finance/invoice/safeenGeneralSinInvoiceList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/safeenGeneralSinInvoiceCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.safeenGeneralSinInvoiceAdd', {
			url: '/invoice/safeenGenaralinvoiceadd/:InvoiceNo',
			data: {
				title: 'Singapore Safeen Invoice Draft Add'
			},
			views: {
				"content@app": {
					controller: 'safeenGeneralSinInvoiceAddController',
					templateUrl: 'views/finance/invoice/safeenGeneralSinInvoiceAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/safeenGeneralSinInvoiceCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.safeenGeneralInvoiceSinView', {
			url: '/invoice/safeenGeneralInvoiceSinView/:invoiceNo',
			data: {
				title: 'Singapore Safeen General Invoice View '
			},
			views: {
				"content@app": {
					controller: 'safeenGeneralSinInvoiceController',
					templateUrl: 'views/finance/invoice/safeenGeneralInvoiceSinView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/safeenGeneralSinInvoiceCtrl.js']);
						}]
					}
				}
			}
		})


		.state('app.finance.invoice.safeenSINInvoiceDraftAdd', {
			url: '/invoice/invoicesindraftadd/:InvoiceNo',
			data: {
				title: 'Singapore Safeen Invoice Draft Add'
			},
			views: {
				"content@app": {
					controller: 'safeeninvoiceSINDraftAddController',
					templateUrl: 'views/finance/invoice/safeenSINInvoiceDraftAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/safeenSINInvoiceCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.safeenSINInvoiceViewPage', {
			url: '/invoice/safeenSINInvoiceView/:invoiceNo',
			data: {
				title: 'Singapore Safeen Invoice View '
			},
			views: {
				"content@app": {
					controller: 'safeeninvoiceSINController',
					templateUrl: 'views/finance/invoice/safeenSINInvoiceViewPage',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/safeenSINInvoiceCtrl.js']);
						}]
					}
				}
			}
		})


		.state('app.finance.invoice.safeenSINInvoiceCnList', {
			url: '/invoice/cnSINView',
			data: {
				title: 'Singapore Safeen Invoice Credit Note List'
			},
			views: {
				"content@app": {
					controller: 'safeeninvoiceSINcnController',
					templateUrl: 'views/finance/invoice/safeenSINInvoiceCNList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/safeenSINInvoiceCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.safeenCreditNoteSINInvoiceView', {
			url: '/invoice/cnInvSINView/:creditnoteno',
			data: {
				title: 'Safeen Singapore Credit Note Account View'
			},
			views: {
				"content@app": {
					controller: 'safeeninvoiceSINcnController',
					templateUrl: 'views/finance/invoice/safeenCreditNoteSINInvoiceViewPage',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/safeenSINInvoiceCtrl.js']);
						}]
					}
				}
			}
		})


		.state('app.finance.invoice.safeenCreditNoteSINView', {
			url: '/invoice/safeenCreditNoteSINView/:invoiceNo',
			data: {
				title: 'Singapore Safeen CN View '
			},
			views: {
				"content@app": {
					controller: 'safeeninvoiceCNViewSINController',
					templateUrl: 'views/finance/invoice/safeenCreditNoteSINView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/safeenSINInvoiceCtrl.js']);
						}]
					}
				}
			}
		})


		.state('app.finance.invoice.safeenCreditNoteSINInvoiceAdd', {
			url: '/invoice/safeenCreditNoteSINInvoiceAdd/:creditnoteno',
			data: {
				title: 'Singapore Safeen Invoice Draft Add'
			},
			views: {
				"content@app": {
					controller: 'safeeninvoiceSINcnAddController',
					templateUrl: 'views/finance/invoice/safeenCreditNoteSINInvoiceAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/safeenSINInvoiceCtrl.js']);
						}]
					}
				}
			}
		})


		// Safeen MLO mapping Starts

		.state('app.finance.controlscreen.safeenmlomapping', {
			url: '/controlscreen/safeenmlomapping/list',
			data: {
				title: 'MARSALINER - Safeen MLO Mapping'
			},
			views: {
				"content@app": {
					controller: 'safeenMloMapListCtrl',
					templateUrl: 'views/finance/controlscreen/safeenMloMap/safeenMloMapList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/safeenMloMap/safeenMloMapCtrl.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.safeenmlomapping.add', {
			url: '/controlscreen/safeenMloMapping/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'SafeenMloMapAddCtrl',
					templateUrl: 'views/finance/controlscreen/safeenMloMap/safeenMloMapAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/safeenMloMap/safeenMloMapCtrl.js']);
						}]
					}
				}
			}
		})
		// End

		// ADDED BY SUNDAR FOR COASTAL COMMISSION MODULE

		.state('app.finance.controlscreen.coastalCommission', {
			url: '/controlscreen/coastalCommission',
			data: {
				title: 'Coastal Commission'
			},
			views: {
				"content@app": {
					controller: 'coastalCommissionListCtrl',
					templateUrl: 'views/finance/controlscreen/coastalcommission/coastalCommissionList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/coastalcommission/coastalCommissionList.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.controlscreen.coastalCommission.add', {
			url: '/controlscreen/coastalCommission/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'coastalCommissionAddCtrl',
					templateUrl: 'views/finance/controlscreen/coastalcommission/coastalCommissionAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/coastalcommission/coastalCommissionAdd.js'])
						}]
					}
				}
			}
		})

        .state('app.finance.controlscreen.coastalCommission-View', {
            url: '/controlscreen/coastalCommission/View',
            data: {
                title: 'Coastal Commission View'
            },
            views: {
                "content@app": {
                    controller: 'coastalCommissionViewCtrl',
                    templateUrl: 'views/finance/controlscreen/coastalcommission/coastalCommissionView',
                    resolve: {
                        deps: ['$ocLazyLoad', function($ocLazyLoad) {
                            return $ocLazyLoad.load(['js/app/finance/controlscreen/coastalcommission/coastalCommissionList.js'])
                        }]
                    }
                }
            }
        })

		// Swap Excess Invoice Generate
		.state('app.finance.controlscreen.swap.swapExcessInvoiceGen', {
			url: '/swapExcessInvoiceGen',
			data: {
				title: 'SWAP Excess Invoice Generate'
			},
			views: {
				"content@app": {
					controller: 'swapExcessInvoiceGenCtrl',
					templateUrl: 'views/finance/invoice/swapExcess/swapExcessInvoiceGenPage',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/swapExcess/swapExcessInvoiceGenPage.js']);
						}]
					}
				}
			}
		})
		.state('app.finance.controlscreen.swap.swapExcessInvoiceGen-view', {
			url: '/swapExcessInvoiceGen/view',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'swapExcessInvoiceGenCtrl',
					templateUrl: 'views/finance/invoice/swapExcess/swapExcessInvoiceGenPopUp',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/swapExcess/swapExcessInvoiceGenPage.js']);
						}]
					}
				}
			}
		})
		// END

		.state('app.finance.transaction.journalvoucher.copyJV', {
			url: '/transaction/journalvoucher/copyJV/:cust/:voyage',
			data: {
				title: 'Draft View'
			},
			views: {
				"content@app": {
					controller: 'dfExcessLoadingReportJVCtrl',
					templateUrl: 'views/finance/transaction/journalVoucherDFView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/dfExLoadingReport/dfExcessLoadingReportCtrl.js'])
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.dfPendingInvoiceGenerate', {
			url: '/invoice/dfPendingInvoiceGenerate',
			data: {
				title: 'DF Pending Invoice Generate'
			},
			views: {
				"content@app": {
					controller: 'dfPendingInvoiceGenerateCtrl',
					templateUrl: 'views/finance/invoice/dfExcessInvoice/dfPendingInvGen',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/dfExcessInvoice/dfPendingInvGen.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.dfPurchasePendingInvoiceGenerate', {
			url: '/invoice/dfPendingPurchaseInvoiceGenerate',
			data: {
				title: 'DF Pending Purchase Invoice Generate'
			},
			views: {
				"content@app": {
					controller: 'dfPendingPurchaseInvoiceGenerateCtrl',
					templateUrl: 'views/finance/invoice/dfExcessInvoice/dfPendingPurchaseInvGen',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/dfExcessInvoice/dfPendingPurchaseInvGen.js']);
						}]
					}
				}
			}
		})
		
		.state('app.finance.invoice.dfPurchaseLoadingReport.view', {
			url: '/invoice/dfPurchaseLoadingReport/view/',
			data: {
				title: 'DF Purchase Loading Report View'
			},
			views: {
				"content@app": {
					controller: 'dfPurchaseLoadingReportViewCtrl',
					templateUrl: 'views/finance/invoice/dfExLoadingReport/dfPurchaseLoadingReportView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/dfExLoadingReport/dfPurchaseLoadingReportCtrl.js']);
						}]
					}
				}
			}
		})
		
		.state('app.finance.invoice.dfExcessLoadingReport.view', {
			url: '/invoice/dfExcessLoadingReport/view',
			data: {
				title: 'DF Excess Loading Report View'
			},
			views: {
				"content@app": {
					controller: 'dfExcessLoadingReportViewCtrl',
					templateUrl: 'views/finance/invoice/dfExLoadingReport/dfExcessLoadingReportView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/dfExLoadingReport/dfExcessLoadingReportCtrl.js']);
						}]
					}
				}
			}
		})


		//DF INVOICE GENERATE
		.state('app.finance.invoice.generalinvoicedfadd', {
			url: '/invoice/generalinvoice/addDF/:quotNo/:quotType/:voyage/:mlostr',
			data: {
				title: 'General Invoice DF View'
			},
			views: {
				"content@app": {
					controller: 'dfInvoiceGenCtrl',
					templateUrl: 'views/finance/invoice/generalInvoice/generalInvoiceDFView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/dfExcessInvoice/dfPendingInvGen.js'])
						}]
					}
				}
			}
		})
		
		.state('app.finance.invoice.purchaseinvoicegenerate', {
			url: '/invoice/purchaseinvoice/addDF/:quotNo/:qtype/:supplier/:voyage',
			data: {
				title: 'Voyage Provisional Allocation DF View'
			},
			views: {
				"content@app": {
					controller: 'dfProvisionalAllocationCtrl',
					templateUrl: 'views/finance/invoice/generalInvoice/voyageProvisionalAllocationDFView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/dfExcessInvoice/dfPendingPurchaseInvGen.js'])
						}]
					}
				}
			}
		})
		
		
		//GENERAL INVOICE DRAFT (REQUESTE ON - 09-02-2024 BY BINU FOR SWAP/DF/COSTAL COMMISSION)
		.state('app.finance.invoice.generalinvoicedraft', {
			url: '/invoice/generalinvoice/draft',
			data: {
				title: 'General Invoice Draft'
			},
			views: {
				"content@app": {
					controller: 'generalInvoiceDraftCtrl',
					templateUrl: 'views/finance/invoice/generalInvoice/generalInvoiceDraftList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/generalInvoiceDraftListCtrl.js'])
						}]
					}
				}
			}
		})
		
		.state('app.finance.invoice.generalinvoicedraft.view', {
			url: '/invoice/generalinvoice/draft/View/:invoiceNo',
			data: {
				title: 'General Invoice Draft View'
			},
			views: {
				"content@app": {
					controller: 'generalInvoiceDraftViewCtrl',
					templateUrl: 'views/finance/invoice/generalInvoice/generalInvoiceDraftView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/generalInvoiceDraftListCtrl.js'])
						}]
					}
				}
			}
		})
		
		//DF Approved Loadings
		.state('app.finance.invoice.dfExcessLoadingReport.apprlist', {
			url: '/invoice/dfExcessLoadingReport/apprlist',
			data: {
				title: 'DF Approved Loadings'
			},
			views: {
				"content@app": {
					controller: 'dfExcessLoadingReportApprCtrl',
					templateUrl: 'views/finance/invoice/dfExLoadingReport/dfApprovedLoadingList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/dfExLoadingReport/dfExcessLoadingReportCtrl.js']);
						}]
					}
				}
			}
		})
		
		//	SwapPurchaseExcessInvoiceGenerate
	//	Start
		
	.state('app.finance.controlscreen.swap.swapPurchaseExcessInvoiceGen', {
			url: '/swapPurchaseExcessInvoiceGen',
			data: {
				title: 'SWAP Purchase Excess Invoice Generate'
			},
			views: {
				"content@app": {
					controller: 'swapExcessPurchaseInvoiceGenCtrl',
					templateUrl: 'views/finance/invoice/swapPurchaseExcess/swapPurchaseExcessInvoiceGenPage',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/swapPurchaseExcess/swapPurchaseExcessInvoiceGenPage.js']);
						}]
					}
				}
			}
		})
		.state('app.finance.controlscreen.swap.swapPurchaseExcessInvoiceGen-view', {
			url: '/swapPurchaseExcessInvoiceGen/view',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'swapExcessPurchaseInvoiceGenCtrl',
					templateUrl: 'views/finance/invoice/swapPurchaseExcess/swapPurchaseExcessInvoiceGenPopUp',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/swapPurchaseExcess/swapPurchaseExcessInvoiceGenPage.js']);
						}]
					}
				}
			}
		})   
		
		.state('app.finance.invoice.dfExcessLoadingReport.viewBox', {
			url: '/invoice/dfExcessLoadingReport/viewBox',
			data: {
				title: 'DF Excess Loading Report BOX View'
			},
			views: {
				"content@app": {
					controller: 'dfExcessLoadingReportBoxViewCtrl',
					templateUrl: 'views/finance/invoice/dfExLoadingReport/dfExcessLoadingReportBoxView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/dfExLoadingReport/dfExcessLoadingReportCtrl.js']);
						}]
					}
				}
			}
		})
		
		//Jakarta THC
		
		.state('app.finance.invoice.jakartathcInvoice.search', {
			url: '/invoice/jakartathcInvoice/search',
			data: {
				title: 'Generate THC Invoice(Jakarta)'
			},
			views: {
				"content@app": {
					controller: 'thcInvoiceSearchCtrl',
					templateUrl: 'views/finance/invoice/phcinvoice/thcInvoiceNewSearch',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/phcinvoice/thcinvoicenewSearchctrl.js'])
						}]
					}
				}
			}
		})
		
		//Jakarta THC End



   //	End
   
   // HAP GROUP Invoice Generate
		.state('app.finance.invoice.maerskInvoiceGenerate', {
			url: '/invoice/maerskInvoiceGenerate',
			data: {
				title: 'MAERSK Invoice Generate'
			},
			views: {
				"content@app": {
					controller: 'maershInvoiceGenerateCtrl',
					templateUrl: 'views/finance/invoice/maerskGroupInvoice/maerskGroupInvoiceGenerate',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/maerskGroupInvoice/maerskGroupInvoiceGenerate.js']);
						}]
					}
				}
			}
		})


		// Cost Completion Closure start

		.state('app.finance.reports.expense.costcompletClosuresearch', {
			url: '/reports/expense/costcompletClosuresearch',
			data: {
				title: 'Cost Completion & Closure'
			},
			views: {
				"content@app": {
					controller: 'costcompletClosureSearchCtrl',
					templateUrl: 'views/finance/reports/Expense/costCompletionClosureSearch',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/Expense/costcompletClosureCtrl.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.reports.expense.costcompletClosureadd', {
			url: '/reports/expense/costcompletClosure/add',
			data: {
				title: 'Cost Completion & Closure Pending Provisions'
			},
			views: {
				"content@app": {
					controller: 'costcompletClosureAddCtrl',
					templateUrl: 'views/finance/reports/Expense/costCompletionClosureAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/Expense/costcompletClosureCtrl.js'])
						}]

					}
				}
			}
		})

		.state('app.finance.reports.expense.costcompletClosureview', {
			url: '/reports/expense/costcompletClosure/view',
			data: {
				title: 'Cost Completion & Closure View'
			},
			params: {
				vessel: null,
				voyage: null,
				year: null,
				week: null,
			},
			views: {
				"content@app": {
					controller: 'costcompletClosureAddCtrl',
					templateUrl: 'views/finance/reports/Expense/costCompletionClosureView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/Expense/costcompletClosureCtrl.js'])
						}]

					}
				}
			}
		})
	// Cost Completion closure End
	
	
	///Other Cost Estimates
	
	
	.state('app.finance.controlscreen.otherCostestimates', {
			url: '/controlscreen/otherCostestimatesList',
			data: {
				title: 'Estimates'
			},
			views: {
				"content@app": {
					controller: 'otherCostestimateListCtrl',
					templateUrl: 'views/finance/controlscreen/estimates/otherCostEstimates',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/estimates/otherCostEstimatesListCtrl.js']);
						}]
					}
				}
			}
		})
		
		.state('app.finance.controlscreen.otherCostestimates-add', {
			url: '/controlscreen/otherCostestimatesAdd',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'otherCostestimatesAddCtrl',
					templateUrl: 'views/finance/controlscreen/estimates/otherCostEstimatesAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/estimates/otherCostEstimatesAddCtrl.js']);
						}]
					}
				}
			}
		})
		
		
		.state('app.finance.controlscreen.otherCostestimates-edit', {
			url: '/controlscreen/otherCostestimatesEdit/:id',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'otherCostestimatesAddCtrl',
					templateUrl: 'views/finance/controlscreen/estimates/otherCostEstimatesAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/estimates/otherCostEstimatesAddCtrl.js'])
						}]
					}
				}
			}
		})
		
		.state('app.finance.controlscreen.otherCostestimates-view', {
			url: '/controlscreen/otherCostestimatesView/:id',
			data: {
				title: 'View'
			},
			views: {
				"content@app": {
					controller: 'estimatesViewCtrl',
					templateUrl: 'views/finance/controlscreen/estimates/otherCostEstimatesView',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/estimates/otherCostEstimatesAddCtrl.js'])
						}]
					}
				}
			}
		})
		
		// Copy of Journal voucher Draft Approval for Cost Closure module - difference is ID's will be harcoded here
		.state('app.finance.transaction.journalvoucher.costClosureDraftApprovel', {
			url: '/transaction/journalvoucher/costClosureDraftApprovel/:jvNumber1',
			data: {
				title: 'costClosureDraftApprovel'
			},
			views: {
				"content@app": {
					controller: 'journalVoucherCtrlAdd',
					templateUrl: 'views/finance/transaction/ccJournalVoucherApprovel',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/journalVoucherCtrlAdd.js'])
						}]
					}
				}
			}
		})
		
		//Correction Request Changes
		
		.state('app.finance.controlscreen.estimatesAfterCorrection', {
			url: '/controlscreen/estimatesAfterCorrection',
			data: {
				title: 'Estimates'
			},
			views: {
				"content@app": {
					controller: 'estimatesAfterCorrectionListCtrl',
					templateUrl: 'views/finance/controlscreen/estimatesAfterCorrection/estimatesAfterCorrectionList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/controlscreen/estimatesAfterCorrection/estimatesAfterCorrectionListCtrl.js']);
						}]
					}
				}
			}
		})
		
		/*
		 * Freight Manifest NEW (Based on Sherry Request)
		 */

		.state('app.finance.transaction.freightmanifest.searchNew', {
			url: '/transaction/freightmanifest/searchNew',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'freightManifestNewCtrl',
					templateUrl: 'views/finance/transaction/FreightManifestSearchNew',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/FreightManifestNewCtrl.js'])
						}]
					}
				}
			}
		})
		
		.state('app.finance.transaction.freightmanifest.viewNew', {
			url: '/transaction/freightmanifest/viewNew',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'freightManifestReportNewCtrl',
					templateUrl: 'views/finance/transaction/FreightManifestViewNew',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/FreightManifestNewCtrl.js'])
						}]
					}
				}
			}
		})
		
		//DF Proforma Invoice Generate

		.state('app.finance.invoice.dfproformaInvoiceGenerate', {
			url: '/invoice/dfproformaInvoiceGenerate',
			data: {
				title: ' DF Proforma Invoice Generate'
			},
			views: {
				"content@app": {
					controller: 'dfproformaInvoiceGenerateCtrl',
					templateUrl: 'views/finance/invoice/proformaInvoice/dfproformaInvoiceGenerate',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/proformaInvoice/dfproformaInvoiceGenerate.js']);
						}]
					}
				}
			}
		}).state('app.finance.invoice.dfproformaInvoicePendingList', {
			url: '/invoice/dfproformaInvoicePendingList',
			data: {
				title: 'DF Proforma Invoice Generate'
			},
			views: {
				"content@app": {
					controller: 'dfproformaInvoiceGenerateListCtrl',
					templateUrl: 'views/finance/invoice/proformaInvoice/dfproformaInvoiceGenerateList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/proformaInvoice/dfproformaInvoiceGenerate.js']);
						}]
					}
				}
			}
		})

		.state('app.finance.invoice.dfproformaInvoiceSavedList', {
			url: '/invoice/dfproformaInvoiceSavedList',
			data: {
				title: 'DF Proforma Invoice List'
			},
			views: {
				"content@app": {
					controller: 'dfproformaInvoiceSavedListCtrl',
					templateUrl: 'views/finance/invoice/proformaInvoice/dfproformaInvoiceSavedList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/proformaInvoice/dfproformaInvoiceGenerate.js']);
						}]
					}
				}
			}
		})
		
		// DF Proforma Invoice Generate
		
		// Freight Manifest for Indian Ports - 02/07/2025 - Start
		
		.state('app.finance.transaction.freightmanifest.searchInd', {
			url: '/transaction/freightmanifest/searchInd',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'freightManifestIndCtrl',
					templateUrl: 'views/finance/transaction/FreightManifestSearchInd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/FreightManifestIndCtrl.js'])
						}]
					}
				}
			}
		})
		
		// Freight Manifest for Indian Ports - 02/07/2025 - END
		
		
		// payer and vendor
		.state('app.finance.invoice.einvoice.vendor', {
			url: '/invoice/vendor/vendorlist',
			data: {
				title: 'E-Invoice Vendor List'
			},
			views: {
				"content@app": {
					controller: 'vendorListCtrl',
					templateUrl: 'views/finance/invoice/einvoice/vendorList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/einvoice/vendorCtrl.js'])
						}]
					}
				}
			}
		})
		
		// payer and vendor
		.state('app.finance.invoice.einvoice.vendoredit', {
			url: '/invoice/vendor/vendorEdit/:vendorCode',
			data: {
				title: 'E-Invoice Vendor Edit'
			},
			views: {
				"content@app": {
					controller: 'vendorEditCtrl',
					templateUrl: 'views/finance/invoice/einvoice/vendorEdit',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/einvoice/vendorCtrl.js'])
						}]
					}
				}
			}
		})
		
		// payer and vendor
		.state('app.finance.invoice.einvoice.payer', {
			url: '/invoice/payer/payerlist',
			data: {
				title: 'E-Invoice Payer List'
			},
			views: {
				"content@app": {
					controller: 'payerListCtrl',
					templateUrl: 'views/finance/invoice/einvoice/payerList',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/einvoice/payerCtrl.js'])
						}]
					}
				}
			}
		})
		
		// payer and vendor
		.state('app.finance.invoice.einvoice.payerdit', {
			url: '/invoice/payer/payerEdit/:payerCode',
			data: {
				title: 'E-Invoice Payer Edit'
			},
			views: {
				"content@app": {
					controller: 'payerEditCtrl',
					templateUrl: 'views/finance/invoice/einvoice/payerEdit',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/invoice/einvoice/payerCtrl.js'])
						}]
					}
				}
			}
		})
		
		// added by vijay 
		
		.state('app.finance.transaction.openBalanceUpload.list', {
			url: '/transaction/openingbalance/list',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'openingBalanceListCtrl',
					templateUrl: 'views/finance/transaction/openingBalanceUpload',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/openingBalance/openingBalanceListCtrl.js'])
						}]
					}
				}
			}
		})
		
		.state('app.finance.transaction.openBalanceUpload.add', {
			url: '/transaction/openingbalance/add',
			data: {
				title: 'Add'
			},
			views: {
				"content@app": {
					controller: 'openingBalanceAddCtrl',
					templateUrl: 'views/finance/transaction/openingBalanceAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/openingBalance/openingBalanceAddCtrl.js'])
						}]
					}
				}
			}
		})
		
		.state('app.finance.transaction.openBalanceUpload.edit', {
			url: '/transaction/openingbalance/edit',
			data: {
				title: 'Edit'
			},
			views: {
				"content@app": {
					controller: 'openingBalanceAddCtrl',
					templateUrl: 'views/finance/transaction/openingBalanceAdd',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/openingBalance/openingBalanceAddCtrl.js'])
						}]
					}
				}
			}
		})
		
		.state('app.finance.transaction.openBalanceUpload.editGL', {
			url: '/transaction/openingbalance/editGL/:openingBalanceGL',
			data: {
				title: 'Edit'
			},
		    params: {
		        openingBalanceGL: {
		            value: null,
		            squash: true,
		            raw: true  // This treats the parameter as raw, not encoding slashes
		        }
		    },
			views: {
				"content@app": {
					controller: 'openingBalanceEditGlCtrl',
					templateUrl: 'views/finance/transaction/openingBalanceGl',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/openingBalance/openingBalanceGl.js'])
						}]
					}
				}
			}
		})
		
		.state('app.finance.transaction.openBalanceUpload.jvList', {
			url: '/transaction/openingbalance/jvlist',
			data: {
				title: 'List'
			},
			views: {
				"content@app": {
					controller: 'openingBalanceListCtrl',
					templateUrl: 'views/finance/transaction/openingBalanceUploadJv',
					resolve: {
						deps: ['$ocLazyLoad', function($ocLazyLoad) {
							return $ocLazyLoad.load(['js/app/finance/transaction/openingBalance/openingBalanceListCtrl.js'])
						}]
					}
				}
			}
		})

			  

}]);