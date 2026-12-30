'use strict';

app.controller('customerAddCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $filter, sharedProperties, $state, $stateParams, $q) {
	

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.rowCollection1 = [];
    $scope.displayedCollection1 = [];
    $scope.rowCollection2 = [];
    $scope.displayedCollection2 = [];
    $scope.rowCollection3 = [];
    $scope.displayedCollection3 = [];
    $scope.rowCollection9 = [];
    $scope.rowCollection10 = [];
    $scope.displayedCollection9 = [];
    $scope.displayedCollection12 = [];
    $scope.displayedCollection21 = [];
	//cancel
	$scope.cancel = function() {
    	$state.go("app.crm.customer.list");  
    }
    $('#tb_fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $('#tb_dateofbirth').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
	//ng-model Name's
    
    var months = ['JAN', 'FEB', 'MAR', 'APR', 'MAY', 'JUN', 'JUL', 'AUG', 'SEP', 'OCT', 'NOV', 'DEC'];
    var date = new Date();

   // document.getElementById('date').innerHTML = months[date.getMonth()] + ' ' + date.getFullYear();
    $scope.crCheck =  true ;
      	   if ( $('#isVend').val() =='Y'){
	 $scope.crCheck =  false ;
    }


	$scope.customer = {	
			crdays:'',
			dateofbirth:'',
		   custCode:'',
		   custname :'',
		   custshortname:'', 
		   address:'',
		   approvedDays:'',
		   approvedValue:'',
		   creditAprovedBy:'',
		   validTill:'',
		   officeno :'',
		   area :'',
		   telexno :'',
		   countryname:'', 
		   state:'', 
		   pinCode:'',
		  crlimit:'', 
		   faxno :'',
		   exchangerate :'',
		   email :'',
		   currency :'',
		   bookingemail :'',
		   bookingperson:'', 
		   salesemail :'',
		   salesperson :'',
		   operationemail :'',
		   operationperson:'', 
		   financeemail :'',
		   financeperson:'', 
		   faxnum :'',
		   invoiceEmail:'', 
		   telnum :'',
		   custcategory :'',
		   financeattn:'', 
		   subslot:'', 
		  shipper:'',
		  consignee:'',
		  notifyParty:'',
		  agreementParty:'',
		  jvPartner:'',
		   custType :'P',
		   creditcust:'', 
		   paymentcenter :'',
		   companytype :'',
		   active :true,
		   activeCust : 'Y',
		   controllingAgent :'',
		   slotoperator:'', 
		  relatedparty:'', 
		  booking:'',
		  pricing:'',
		  operations:'',
		  finance:'',
		   vatno:'', 
		   bl:'', 
		  fromDate:'',
		   city:'', 
		   attachedfile:'',
		   payer:'',
		   isSuccess:'',
		   iecode:'',
		   haucode:'',
		   files:[],
		   files1:[],
		   files2:[],
		   files3:[],
		   filestax:[],
		   filesgst:[],
		   licenseNo:'',
		   taxNo:'',
		   codeNo:'',
		   companyRegDate:'',
		   tradename:'',
		   IbanNo:'',
		   custAcNo:'',
		   bankAdd:'',
		   branchName:'',
		   category1:'',
		   bankName:'',
		   acctInNameId:'',
		   acctInNameNo:'',
		   acctInName:'',
		   propNo:'',
		   propName:'',
		   natureofBusiness:'',
		   regNo:'',
		   fromDate:'',
		   compcons:'',
		   address1:'',
		   authorId:'',
		   authorNo:'',
		   authorName:'',
		   directorId:'',
		   directorNo:'',
		   directorName:'',
		   licenseNo:'',
		   codeNo:'',
		   tradename:'',
		   category:'',
		   both:'',
           gencargo:'',
          refercargo:'',
		   salesperson:'',
		   natureofBusiness1:'',
		   compcons1:'',
		   customerDtl : [],
		   customerDtl1 : [], 
		   state:'',
		   excemption:'no',
		   sezCustomer:'no',
		   sezWp:'no',
		   customerCatType:'TD',
		   vendor:'',
		   isblock: false,
		   nongst: '',
		   nonGstRemarks :'',
		   month : '',
		   year : '',
           istendExRcheck:false,
           tenderExrate:'',
           inactive_reason:'',
           checkHead:false,
        	  /* bookmonth:'',
        	   cnttype:'',
        	   d20_g:'',
        	   d40_g:'',
        	   r40_g:'',
        	   totmom:'',
        	   totd20_g:'',
        	   totd40_g:'',
        	   totr40_g:'',
        	   tottus:'',*/


    };
	
	
	
	$scope.customerNew = {
			month : '',
			year : '',
			custCode:''
			
	}
	$scope.tempLocalDtl = {
    		name:'',
			department : '',
			designation:'',
			emailId : '',
			mobileNo : '',
			telNo:'',
			dob : '',
	     	select : false,
		
		}	
	
	$scope.monList = [
	     {id: '01', text: 'JAN'},
	     {id: '02', text: 'FEB'},
	     {id: '03', text: 'MAR'},
	     {id: '04', text: 'APR'},
	     {id: '05', text: 'MAY'},
	     {id: '06', text: 'JUN'},
	     {id: '07', text: 'JUL'},
	     {id: '08', text: 'AUG'},
	     {id: '09', text: 'SEP'},
	     {id: '10', text: 'OCT'},
	     {id: '11', text: 'NOV'},
	     {id: '12', text: 'DEC'}
	 
	  ];
 
	if((date.getMonth()+"").length==1){
		
		$scope.customerNew.month = "0"+date.getMonth();
	}else{
		$scope.customerNew.month = date.getMonth();
	}
	
	$scope.customerNew.year = date.getFullYear()+"";
	

    
	$scope.addCredRow = function(index) {
		   $scope.valueadd=true;
//		   alert($scope.valueadd);
		  var tmp=angular.copy($scope.tempLocalDtl);
		   $scope.customer.customerDtl.push(tmp);

	}
	   
		$scope.addCredRow();

		


	$scope.removeCredRow =function(){
		//ngDialog.openConfirm().then(function() {
			var tmpDelList = [];
			for(var i=$scope.customer.customerDtl.length-1;i>=0;i--){
				if($scope.customer.customerDtl[i].select==true){
					tmpDelList.push($scope.customer.customerDtl[i]);
					$scope.customer.customerDtl.splice(i, 1);
				}
			}
		//})
	}
	$scope.addCredRow1 = function(index) {
		   $scope.valueadd=true;
//		   alert($scope.valueadd);
		  var tmp=angular.copy($scope.tempLocalDtl);
		   $scope.customer.customerDtl1.push(tmp);

	}
	   
		$scope.addCredRow1();

		   




	$scope.removeCredRow1 =function(){
	//	ngDialog.openConfirm().then(function() {
			var tmpDelList = [];
			for(var i=$scope.customer.customerDtl1.length-1;i>=0;i--){
				if($scope.customer.customerDtl1[i].select==true){
					tmpDelList.push($scope.customer.customerDtl1[i]);
					$scope.customer.customerDtl1.splice(i, 1);
				}
			}
		//})
	}
	//selectiivity's
	
	$scope.countryList = [];
	$scope.stateList = [];
	$scope.payerList = [];
	
    $scope.categoryList=[
                       {
                           id : 'Trader/Merchant',
                           text : 'Trader/Merchant'
                       }, {
                           id : 'Importer',
                           text : 'Importer'
                       }, {
                           id : 'Exporter',
                           text : 'Exporter'
                       }, {
                           id : 'Forwarder',
                           text : 'Forwarder'
                       }, {
                           id : 'Clearing handling Agent',
                           text : 'Clearing handling Agent'
                       },
                       {
                           id : 'Indentor',
                           text : 'Indentor'
                       }, {
                           id : 'Others',
                           text : 'Others'
                       }
                       ]
	
    $scope.natureofbusinesslist=[
                       {
                           id : 'Manufacturer-Exporter',
                           text : 'Manufacturer-Exporter'
                       }, {
                           id : 'Trader-Exporter',
                           text : 'Trader-Exporter'
                       }, {
                           id : 'Buying House',
                           text : 'Buying House'
                       }, {
                           id : 'Trader-Importer',
                           text : 'Trader-Importer'
                       }, {
                           id : 'Actual User-Importer',
                           text : 'Actual User-Importer'
                       },{
                           id : 'Buying Agent',
                           text : 'Buying Agent'
                       }, {
                           id : 'Trade Facilitation Agent',
                           text : 'Trade Facilitation Agent'
                       }, {
                           id : 'Export House',
                           text : 'Export House'
                       }, {
                           id : 'Trading House',
                           text : 'Trading House'
                       }, {
                           id : 'Star Trading House',
                           text : 'Star Trading House'
                       },{
                           id : 'Premium Trading House',
                           text : 'Premium Trading House'
                       }, {
                           id : 'Others',
                           text : 'Others'
                       }
                       ]
	
	
    $scope.companyconslist=[
                       {
                           id : 'Private Limited',
                           text : 'Private Limited'
                       }, {
                           id : 'Public Limited',
                           text : 'Public Limited'
                       }, {
                           id : 'PartnerShip',
                           text : 'PartnerShip'
                       }, {
                           id : 'Proprietary',
                           text : 'Proprietary'
                       }, {
                           id : 'Solo Proprietary',
                           text : 'Solo Proprietary'
                       },{
                           id : 'Limited Liability Company(LLP)',
                           text : 'Limited Liability Company(LLP)'
                       }, {
                           id : 'Local Private Company(LPC)',
                           text : 'Local Private Company(LPC)'
                       }, {
                           id : 'Local Public Company',
                           text : 'Local Public Company'
                       }, {
                           id : 'Central Government Undertaking',
                           text : 'Central Government Undertaking'
                       }, {
                           id : 'State Government Undertaking',
                           text : 'State Government Undertaking'
                       },{
                           id : 'Non Governmental Organisation(NGO)',
                           text : 'Non Governmental Organisation(NGO)'
                       }, {
                           id : 'Private Share Holding.Co',
                           text : 'Private Share Holding.Co'
                       }, {
                           id : 'Public Share Holding.Co',
                           text : 'Public Share Holding.Co'
                       }, {
                           id : 'Public Join Stock Co.(PSJC)',
                           text : 'Public Join Stock Co.(PSJC)'
                       }, {
                           id : 'Free Zone Co.(FZC)',
                           text : 'Free Zone Co.(FZC)'
                       }, {
                           id : 'Free Zone Establishment(FZE)',
                           text : 'Free Zone Establishment(FZE)'
                       }, {
                           id : 'Free Zone limited Liabililty Co.(FZ-LLC)',
                           text : 'Free Zone limited Liabililty Co.(FZ-LLC)'
                       }, {
                           id : 'Public Join Stock Co.(PSJC)',
                           text : 'Public Join Stock Co.(PSJC)'
                       }, {
                           id : 'Others',
                           text : 'Others'
                       }
                       ]

    
    $scope.designationList=[
        {
            id : 'Managing Director',
            text : 'Managing Director'
        }, {
            id : 'Proprietor',
            text : 'Proprietor'
        }, {
            id : 'Director',
            text : 'Director'
        }, {
            id : 'General Manager',
            text : 'General Manager'
        }, {
            id : 'Department Head',
            text : 'Department Head'
        },{
            id : 'Manager-Export',
            text : 'Manager-Export'
        }, {
            id : 'Manager-Import',
            text : 'Manager-Import'
        }, {
            id : 'Manager-Logistics',
            text : 'Manager-Logistics'
        }, {
            id : 'Manager-Operations',
            text : 'Manager-Operations'
        }, {
            id : 'Manager-Finance',
            text : 'Manager-Finance'
        }
        ]
    $scope.departmentList=[
        {
            id : 'Management',
            text : 'Management'
        }, {
            id : 'Finance Accounts',
            text : 'Finance Accounts'
        }, {
            id : 'Logistics',
            text : 'Logistics'
        }, {
            id : 'Export',
            text : 'Export'
        }, {
            id : 'Import',
            text : 'Import'
        },{
            id : 'Operations',
            text : 'Operations'
        },{
            id : 'Pricing',
            text : 'Pricing'
        },{
            id : 'Booking',
            text : 'Booking'
        },{
            id : 'Documentation',
            text : 'Documentation'
        }
        ]
    
    
    
    
    
    $scope.inactiveRreason=[
        {
            id :'Company Close',
            text : 'Company Close'
        }, {
            id : 'Duplicate Customer in POL',
            text : 'Duplicate Customer in POL'
        }, {
            id : 'No Support > 1 Year',
            text : 'No Support > 1 Year'
        }, {
            id : 'Past shipment issue not resolved',
            text : 'Past shipment issue not resolved'
        }
        ]
	//Country			
/*  $http.post('/api/customer/countrydropdown').success(function(data) {
      		      	      	
  		$scope.countryList=data;
  		        		
  });*/
    
  
    	$http.get('app/commonUtility/getvendorList').success(function(data)  {
	 		$scope.vendorList=data;
	}); 
    
    
//    $http.post( "/app/payroll/payrollgeneration/getBranchList",'C0001').success(
    
    
    $http.get('app/commonUtility/getCountryList').success(function(datas) {
        $scope.countryList = datas;
    });
    
    

  
			$http.post('/app/commonUtility/getCurrencyList').success(function(datas) {
 	         $scope.currencyList=datas.lCommonUtilityBean;
 });
			    $scope.viewRR = function(quotationNo) {

	        $window.open('/#/swifly/master/inventory/ratequotation/view?ratequotationNo='+quotationNo);

	        
	        
	        
	        // $state.go('app.finance.transaction.accountpayables.disbursementaccounting.edit',{disbursementAcctCode:obj.disbursementCode,isedit:true});

	        };  
	        $scope.viewBLDraft = function(blno) {

	        	//$window.open('/#/swifly/reports/BLDetail?blNo='+bookingNo);

	        	$window.open('/#/swifly/reports/BLDetail?blNo='+blno);
		        
		        
		        // $state.go('app.finance.transaction.accountpayables.disbursementaccounting.edit',{disbursementAcctCode:obj.disbursementCode,isedit:true});

		        }; 
		        
		        $scope.viewBookingNo = function(bookingNo) {
		        	$window.open('/#/swifly/booking/view?bookingNo='+bookingNo+'&croStatus='+undefined);
		        };
		        /*$scope.viewInvoice = function(bookingNo) {

			        $window.open('/#/swifly/documentation/invoice/view?invoiceNo='+bookingNo);

			        
			        
			        
			        // $state.go('app.finance.transaction.accountpayables.disbursementaccounting.edit',{disbursementAcctCode:obj.disbursementCode,isedit:true});

			        }; */
			        
			        //viewImportInvoice
			        $scope.viewImportInvoice = function(bookingNo) {

				        $window.open('/#/swifly/documentation/invoice/view?invoiceNo='+bookingNo);

				        };
				        
				        $scope.viewpolInv = function(bookingNo) {

				        	var url = '/app/invoice/print?invoiceno=' + bookingNo;
				            var wnd = window.open(url, 'Shipping', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
				            wnd.print();

					        };
					        
					        $scope.viewpodInv = function(bookingNo) {

					        	var url = '/app/docsinvoice/print?invoiceno=' + bookingNo;
				                var wnd = window.open(url, 'Shipping', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
				                wnd.print();

						        };
				        
				      //viewFreightInvoice
				        $scope.viewFreightInvoice = function(bookingNo) {
				        	
				        	 $http.post('/api/customer/getInvType?invoiceNo='+bookingNo).success(function(result) {   
				        		 if(result.invoiceType == 'Freight Invoice'){
						        		var url = '/app/invoice/print?invoiceno=' + bookingNo;
							            var wnd = window.open(url, 'Shipping', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
							            wnd.print();	
						        	} else
						        		{
						        		var url = '/app/docsinvoice/print?invoiceno=' + bookingNo;
						                var wnd = window.open(url, 'Shipping', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
						                wnd.print();
						        		}
				    	});
				        
				        }
				        
                           $scope.viewInvoice = function(receiptNo) {
                        	   
                        	   //let receipt = receiptNo;
                        	    //$window.open('/#/swifly/invoice/detectioninvoice/view?detentioncode='+receiptNo);
                        	   var url = '/app/cashbankreceipt/print?voucherNo=' + receiptNo;
                	           var wnd = window.open(url, 'Shipping', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                	           wnd.print();
                        	 
                           }
				        
				        $scope.getSearchCT = function (){
				    		$scope.customerNew.custCode = custCode;
				    		
				    		 $http.post('/api/customer/searchCustomerTransaction', $scope.customerNew).success(function(result) {
				    			
				    			 if (result.length > 0) {
				    				 $scope.rowCollection3 = result;
				    			 }else{
				    				 $scope.rowCollection3 = [];
				    				 logger.logError("No records found!!!");
				    			 }
				    				     
				    		
				    	});
				    		 
				    	}
				        
				        
				        $scope.getSearchbookingcancel = function (){
				    		$scope.customerNew.custCode = custCode;
				    		
				    		 $http.post('/api/customer/bookingcancellationlist', $scope.customerNew).success(function(result) {
				    			
				    			 if (result.length > 0) {
				    				 $scope.rowCollection7 = result;
				    			 }else{
				    				 $scope.rowCollection7 = [];
				    				 logger.logError("No records found!!!");
				    			 }
				    				     
				    		
				    	});
				    		 
				    	}
				    	
				    	$scope.resetSearchCT = function (){
				    		$scope.customerNew.month = '';
				    		$scope.customerNew.year = '';
				    		$scope.customerNew.custCode = custCode;
				    		
				    		 $http.post('/api/customer/searchCustomerTransaction', $scope.customerNew).success(function(result) {
				    			
				    			 if (result.length > 0){
				    				 $scope.rowCollection3 = result;
				    			 }else
				    				 {
				    				 $scope.rowCollection3 = [];
				    				 logger.logError("No records found!!!");
				    				 }
				    				     
				    	});
				    }
				    	
				    	 $scope.getSearchDetention = function (){
					    		$scope.customerNew.custCode = custCode;
					    		
					    		 $http.post('/api/customer/searchDetention', $scope.customerNew).success(function(result) {
					    			
					    			 if (result.length > 0) {
					    				 $scope.rowCollection10 = result;
					    			 }else{
					    				 $scope.rowCollection10 = [];
					    				 logger.logError("No records found!!!");
					    			 }
					    				     
					    		
					    	});
					    		 
					    	}

				        
			        $scope.viewbl = function(bookingNo) {

				        $window.open('/#/swifly/reports/BLDetail?blNo='+bookingNo);

				        
				        
				        
				        // $state.go('app.finance.transaction.accountpayables.disbursementaccounting.edit',{disbursementAcctCode:obj.disbursementCode,isedit:true});

				        };
				        

						$http.post('/app/dashboard/getUserObj').success(function(datas) {
							
							$scope.userDetails=datas;
							//alert($scope.userDetails.userId);
					    }).error(function(datas) {
					    });
					    
						

				     /*   $(document).ready(function (telexno){
				        	  $(document).on("keyup", "#telexno", function () {
				        	  $("#telexno").val($("#telexno").val().replace(/[^a-z0-9\s]/gi, '').replace(/[_\s]/g, '').toLowerCase());
				        	 }); 
				        	});
				        
				        
				        
				        $(document).ready(function (address){
				        	  $(document).on("keyup", "#address", function () {
				        	  $("#address").val($("#address").val().replace(/[^a-z0-9\s]/gi, '').replace(/[_\s]/g, '').toLowerCase());
				        	 }); 
				        	});
				        $(document).ready(function (city){
				        	  $(document).on("keyup", "#city", function () {
				        	  $("#city").val($("#city").val().replace(/[^a-z0-9\s]/gi, '').replace(/[_\s]/g, '').toLowerCase());
				        	 }); 
				        	});
				        $(document).ready(function (state){
				        	  $(document).on("keyup", "#state", function () {
				        	  $("#state").val($("#state").val().replace(/[^a-z0-9\s]/gi, '').replace(/[_\s]/g, '').toLowerCase());
				        	 }); 
				        	});
				        $(document).ready(function (keyName){
				        	  $(document).on("keyup", "#keyName", function () {
				        	  $("#keyName").val($("#keyName").val().replace(/[^a-z0-9\s]/gi, '').replace(/[_\s]/g, '').toLowerCase());
				        	 }); 
				        	});
				        
				        
				        
				        $(document).ready(function (iecode){
				        	  $(document).on("keyup", "#iecode", function () {
				        	  $("#iecode").val($("#iecode").val().replace(/[^a-z0-9\s]/gi, '').replace(/[_\s]/g, '').toLowerCase());
				        	 }); 
				        	});
				        $(document).ready(function (vatno){
				        	  $(document).on("keyup", "#vatno", function () {
				        	  $("#vatno").val($("#vatno").val().replace(/[^a-z0-9\s]/gi, '').replace(/[_\s]/g, '').toLowerCase());
				        	 }); 
				        	});
				        $(document).ready(function (taxNo){
				        	  $(document).on("keyup", "#taxNo", function () {
				        	  $("#taxNo").val($("#taxNo").val().replace(/[^a-z0-9\s]/gi, '').replace(/[_\s]/g, '').toLowerCase());
				        	 }); 
				        	});
				        $(document).ready(function (regNo){
				        	  $(document).on("keyup", "#regNo", function () {
				        	  $("#regNo").val($("#regNo").val().replace(/[^a-z0-9\s]/gi, '').replace(/[_\s]/g, '').toLowerCase());
				        	 }); 
				        	});
				        $(document).ready(function (trade){
				        	  $(document).on("keyup", "#trade", function () {
				        	  $("#trade").val($("#trade").val().replace(/[^a-z0-9\s]/gi, '').replace(/[_\s]/g, '').toLowerCase());
				        	 }); 
				        	});
				        $(document).ready(function (codeNo){
				        	  $(document).on("keyup", "#codeNo", function () {
				        	  $("#codeNo").val($("#codeNo").val().replace(/[^a-z0-9\s]/gi, '').replace(/[_\s]/g, '').toLowerCase());
				        	 }); 
				        	});
				        $(document).ready(function (compcons1){
				        	  $(document).on("keyup", "#compcons1", function () {
				        	  $("#compcons1").val($("#compcons1").val().replace(/[^a-z0-9\s]/gi, '').replace(/[_\s]/g, '').toLowerCase());
				        	 }); 
				        	});
				        $(document).ready(function (custshortname){
				        	  $(document).on("keyup", "#custshortname", function () {
				        	  $("#custshortname").val($("#custshortname").val().replace(/[^a-z0-9\s]/gi, '').replace(/[_\s]/g, '').toLowerCase());
				        	 }); 
				        	});*/
				      /*  $(document).ready(function (custname){
				        	  $(document).on("keyup", "#custname", function () {
				        	  $("#custname").val($("#custname").val().replace(/[^a-z0-9\s]/gi, '').replace(/[_\s]/g, '').toLowerCase());
				        	 }); 
				        	});*/
//				        $(document).ready(function () {
//				            $("#sub").click(function(){
//				        var fn = $("#folderName").val();
//				            var regex = /^[0-9a-zA-Z\_]+$/
//				            alert(regex.test(fn));
//				        });
//				        });
  // State
  $http.post('/api/customer/statedropdown').success(function(data) {
	      	
		$scope.statelist=data;
		        		
});
  
  //creditApprovedBy
  
  $http.post('/api/customer/creditApprovedBy').success(function(data) {
    	
		$scope.creditApprovedByList=data;
		        		
});
  
  // currency
  $http.post('/api/customer/currencydropdown').success(function(data) {
    	
		$scope.currencyList=data;
		        		
});
  
$http.get('api/customer/territory').success(function(data) {
  	
		$scope.territoryList=data;
		        		
});



  $scope.$watch('customer.territoryCode', function(newValue, oldValue) {
      
      if (newValue != '' && newValue != undefined) {      
      	
          $http.get('/api/customer/getsales?code='+newValue).success(function(datas) {
          	console.log(datas);
          	
          		$scope.salesList = datas;
          	
          		$scope.customer.salesperson=datas[0].id;
          		$scope.customer.sales=datas[0].text;

          }).error(function(data) {
          	logger.logError("Unable to fetch");
          });    
      }
  });
  
  $scope.$watch('customer.creditcust', function(newValue, oldValue) {
	
 	      if($scope.customer.creditcust == false ){
$scope.customer.currency = "";
$scope.customer.crlimit=0;
$scope.customer.crdays=0;
$scope.customer.approvedDays = 0;
$scope.customer.approvedValue = "";
$scope.customer.creditAprovedBy = "";
$scope.customer.validTill = "";
$scope.customer.level1 = "";
$scope.customer.level2 = "";
	      }
	 });
  

	 $scope.$watch('customer.countryname', function(newValue, oldValue) {
	      if(newValue!=null && newValue!=undefined && newValue != ''){
	 
		      $http.post( '/cim/transterminal/getcreditDtlList',newValue).success(function(datas) {
	    		  
					$scope.customer.level1 = datas[0].level1;
					$scope.customer.level2 = datas[0].level2;
	    	  });
	      }

	 });
	 
	 $scope.$watch('customer.countryname', function(newValue, oldValue) {
	      
	      if (newValue != '' && newValue != undefined) {      
	    	  
	    	  if (newValue == 'AE'){
	    		  $scope.customer.paymentcenter = newValue;
	    	  }
	      }

	 });
  
	 $scope.$watch('customer.countryname', function(newValue, oldValue) {
	      if(newValue!=null && newValue!=undefined && newValue != ''){
	 
		      
	    	  $http.post( '/cim/transterminal/getTerritoryList',newValue).success(function(data) {
					$scope.territoryList = data;
	    	  });
	      }

	 });
  
  
/*  //Category
  $http.post('/app/commonUtility/getCustomerCateory').success(function(data) {
  	
		$scope.CustList=data.customercategory;
		        		
});*/
  
  $http.post('/app/commonUtility/getCustomerCateorynew').success(function(data) {
	  	
		$scope.CustList=data.customercategoryNew;
		        		
});
  
  

  
  
  
  
  
  /*
  $http.post('/app/commonUtility/getsalespersonlist').success(function(data) {
	  	
		$scope.salesList=data.salesperson;
		        		
}); */
  
//  
//  $http.post('/app/commonUtility/getDepartmentList').success(function(data) {
//	  	
//		$scope.departmentList=data;
//		        		
//});   
//  $http.post('/app/commonUtility/getDesignationList').success(function(data) {
//	  	
//		$scope.designationList=data;
//		        		
//}); 
// 
  //Payer
  $http.post('/api/customer/payerdropdown').success(function(data) {
  	
		$scope.payerList=data;
		        		
});
  
  //Tax excemption Check.
  
  
/*  $scope.$watch('customer.excemption', function(newValue, oldValue) {
      
      if (newValue != '' && newValue != undefined) {      
      	
        if(newValue=='yes')
        	{
        	
        	}
      }
  });
  */
  
  $scope.checkvalidate = function (){
	var alertmsg = "<ui><h4>Please fill the required fields</h4>";
   		var msg = "";
    
   		
   		if ($scope.checkundefined($scope.customer.gencargo) && $scope.checkundefined($scope.customer.refercargo) && $scope.checkundefined($scope.customer.both)) {
   			msg = msg + "<li>Cargo type :Field is required.</li>";
   			$scope.changecolor('gencargo');
   		} else {
   			$scope.clearcolor('gencargo');
   		}

   		if ($scope.checkundefined($scope.customer.customerCatType)) {
   			msg = msg + "<li> Customer Type :Field is required.</li>";
   			$scope.changecolor('Customer Type');
   		} else {
   			$scope.clearcolor('Customer Type');
   			
   			if($scope.customer.customerCatType =='Other'){
   			
    			if ($scope.checkundefined($scope.customer.vendor)) {
   	   			msg = msg + "<li> Vendor :Field is required.</li>";
   	   			$scope.changecolor('Vendor');
   	   		} else {
   	   			$scope.clearcolor('Vendor');
   	   		}
    			
   			} 
   		}

   		if($scope.customer.customerCatType =='TD'){
				$scope.customer.vendor = '';
			}
    alertmsg = alertmsg + msg + "</ui>";
   		if ($scope.checkundefined(msg)) {
   			return '';
   		} else {
   			return alertmsg;
   		}


 
	
}
  
  $scope.changecolor = function(id) {
   		$('#' + id + ' .selectivityId').find('input').css(
   				"border-color", "red");
   		;

   	}
   	$scope.clearcolor = function(id) {
   		$('#' + id + ' .selectivityId').find('input').css(
   				"border-color", "#e8dddd");
   		;

   	}
   	
   
  
  //save
  $scope.save = function(CustomerMasterForm,customer) {	 
	
if ($scope.customer.creditcust == false ||$scope.customer.creditcust =="" ){
  $scope.customer.currency = "";
$scope.customer.crlimit=0;
$scope.customer.crdays=0;
$scope.customer.approvedDays = 0;
$scope.customer.approvedValue = "";
$scope.customer.creditAprovedBy = "";
$scope.customer.validTill = "";
$scope.customer.level1 = "";
$scope.customer.level2 = "";
		
	}
	  if (new validationService().checkFormValidity(CustomerMasterForm)) {
		  var flag = true;
		  var flag1 = true;
		  var flag2 = true;
		  

        var msg = $scope.checkvalidate();
       	if (!$scope.checkundefined(msg)) {
   			logger.logError(msg);
           console.log(msg);
       	}
           else {

		  if ($scope.customer.email != undefined && $scope.customer.email != null && $scope.customer.email != '') {
              
              flag = $scope.validateEmail($scope.customer.email);
          }
		 
		  if ($scope.customer.notifyEmail != undefined && $scope.customer.notifyEmail != null && $scope.customer.notifyEmail != '') {
		              
		      flag1 = $scope.validateEmailnotify($scope.customer.notifyEmail);
		  }
		  
		  if ($scope.customer.invoiceEmail != undefined && $scope.customer.invoiceEmail != null && $scope.customer.invoiceEmail != '') {
              
		      flag2 = $scope.validateInvoiceEmail($scope.customer.invoiceEmail);
		  }
		  
  
 //if ($scope.customer.shipper != undefined && $scope.customer.shipper != null && $scope.customer.shipper != '' || $scope.customer.consignee != undefined && $scope.customer.consignee != null && $scope.customer.consignee != '' ||
	//	 $scope.customer.notifyParty != undefined && $scope.customer.notifyParty != null && $scope.customer.notifyParty != '' ||$scope.customer.agreementParty != undefined && $scope.customer.agreementParty != null && $scope.customer.agreementParty != '' ) {
              
              var dtl=$scope.customer.customerDtl;
        
		if  ((dtl.length)>=1){
		  if (flag == true && flag1== true){
			//  $scope.customer.fromDate = $('#fromDate').val();
			  $scope.customer.dateofbirth = $('#dateofbirth').val();
			  
			  if($scope.customer.excemption=='yes')
				  {
				      if($scope.filestax.length == 0)
				    	  {
				    	  logger.logError("Please Upload Exemption Supporting Doc");
				    	  }
				      
				      else{
				if ($scope.customer.custname.length < 5) {
					logger.logError("Name of the Organisation should be above 5 characters!");
				}else{
				    	  $http.post('/api/customer/create',$scope.customer).success(function(response) {
						         if(response.isSuccess == true){
						        	 if ($scope.files.length > 0) {

					                     angular.forEach($scope.files, function(files, index) {
					                         var frmData = new FormData();
					                         frmData.append("file", files);
					                         frmData.append("custCode", response.custCode);
					                         $.ajax({
					                             type : "POST",
					                             url : "/api/customer/saveuploadfile",
					                             data : frmData,
					                             contentType : false,
					                             processData : false,
					                             success : function(result) {}
					                         });
					                     });
						        	 }
						        	 if ($scope.files1.length > 0) {
					                     angular.forEach($scope.files1, function(files1, index) {
					                         var frmData = new FormData();
					                         frmData.append("file1", files1);
					                         frmData.append("custCode", response.custCode);
					                         $.ajax({
					                             type : "POST",
					                             url : "/api/customer/saveuploadfile1",
					                             data : frmData,
					                             contentType : false,
					                             processData : false,
					                             success : function(result) {}
					                         });
					                     });

					                }
						        	 
						        	 if ($scope.filestax.length > 0) {
					                     angular.forEach($scope.filestax, function(filestax, index) {
					                         var frmData = new FormData();
					                         frmData.append("filestax", filestax);
					                         frmData.append("custCode", response.custCode);
					                         $.ajax({
					                             type : "POST",
					                             url : "/api/customer/saveuploadfiletax",
					                             data : frmData,
					                             contentType : false,
					                             processData : false,
					                             success : function(result) {}
					                         });
					                     });

					                }
						        	 
						        
						        	 if ($scope.files2.length > 0) {
					                     angular.forEach($scope.files2, function(files2, index) {
					                         var frmData = new FormData();
					                         frmData.append("file2", files2);
					                         frmData.append("custCode", response.custCode);
					                         $.ajax({
					                             type : "POST",
					                             url : "/api/customer/saveuploadfile2",
					                             data : frmData,
					                             contentType : false,
					                             processData : false,
					                             success : function(result) {}
					                         });
					                     });

					                }
						        	 if ($scope.files3.length > 0) {
					                     angular.forEach($scope.files3, function(files3, index) {
					                         var frmData = new FormData();
					                         frmData.append("file3", files3);
					                         frmData.append("custCode", response.custCode);
					                         $.ajax({
					                             type : "POST",
					                             url : "/api/customer/saveuploadfile3",
					                             data : frmData,
					                             contentType : false,
					                             processData : false,
					                             success : function(result) {}
					                         });
					                     });

					                }
						        	 
						        	 
						         	 if ($scope.filesgst.length > 0) {
					                     angular.forEach($scope.filesgst, function(filesgst, index) {
					                         var frmData = new FormData();
					                         frmData.append("filesgst", filesgst);
					                         frmData.append("custCode", response.custCode);
					                         $.ajax({
					                             type : "POST",
					                             url : "/api/customer/saveuploadfilegst",
					                             data : frmData,
					                             contentType : false,
					                             processData : false,
					                             success : function(result) {}
					                         });
					                     });

					                }
						             logger.logSuccess("Saved Successfully!");     
						             $state.go("app.crm.customer.list",{tenantid:$stateParams.tenantid});                   
						             }else{
						      	   logger.logError(response.message);
						         }
						      });
				    	  }
				    	  
				      }
				  }
			  
			  else if($scope.customer.excemption=='no') {
				  
if ($scope.customer.custname.length < 5) {
					logger.logError("Name of the Organisation should be above 5 characters!");
				}else{
		    	  
		    	  $http.post('/api/customer/create',$scope.customer).success(function(response) {
				         if(response.isSuccess == true){
				        	 if ($scope.files.length > 0) {

			                     angular.forEach($scope.files, function(files, index) {
			                         var frmData = new FormData();
			                         frmData.append("file", files);
			                         frmData.append("custCode", response.custCode);
			                         $.ajax({
			                             type : "POST",
			                             url : "/api/customer/saveuploadfile",
			                             data : frmData,
			                             contentType : false,
			                             processData : false,
			                             success : function(result) {}
			                         });
			                     });
				        	 }
				        	 if ($scope.files1.length > 0) {
			                     angular.forEach($scope.files1, function(files1, index) {
			                         var frmData = new FormData();
			                         frmData.append("file1", files1);
			                         frmData.append("custCode", response.custCode);
			                         $.ajax({
			                             type : "POST",
			                             url : "/api/customer/saveuploadfile1",
			                             data : frmData,
			                             contentType : false,
			                             processData : false,
			                             success : function(result) {}
			                         });
			                     });

			                }
				        	 
				        	 if ($scope.filestax.length > 0) {
			                     angular.forEach($scope.filestax, function(filestax, index) {
			                         var frmData = new FormData();
			                         frmData.append("filestax", filestax);
			                         frmData.append("custCode", response.custCode);
			                         $.ajax({
			                             type : "POST",
			                             url : "/api/customer/saveuploadfiletax",
			                             data : frmData,
			                             contentType : false,
			                             processData : false,
			                             success : function(result) {}
			                         });
			                     });

			                }
				        	 
				        	 
				        	 if ($scope.files2.length > 0) {
			                     angular.forEach($scope.files2, function(files2, index) {
			                         var frmData = new FormData();
			                         frmData.append("file2", files2);
			                         frmData.append("custCode", response.custCode);
			                         $.ajax({
			                             type : "POST",
			                             url : "/api/customer/saveuploadfile2",
			                             data : frmData,
			                             contentType : false,
			                             processData : false,
			                             success : function(result) {}
			                         });
			                     });

			                }
				        	 if ($scope.files3.length > 0) {
			                     angular.forEach($scope.files3, function(files3, index) {
			                         var frmData = new FormData();
			                         frmData.append("file3", files3);
			                         frmData.append("custCode", response.custCode);
			                         $.ajax({
			                             type : "POST",
			                             url : "/api/customer/saveuploadfile3",
			                             data : frmData,
			                             contentType : false,
			                             processData : false,
			                             success : function(result) {}
			                         });
			                     });

			                }
				        	 
				        	 
				         	 if ($scope.filesgst.length > 0) {
			                     angular.forEach($scope.filesgst, function(filesgst, index) {
			                         var frmData = new FormData();
			                         frmData.append("filesgst", filesgst);
			                         frmData.append("custCode", response.custCode);
			                         $.ajax({
			                             type : "POST",
			                             url : "/api/customer/saveuploadfilegst",
			                             data : frmData,
			                             contentType : false,
			                             processData : false,
			                             success : function(result) {}
			                         });
			                     });

			                }
				        	 
				        	 
				             logger.logSuccess("Saved Successfully!");     
				             $state.go("app.crm.customer.list",{tenantid:$stateParams.tenantid});                   
				             }else{
				      	   logger.logError(response.message);
				         }
				      });
		    	  
		    	  }
		      
				  
			  }
			  
			  
			  
		  }else{
			  logger.logError("Please Enter Valid  Email Address");
		  }
		  
 }else{
	 logger.logError("Please Fill Details of Departments & Contacts");
 }  
		} 
		  
	  }else {
			toaster
			.pop('error',"Please fill the required fields",logger.getErrorHtmlNew(CustomerMasterForm.$validationSummary),5000, 'trustedHtml');
}
}
  $scope.checkundefined = function(value) {
      var invalid = false;
      if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
          invalid = true;
      }
      return invalid;

  }
  $rootScope.uploadFile = function(element) {
	     $scope.excelfile = element.files[0];
	 }
	 $scope.files = [];
	 $scope.files1 = [];
	 $scope.files2 = [];
	 $scope.files3 = [];
	 $scope.filestax =[];
	 $scope.filesgst =[];

	 $scope.adduploadfiles = function() {
	     var obj = []

	     if ($scope.checkundefined($scope.excelfile)) {
	         logger.logError("Please select the file");
	     } else {
	         obj = $filter('filter')($scope.customer.files, {
	             filename : $scope.excelfile.name
	         }, true);
	     }

	     if (obj != undefined && obj.length > 0) {
	         logger.logError($scope.excelfile.name + " same file already added");
	     } else {
	         $scope.files.push($scope.excelfile);
	         $scope.customer.files.push({
	             filename : $scope.excelfile.name,
	             filepath : '',
	             custCode : ''
	         });

	     }
	 }
	 $scope.adduploadfiles1 = function() {
	     var obj = []

	     if ($scope.checkundefined($scope.excelfile)) {
	         logger.logError("Please select the file");
	     } else {
	         obj = $filter('filter')($scope.customer.files1, {
	             filename : $scope.excelfile.name
	         }, true);
	     }

	     if (obj != undefined && obj.length > 0) {
	         logger.logError($scope.excelfile.name + " same file already added");
	     } else {
	         $scope.files1.push($scope.excelfile);
	         $scope.customer.files1.push({
	             filename : $scope.excelfile.name,
	             filepath : '',
	             custCode : ''
	         });

	     }
	 }
	 

	 
	  $scope.adduploadfilesTax = function() {
	     var obj = []

	     if ($scope.checkundefined($scope.excelfile)) {
	         logger.logError("Please select the file");
	     } else {
	         obj = $filter('filter')($scope.customer.filestax, {
	             filename : $scope.excelfile.name
	         }, true);
	     }

	     if (obj != undefined && obj.length > 0) {
	         logger.logError($scope.excelfile.name + " same file already added");
	     } else {
	         $scope.filestax.push($scope.excelfile);
	         $scope.customer.filestax.push({
	             filename : $scope.excelfile.name,
	             filepath : '',
	             custCode : ''
	         });

	     }
	 }
	 
	  

		 
	  $scope.adduploadfilesGst = function() {
	     var obj = []

	     if ($scope.checkundefined($scope.excelfile)) {
	         logger.logError("Please select the file");
	     } else {
	         obj = $filter('filter')($scope.customer.filesgst, {
	             filename : $scope.excelfile.name
	         }, true);
	     }

	     if (obj != undefined && obj.length > 0) {
	         logger.logError($scope.excelfile.name + " same file already added");
	     } else {
	         $scope.filesgst.push($scope.excelfile);
	         $scope.customer.filesgst.push({
	             filename : $scope.excelfile.name,
	             filepath : '',
	             custCode : ''
	         });

	     }
	 }
	 
	 
	 
	 $scope.adduploadfiles2 = function() {
	     var obj = []

	     if ($scope.checkundefined($scope.excelfile)) {
	         logger.logError("Please select the file");
	     } else {
	         obj = $filter('filter')($scope.customer.files2, {
	             filename : $scope.excelfile.name
	         }, true);
	     }

	     if (obj != undefined && obj.length > 0) {
	         logger.logError($scope.excelfile.name + " same file already added");
	     } else {
	         $scope.files2.push($scope.excelfile);
	         $scope.customer.files2.push({
	             filename : $scope.excelfile.name,
	             filepath : '',
	             custCode : ''
	         });

	     }
	 }
	 
	 $scope.adduploadfiles3 = function() {
	     var obj = []

	     if ($scope.checkundefined($scope.excelfile)) {
	         logger.logError("Please select the file");
	     } else {
	         obj = $filter('filter')($scope.customer.files3, {
	             filename : $scope.excelfile.name
	         }, true);
	     }

	     if (obj != undefined && obj.length > 0) {
	         logger.logError($scope.excelfile.name + " same file already added");
	     } else {
	         $scope.files3.push($scope.excelfile);
	         $scope.customer.files3.push({
	             filename : $scope.excelfile.name,
	             filepath : '',
	             custCode : ''
	         });

	     }
	 }
	 $scope.deleteuploadfiles = function(filename) {
	     $scope.tempfiles = [];
	     $scope.tempfilename = [];
	     angular.forEach($scope.files, function(row, index) {
	         if (filename != row.name) {
	             $scope.tempfiles.push(row);
	         }
	     });

	     angular.forEach($scope.customer.files, function(row, index) {
	         if (filename != row.filename) {
	             $scope.tempfilename.push(row);
	         }
	     });
	     $scope.files = $scope.tempfiles;
	     $scope.customer.files = $scope.tempfilename;

	 }
	 
	 $scope.deleteuploadfiles1 = function(filename) {
	     $scope.tempfiles = [];
	     $scope.tempfilename = [];
	     angular.forEach($scope.files1, function(row, index) {
	         if (filename != row.name) {
	             $scope.tempfiles.push(row);
	         }
	     });

	     angular.forEach($scope.customer.files1, function(row, index) {
	         if (filename != row.filename) {
	             $scope.tempfilename.push(row);
	         }
	     });
	     $scope.files1 = $scope.tempfiles;
	     $scope.customer.files1 = $scope.tempfilename;

	 }
	 
	 
	 $scope.deleteuploadfilestax = function(filename) {
	     $scope.tempfiles = [];
	     $scope.tempfilename = [];
	     angular.forEach($scope.files1, function(row, index) {
	         if (filename != row.name) {
	             $scope.tempfiles.push(row);
	         }
	     });

	     angular.forEach($scope.customer.filestax, function(row, index) {
	         if (filename != row.filename) {
	             $scope.tempfilename.push(row);
	         }
	     });
	     $scope.filestax = $scope.tempfiles;
	     $scope.customer.filestax = $scope.tempfilename;

	 }
	 
	 

	 $scope.deleteuploadfilesgst = function(filename) {
	     $scope.tempfiles = [];
	     $scope.tempfilename = [];
	     angular.forEach($scope.files1, function(row, index) {
	         if (filename != row.name) {
	             $scope.tempfiles.push(row);
	         }
	     });

	     angular.forEach($scope.customer.filesgst, function(row, index) {
	         if (filename != row.filename) {
	             $scope.tempfilename.push(row);
	         }
	     });
	     $scope.filesgst = $scope.tempfiles;
	     $scope.customer.filesgst = $scope.tempfilename;

	 }
	 
	 $scope.downloadNewFileTax = function(id) {
	        ;
	        $("#tbnewExporttax" + id).bind('click', function() {
	            // alert('clicked');

	        });
	        $("#tbnewExporttax" + id).simulateClick('click');
	    }
	 
	  $scope.downloadNewFile = function(id) {
	        ;
	        $("#tbnewExport" + id).bind('click', function() {
	            // alert('clicked');

	        });
	        $("#tbnewExport" + id).simulateClick('click');
	    }
	  
	  $scope.downloadNewFileGst = function(id) {
	        ;
	        $("#tbnewExportgst" + id).bind('click', function() {
	            // alert('clicked');

	        });
	        $("#tbnewExportgst" + id).simulateClick('click');
	    }
	  $scope.downloadNewFile1 = function(id) {
	        ;
	        $("#tbnewExport1" + id).bind('click', function() {
	            // alert('clicked');

	        });
	        $("#tbnewExport1" + id).simulateClick('click');
	    }
	  
	  
	  
	  
	  
	  $scope.downloadNewFile2 = function(id) {
	        ;
	        $("#tbnewExport2" + id).bind('click', function() {
	            // alert('clicked');

	        });
	        $("#tbnewExport2" + id).simulateClick('click');
	    }
	  
	  
	  $scope.downloadNewFile3 = function(id) {
	        ;
	        $("#tbnewExport3" + id).bind('click', function() {
	            // alert('clicked');

	        });
	        $("#tbnewExport3" + id).simulateClick('click');
	    }
	  
	    $.fn.simulateClick = function() {
	        return this.each(function() {
	            if ('createEvent' in document) {
	                var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
	                evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
	                this.dispatchEvent(evt);
	            } else {
	                this.click(); // IE
	            }
	        });
	    }
  //update
  $scope.update = function(CustomerMasterForm,customer) {
	  
	  var msg = $scope.checkvalidate();
     	if (!$scope.checkundefined(msg)) {
 			logger.logError(msg);
         console.log(msg);
     	}
         else {
        	  
if ($scope.customer.activeCust == 'N' ) {
	
	if($scope.customer.inactive_reason == '' || $scope.customer.inactive_reason == undefined || $scope.customer.inactive_reason == null){
		logger.logError("Please mention the reason for Inactivity!!")
	}else{
		
          
//          $scope.customer.active=false;
          if($scope.customer.excemption=='yes')
		  {
		       if ($scope.customer.custname.length < 5) {
					logger.logError("Name of the Organisation should be above 5 characters!");
				}else{
			  $http.post('/api/customer/update',$scope.customer).success(function(response) {
		           if(response.isSuccess == true){
		        		 if ($scope.files.length > 0) {

		                     angular.forEach($scope.files, function(files, index) {
		                         var frmData = new FormData();
		                         frmData.append("file", files);
		                         frmData.append("custCode", response.custCode);
		                         $.ajax({
		                             type : "POST",
		                             url : "/api/customer/saveuploadfile",
		                             data : frmData,
		                             contentType : false,
		                             processData : false,
		                             success : function(result) {}
		                         });
		                     });

		                }
		        		 if ($scope.files1.length > 0) {
		                     angular.forEach($scope.files1, function(files1, index) {
		                         var frmData = new FormData();
		                         frmData.append("file1", files1);
		                         frmData.append("custCode", response.custCode);
		                         $.ajax({
		                             type : "POST",
		                             url : "/api/customer/saveuploadfile1",
		                             data : frmData,
		                             contentType : false,
		                             processData : false,
		                             success : function(result) {}
		                         });
		                     });

		                }
		        		 if ($scope.files2.length > 0) {
		                     angular.forEach($scope.files2, function(files2, index) {
		                         var frmData = new FormData();
		                         frmData.append("file2", files2);
		                         frmData.append("custCode", response.custCode);
		                         $.ajax({
		                             type : "POST",
		                             url : "/api/customer/saveuploadfile2",
		                             data : frmData,
		                             contentType : false,
		                             processData : false,
		                             success : function(result) {}
		                         });
		                     });

		                }if ($scope.files3.length > 0) {
		                     angular.forEach($scope.files3, function(files3, index) {
		                         var frmData = new FormData();
		                         frmData.append("file3", files3);
		                         frmData.append("custCode", response.custCode);
		                         $.ajax({
		                             type : "POST",
		                             url : "/api/customer/saveuploadfile3",
		                             data : frmData,
		                             contentType : false,
		                             processData : false,
		                             success : function(result) {}
		                         });
		                     });

		                }
		                
		                if ($scope.filestax.length > 0) {
		                     angular.forEach($scope.filestax, function(filestax, index) {
		                         var frmData = new FormData();
		                         frmData.append("filestax", filestax);
		                         frmData.append("custCode", response.custCode);
		                         $.ajax({
		                             type : "POST",
		                             url : "/api/customer/saveuploadfiletax",
		                             data : frmData,
		                             contentType : false,
		                             processData : false,
		                             success : function(result) {}
		                         });
		                     });

		                }
		                
		                
		           	 
			         	 if ($scope.filesgst.length > 0) {
		                     angular.forEach($scope.filesgst, function(filesgst, index) {
		                         var frmData = new FormData();
		                         frmData.append("filesgst", filesgst);
		                         frmData.append("custCode", response.custCode);
		                         $.ajax({
		                             type : "POST",
		                             url : "/api/customer/saveuploadfilegst",
		                             data : frmData,
		                             contentType : false,
		                             processData : false,
		                             success : function(result) {}
		                         });
		                     });

		                }
		                if(response.message!=null && response.message!=""){
		                	
		                	logger.logSuccess(response.message);
		                	
		                }else{
				               logger.logSuccess("Updated Successfully!");
		                }
			               $state.go("app.crm.customer.list",{tenantid:$stateParams.tenantid}); 


		           }else{
		               logger.logError(response.message);
		           }
		        });
		  	}
		  }
		  else if($scope.customer.excemption=='no') {
   if ($scope.customer.custname.length < 5) {
					logger.logError("Name of the Organisation should be above 5 characters!");
				}
				else{

			  $http.post('/api/customer/update',$scope.customer).success(function(response) {
		           if(response.isSuccess == true){
		        		 if ($scope.files.length > 0) {

		                     angular.forEach($scope.files, function(files, index) {
		                         var frmData = new FormData();
		                         frmData.append("file", files);
		                         frmData.append("custCode", response.custCode);
		                         $.ajax({
		                             type : "POST",
		                             url : "/api/customer/saveuploadfile",
		                             data : frmData,
		                             contentType : false,
		                             processData : false,
		                             success : function(result) {}
		                         });
		                     });

		                }
		        		 if ($scope.files1.length > 0) {
		                     angular.forEach($scope.files1, function(files1, index) {
		                         var frmData = new FormData();
		                         frmData.append("file1", files1);
		                         frmData.append("custCode", response.custCode);
		                         $.ajax({
		                             type : "POST",
		                             url : "/api/customer/saveuploadfile1",
		                             data : frmData,
		                             contentType : false,
		                             processData : false,
		                             success : function(result) {}
		                         });
		                     });

		                }
		        		 if ($scope.files2.length > 0) {
		                     angular.forEach($scope.files2, function(files2, index) {
		                         var frmData = new FormData();
		                         frmData.append("file2", files2);
		                         frmData.append("custCode", response.custCode);
		                         $.ajax({
		                             type : "POST",
		                             url : "/api/customer/saveuploadfile2",
		                             data : frmData,
		                             contentType : false,
		                             processData : false,
		                             success : function(result) {}
		                         });
		                     });

		                }if ($scope.files3.length > 0) {
		                     angular.forEach($scope.files3, function(files3, index) {
		                         var frmData = new FormData();
		                         frmData.append("file3", files3);
		                         frmData.append("custCode", response.custCode);
		                         $.ajax({
		                             type : "POST",
		                             url : "/api/customer/saveuploadfile3",
		                             data : frmData,
		                             contentType : false,
		                             processData : false,
		                             success : function(result) {}
		                         });
		                     });

		                }
		                
		                if ($scope.filestax.length > 0) {
		                     angular.forEach($scope.filestax, function(filestax, index) {
		                         var frmData = new FormData();
		                         frmData.append("filestax", filestax);
		                         frmData.append("custCode", response.custCode);
		                         $.ajax({
		                             type : "POST",
		                             url : "/api/customer/saveuploadfiletax",
		                             data : frmData,
		                             contentType : false,
		                             processData : false,
		                             success : function(result) {}
		                         });
		                     });

		                }
		                
		                
		           	 
			         	 if ($scope.filesgst.length > 0) {
		                     angular.forEach($scope.filesgst, function(filesgst, index) {
		                         var frmData = new FormData();
		                         frmData.append("filesgst", filesgst);
		                         frmData.append("custCode", response.custCode);
		                         $.ajax({
		                             type : "POST",
		                             url : "/api/customer/saveuploadfilegst",
		                             data : frmData,
		                             contentType : false,
		                             processData : false,
		                             success : function(result) {}
		                         });
		                     });

		                }
		                
                        if(response.message!=null && response.message!=""){
		                	
		                	logger.logSuccess(response.message);
		                	
		                }else{
				               logger.logSuccess("Updated Successfully!");
		                }
		               $state.go("app.crm.customer.list",{tenantid:$stateParams.tenantid}); 
		           }else{
		               logger.logError(response.message);
		           }
		        });
		  	}
			  
		  }
	}
      }
      else{
	  if (new validationService().checkFormValidity(CustomerMasterForm)) {
		  
 var flag = true;
 var flag1 = true;
 var flag2 = true;
           
              
		  if ($scope.customer.email != undefined && $scope.customer.email != null && $scope.customer.email != '') {
              
              flag = $scope.validateEmail($scope.customer.email);
          } 
		  
		  if ($scope.customer.activeCust == 'Y' ) {
              
         //     $scope.customer.active=true;
              $scope.customer.inactive_reason='';
          }
		 
			 
		  if ($scope.customer.notifyEmail != undefined && $scope.customer.notifyEmail != null && $scope.customer.notifyEmail != '') {
		              
		              flag1 = $scope.validateEmailnotify($scope.customer.notifyEmail);
		          }
		  
        if ($scope.customer.invoiceEmail != undefined && $scope.customer.invoiceEmail != null && $scope.customer.invoiceEmail != '') {
              
		      flag2 = $scope.validateInvoiceEmail($scope.customer.invoiceEmail);
		  }
		  
		  
	//	  if ($scope.customer.shipper != undefined && $scope.customer.shipper != null && $scope.customer.shipper != '' || $scope.customer.consignee != undefined && $scope.customer.consignee != null && $scope.customer.consignee != '' ||
				//	 $scope.customer.notifyParty != undefined && $scope.customer.notifyParty != null && $scope.customer.notifyParty != '' ||$scope.customer.agreementParty != undefined && $scope.customer.agreementParty != null && $scope.customer.agreementParty != '' ) {
		  if (flag == true && flag1== true){
		//	  $scope.customer.fromDate = $('#fromDate').val();
			  $scope.customer.dateofbirth = $('#dateofbirth').val();
			  
			  if($scope.customer.excemption=='yes')
			  {
			      if($scope.filestax.length == 0)
			    	  {
			    	  logger.logError("Please Upload Exemption Supporting Doc");
			    	  }
			    
			      
			      else{
   if ($scope.customer.custname.length < 5) {
					logger.logError("Name of the Organisation should be above 5 characters!");
				}else{
				  $http.post('/api/customer/update',$scope.customer).success(function(response) {
			           if(response.isSuccess == true){
			        		 if ($scope.files.length > 0) {

			                     angular.forEach($scope.files, function(files, index) {
			                         var frmData = new FormData();
			                         frmData.append("file", files);
			                         frmData.append("custCode", response.custCode);
			                         $.ajax({
			                             type : "POST",
			                             url : "/api/customer/saveuploadfile",
			                             data : frmData,
			                             contentType : false,
			                             processData : false,
			                             success : function(result) {}
			                         });
			                     });

			                }
			        		 if ($scope.files1.length > 0) {
			                     angular.forEach($scope.files1, function(files1, index) {
			                         var frmData = new FormData();
			                         frmData.append("file1", files1);
			                         frmData.append("custCode", response.custCode);
			                         $.ajax({
			                             type : "POST",
			                             url : "/api/customer/saveuploadfile1",
			                             data : frmData,
			                             contentType : false,
			                             processData : false,
			                             success : function(result) {}
			                         });
			                     });

			                }
			        		 if ($scope.files2.length > 0) {
			                     angular.forEach($scope.files2, function(files2, index) {
			                         var frmData = new FormData();
			                         frmData.append("file2", files2);
			                         frmData.append("custCode", response.custCode);
			                         $.ajax({
			                             type : "POST",
			                             url : "/api/customer/saveuploadfile2",
			                             data : frmData,
			                             contentType : false,
			                             processData : false,
			                             success : function(result) {}
			                         });
			                     });

			                }if ($scope.files3.length > 0) {
			                     angular.forEach($scope.files3, function(files3, index) {
			                         var frmData = new FormData();
			                         frmData.append("file3", files3);
			                         frmData.append("custCode", response.custCode);
			                         $.ajax({
			                             type : "POST",
			                             url : "/api/customer/saveuploadfile3",
			                             data : frmData,
			                             contentType : false,
			                             processData : false,
			                             success : function(result) {}
			                         });
			                     });

			                }
			                
			                if ($scope.filestax.length > 0) {
			                     angular.forEach($scope.filestax, function(filestax, index) {
			                         var frmData = new FormData();
			                         frmData.append("filestax", filestax);
			                         frmData.append("custCode", response.custCode);
			                         $.ajax({
			                             type : "POST",
			                             url : "/api/customer/saveuploadfiletax",
			                             data : frmData,
			                             contentType : false,
			                             processData : false,
			                             success : function(result) {}
			                         });
			                     });

			                }
			                
			                
			           	 
				         	 if ($scope.filesgst.length > 0) {
			                     angular.forEach($scope.filesgst, function(filesgst, index) {
			                         var frmData = new FormData();
			                         frmData.append("filesgst", filesgst);
			                         frmData.append("custCode", response.custCode);
			                         $.ajax({
			                             type : "POST",
			                             url : "/api/customer/saveuploadfilegst",
			                             data : frmData,
			                             contentType : false,
			                             processData : false,
			                             success : function(result) {}
			                         });
			                     });

			                }
			                
			               logger.logSuccess("Updated Successfully!");
			               $state.go("app.crm.customer.list",{tenantid:$stateParams.tenantid}); 
			           }else{
			               logger.logError(response.message);
			           }
			        });
			        }
			  	}
			  }
			  else if($scope.customer.excemption=='no') {

				   if ($scope.customer.custname.length < 5) {
					logger.logError("Name of the Organisation should be above 5 characters!");
				}else{
				  $http.post('/api/customer/update',$scope.customer).success(function(response) {
			           if(response.isSuccess == true){
			        		 if ($scope.files.length > 0) {

			                     angular.forEach($scope.files, function(files, index) {
			                         var frmData = new FormData();
			                         frmData.append("file", files);
			                         frmData.append("custCode", response.custCode);
			                         $.ajax({
			                             type : "POST",
			                             url : "/api/customer/saveuploadfile",
			                             data : frmData,
			                             contentType : false,
			                             processData : false,
			                             success : function(result) {}
			                         });
			                     });

			                }
			        		 if ($scope.files1.length > 0) {
			                     angular.forEach($scope.files1, function(files1, index) {
			                         var frmData = new FormData();
			                         frmData.append("file1", files1);
			                         frmData.append("custCode", response.custCode);
			                         $.ajax({
			                             type : "POST",
			                             url : "/api/customer/saveuploadfile1",
			                             data : frmData,
			                             contentType : false,
			                             processData : false,
			                             success : function(result) {}
			                         });
			                     });

			                }
			        		 if ($scope.files2.length > 0) {
			                     angular.forEach($scope.files2, function(files2, index) {
			                         var frmData = new FormData();
			                         frmData.append("file2", files2);
			                         frmData.append("custCode", response.custCode);
			                         $.ajax({
			                             type : "POST",
			                             url : "/api/customer/saveuploadfile2",
			                             data : frmData,
			                             contentType : false,
			                             processData : false,
			                             success : function(result) {}
			                         });
			                     });

			                }if ($scope.files3.length > 0) {
			                     angular.forEach($scope.files3, function(files3, index) {
			                         var frmData = new FormData();
			                         frmData.append("file3", files3);
			                         frmData.append("custCode", response.custCode);
			                         $.ajax({
			                             type : "POST",
			                             url : "/api/customer/saveuploadfile3",
			                             data : frmData,
			                             contentType : false,
			                             processData : false,
			                             success : function(result) {}
			                         });
			                     });

			                }
			                
			                if ($scope.filestax.length > 0) {
			                     angular.forEach($scope.filestax, function(filestax, index) {
			                         var frmData = new FormData();
			                         frmData.append("filestax", filestax);
			                         frmData.append("custCode", response.custCode);
			                         $.ajax({
			                             type : "POST",
			                             url : "/api/customer/saveuploadfiletax",
			                             data : frmData,
			                             contentType : false,
			                             processData : false,
			                             success : function(result) {}
			                         });
			                     });

			                }
			                
			                
			           	 
				         	 if ($scope.filesgst.length > 0) {
			                     angular.forEach($scope.filesgst, function(filesgst, index) {
			                         var frmData = new FormData();
			                         frmData.append("filesgst", filesgst);
			                         frmData.append("custCode", response.custCode);
			                         $.ajax({
			                             type : "POST",
			                             url : "/api/customer/saveuploadfilegst",
			                             data : frmData,
			                             contentType : false,
			                             processData : false,
			                             success : function(result) {}
			                         });
			                     });

			                }
			                
			               logger.logSuccess("Updated Successfully!");
			               $state.go("app.crm.customer.list",{tenantid:$stateParams.tenantid}); 
			           }else{
			               logger.logError(response.message);
			           }
			        });
			  	}
				  
			  }
	
		  }else{
			  logger.logError("Please Enter Valid  Email Address");
		  }
	
		 
	  }else {
			toaster
			.pop('error',"Please fill the required fields",logger.getErrorHtmlNew(CustomerMasterForm.$validationSummary),5000, 'trustedHtml');
}
	  }
	    
  }
	    
	};
	

	
	$scope.getSearch = function (){
		$scope.customerNew.custCode = custCode;
		
		 $http.post('/api/customer/searchRatequote', $scope.customerNew).success(function(result) {
			
			 if (result.length > 0){
				 $scope.rowCollection1 = result;
				 $scope.getActualTotal();
			 } else{
				 $scope.rowCollection1 = [];
				 logger.logError("No records found!!!");
			 }
			 
			 
			 
			 
				     
		
	});
		 
	}
	
	 /*d20_g:'',
	   d40_g:'',
	   r40_g:'',*/
	
  	$scope.getActualTotal = function(){
		 $scope.actualvolumed20total = 0;
		 $scope.actualvolumed40total = 0;
		 $scope.actualvolumer40total = 0;
		 $scope.actualvolumeteutotal = 0;
		 $scope.actualvolumemontotal = 0;
		
	   
   	    for(var i = 0; i < $scope.rowCollection1.length; i++){
   	    if($scope.rowCollection1[i].quotationNo=="TOTAL"){
   	        var item = $scope.rowCollection1[i];
   	        $scope.actualvolumed20total = $scope.actualvolumed20total + item.d20_g;
   	        $scope.actualvolumed40total = $scope.actualvolumed40total + item.d40_g;
   	        $scope.actualvolumer40total = $scope.actualvolumer40total + item.r40_g;
   	        $scope.actualvolumeteutotal = $scope.actualvolumeteutotal + item.teuval;
   	        $scope.actualvolumemontotal = $scope.actualvolumemontotal + item.bookingtotrev;
   	      
   	    }
   	  
	}
 $scope.actualvolumed20total = $scope.actualvolumed20total.toFixed(2);
$scope.actualvolumed40total = $scope.actualvolumed40total.toFixed(2);
$scope.actualvolumer40total = $scope.actualvolumer40total.toFixed(2);
$scope.actualvolumeteutotal = $scope.actualvolumeteutotal.toFixed(2);
$scope.actualvolumemontotal = $scope.actualvolumemontotal.toFixed(2);
   	
}
	
	
	 $scope.exportExcel= function(){
	    	
	    	console.log($scope.displayedCollection);
	    	console.log($scope.rowCollection);
	    	
	   // 	$scope.customerProfile.searchList = $scope.displayedCollection
	    //	$scope.customerProfile.searchList = $scope.rowCollection
	    	$scope.customerNew.custCode = custCode;

	         $http.post('/api/customer/getSearchExcel', $scope.customerNew).success(function(response) {
	             if(response){
	                 ;
	                 $("#customerProfile").bind('click', function() {
	                 });
	                 $('#customerProfile').simulateClick('click');
	                 logger.logSuccess("Exported successfully!");
	             }else{
	                 logger.logError("Failed to export");
	             }
	             
	         }).error(function(response) {
	             logger.logError("Error Please Try Again");
	         });
	 
	    }
	    
	    
	    $.fn.simulateClick = function() {
	        return this.each(function() {
	            if ('createEvent' in document) {
	                var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
	                evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
	                this.dispatchEvent(evt);
	            } else {
	                this.click(); // IE
	            }
	        });
	    }
	
	
	
	

	
	$scope.resetSearch = function (){
		$scope.customerNew.month = '';
		$scope.customerNew.year = '';
		$scope.customerNew.custCode = custCode;
		
		 $http.post('/api/customer/searchRatequote', $scope.customerNew).success(function(result) {
			
			 if (result.length > 0) {
				 $scope.rowCollection1 = result;
			 }else{
				 $scope.rowCollection1 = [];	
				 logger.logError("No records found!!!");
			 }
			 
	});
}
	
	//Edit
	$scope.isEdit=false;
	$scope.showAddressProof = false;
	$scope.showKYCDoc = false;
	$scope.showExemptionSupportDoc = false;
	$scope.showGSTDoc = false;
	  var custCode = $location.search().custCode;
	  if(custCode != null){
		  
		  $scope.isEdit=true;
		  $http.post('/api/customer/edit?custCode=' +custCode).success(function(result) {
			  
	          if (result.isEdit == false) {
	              logger.logError("Please Try Again");
	          } else {
	              console.log("result***************for viewwwwwwwwwwwwwwwwww*******");
	              console.log(result);
	              result.approvedValue = Number(result.approvedValue);	             
	              $scope.customer = result;
	              
	             
	            /*  var i;
	              for( i=1 ; i<=4;i++){
		            	 
	            	  if($scope.inactiveRreason==$scope.customer.inactive_reason){
	            		  
	            		  $scope.customer.inactive_reason=inactiveRreason.text;
	            		  
	            	  }
		             }*/
	            
	              
	             if ($scope.customer.active == true ) {
	                   
	                   $scope.customer.activeCust='Y';
	               }else{
	            	   
	            	   $scope.customer.activeCust='N';
	               }
	              
	              if ($scope.customer.files2.length > 0){
	            	  $scope.showAddressProof = true;
	              }else {
	            	  $scope.showAddressProof = false;
	              }
	              if ($scope.customer.files1.length > 0){
	            	  $scope.showKYCDoc = true;
	              }else {
	            	  $scope.showKYCDoc = false;
	              }
	              if ($scope.customer.filestax.length > 0){
	            	  $scope.showExemptionSupportDoc = true;
	              }else {
	            	  $scope.showExemptionSupportDoc = false;
	              }
	              if ($scope.customer.files3.length > 0){
	            	  $scope.showGSTDoc = true;
	              }else {
	            	  $scope.showGSTDoc = false;
	              }
	              $scope.rowCollection = result.list;
	             // $scope.rowCollection1 = result.bookinglist;
	              $scope.rowCollection2 = result.ratereqlist;
	          //    $scope.rowCollection3 = result.invoicelist;
	              $scope.rowCollection4 = result.customerDtl;
	              $scope.rowCollection5 = result.customerDtl1;
	             // $scope.rowCollection9 = result.list;
	        //      $scope.rowCollection10 = result.detentionReport; 
	              $scope.existCustFlag = result.checkExistCount;
	          //    $scope.rowCollection7 = result.bookingCancellist;
 	              
	              $scope.act = false;
	              if($scope.userDetails.userId == result.creditAprovedBy){
	            	  $scope.act = true;
	              }

	           /*   $scope.companyList=[
				        {
				            id : 'C0001',
				            text : 'swifly'
				        }
				        ]*/
	              
	              $http.post('/api/branch/companylistbasedonLoc?custCode=' + custCode).success(function(data) {
	          		$scope.companyList=data;
	          		  var foundItemDest = $filter('filter')($scope.companylist, { id:  1 })[0];
	          	         $scope.corgReport.companyCode=foundItemDest.id;
	          }); 
	              
	              $scope.yearList=[
	              {
	            	  id : '2020',
			            text : '2020'
	            	  
	              },
	              {
	            	  id : '2021',
			            text : '2021'
	            	  
	              },
	              {
	            	  id : '2022',
			            text : '2022'
	            	  
	              },
	              {
	            	  id : '2023',
			            text : '2023'
	            	  
	              },{
	            	  id : '2024',
			            text : '2024'
	            	  
	              },
	              {
	            	  id : '2025',
			            text : '2025'
	            	  
	              },
	              {
	            	  id : '2026',
			            text : '2026'
	            	  
	              },
	              {
	            	  id : '2027',
			            text : '2027'
	            	  
	              },
	              {
	            	  id : '2028',
			            text : '2028'
	            	  
	              }]
	              
	              
	              
	              $scope.weekList=[{
	            	  id : '1',
			            text : '1'
	            	  
	              },
	              {
	            	  id : '2',
			            text : '2'
	            	  
	              },
	              {
	            	  id : '3',
			            text : '3'
	            	  
	              },
	              {
	            	  id : '4',
			            text : '4'
	            	  
	              },
	              {
	            	  id : '5',
			            text : '5'
	            	  
	              },{
	            	  id : '6',
			            text : '6'
	            	  
	              },{
	            	  id : '7',
			            text : '7'
	            	  
	              },
	              {
	            	  id : '8',
			            text : '8'
	            	  
	              },
	              {
	            	  id : '9',
			            text : '9'
	            	  
	              },
	              {
	            	  id : '10',
			            text : '10'
	            	  
	              },
	              {
	            	  id : '11',
			            text : '11'
	            	  
	              },{
	            	  id : '12',
			            text : '12'
	            	  
	              }]
	              
	              $scope.corgReport = {
	            	        companyCode : 'C0001',
	            	        selectedDate : '',
	            	        fromDate : '',
	            	        toDate : '',
	            	        year : '',
	            	        fromWeek : '',
	            	        toWeek : '',
	            	        customerCode : $scope.customer.custCode,
	            	        mloCode : '',
	            	        chartType : 'L',
	            	        totalWeek : '12',
	            	        from : 0,
	            	        to : 0,
	            	        isConsolidated : 'C'

	            	    }
	            	    $scope.corgList = [];
	            	    $scope.isChart = false;
	            	    $scope.isChart1 = false;
	            	    $scope.weekEndDate = '';
	            	    $scope.cusCard = {};
	            	    $scope.chartView = false;
	            	    $scope.lineIntialized = false;
	            	    $scope.consolidated = false;
	            	    
	            	    $scope.viewCorgReportAsOnDate();
	             
	              $http.post('/app/commonUtility/getcustomernew').success(function(datas) {
 	    			  $scope.custmerList=datas.lCommonUtilityBean;
	    			 
	    		}).error(function(datas) {

	    		});
	               }
	             }).error(function(data) {

	         });
	  }
	   
	  $scope.creditApproved = function(){
		  
		  var userId = custCode;
			
	      $http.post('/api/customer/creditApproved?userID='+userId).success(function(data) {
	    	  if (data.success) {
	            	logger.logSuccess("Approved SuccessFully");
	            } else {
	                logger.logError("Error Please Try Again");
	            }

	        }).error(function(data) {
	            logger.logError("Error Please Try Again");
	        });
		
		
	}

	  $scope.creditReject = function(){
	  	
	  	
	  var userId = custCode;
	  
	      $http.post('/api/customer/creditReject?userID='+userId).success(function(data) {
	            if (data.success) {
	            	logger.logSuccess("Rejected SuccessFully");
	            } else {
	                logger.logError("Error Please Try Again");
	            }

	        }).error(function(data) {
	            logger.logError("Error Please Try Again");
	        });
	  		
	  	}
	  
	  $scope.corgReport = {
  	        companyCode : 'C0001',
  	        selectedDate : '',
  	        fromDate : '',
  	        toDate : '',
  	        year : '',
  	        fromWeek : '',
  	        toWeek : '',
  	        customerCode : $scope.customer.custCode,
  	        mloCode : '',
  	        chartType : 'L',
  	        totalWeek : '12',
  	        from : 0,
  	        to : 0,
  	        isConsolidated : 'C'

  	    }
  	    $scope.corgList = [];
  	    $scope.isChart = false;
  	    $scope.isChart1 = false;
  	    $scope.weekEndDate = '';
  	    $scope.cusCard = {};
  	    $scope.chartView = false;
  	    $scope.lineIntialized = false;
  	    $scope.consolidated = false;
  	    

  	    $scope.pending = function(obj, from, to, consolidated) {
  	        $scope.corgReport.from = from;
  	        $scope.corgReport.to = to;
  	        $scope.corgReport.week = obj.week;
  	        $scope.corgReport.isConsolidated = consolidated;
  	        ngDialog.open({
  	            scope : $scope,
  	            template : 'views/reports/finance/corgCustomerView',
  	            controller : $controller('custCardCtrl', {
  	                $scope : $scope,
  	                purchaseObject : $scope.corgReport
  	            }),
  	            className : 'ngdialog-theme-plain',
  	            showClose : false,
  	            closeByDocument : false,
  	            closeByEscape : false,
  	            preCloseCallback : $scope.getList
  	        });
  	    }

  	    var barChart = '';
  	    
     $scope.viewCorgChart = function() {
    	 ;
        $scope.consolidated = false;
        $scope.isChart = true;
        $scope.isChart1 = false;
        $scope.remittanceData = [];
        $scope.invoicingData = [];
        $scope.weekListMap = [];
        $http.post('/app/corgCustomerWise/viewCorgReportAsOnDate', $scope.corgReport).success(function(data) {
            if (data.success) {
                $scope.remittanceData = [];
                $scope.invoicingData = [];
                $scope.weekListMap = [];
                angular.forEach(data.lCorgList, function(value, key) {
                    $scope.weekListMap.push(value.week);
                    $scope.remittanceData.push(value.remittance);
                    $scope.invoicingData.push(value.invoicing);
                });
                // $scope.createBarChat();
                $scope.checkChartType();
            }
        });
    }
     
         $scope.resetRateSearch = function (){
 		$scope.customerNew.month = '';
 		$scope.customerNew.year = '';
 		$scope.customerNew.custCode = custCode;
 		
 		 $http.post('/api/customer/searchRateQ', $scope.customerNew).success(function(result) {
 			
 			 if (result.length > 0) {
 				$scope.rowCollection9 = result;
 			 }else{
 				$scope.rowCollection9 = [];
 				logger.logError("No records found!!!");
 			 }
 				     
 	});
 }
     
        
         
         
         
         
         $scope.getRateSearch = function (){
      		$scope.customerNew.custCode = custCode;
      		
      		 $http.post('/api/customer/searchRateQ', $scope.customerNew).success(function(result) {
      			
      			 if (result.length > 0) {
      				$scope.rowCollection9 = result;
      			 }else {
      				$scope.rowCollection9 = [];
      				logger.logError("No records found!!!");
      			 }
      				     
      	});
      }

     $scope.checkChartType = function() {
         if ($scope.corgReport.chartType == 'L')
             $scope.lineChart();
         else
             $scope.barChart();
     }

     $scope.lineChart = function() {
         $scope.lineIntialized = true;
         var title = "";
         if ($scope.corgReport.customerCode != undefined && $scope.corgReport.customerCode != '') {
             title = " Customer :" + $scope.customer.custname;
         }
         
         
         Highcharts.chart('container', {
        	    chart: {
        	        type: 'line'
        	    },
        	    title: {
        	        text: 'Billing Vs Remittance'
        	    },
        	    subtitle: {
        	        text: title
        	    },
        	    /*xAxis: {
        	        categories: ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun', 'Jul', 'Aug', 'Sep', 'Oct', 'Nov', 'Dec']
        	    },
        	    yAxis: {
        	        title: {
        	            text: 'Temperature (°C)'
        	        }
        	    },*/
        	    plotOptions: {
        	        line: {
        	            dataLabels: {
        	                enabled: true
        	            },
        	            enableMouseTracking: true
        	        }
        	    },
        	    series: [{
        	        name: 'Invoicing',
        	        data: $scope.invoicingData
        	    }, {
        	        name: 'Remittance',
        	        data:$scope.remittanceData
        	    }]
        	});
         
         console.log($scope.weekListMap);
         document.getElementById("chartContainer").innerHTML = "&nbsp;";
         document.getElementById("chartContainer").innerHTML = '<canvas id="corgBar"   height="400" width="1200"></canvas>';

         var ctx = document.getElementById('corgBar').getContext('2d');
         var myChart = new Chart(ctx, {
             type : 'line',
             options : {
                 title : {
                     display : true,
                     text : title,
                     position : 'top'
                 },

                 scales : {
                     yAxes : [ {
                         ticks : {
                             min : 0,

                         }
                     } ]
                 },
                 pointDotRadius : 10

             },
             data : {
                 labels : $scope.weekListMap,
                 datasets : [ {
                     label : "Invoicing",
                     backgroundColor : "rgba(0,0,255,1)",
                     borderColor : "rgba(0,0,255,1)",
                     borderWidth : 1,
                     fill : false,
                     data : $scope.invoicingData
                 }, {
                     label : "Remittance",
                     backgroundColor : "rgba(165,42,42,1)",
                     borderColor : "rgba(165,42,42,1)",
                     borderWidth : 1,
                     fill : false,
                     data : $scope.remittanceData
                 } ]
             }
         });
     }

     $scope.barChart = function() {
         $scope.lineIntialized = true;
         var title = "";
         if ($scope.corgReport.customerCode != undefined && $scope.corgReport.customerCode != '') {
             title = " Customer :" + $scope.customer.custname;
         }
         
         Highcharts.chart('container1', {
     	    chart: {
     	        type: 'column'
     	    },
             title: {
                 text: title
             },
             subtitle: {
                 text: 'Billing Vs Remittance'
             },
         /*    xAxis: {
                 categories: ['Africa', 'America', 'Asia', 'Europe', 'Oceania'],
                 title: {
                     text: null
                 }
             },
             yAxis: {
                 min: 0,
                 title: {
                     text: 'Population (millions)',
                     align: 'high'
                 },
                 labels: {
                     overflow: 'justify'
                 }
             },*/
             tooltip: {
                 formatter: function() {
                     return ''+
                         this.series.name +': '+ this.y +' millions';
                 }
             },
             plotOptions: {
                 bar: {
                     dataLabels: {
                         enabled: true
                     }
                 }
             },
             legend: {
                 layout: 'vertical',
                 align: 'right',
                 verticalAlign: 'top',
                 x: -100,
                 y: 100,
                 floating: true,
                 borderWidth: 1,
                 backgroundColor: '#FFFFFF',
                 shadow: true
             },
             credits: {
                 enabled: true
             },
             series: [{
                 name: 'Invoicing',
                 data: $scope.invoicingData
             }, {
                 name: 'Remittance',
                 data: $scope.remittanceData
             } ]
         });

         console.log($scope.weekListMap);
         document.getElementById("chartContainer").innerHTML = '&nbsp;';
         document.getElementById("chartContainer").innerHTML = '<canvas id="corgBar"   height="400" width="1200"></canvas>';

         var ctx = document.getElementById('corgBar').getContext('2d');
         var myChart = new Chart(ctx, {
             type : 'bar',
             options : {
                 title : {
                     display : true,
                     text : title,
                     position : 'top'
                 },

                 scales : {
                     yAxes : [ {
                         ticks : {
                             min : 0,

                         }
                     } ]
                 },
                 pointDotRadius : 10

             },
             data : {
                 labels : $scope.weekListMap,
                 datasets : [ {
                     label : "Invoicing",
                     backgroundColor : "rgba(0,0,255,1)",

                     data : $scope.invoicingData
                 }, {
                     label : "Remittance",
                     backgroundColor : "rgba(165,42,42,1)",

                     data : $scope.remittanceData
                 } ]
             }
         });
     }
     
	   $scope.viewCorgReportAsOnDate = function() {
	        $scope.consolidated = false;
	        $scope.isChart = false;
	        $scope.isChart1 = false;
	        $scope.rowCollection = [];
	        /*
	         * if($scope.corgReport.customerCode !='' &&
	         * $scope.corgReport.customerCode !=undefined){
	         */
	        $http.post('/app/corgCustomerWise/viewCorgReportAsOnDateWeekly', $scope.corgReport).success(function(data) {
	            if (data.success) {
	                ;
	                $scope.custCard = data;
	                $scope.corgList = data.lCorgList;
	                $scope.rowCollection = data.lCorgList;
	            } else {
	                logger.logError("Error Please Try Again");
	            }

	        }).error(function(data) {
	            logger.logError("Error Please Try Again");
	        });
	        /*
	         * }else{ logger.logError("Please select payer"); }
	         */
	    }
	   
	   $scope.viewAgewiseChart = function() {
	        $scope.consolidated = false;
	        $scope.isChart = false;
	        $scope.isChart1 = true;

	        $http.post('/app/corgCustomerWise/viewCorgReportAsOnDateWeekly', $scope.corgReport).success(function(data) {
	            if (data.success) {
	                console.log("final list");
	                console.log(data)
	                $scope.weekListAgeWise = [];
	                $scope.lBelow30List = [];
	                $scope.l30to45List = [];
	                $scope.l45to60List = [];
	                $scope.lAbove60List = [];
	                // var data=$scope.custCard.wiseBean;
	                $scope.weekListAgeWise = data.wiseBean.lWeekList;
	                $scope.lBelow30List = data.wiseBean.lBelow30List;
	                $scope.l30to45List = data.wiseBean.l3045List;
	                $scope.l45to60List = data.wiseBean.l4560List;
	                $scope.lAbove60List = data.wiseBean.lAbove60List;
	                $scope.createSecondChat();
	            }
	        }).error(function(datas) {
	            logger.logError("Error");
	        });
	    }

	    // second chart
	    $scope.createSecondChat = function() {

	        var title = "";
	        if ($scope.corgReport.mloName != undefined && $scope.corgReport.mloName != '') {
	            title = "<b> Customer</b> :" + $scope.corgReport.mloName + " ";
	        }
	        if ($scope.corgReport.payerName != undefined && $scope.corgReport.payerName != '') {
	            title = title + "<b>Payer</b> :" + $scope.corgReport.payerName + "";
	        }
	        var chart = {
	            type : 'column'
	        };
	        var title = {
	            text : title,
	            style : {
	                "color" : "#333333",
	                "fontSize" : "12px"
	            }
	        };
	        var xAxis = {

	            categories : $scope.weekListAgeWise,

	            title : {
	                text : 'Weeks'
	            },
	            crosshair : true
	        };
	        var yAxis = {
	            min : 0,
	            title : {
	                text : 'Outstandings'
	            },
	            stackLabels : {
	                enabled : false,
	                style : {
	                    fontWeight : 'bold',
	                    color : (Highcharts.theme && Highcharts.theme.textColor) || 'gray'
	                }
	            }
	        };
	        var legend = {
	            align : 'right',
	            x : -10,
	            verticalAlign : 'top',
	            y : 20,
	            floating : true,
	            backgroundColor : (Highcharts.theme && Highcharts.theme.background2) || 'white',
	            borderColor : '#CCC',
	            borderWidth : 1,
	            shadow : false
	        };

	        var tooltip = {
	            headerFormat : '<span style="font-size:10px"> Week {point.key}</span><table>',
	            pointFormat : '<tr><td style="color:{series.color};padding:0">{series.name}: </td>' + '<td style="padding:0"><b>{point.y:.1f} USD</b></td></tr>',
	            footerFormat : '</table>',
	            shared : true,
	            useHTML : true
	        };
	        var plotOptions = {
	            column : {
	                stacking : 'normal',
	                series : {
	                    colorByPoint : true
	                }

	            }
	        };
	        var credits = {
	            enabled : false
	        };

	        var series = [ {
	            name : 'Above 60',
	            data : $scope.lAbove60List,
	            colorByPoint : false,
	            color : '#FF0000'
	        }, {
	            name : '45-60',
	            data : $scope.l45to60List,
	            colorByPoint : false,
	            color : '#FE9A2E'
	        }, {
	            name : '30-45',
	            data : $scope.l30to45List,
	            color : '#0000FF'
	        }, {
	            name : 'BELOW 30',
	            data : $scope.lBelow30List,
	            colorByPoint : false,
	            color : '#74DF00'
	        } ];

	        var json = {};
	        json.chart = chart;
	        json.title = title;
	        json.xAxis = xAxis;
	        json.yAxis = yAxis;
	        json.legend = legend;
	        json.tooltip = tooltip;
	        json.plotOptions = plotOptions;
	        json.credits = credits;
	        json.series = series;
	        $('#secondChart').highcharts(json);

	    };

	    $scope.reset1 = function() {
	        $scope.corgReport = {
	        		   companyCode : 'C0001',
	         	        selectedDate : '',
	         	        fromDate : '',
	         	        toDate : '',
	         	        year : '',
	         	        fromWeek : '',
	         	        toWeek : '',
	         	        customerCode : $scope.customer.custCode,
	         	        mloCode : '',
	         	        chartType : 'L',
	         	        totalWeek : '12',
	         	        from : 0,
	         	        to : 0,
	         	        isConsolidated : 'C'

	        } 
	    }

	    
	  //Reset
	  $scope.reset = function() {

		  if(!$scope.isEdit){
			  
			  $scope.customer = {			
					   custCode:'',
					   custname :'',
					   custshortname:'', 
					   address:'', 
					   officeno :'',
					   area :'',
					   telexno :'',
					   countryname:'', 
					   state:'', 
					  crlimit:'', 
					   faxno :'',
					   exchangerate :'',
					   email :'',
					   currency :'',
					   bookingemail :'',
					   bookingperson:'', 
					   salesemail :'',
					   salesperson :'',
					   operationemail :'',
					   operationperson:'', 
					   financeemail :'',
					   financeperson:'', 
					   faxnum :'',
					   invoiceEmail:'', 
					   telnum :'',
					   custcategory :'',
					   financeattn:'', 
					   subslot:'', 
					  shipper:'',
					  consignee:'',
					  notifyParty:'',
					  agreementParty:'',
					  jvPartner:'',
					   custType :'',
					   creditcust:'', 
					   paymentcenter :'',
					   companytype :'',
					   active :true,
					   activeCust : 'Y',
					   controllingAgent :'',
					   slotoperator:'', 
					  relatedparty:'', 
					  gencargo:'',
					  refercargo:'',
					  booking:'',
					  pricing:'',
					  operations:'',
					  finance:'',
					   vatno:'', 
					   bl:'', 
					   city:'', 
					   attachedfile:'',
					   isSuccess:''
			    };
			  
			  
		}else{
			
			var custCode = $location.search().custCode;
			  if(custCode != null){
				  
				  $scope.isEdit=true;
				  $http.post('/api/customer/edit?custCode=' +custCode).success(function(result) {
			          
			          if (result.isEdit == false) {
			              logger.logError("Please Try Again");
			          } else {
			              console.log("result***************for viewwwwwwwwwwwwwwwwww*******");
			              console.log(result);
			              $scope.customer = result;
			                
			             
			          }
			            
			         }).error(function(data) {

			         });
			  }
			
		}

		}
	  
	

/*	
	
 $scope.rowCollection = [];
 $scope.rowCollection1 = [];
var date  = new Date();
var date =  date.getDate() + "/" + date.getMonth() + "/" + date.getFullYear() + " " + date.getHours() + ":" + date.getMinutes();
	$scope.rowCollectionFollowup=[];
    $scope.referralList=[];
    $scope.isEdit = false;
    $scope.isCustomFollowEdit = false;
	$scope.customComm = {
			customerCode : '',
			accountNumber: '',
	        customCommunicate : '',
	        customBound : '',
	        subject : '',
	        message : '',
	        meetCallDate : date,
	        customId: '',
	        customCommId : '',
	        referral:'',
	        nextFollowUpDate:'',
	        assignedTo:'',
	        personmet:''
	    };
	$scope.finance = {
			invoicenum : '',
			raisedDate : '',
			dueDate : '',
			paymentStatus :'',
			acctHead : ''
	};
	
    $scope.isShow = '';
    
    
    var customerCode = $location.search().customerCode;
    
    $scope.getTripList=function(){
     var editUrl = '/customer/list1';
            $http({
                url : editUrl,
                params : {
                    "customerCode" : customerCode
                },
                method : "GET",
                datatype : 'JSON',
                'Accept' : 'application/json',
                headers : {
                    'Content-Type' : 'application/json'
                }

            }).success(function(data) {
                
            	$scope.rowCollection = data.tripList;
            	//alert(3)
            });
    }
    $scope.getTripList();
    
    $scope.getFinanceList=function(){
     var editUrl = '/app/receivable/getSOACustomerDtlReport';
            $http({
                url : editUrl,
                params : {
                    "customerCode" : customerCode
                },
                method : "get",
                datatype : 'JSON',
                'Accept' : 'application/json',
                headers : {
                    'Content-Type' : 'application/json'
                }

            }).success(function(data) {
                
            	$scope.rowCollection1 = data.tripList;
            	//alert(3)
            });
    }
    $scope.getFinanceList();
    
    
    $scope.tmpData = angular.copy($scope.customer);
    $scope.isEdit=false;
    $scope.thumbsAlert=false;
    $scope.error=false;

    $scope.timeOut = function(){
    	$timeout(function() {
    		$scope.thumbsAlert=false;
    		$scope.error=false;
	    }, 3000);
	}
    $scope.getEmployee= function() {
        $http.get('/customer/getEmployee').success(function(data) {
            if (data.success == true) {
                  $scope.employeeList=data.employeeList;
            }
        });
        }
    $scope.getEmployee();
    $scope.getCurrency= function() {
    $http.get('/customer/getCurrency').success(function(data) {
        if (data.success == true) {
              $scope.currencyList=data.currencyList;
        }
    });
    }
    $scope.getCountry= function() {
        $http.get('/customer/getCountry').success(function(data) {
            if (data.success == true) {
                  $scope.countryList=data.countryList;
            }
        });
        }
    $scope.getCurrency();
    $scope.getCountry();
 
    $scope.tabs = [
                   {title:"Customer Details", active: true},
                   {title:"KYC", active:false, disabled: true},
                   {title:"Finance",active:false, disabled: true}
    ];
    
    $scope.reset = function() {
        if ($scope.isEdit == false){
            $scope.customer = angular.copy($scope.tmpData );
        }else{
        	// $scope.edit();
        	var customerCode = $location.search().customerCode;
        	var editUrl = '/customer/editCustomer';
            $http({
                url : editUrl,
                params : {
                    "customerCode" : customerCode
                },
                method : "GET",
                datatype : 'JSON',
                'Accept' : 'application/json',
                headers : {
                    'Content-Type' : 'application/json'
                }

            }).success(function(data) {
                
                $scope.customer = data;
                $scope.rowCollection = $scope.customer.customerVoyageList;
                $scope.rowCollectionFollowup = data.customerMasterCommDetails;
                if($scope.rowCollectionFollowup!=undefined && $scope.rowCollectionFollowup.length!=undefined && $scope.rowCollectionFollowup.length > 0){
                    $scope.isShow = true;
                }
            });
            $scope.CustomerMasterEditData.isEdit = true;
            $scope.CustomerMasterEditData.conIdEdit = true;
            $scope.customer = angular.copy($scope.tmpEditData );
        }
    }
    
    
    $scope.cancel1 = function() {
    	$state.reload();
    }
    *//**
     * on change - from currency
     *//*
    $scope.$watch('customer.currency', function(value, oldValue) {
        if(oldValue!=value){
            if(value != '' && value!=undefined)
                $scope.getCurrency(value);
        }
    }, true);
    
    $scope.getCurrency = function(currencyCode) {
        $http({
            url : '/customer/getCurrency1',
            method : "GET",
            params : {
                "currencyCode" : currencyCode
            }
        }).success(function(data) {
            if(data != "0"){
                $scope.customer.exchangeRate = data;    
            } else {
                $scope.customer.exchangeRate = '';
            }          
        });
    };
    
  
    
    
    $scope.save = function() {
       
    		console.log();
    		        	
       	 $http.post('/customer/saveCustomer',$scope.customer)
            .success(function(response) {
               if(response.success == true){
                   logger.logSuccess("Saved Succesfully!");
                   $scope.tabs[1].active = true;
                   $scope.customComm['customerCode'] = response.customerCode;
                   $scope.finance['acctHead'] =response.acctHead;
                   $state.go("customer.add",{tenantid:$stateParams.tenantid});               
                   }else{
            	   logger.logError("Error in save customer")
               }
            });
    }
    	
    
   


$scope.validate1 = function(customComm,CustCommForm) {
    if (new validationService().checkFormValidity(CustCommForm)) {
        if(!$scope.isEdit){
            $scope.submitDetail(customComm,CustCommForm);
        }else{
            $scope.updateDetail(customComm,CustCommForm);
        }
    } else {
        toaster.pop('error', "Please fill the required fields",
                logger.getErrorHtmlNew(CustCommForm.$validationSummary),5000, 'trustedHtml');
    }
};
    
    
    $scope.submitDetail = function(CommDetails){
        if(CommDetails.meetCallDate != "" && CommDetails.referral != null && CommDetails.referral.length>0 ){
        CommDetails.customId =  $location.search().customerCode; ;
        if(CommDetails.hasOwnProperty('meetCallDate')){
            // do this   
            var target = angular.element('#meetCallDate').children().contents()[0].value;
            CommDetails.meetCallDate = target;
          }
        if(CommDetails.hasOwnProperty('nextFollowUpDate')){
            var target = angular.element('#nextFollowUpDate').children().contents()[0].value;
            CommDetails.nextFollowUpDate = target;
            
        }
        if(CommDetails.hasOwnProperty('assignedName')){
                  if(CommDetails.assignedName == "")
                            CommDetails.assignedTo =""; 
        }
        if(!$scope.isCustomFollowEdit){
        	var customerCode = $location.search().customerCode;
            $http.post('/customer/saveCustomerDetail', CommDetails).success(function(result) {
                console.log(result);
                if(result.success){
                    $scope.rowCollectionFollowup = result.customerMasterCommDetails;
                    $scope.isShow = true; 
                	 $scope.tabs[2].active = true;
                    logger.logSuccess("Customer Communication added successfully");
                    $scope.isShow = true; 
                   // $state.go("customer.list",{tenantid:$stateParams.tenantid});       
                }else{
                    $scope.isShow = true; 
                    logger.logError("Lead not added");
                    return false;
                }
            });
            
        }
       
        $scope.isShow = true;
        if($scope.status == '')
        {
        $scope.status = 0;
        }
    }
        else if(CommDetails.meetCallDate.length == 0){
            logger.logError("Please Select The Meeting Call Date.");
          }  
        else{
             if(CommDetails.meetCallDate.length > 0){logger.logError("Please Assign a Refferal Name.")}
             else{logger.logError("Please Select The Meeting Call Date and Assign a Refferal Name.")}
        }   
    }
 
    
    
    
    
    
    
    $scope.updateDetail = function(CommDetails){
    	 $scope.isCustomFollowEdit = true;
        if(CommDetails.meetCallDate != "" && CommDetails.referral != null && CommDetails.referral.length>0 ){
        CommDetails.customId =  $location.search().customerCode; ;
        if(CommDetails.hasOwnProperty('meetCallDate')){
            // do this   
            var target = angular.element('#meetCallDate').children().contents()[0].value;
            CommDetails.meetCallDate = target;
          }
        if(CommDetails.hasOwnProperty('nextFollowUpDate')){
            var target = angular.element('#nextFollowUpDate').children().contents()[0].value;
            CommDetails.nextFollowUpDate = target;
            
        }
        if(CommDetails.hasOwnProperty('assignedName')){
                  if(CommDetails.assignedName == "")
                            CommDetails.assignedTo =""; 
        }
        if($scope.isCustomFollowEdit)
    {
        $http.post('/customer/updateCustomerDetail', CommDetails).success(function(result) {
            console.log(result);
            if(result.success){
                $scope.rowCollectionFollowup = result.customerMasterCommDetails;
                $scope.isShow = true; 
            	 $scope.tabs[2].active = true;
                logger.logSuccess("Customer Communication updated successfully");
                
            }else{
                $scope.isShow = true; 
                logger.logError("Customer not updated");
                return false;
            }
        });
        $scope.isCustomFollowEdit = false;
    }
    $scope.isShow = true;
    if($scope.status == '')
    {
    $scope.status = 0;
    }
}
        
    else if(CommDetails.meetCallDate.length == 0){
        logger.logError("Please Select The Meeting Call Date.");
      }  
    else{
         if(CommDetails.meetCallDate.length > 0){logger.logError("Please Assign a Refferal Name.")}
         else{logger.logError("Please Select The Meeting Call Date and Assign a Refferal Name.")}
    }   
}
    
    //Edit functionality
    
    $scope.CustomerMasterEditData = {
            conIdEdit : false,
            isEdit : false
        };
    
    $scope.edit = function()
    {
    var customerCode = $location.search().customerCode;
   
    var leadId = $location.search().leadId;
        if(customerCode!=undefined){
        	 $scope.isEdit = true;
            //var editUrl = 'app/customer/editCustomer';
            var editUrl = '/customer/editCustomer';
            $http({
                url : editUrl,
                params : {
                    "customerCode" : customerCode
                },
                method : "GET",
                datatype : 'JSON',
                'Accept' : 'application/json',
                headers : {
                    'Content-Type' : 'application/json'
                }

            }).success(function(data) {
                
                $scope.customer = data;
                if(data.active == "t"){
                	
                	$scope.customer.active=true;
                	
                }
                else{
                	$scope.customer.active=false;
                }
                
                $scope.rowCollection = $scope.customer.customerVoyageList;
                $scope.customComm = data.customerMasterCommDetails[0];
                if($scope.rowCollectionFollowup!=undefined && $scope.rowCollectionFollowup.length!=undefined && $scope.rowCollectionFollowup.length > 0){
                    $scope.isShow = true;
                    
                }
            });
            $scope.CustomerMasterEditData.isEdit = true;
            $scope.CustomerMasterEditData.conIdEdit = true;
        }
    }
    $scope.edit();
var editid = $location.search().customerCode;*/
	  
	  $scope.validateEmail = function(email) {
	      var reg = /^([a-zA-Z0-9_\-\.]+)@([a-zA-Z0-9\-]+\.)+([a-zA-Z0-9\-\.]+)+([,]([a-zA-Z0-9_\-\.]+)@([a-zA-Z0-9\-]+\.)+([a-zA-Z0-9\-\.]+))*$/
		  //var reg= /^([\w-]|(?<!\.)\.)+[a-zA-Z0-9]@[a-zA-Z0-9]([\w\-]+)((\.([a-zA-Z]){2,9})+)$/
		//	var reg=/^[0-9a-zA-Z]+(?:\.[0-9a-zA-Z]+)*@[a-zA-Z0-9]{2,}(?:\.[a-zA-Z]{2,})+$/
//	        var reg = /^\w+([-+.']\w+)*@\w+([-.]\w+)*\.\w+([-.]\w+)*$/
	        if (reg.test(email)) {
	            return true;
	        } else {
	            // logger.logError("Please Enter Valida Email Address");
	            return false;
	        }
	    }
 
	
	    $scope.validateEmailnotify = function(notifyEmail) {
		      var reg1 = /^([a-zA-Z0-9_\-\.]+)@([a-zA-Z0-9\-]+\.)+([a-zA-Z0-9\-\.]+)+([,]([a-zA-Z0-9_\-\.]+)@([a-zA-Z0-9\-]+\.)+([a-zA-Z0-9\-\.]+))*$/
	    	//var reg1= /^([a-zA-Z0-9_\-\.]+)@([a-zA-Z0-9\-]+\.)+([a-zA-Z0-9\-\.]+)+([,]([a-zA-Z0-9_\-\.]+)@([a-zA-Z0-9\-]+\.)+([a-zA-Z0-9\-\.]+))*$/
	    	 //var reg1= /^([\w-]|(?<!\.)\.)+[a-zA-Z0-9]@[a-zA-Z0-9]([\w\-]+)((\.([a-zA-Z]){2,9})+)$/
	       // var reg1 = /^([a-zA-Z0-9_\-\.]+)@([a-zA-Z0-9\-]+\.)+([a-zA-Z0-9\-\.]+)+([,]([a-zA-Z0-9_\-\.]+)@([a-zA-Z0-9\-]+\.)+([a-zA-Z0-9\-\.]+))*$/
	        	//var reg1=/^[0-9a-zA-Z]+(?:\.[0-9a-zA-Z]+)*@[a-zA-Z0-9]{2,}(?:\.[a-zA-Z]{2,})+$/
	        	if (reg1.test(notifyEmail)) {
	            return true;
	        } else {
	            // logger.logError("Please Enter Valida Email Address");
	            return false;
	        }
	    }
	    
	    
	    $scope.returnEmptyForUndefined=function(value){
	        if(value==undefined)
	            value="";
	        
	        return value;
	    }
	    
	    $scope.soa = {
	    		
	    		toDate:'',
	    		payerCode:'',
	    }
	    
		   $scope.viewsoaConsolidated = function(todate){
		    	
			   
		        $scope.soa.toDate = todate;
		        $scope.soa.payerCode = $scope.customer.acctHead ;
		        

		        $scope.isConsolidated =true;
		        if( $scope.soa.companyCode !=''){
		            $http.post('/app/receivable/getSOAConsolidatedReport', $scope.soa).success(function(data) {
		                if(data.success){
		                    ;
		                    console.log(data.lCustomerDtlReportList);
		                    $scope.rowCollection12 = data.lCustomerDtlReportList;
		                    $("#soaConsolidatedGridinv").jqGrid('clearGridData'); 
		                    if($scope.soa.usercomp == 'C0001' || $scope.soa.usercomp == 'C0002'){
		                        $scope.populatesoaConsolidatedGridInv(data.lCustomerDtlReportList); 
		                    }
		                    else{
		                        $scope.populatesoaConsolidatedGridInvOthers(data.lCustomerDtlReportList); 
		                    }
		                    
		                }else{
		                    
		                }
		                
		            }).error(function(data) {
		               // logger.logError("Error Please Try Again");
		            });
		        }else{
		                logger.logError("Please select Company");
		        }
		    
		    	
		    	
		    }
	  
	  
	    $scope.validateInvoiceEmail = function(invoiceEmail) {
	    	var reg2 = /^([a-zA-Z0-9_\-\.]+)@([a-zA-Z0-9\-]+\.)+([a-zA-Z0-9\-\.]+)+([,]([a-zA-Z0-9_\-\.]+)@([a-zA-Z0-9\-]+\.)+([a-zA-Z0-9\-\.]+))*$/
	    	 //var reg2= /^([\w-]|(?<!\.)\.)+[a-zA-Z0-9]@[a-zA-Z0-9]([\w\-]+)((\.([a-zA-Z]){2,9})+)$/
	       // var reg1 = /^([a-zA-Z0-9_\-\.]+)@([a-zA-Z0-9\-]+\.)+([a-zA-Z0-9\-\.]+)+([,]([a-zA-Z0-9_\-\.]+)@([a-zA-Z0-9\-]+\.)+([a-zA-Z0-9\-\.]+))*$/
	        	//var reg1=/^[0-9a-zA-Z]+(?:\.[0-9a-zA-Z]+)*@[a-zA-Z0-9]{2,}(?:\.[a-zA-Z]{2,})+$/
	        	if (reg2.test(invoiceEmail)) {
	            return true;
	        } else {
	            // logger.logError("Please Enter Valida Email Address");
	            return false;
	        }
	    }
	  
	  
	  
	  
	  
	    
        $scope.getSalescallList = function (){
	    		$scope.customerNew.custCode = custCode;
	    		
	    		 $http.post('/api/customer/getsalescallEntryList', $scope.customerNew).success(function(results) {
	    			
	    			 if (results.length > 0) {
	    				 $scope.rowCollection21 = results;
	    			 }else{
	    				 $scope.rowCollection21 = [];
	    				 logger.logError("No records found!!!");
	    			 }
	    				     
	    		
	    	});
	    		 
	    	}
        
       // $scope.getSalescallList() ;
	  
	  
	  
        $scope.view = function(salescallAutoId) {
        	
        	   $window.open('/#/swifly/salesCall/view?salescallAutoId='+salescallAutoId);
           // $location.url('/salesCall/view?salescallAutoId='+salescallAutoId);
        };
        
	  
	  
	  
	  
	  
	    
	    $scope.userdetails ={
	    		custCode:'',
	    		email: '',
	    		password : 'swifly2020',
	    		custname : '',
	    	    userid : ''	,
	    	    branchName :'',
	    		
	    }
	    
	    
	    
	    
	    $scope.webReg = function(custCode,email,custname) {
	    	
	    	
	   	 $scope.userdetails.custCode=custCode;
	   	 $scope.userdetails.email=email;
	   	 $scope.userdetails.custname=custname;

	   	 
	   	 
	   	 var formData = { fname: $scope.userdetails.custname,
	   	         email:  $scope.userdetails.email,
	   	         pass: $scope.userdetails.password,
	   	      uname: $scope.userdetails.custCode};
	   	  
	    		  $http.post('/api/customer/website',  $scope.userdetails).success(function(result) {    	
			    		 console.log("Customer login Datas",result);
			    		 $scope.existCust = result.custCredential;
			    		 console.log("existCust",$scope.existCust);
			             if (result.isSuccess == true) {
			                 logger.logSuccess("User Details Sent Successfully!");
 			                 $state.go('app.crm.customer.list',{tenantid:$stateParams.tenantid});  
			                 
			             } else {
			                 logger.logError(result.message);
			             }             
			         }); 
	    
	    }
	    
	   
	    
});

app.controller('custCardCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window, $stateParams) {

    console.log("&&&&&&&&&&")
    console.log($scope.corgReport)

    $scope.rowCollection1 = [];
    $http.post('/app/corgCustomerWise/corgView', $scope.corgReport).success(function(data) {
        if (data.success) {
            console.log("corgView")
            console.log(data)
            $scope.rowCollection1 = data.lCorgList;
        } else {
            logger.logError("Error Please Try Again");
        }

    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });

    $scope.cancelng = function() {
        ngDialog.close();
    }

});
