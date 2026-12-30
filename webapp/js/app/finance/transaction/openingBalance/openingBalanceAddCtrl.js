'use strict';

app
		.controller(
				'openingBalanceAddCtrl',
				function($scope, $rootScope, ngDialog, $http, $location,
						logger, utilsService, $state, sharedProperties,$timeout,
						$window, validationService, toaster, $stateParams) {
					$scope.dataLoopCount = 0;
					$scope.offsetCount = 0;
					$scope.limitCount = 1000;
					$scope.updatedData = [];
					$scope.rowCollection = [];
					$scope.displayedCollection = [];
					$scope.itemsByPage = 150;
					$scope.currency=[];
					 $scope.isEdit = false;
					 $scope.cbpdtlAcctHeadList = [];
						$scope.subAccountCodeList = [];
						$scope.customerList=[];
					$scope.openingBalance = {
						invoiceNo : '',
						transactionid:'',
						invoiceDate : '',
						tcAmount : '',
						bcAmount : '',
						oldCutomerCode : '',
						mloCode : '',
						customer : '',
						currency : 'USD',
						exchangeRate : '',
						company : '',
						sundryStatus : '',
						fromCurrency : '',
						toCurrency : ''
					};
					
					$scope.openingBalance.companyId = 'C0001';
					$scope.getCurrentDate = function(){
				        var today = new Date();
				        var dd = today.getDate();
				        var mm = today.getMonth() + 1;

				        var yyyy = today.getFullYear();
				        if (dd < 10) { dd = '0' + dd }
				        if (mm < 10) { mm = '0' + mm }
				        var today = dd + '/' + mm + '/' + yyyy;
				        $scope.openingBalance.invoiceDate = today;
				    }
				        $scope.getCurrentDate();
					
					
					$scope.list=function()
					{
						  $http.post($stateParams.tenantid+'/app/finance/openingBalance/drop').success(function(data) {
						  $scope.currencyList=data.currecncyList;
						  $scope.companyList=data.companyList;
						 
						  $scope.customerList=data.customerList;
						  $scope.vendorList=data.vendorList;
						  $scope.cbpdtlAcctHeadList = data.accountList;
						  if(temp != '' && temp != null){
							  $scope.openingBalance.companyId =temp;
						  }
						  
						  });
					}
					$http.post('/app/commonUtility/getAccountList')
							.success(function(datas) {	
								$scope.cbpdtlAcctHeadList = datas;
							}).error(function(datas) {
								$scope.cbpdtlAcctHeadList = [];
							});
					$scope.list();
					var temp='';
					 $scope.cancel = function() {
					  	  $state.go('app.finance.transaction.openBalanceUpload.list',{tenantid:$stateParams.tenantid});
					  	  
					         
					    };
					    var id=$location.search().transactionid;
					    if(id!=null && id!=undefined && id>0){
					    	$scope.isEdit=true;
							
					        $http.post($stateParams.tenantid+'/app/finance/openingBalance/edit?transactionid='+id).success(function(data) {
					        	$scope.openingBalance.bcAmount=data.bean.bcAmount;
					        	$scope.openingBalance.tcAmount=data.bean.tcAmount;
					        	$scope.openingBalance.invoiceNo=data.bean.invoiceNo;
					        	$scope.openingBalance.invoiceDate=data.bean.invoiceDate;
					        	$scope.openingBalance.vendor=data.bean.vendor;
					        	$scope.openingBalance.mloCode=data.bean.mloCode;
					        	if(data.bean.accountHead!=''&&data.bean.accountHead!=null)
			        			{
					        	$scope.openingBalance.accountHead=data.bean.accountHead.toString();
					        	
			        			}
					        	//$scope.openingBalance.currency=data.bean.currency;
					        	$scope.openingBalance.exchangeRate=data.bean.exchangeRate;
					        	//$scope.openingBalance.company=data.bean.companyName;
					        	$scope.openingBalance.sundryStatus=data.bean.sundryStatus;
					        	if(data.bean.isFlag=='C'){
					        	if(data.bean.customer!=''&&data.bean.customer!=null)
			        			{
					        		$scope.openingBalance.customer = data.bean.customer.toString();
			        			}}else if(data.bean.isFlag=='V'){
			        				if(data.bean.vendor!=''&&data.bean.vendor!=null)
			        			  {
					        		$scope.openingBalance.vendor = data.bean.vendor.toString();
			        			}}
					        	if(data.bean.currency!=''&&data.bean.currency!=null)
			        			{
					        		$scope.openingBalance.currency = data.bean.currency.toString();
			        			}
					        	if(data.bean.companyId!=''&& data.bean.companyId!=null)
			        			{
					        		temp= data.bean.companyId.toString();
					        		$scope.openingBalance.companyId = data.bean.companyId.toString();
			        			}
					        	$scope.list();
					        });
					    }
					    $scope.save = function(openingBalanceForm){

					    	if (!$scope.openingBalance.sundryStatus) {
					    	    logger.logError("Please select Sundry Status (Credit/Debit).");
					    	    return;
					    	}

					    	// TRADE DEBTORS (10080001) -> Customer mandatory
					    	// TRADE CREDITORS (20010001) -> Vendor/Payer mandatory
					    	var acctHead = $scope.openingBalance.accountHead ? String($scope.openingBalance.accountHead) : '';
					    	if (acctHead === '10080001' && !$scope.openingBalance.customer) {
					    	    logger.logError("Payer Name is mandatory for TRADE DEBTORS account head.");
					    	    return;
					    	}
					    	if (acctHead === '20010001' && !$scope.openingBalance.vendor) {
					    	    logger.logError("Vendor Name is mandatory for TRADE CREDITORS account head.");
					    	    return;
					    	}

					    	if (new validationService().checkFormValidity(openingBalanceForm)) {
					            var flag1 = true, flag2 = true, flag3 = true, flag4 = true, flag5 = true;
					            
					            	if($scope.openingBalance.invoiceNo=="" || $scope.openingBalance.invoiceNo==undefined)
					    			{
					            		$scope.openingBalance.invoiceNo=null
					    			}
					            	if($scope.openingBalance.invoiceDate=="" || $scope.openingBalance.invoiceDate==undefined)
					    			{
					            		$scope.openingBalance.invoiceDate=null
					    			}
					            	if($scope.openingBalance.tcAmount=="" || $scope.openingBalance.tcAmount==undefined)
					    			{
					            		$scope.openingBalance.tcAmount=null
					    			}
					            	if($scope.openingBalance.bcAmount=="" || $scope.openingBalance.bcAmount==undefined)
					    			{
					            		$scope.openingBalance.bcAmount=null
					    			}
					            	if($scope.openingBalance.mloCode=="" || $scope.openingBalance.mloCode==undefined)
					    			{
					            		$scope.openingBalance.mloCode=null
					    			}
					            	if($scope.openingBalance.customer=="" || $scope.openingBalance.customer==undefined)
					    			{
					            		$scope.openingBalance.customer=null
					    			}
					            	if($scope.openingBalance.currency=="" || $scope.openingBalance.currency==undefined)
					    			{
					            		$scope.openingBalance.currency=null
					    			}
					            	if($scope.openingBalance.exchangeRate=="" || $scope.openingBalance.exchangeRate==undefined)
					    			{
					            		$scope.openingBalance.exchangeRate=null
					    			}
					            	if($scope.openingBalance.company=="" || $scope.openingBalance.company==undefined)
					    			{
					            		$scope.openingBalance.company=null
					    			}
					            	if($scope.openingBalance.sundryStatus=="" || $scope.openingBalance.sundryStatus==undefined)
					    			{
					            		$scope.openingBalance.sundryStatus=null
					    			}
					            	
					            if (flag1 == true && flag2 == true && flag2 == true && flag3 == true && flag4 == true && flag5 == true) {
					            	$http.post($stateParams.tenantid+'/app/finance/openingBalance/save',$scope.openingBalance).success(function(data) {
					            		if(data.success){
					                		logger.logSuccess('Saved Successfully');
					                		$state.go('app.finance.transaction.openBalanceUpload.list',{tenantid:$stateParams.tenantid});
					                    	//$location.url($stateParams.tenantid+'/hbl/edit?rowid='+data.id);       

					                	//	$scope.cancel();
					                	}else{
					                		logger.logError('Unable to save!');
					                	}
					                	
					                });
					         
					            }
					            else {
					                if (flag1 == false) {
					                    logger.logError("Please Enter Number Value for No Of Package in Container Details");
					                }
					                if (flag2 == false) {
					                    logger.logError("Please Enter Number Value for UOM in Container Details");
					                }
					                if (flag3 == false) {
					                    logger.logError("Please Enter Number Value for NetWeight in Container Details");
					                }
					                if (flag4 == false) {
					                    logger.logError("Please Enter Number Value for GrossWeight in Container Details");
					                }
					                if (flag5 == false) {
					                    logger.logError("Please Enter Number Value for Amount in Freight Details");
					                }
					                if (flag6 == false) {
					                    logger.logError("Please Enter Number Value for Amount in Freight Details");
					                }
					                if (flag7 == false) {
					                    logger.logError("Please Enter Number Value for Amount in Freight Details");
					                }
					                if (flag8 == false) {
					                    logger.logError("Please Enter Number Value for Amount in Freight Details");
					                }
					                if (flag9 == false) {
					                    logger.logError("Please Enter Number Value for Amount in Freight Details");
					                }
					              
					            }
					    	
					           
					    }
					    	 else {
					                toaster.pop('error', "Please fill the required fields", 
					                        logger.getErrorHtmlNew(servicePartnerAddForm.$validationSummary), 5000, 'trustedHtml');
					            }
					    }
					    
					    $scope.update = function(openingBalanceForm){
					    	// TRADE DEBTORS (10080001) -> Customer mandatory
					    	// TRADE CREDITORS (20010001) -> Vendor/Payer mandatory
					    	var acctHead = $scope.openingBalance.accountHead ? String($scope.openingBalance.accountHead) : '';
					    	if (acctHead === '10080001' && !$scope.openingBalance.customer) {
					    	    logger.logError("Payer Name is mandatory for TRADE DEBTORS account head.");
					    	    return;
					    	}
					    	if (acctHead === '20010001' && !$scope.openingBalance.vendor) {
					    	    logger.logError("Vendor Name is mandatory for TRADE CREDITORS account head.");
					    	    return;
					    	}

					    	if (new validationService().checkFormValidity(openingBalanceForm)) {
					            var flag1 = true, flag2 = true, flag3 = true, flag4 = true, flag5 = true;
					            
					            	if($scope.openingBalance.invoiceNo=="" || $scope.openingBalance.invoiceNo==undefined)
					    			{
					            		$scope.openingBalance.invoiceNo=null
					    			}
					            	if($scope.openingBalance.invoiceDate=="" || $scope.openingBalance.invoiceDate==undefined)
					    			{
					            		$scope.openingBalance.invoiceDate=null
					    			}
					            	if($scope.openingBalance.tcAmount=="" || $scope.openingBalance.tcAmount==undefined)
					    			{
					            		$scope.openingBalance.tcAmount=null
					    			}
					            	if($scope.openingBalance.bcAmount=="" || $scope.openingBalance.bcAmount==undefined)
					    			{
					            		$scope.openingBalance.bcAmount=null
					    			}
					            	if($scope.openingBalance.mloCode=="" || $scope.openingBalance.mloCode==undefined)
					    			{
					            		$scope.openingBalance.mloCode=null
					    			}
					            	if($scope.openingBalance.customer=="" || $scope.openingBalance.customer==undefined)
					    			{
					            		$scope.openingBalance.customer=null
					    			}
					            	if($scope.openingBalance.currency=="" || $scope.openingBalance.currency==undefined)
					    			{
					            		$scope.openingBalance.currency=null
					    			}
					            	if($scope.openingBalance.exchangeRate=="" || $scope.openingBalance.exchangeRate==undefined)
					    			{
					            		$scope.openingBalance.exchangeRate=null
					    			}
					            	if($scope.openingBalance.company=="" || $scope.openingBalance.company==undefined)
					    			{
					            		$scope.openingBalance.company=null
					    			}
					            	if($scope.openingBalance.sundryStatus=="" || $scope.openingBalance.sundryStatus==undefined)
					    			{
					            		$scope.openingBalance.sundryStatus=null
					    			}
					            	$scope.openingBalance.transactionid=$location.search().transactionid;
					            if (flag1 == true && flag2 == true && flag2 == true && flag3 == true && flag4 == true && flag5 == true) {
					            	$http.post($stateParams.tenantid+'/app/finance/openingBalance/update',$scope.openingBalance).success(function(data) {
					            		if(data.success){
					                		logger.logSuccess('Updated Successfully');
					                		$state.go('app.finance.transaction.openBalanceUpload.list',{tenantid:$stateParams.tenantid});
					                    	//$location.url($stateParams.tenantid+'/hbl/edit?rowid='+data.id);       

					                	//	$scope.cancel();
					                	}else{
					                		logger.logError('Unable to save!');
					                	}
					                	
					                });
					         
					            }
					            else {
					                if (flag1 == false) {
					                    logger.logError("Please Enter Number Value for No Of Package in Container Details");
					                }
					                if (flag2 == false) {
					                    logger.logError("Please Enter Number Value for UOM in Container Details");
					                }
					                if (flag3 == false) {
					                    logger.logError("Please Enter Number Value for NetWeight in Container Details");
					                }
					                if (flag4 == false) {
					                    logger.logError("Please Enter Number Value for GrossWeight in Container Details");
					                }
					                if (flag5 == false) {
					                    logger.logError("Please Enter Number Value for Amount in Freight Details");
					                }
					                if (flag6 == false) {
					                    logger.logError("Please Enter Number Value for Amount in Freight Details");
					                }
					                if (flag7 == false) {
					                    logger.logError("Please Enter Number Value for Amount in Freight Details");
					                }
					                if (flag8 == false) {
					                    logger.logError("Please Enter Number Value for Amount in Freight Details");
					                }
					                if (flag9 == false) {
					                    logger.logError("Please Enter Number Value for Amount in Freight Details");
					                }
					              
					            }
					    	
					           
					    }
					    	 else {
					                toaster.pop('error', "Please fill the required fields", 
					                        logger.getErrorHtmlNew(servicePartnerAddForm.$validationSummary), 5000, 'trustedHtml');
					            }
					    }
					    
						   $scope.checkValidation = function() {

						  	    var alertmsg = "<ui><h4>Please fill the required fields</h4>";
						  	    var msg = "";
						  	 
						  	    if ($scope.checkundefined($scope.openingBalance.invoiceNo)) {
						  	        msg = msg + "<li>invoiceNo:Field is required.</li>";         
						  	        $scope.changecolor('invoiceNo');
						  	    }else{
						  	    	$scope.clearcolor('invoiceNo');
						  	    }
						  	    if ($scope.checkundefined($scope.openingBalance.invoiceDate)) {
						  	        msg = msg + "<li>invoiceDate:Field is required.</li>";         
						  	        $scope.changecolor('invoiceDate');
						  	    }else{
						  	    	$scope.clearcolor('invoiceDate');
						  	    }
						  	    if ($scope.checkundefined($scope.openingBalance.tcAmount)) {
						  	        msg = msg + "<li>tcAmount:Field is required.</li>";         
						  	        $scope.changecolor('tcAmount');
						  	    }else{
						  	    	$scope.clearcolor('tcAmount');
						  	    }
						  	    if ($scope.checkundefined($scope.openingBalance.bcAmount)) {
						  	        msg = msg + "<li>bcAmount:Field is required.</li>";         
						  	        $scope.changecolor('bcAmount');
						  	    }else{
						  	    	$scope.clearcolor('bcAmount');
						  	    }
						  	    if ($scope.checkundefined($scope.openingBalance.mloCode)) {
						  	        msg = msg + "<li>mloCode:Field is required.</li>";         
						  	        $scope.changecolor('mloCode');
						  	    }else{
						  	    	$scope.clearcolor('mloCode');
						  	    }
						  	    if ($scope.checkundefined($scope.openingBalance.customer)) {
						  	        msg = msg + "<li>customer:Field is required.</li>";         
						  	        $scope.changecolor('customer');
						  	    }else{
						  	    	$scope.clearcolor('customer');
						  	    }
						  	  if ($scope.checkundefined($scope.openingBalance.currency)) {
						  	        msg = msg + "<li>currency:Field is required.</li>";         
						  	        $scope.changecolor('currency');
						  	    }else{
						  	    	$scope.clearcolor('currency');
						  	    }
						  	if ($scope.checkundefined($scope.openingBalance.exchangeRate)) {
					  	        msg = msg + "<li>exchangeRate:Field is required.</li>";         
					  	        $scope.changecolor('exchangeRate');
					  	    }else{
					  	    	$scope.clearcolor('exchangeRate');
					  	    }
						  	if ($scope.checkundefined($scope.openingBalance.company)) {
					  	        msg = msg + "<li>company:Field is required.</li>";         
					  	        $scope.changecolor('company');
					  	    }else{
					  	    	$scope.clearcolor('company');
					  	    }if ($scope.checkundefined($scope.openingBalance.sundryStatus)) {
					  	        msg = msg + "<li>sundryStatus:Field is required.</li>";         
					  	        $scope.changecolor('sundryStatus');
					  	    }else{
					  	    	$scope.clearcolor('sundryStatus');
					  	    }
						  
  	    alertmsg = alertmsg + msg + "</ui>";
  	    if ($scope.checkundefined(msg)) {
  	        return '';
  	    } else {
  	        return alertmsg;
  	    }

  	} 					    
						   

							    $timeout(function () {

							        $scope.$watch('openingBalance.currency', function (newValue, oldValue) {

							            if (!newValue) return;

							            $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode=' + newValue)
							                .success(function (data) {

							                    if (data.success) {

							                        $scope.openingBalance.fromCurrency = data.fromCurrency;
							                        $scope.openingBalance.toCurrency = data.toCurrency;

							                        $http.get(
							                            'app/commonUtility/getDatebasedExchangeRate?currencyCode=' +
							                            newValue +
							                            '&invoicedate=' +
							                            $scope.openingBalance.invoiceDate
							                        ).success(function (rate) {

							                            $scope.openingBalance.exchangeRate = rate;

							                            if ($scope.openingBalance.tcAmount) {
							                                var bcAmt = $scope.openingBalance.tcAmount / rate;
							                                $scope.openingBalance.bcAmount = parseFloat(bcAmt).toFixed(2);
							                            }

							                        });
							                    } else {
							                        $scope.openingBalance.exchangeRate = '';
							                    }
							                });

							        });

							    }, 2000); // ⏱️ 2 seconds delay

						 

						  
						   
						   
						   $scope.amountCalculationexchange= function(exrate){
						        if(exrate>0){
						            if(parseFloat(exrate) < $scope.openingBalance.fromCurrency || parseFloat(exrate) > $scope.openingBalance.toCurrency){
						                logger.logError("Please Enter Exchange Rate Between "+$scope.openingBalance.fromCurrency+" and "+
						                		$scope.openingBalance.toCurrency);       
						                return;
						            }else
						                if(isNaN(parseFloat($scope.openingBalance.tcAmount, 10))){
						                    if(isNaN(parseFloat($scope.openingBalance.bcAmount, 10))){
						                        var bcAmt = Math.floor(((isNaN(parseFloat($scope.openingBalance.tcAmount, 10))?0:$scope.openingBalance.tcAmount) / parseFloat(exchagerate))*100)/100;
						                        var tcAmt =  Math.floor(((isNaN(parseFloat($scope.openingBalance.bcAmount, 10))?0:$scope.openingBalance.bcAmount) * parseFloat(exchagerate))*100)/100;
						                        
						                        $scope.openingBalance.bcAmount = parseFloat(bcAmt).toFixed(2);
						                        $scope.openingBalance.tcAmount = parseFloat(tcAmt).toFixed(2);
						                    }else{
						                        var tcAmt =  Math.floor(((isNaN(parseFloat($scope.openingBalance.bcAmount, 10))?0:$scope.openingBalance.bcAmount) * parseFloat(exchagerate))*100)/100;
						                        $scope.openingBalance.tcAmount = parseFloat(tcAmt).toFixed(2);
						                    }
						                }else {
						                    var bcAmt = Math.floor(((isNaN(parseFloat($scope.openingBalance.tcAmount, 10))?0:$scope.openingBalance.tcAmount) / parseFloat(exchagerate))*100)/100;
						                    $scope.openingBalance.bcAmount = parseFloat(bcAmt).toFixed(2);
						                }
						         
						          //  $scope.totalAmountCalculation();
						        }else{
						        	$scope.openingBalance.bcAmount = 0;
						           // $scope.totalAmountCalculation();
						        }
						        
						    }
						   
						   
						   /**
						     * bc to tc Amount Calculation on Detail Table
						     */
						    $scope.bcToTcAmountCalculation = function(bcAmount){
						        if(bcAmount!=undefined && bcAmount!=0 && bcAmount!=''){
						            if($scope.openingBalance.tcAmount!=undefined && $scope.openingBalance.tcAmount!=0 && $scope.openingBalance.tcAmount!=""){
						                var cbpDtlTcAmount = Number((parseFloat($scope.openingBalance.tcAmount)/parseFloat(bcAmount)));
						                $scope.openingBalance.exchangeRate = parseFloat($scope.checkIsNaN(cbpDtlTcAmount)).toFixed(2);
						                //$scope.totalAmountCalculation();
						            }
						            else if($scope.openingBalance.exchangeRate!=undefined && $scope.openingBalance.exchangeRate!=0 && $scope.openingBalance.exchangeRate!=""){
						                var cbpDtlTcAmount = Number((parseFloat(bcAmount) * $scope.openingBalance.exchangeRate));
						                $scope.openingBalance.tcAmount = parseFloat($scope.checkIsNaN(cbpDtlTcAmount)).toFixed(2);
						                //$scope.totalAmountCalculation();
						            }else{
						            	$scope.openingBalance.exchangeRate=1;
						                var bcAmt = Number((parseFloat(bcAmount) * $scope.openingBalance.exchangeRate));
						                $scope.openingBalance.tcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
						                //$scope.totalAmountCalculation();
						            }
						        }
						       
						    }
						    
						    /**
						     * tc to bc Amount Calculation on Detail Table
						     */
						    
						    $scope.tcToBcAmountCalculation = function(tcAmount){
						        //row.cbpDtlTcAmount =parseFloat(tcAmount);
						        if($scope.openingBalance.exchangeRate!=0 && $scope.openingBalance.exchangeRate!=""){
						            if($scope.openingBalance.exchangeRate ==1){
						                var bcAmt = tcAmount;
						                $scope.openingBalance.bcAmount = parseFloat(bcAmt).toFixed(2);
						               // $scope.totalAmountCalculation();
						            }else{
						                //var bcAmt = Math.floor((parseFloat(tcAmount) / row.cbpdtlExgRate)*100)/100;
						                var bcAmt = Number(parseFloat(tcAmount) / $scope.openingBalance.exchangeRate);
						                $scope.openingBalance.bcAmount = parseFloat(bcAmt).toFixed(2);
						                //$scope.totalAmountCalculation();
						            }
						           
						        }
						        else{
						        	$scope.openingBalance.exchangeRate=1.0;
						            
						            //var bcAmt  = Math.floor((parseFloat(tcAmount) / row.cbpdtlExgRate)*100/100);
						            var bcAmt = Number(parseFloat(tcAmount) / row.cbpdtlExgRate);
						            $scope.openingBalance.bcAmount = parseFloat(bcAmt).toFixed(2);
						          //  $scope.totalAmountCalculation();
						        }
						    }
						    
						    $scope.checkIsNaN = function(value){
						        if(isNaN(value))
						            value = 0
						            
						        return value;
						    }
}); 
