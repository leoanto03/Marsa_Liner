'use strict';
app.controller('vendorMasterAddCtrl', function($scope,$filter, $rootScope, $http, $location, logger, 
        utilsService, $state, sharedProperties, $window, $modal, ngDialog,vendorMasterService,validationService,toaster,$timeout) {

   $scope.jvvalidation={
           openJvCheck:false 
   }
   $scope.isvalidation={
           isEdit:false 
   }
   
   $scope.vendorMasterObjectClear={};
   
   $scope.vendorList = [];
   
    $scope.vendorMasterObject={
            
         vendorCode: '',
         vendorName: '',
         vendorShortName: '',
         vendorAddress: '',
         vendorAddress1: '',
         countryId: '',
         vendorOfficTelephno: '',
         vendorFaxNumber: '',
         telexNo: '',
         vatNo : '',
         vendorEmail: '',
         vendorCreditLimit: '',
         currencyCode: '',
         exchangeRate: '',
         bunkerSupplier: '',
         vendorContactPerson: '',
         vendorContactEmail: '',
         vendorContatcTelephno: '',
         vendorContactFaxNumber: '',
         vendorActive: 'N',
    
        /**
         * vendor type
         */
         vendorType: '',
         slotOperator: '',
         vesselOperator: '',
         jvPartner: '',
         subSlot :'',
         servicePartner: '',
         agent: '',
         jvTypeShareRVC: '',
         jvTypeSlotSwap: '',
         jvTypeCost: '',
         jvTypeDeadFreight: '',
    
        /**
         * Credit terms
         */
         vendorCreditPeriod: '',
         vendorCreditPeriodType: '',
         vendorCreditAmount: '',
         vendorCreditAmtType: '',
    
        /**
         * Remiatance Details
         */
         beneBankAcctNumber: '',
         beneBankAcctName: '',
         beneAddress: '',
         beneSwiftCode: '',
         corressBankAccountNumber: '',
         corressBankAccountName: '',
         corressBankAccountAddr: '',
         corressBankSwiftCode: '',
         files:[],
         fileList:[],
         relatedParty:'N'
           
    };
    
    $scope.userId = '';
    $http.post('app/dashboard/getUserObj').success(function(datas) {
        $scope.userId = datas.userId;
    }).error(function(datas) {
    });
    
    /**
     * Auto Suggest Dropdown
     */
    $scope.getAutoSuggestDropdown = function() {
        
        $http.get('app/vendorMaster/list').success(function(data) {
                $scope.vendorList= data;
           }).error(function(data) {
               $scope.vendorList = [];
        });
    };
    $scope.getAutoSuggestDropdown();
    /**
     * Auto Suggest textbox - fetch into vendorName field
     */
    $scope.fetchSelectedVendorName = function($model,vendorMasterObject){
        if($scope.vendorList.length>0){
            angular.forEach($scope.vendorList, function(key,index){
                if ($model === key.vendorName){
                    vendorMasterObject.vendorName = key.vendorName;    
                }else{
                    vendorMasterObject.vendorName=$model;
                }  
            })             
            
        }else{
            vendorMasterObject.vendorName=$model;
        }
        return vendorMasterObject.vendorName;
      }
    
    
    $scope.getExchangeRate = function(currencyCode) {
        vendorMasterService.exchangeRate(currencyCode).then(function(result) {
            $scope.vendorMasterObject.exchangeRate   = result.data;
        });
    }
    
    vendorMasterService.dropDownList().then(function(result) {
        $scope.countryList  =result.data.listCountryList;
        $scope.CurrencyList =result.data.listCurrencyList
        
    });
   
    $scope.$watch('vendorMasterObject.currencyCode', function(newValue, oldValue) {
            $scope.vendorMasterObject.exchangeRate = ''

        if(newValue != ''){
            $scope.getExchangeRate($scope.vendorMasterObject.currencyCode);
        }
    });
    /**
     * Open Jv CheckList  
     */
    
    $scope.openJvCheckList=function(jvPartner){
        if(jvPartner ==  "Y"){
            $scope.jvvalidation.openJvCheck=true;
        }else{
            $scope.jvvalidation.openJvCheck=false;
            $scope.vendorMasterObjectjvTypeShareRVC= '';
            $scope.vendorMasterObject.jvTypeSlotSwap= '';
            $scope.vendorMasterObject.jvTypeCost= '';
            $scope.vendorMasterObject.jvTypeDeadFreight= '';
            
        }
    };
    
    /**
     * save functionality ****************************************************************
     */
        $scope.save = function(vendormasterform,vendorMasterObject) {
        	
        	 $scope.Duplicate(vendorMasterObject).then(function (response) {
        	        var result = response.data;
        	        if (result && result.success) {
        	            if (result.exists && result.vendorNameExists) {
        	                logger.logError("Vendor Name And Vendor Short Name Already Exist");
        	                return;
        	            }
        	        	
        	            else if (result.exists) {
        	                logger.logError("Vendor Short Name Already Exist");
        	                return;
        	            }
        	        	
        	            if (result.vendorNameExists) {
        	                logger.logError("Vendor Name Already Exist");
        	                return;
        	            }
        	        }
     	
            if (new validationService().checkFormValidity($scope.vendormasterform)) {
                if(vendorMasterObject.agreementDays == ""){
                    vendorMasterObject.agreementDays=0;
                }
                
                console.log(" $scope.vendorMasterObject")
                console.log( $scope.vendorMasterObject);
                $http.post('app/vendorMaster/add', $scope.vendorMasterObject).success(function(result) {
                     if (result) {
						 if ($scope.files.length > 0) {
								 angular.forEach($scope.files, function(files, index) {
								 var frmData = new FormData();
								 frmData.append("file", files);
								 frmData.append("vendorCode", result.vendorCode);
								 $.ajax({
									 type: "POST",
									 url: "app/vendorMaster/saveuploadfile",
									 data: frmData,
									 contentType: false,
									 processData: false,
									 success: function(result) {
										 logger.logSuccess("File Uploaded Sucessfully!");
										 // $location.path("/invoice/purchaseinvoice/PurchaseInvoiceList");
									 }
								 });
							 });

						 }
						 logger.logSuccess("Vendor Master Saved successfully!");
                         $state.go('app.finance.controlscreen.vendormaster');
                     } else {
                         logger.logError("Not Saved! Data Already exist");
                     }
                 }).error(function(data) {
                     logger.logError("Error Not Saved!");
                 });
            } else {
                toaster.pop('error', "Please fill the required fields", 
                        logger.getErrorHtmlNew($scope.vendormasterform.$validationSummary), 5500, 'trustedHtml');
            }
        	 });
        };
        

        $scope.Duplicate = function (vendorMasterObject) {
            return $http.post('app/vendorMaster/checkVendorExist', vendorMasterObject);
        };

        $scope.vendorReset=function(){
            $scope.vendorMasterObject = angular.copy($scope.vendorMasterObjectClear);
        };
        
        $scope.cancelVendor=function(){
            $scope.vendorMasterObject = angular.copy($scope.vendorMasterObjectClear);
            $state.go('app.finance.controlscreen.vendormaster');
        };        
        
       $rootScope.uploadFile = function(element) {
	const maxSizeBytes = 12 * 1024 * 1024;
	  if(element.files[0].size > maxSizeBytes){
		logger.logError("File size exceeds 12MB. Please upload a smaller file.");
		return;
	}
        $scope.excelfile = element.files[0];
    }
    
    $scope.files = [];
    //$scope.reasonField = true;
    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.vendorMasterObject.fileList, {
                filename: $scope.excelfile.name
            }, true);
        }


		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		}
		else {
			if ($scope.vendorMasterObject.fileList == null) {
				$scope.vendorMasterObject.fileList = [];
			}
			obj = $filter('filter')($scope.vendorMasterObject.fileList, {
				filename: $scope.excelfile.name
			}, true);
		}


		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		}
		else {
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
			$.ajax({
				type: "POST",
				url: "app/commonUtility/validateFile",
				data: frmData,
				contentType: false,
				processData: false,
				success: function(result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.excelfile);
							$scope.vendorMasterObject.fileList.push({
								filename: $scope.excelfile.name,
								filepath: '',
								vendorCode: ''
							});
						}, 1000);

					}
				}
			});

		}

	}
    
    $scope.deleteuploadfiles = function(vendorCode,filename,index) {
        var vendorCode = vendorCode;
        if($scope.vendorMasterObject.active == 'N'){
        var vendorCode=$location.search().vendorCodeactive
        }
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        $scope.vendorMasterObject.filename=filename;
        $scope.vendorMasterObject.vendorCode=vendorCode
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            } 
        }); 
        var myURL = 'app/vendorMaster/deleteFiles';
        $http({
            method : 'post',
            url : myURL,
            data : $scope.vendorMasterObject,
        }).success(function(data) {
            if (data == true) {
                $scope.vendorMasterObject.fileList.splice(index, 1);
              /*  $scope.files = $scope.tempfiles;
                $scope.vendorMasterObject.fileList = $scope.tempfilename;*/
                $scope.tempfiles.push(row);
            }
        })
    }
    
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    } 
        
        
        

});

app.controller('vendorMasterEditCtrl', function($scope, $rootScope, $http, $location, logger, utilsService,$state,sharedProperties,
        $window,vendorMasterService,validationService,toaster,$timeout,$filter) {
   
    $scope.isvalidation={
            isEdit:false 
    }
    $scope.vendorList = [];
    var path = $location.path();
    var splitPath = path.split("/");
    var vendorCode = splitPath[splitPath.length - 1];  
    
    vendorMasterService.dropDownList().then(function(result) {
        $scope.countryList  =result.data.listCountryList;
        $scope.CurrencyList =result.data.listCurrencyList
        
    });
   
    $scope.vendorMasterObject={
            
            vendorCode: '',
            vendorName: '',
            vendorShortName: '',
            vendorAddress: '',
            vendorAddress1: '',
            countryId: '',
            vendorOfficTelephno: '',
            vendorFaxNumber: '',
            telexNo: '',
            vatNo :'',
            vendorEmail: '',
            vendorCreditLimit: '',
            currencyCode: '',
            exchangeRate: '',
            bunkerSupplier: '',
            vendorContactPerson: '',
            vendorContactEmail: '',
            vendorContatcTelephno: '',
            vendorContactFaxNumber: '',
            vendorActive: 'N',

           /**
            * vendor type
            */
            vendorType: '',
            slotOperator: '',
            vesselOperator: '',
            jvPartner: '',
            servicePartner: '',
            subSlot: '',
            agent: '',
            jvTypeShareRVC: '',
            jvTypeSlotSwap: '',
            jvTypeCost: '',
            jvTypeDeadFreight: '',

           /**
            * Credit terms
            */
            vendorCreditPeriod: '',
            vendorCreditPeriodType: '',
            vendorCreditAmount: '',
            vendorCreditAmtType: '',

           /**
            * Remiatance Details
            */
            beneBankAcctNumber: '',
            beneBankAcctName: '',
            beneAddress: '',
            beneSwiftCode: '',
            corressBankAccountNumber: '',
            corressBankAccountName: '',
            corressBankAccountAddr: '',
            corressBankSwiftCode: '',
            files:[],
        	fileList:[],
            relatedParty:'N'
                  
           };
   
    $scope.jvvalidation={
            openJvCheck:false 
    }
    
    
    $scope.userId = '';
    $http.post('app/dashboard/getUserObj').success(function(datas) {
        $scope.userId = datas.userId;
    }).error(function(datas) {
    });
    
    /**
     * Auto Suggest Dropdown
     */
    $scope.getAutoSuggestDropdown = function() {
        
        $http.get('app/vendorMaster/list').success(function(data) {
                $scope.vendorList= data;
           }).error(function(data) {
               $scope.vendorList = [];
        });
    };
    $scope.getAutoSuggestDropdown();
    /**
     * Auto Suggest textbox - fetch into vendorName field
     */
    $scope.fetchSelectedVendorName = function($model,vendorMasterObject){
        console.log($scope.vendorList);
        if($scope.vendorList.length>0){
            angular.forEach($scope.vendorList, function(key,index){
                if ($model === key.vendorName){
                    vendorMasterObject.vendorName = key.vendorName;    
                }else{
                    vendorMasterObject.vendorName=$model;
                }  
            })             
            
        }else{
            vendorMasterObject.vendorName=$model;
        }
        return vendorMasterObject.vendorName;
      }
    
    $scope.getEditVendorMaster=function(vendorCode){
   
        var url='app/vendorMaster/EditList?vendorCode='+vendorCode;
        $http.get(url).success(function(result) {
        
        console.log("**********************");
            $scope.FetchVendorMaterList(result);
        
        }).error(function(data){
          
            logger.logError("Error Connection Problem");
        });
    };
   
    $scope.getEditVendorMaster(vendorCode);
    
    $scope.openJvCheckList=function(jvPartner){
        if(jvPartner ==  "Y"){
            $scope.jvvalidation.openJvCheck=true;
        }else{
            $scope.jvvalidation.openJvCheck=false;
            $scope.vendorMasterObject.jvTypeShareRVC= 'N';
            $scope.vendorMasterObject.jvTypeSlotSwap= 'N';
            $scope.vendorMasterObject.jvTypeCost= 'N';
            $scope.vendorMasterObject.jvTypeDeadFreight= 'N';
            
        }
    };
    
    /**
     * update functionality
     */
    $scope.save = function(vendormasterform,vendorMasterObject) {
        if (new validationService().checkFormValidity($scope.vendormasterform)) {
            if(vendorMasterObject.agreementDays == ""){
                vendorMasterObject.agreementDays=0;
            }
            $http.post('app/vendorMaster/update', $scope.vendorMasterObject).success(function(result) {
                if (result.success) {
						angular.forEach($scope.files, function(files, index) {
						var frmData = new FormData();
						frmData.append("file", files);
						frmData.append("vendorCode", result.vendorCode);
						$.ajax({
							type: "POST",
							url: "app/vendorMaster/saveuploadfile",
							data: frmData,
							contentType: false,
							processData: false,
							success: function(result) {
								logger.logSuccess("File Uploaded Sucessfully!");
							}
						});
					});
                    logger.logSuccess("VendorMaster Updated successfully!");
                    $state.go('app.finance.controlscreen.vendormaster');
                } else {
                    if(result.message!=null && result.message!=undefined && result.message!=''){
                        logger.logError(result.message); 
                    }else{
                        logger.logError("Not Update! Data Already Exist");                        
                    }
                }
            }).error(function(data) {
                console.log("data" + data);
            });
            
        } else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.vendormasterform.$validationSummary), 5500, 'trustedHtml');
        }  
    };
    /**
     * Edit Functionality *********************************************************************
     */
    $scope.FetchVendorMaterList=function(vendorMasterObject){
        console.log("vendorMasterObject.objVendorMasterDtoBean::::::::::::::::::::::::");
        console.log(vendorMasterObject.objVendorMasterDtoBean);
        $scope.tmpVendorMasterObject= angular.copy(vendorMasterObject.objVendorMasterDtoBean);
        $scope.vendorMasterObject.vendorCode = vendorMasterObject.objVendorMasterDtoBean.vendorCode;
        $scope.vendorMasterObject.vendorName = vendorMasterObject.objVendorMasterDtoBean.vendorName;
        $scope.vendorMasterObject.vendorShortName = vendorMasterObject.objVendorMasterDtoBean.vendorShortName;
        $scope.vendorMasterObject.vendorAddress =vendorMasterObject.objVendorMasterDtoBean.vendorAddress;
        $scope.vendorMasterObject.vendorAddress1= vendorMasterObject.objVendorMasterDtoBean.vendorAddress1;
        $scope.vendorMasterObject.countryId =vendorMasterObject.objVendorMasterDtoBean.countryId;
        $scope.vendorMasterObject.vendorOfficTelephno =vendorMasterObject.objVendorMasterDtoBean.vendorOfficTelephno;
        $scope.vendorMasterObject.vendorFaxNumber =vendorMasterObject.objVendorMasterDtoBean.vendorFaxNumber;
        $scope.vendorMasterObject.telexNo =vendorMasterObject.objVendorMasterDtoBean.telexNo;
        $scope.vendorMasterObject.vendorEmail =vendorMasterObject.objVendorMasterDtoBean.vendorEmail;
        $scope.vendorMasterObject.vendorCreditLimit =vendorMasterObject.objVendorMasterDtoBean.vendorCreditLimit;
        $scope.vendorMasterObject.currencyCode =vendorMasterObject.objVendorMasterDtoBean.currencyCode;
        $scope.vendorMasterObject.exchangeRate =vendorMasterObject.objVendorMasterDtoBean.exchangeRate;
       
        $scope.vendorMasterObject.vendorContactPerson =vendorMasterObject.objVendorMasterDtoBean.vendorContactPerson;
        $scope.vendorMasterObject.vendorContactEmail =vendorMasterObject.objVendorMasterDtoBean.vendorContactEmail;
        $scope.vendorMasterObject.vendorContatcTelephno =vendorMasterObject.objVendorMasterDtoBean.vendorContatcTelephno;
        $scope.vendorMasterObject.vendorContactFaxNumber =vendorMasterObject.objVendorMasterDtoBean.vendorContactFaxNumber;
      
        if (vendorMasterObject.objVendorMasterDtoBean.relatedParty === 'Y') {
            $scope.vendorMasterObject.relatedParty="Y";
        } else {
            $scope.vendorMasterObject.relatedParty="N";
        }
        
      
        if (vendorMasterObject.objVendorMasterDtoBean.vendorActive === 'Y') {
            $scope.vendorMasterObject.vendorActive="Y";
        } else {
            $scope.vendorMasterObject.vendorActive="N";
        }
        
        
        if (vendorMasterObject.objVendorMasterDtoBean.bunkerSupplier === 'Y') {
            $scope.vendorMasterObject.bunkerSupplier="Y";
        } else {
            $scope.vendorMasterObject.bunkerSupplier="N";
        }
        
        if (vendorMasterObject.objVendorMasterDtoBean.vendorType === 'Y') {
            $scope.vendorMasterObject.vendorType="Y";
        } else {
            $scope.vendorMasterObject.vendorType="N";
        }
        if (vendorMasterObject.objVendorMasterDtoBean.slotOperator === "Y") {
            $scope.vendorMasterObject.slotOperator="Y";
        } else {
            $scope.vendorMasterObject.slotOperator="N";
        }
        
        if (vendorMasterObject.objVendorMasterDtoBean.subSlot === "Y") {
            $scope.vendorMasterObject.subSlot="Y";
        } else {
            $scope.vendorMasterObject.subSlot="N";
        }
        if (vendorMasterObject.objVendorMasterDtoBean.vesselOperator === "Y") {
            $scope.vendorMasterObject.vesselOperator="Y";
        } else {
            $scope.vendorMasterObject.vesselOperator="N";
        }
        if (vendorMasterObject.objVendorMasterDtoBean.jvPartner === "Y") {
            $scope.vendorMasterObject.jvPartner="Y";
            $scope.jvvalidation.openJvCheck="Y"; 
        } else {
            $scope.vendorMasterObject.jvPartner="N";
            $scope.jvvalidation.openJvCheck="N";
        }
        if (vendorMasterObject.objVendorMasterDtoBean.servicePartner === "Y") {
            $scope.vendorMasterObject.servicePartner="Y";
        } else {
            $scope.vendorMasterObject.servicePartner="N";
        }
        if (vendorMasterObject.objVendorMasterDtoBean.agent === "Y") {
            $scope.vendorMasterObject.agent="Y";
        } else {
            $scope.vendorMasterObject.agent="N";
        }
        if (vendorMasterObject.objVendorMasterDtoBean.jvTypeShareRVC === "Y") {
            $scope.vendorMasterObject.jvTypeShareRVC="Y";
        } else {
            $scope.vendorMasterObject.jvTypeShareRVC="N";
        } if (vendorMasterObject.objVendorMasterDtoBean.jvTypeSlotSwap === "Y") {
            $scope.vendorMasterObject.jvTypeSlotSwap="Y";
        } else {
            $scope.vendorMasterObject.jvTypeSlotSwap="N";
        } if (vendorMasterObject.objVendorMasterDtoBean.jvTypeCost === "Y") {
            $scope.vendorMasterObject.jvTypeCost="Y";
        } else {
            $scope.vendorMasterObject.jvTypeCost="N";
        } if (vendorMasterObject.objVendorMasterDtoBean.jvTypeDeadFreight === "Y") {
            $scope.vendorMasterObject.jvTypeDeadFreight="Y";
        } else {
            $scope.vendorMasterObject.jvTypeDeadFreight="N";
        }
              
        $scope.vendorMasterObject.vendorCreditPeriod =vendorMasterObject.objVendorMasterDtoBean.vendorCreditPeriod;
        $scope.vendorMasterObject.vendorCreditPeriodType =vendorMasterObject.objVendorMasterDtoBean.vendorCreditPeriodType;
        $scope.vendorMasterObject.vendorCreditAmount =vendorMasterObject.objVendorMasterDtoBean.vendorCreditAmount;
        $scope.vendorMasterObject.vendorCreditAmtType =vendorMasterObject.objVendorMasterDtoBean.vendorCreditAmtType;
               
        $scope.vendorMasterObject.beneBankAcctNumber =vendorMasterObject.objVendorMasterDtoBean.beneBankAcctNumber;
        $scope.vendorMasterObject.beneBankAcctName =vendorMasterObject.objVendorMasterDtoBean.beneBankAcctName;
        $scope.vendorMasterObject.beneAddress =vendorMasterObject.objVendorMasterDtoBean.beneAddress;
        $scope.vendorMasterObject.beneSwiftCode =vendorMasterObject.objVendorMasterDtoBean.beneSwiftCode;
        $scope.vendorMasterObject.corressBankAccountNumber =vendorMasterObject.objVendorMasterDtoBean.corressBankAccountNumber;
        $scope.vendorMasterObject.corressBankAccountName =vendorMasterObject.objVendorMasterDtoBean.corressBankAccountName;
        $scope.vendorMasterObject.corressBankAccountAddr =vendorMasterObject.objVendorMasterDtoBean.corressBankAccountAddr;
        $scope.vendorMasterObject.corressBankSwiftCode =vendorMasterObject.objVendorMasterDtoBean.corressBankSwiftCode;
        $scope.vendorMasterObject.vatNo =vendorMasterObject.objVendorMasterDtoBean.vatNo;
        $scope.vendorMasterObject.fileList=vendorMasterObject.objVendorMasterDtoBean.fileList;
        $scope.isvalidation.isEdit=true;
    };
    
    vendorMasterService.dropDownList().then(function(result) {
        $scope.countryList  =result.data.listCountryList;
        $scope.CurrencyList =result.data.listCurrencyList
        
    });
   
   /* $scope.$watch('vendorMasterObject.currencyCode', function(newValue, oldValue) {
            $scope.vendorMasterObject.exchangeRate = ''

        if(newValue != ''){
            $scope.getExchangeRate($scope.vendorMasterObject.currencyCode);
        }
    });*/
    
    $scope.$watch('vendorMasterObject.vesselOperator', function(newValue, oldValue) {
            if(newValue!=undefined && newValue != '' && newValue!='Y' && $scope.tmpVendorMasterObject.vesselOperator=='Y'){
                $http.post('app/vendorMaster/checkVesselOperatorExists', vendorCode).success(function(result) {
                    if (result.success) {
                        logger.logError("Already existing as Vessel Operator for Vessels!");
                        $scope.vendorMasterObject.vesselOperator = 'Y';
                    } else {
                        $scope.vendorMasterObject.vesselOperator = 'N';
                    }
                }).error(function(data) {
                    console.log("data" + data);
                });
            }
    });
    
    $scope.getExchangeRate = function(currencyCode) {
        vendorMasterService.exchangeRate(currencyCode).then(function(result) {
            $scope.vendorMasterObject.exchangeRate   = result.data;
        });
    }
    $scope.vendorReset=function(){
       /* $scope.vendorMasterObject = angular.copy($scope.vendorMasterObjectClear);
        alert(vendorCode);*/
        $scope.getEditVendorMaster(vendorCode);
    };

    $scope.cancelVendor=function(){
        $scope.vendorMasterObject = angular.copy($scope.vendorMasterObjectClear);
        $state.go('app.finance.controlscreen.vendormaster');
    };
    
    
      $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.files = [];
    //$scope.reasonField = true;
    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.vendorMasterObject.fileList, {
                filename: $scope.excelfile.name
            }, true);
        }


		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		}
		else {
			if ($scope.vendorMasterObject.fileList == null) {
				$scope.vendorMasterObject.fileList = [];
			}
			obj = $filter('filter')($scope.vendorMasterObject.fileList, {
				filename: $scope.excelfile.name
			}, true);
		}


		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		}
		else {
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
			$.ajax({
				type: "POST",
				url: "app/commonUtility/validateFile",
				data: frmData,
				contentType: false,
				processData: false,
				success: function(result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.excelfile);
							$scope.vendorMasterObject.fileList.push({
								filename: $scope.excelfile.name,
								filepath: '',
								vendorCode: ''
							});
						}, 1000);

					}
				}
			});

		}

	}
    
    $scope.deleteuploadfiles = function(vendorCode,filename,index) {
        var vendorCode = vendorCode;
        if($scope.vendorMasterObject.active == 'N'){
        var vendorCode=$location.search().vendorCodeactive
        }
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        $scope.vendorMasterObject.filename=filename;
        $scope.vendorMasterObject.vendorCode=vendorCode
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            } 
        }); 
        var myURL = 'app/vendorMaster/deleteFiles';
        $http({
            method : 'post',
            url : myURL,
            data : $scope.vendorMasterObject,
        }).success(function(data) {
            if (data == true) {
                $scope.vendorMasterObject.fileList.splice(index, 1);
              /*  $scope.files = $scope.tempfiles;
                $scope.vendorMasterObject.fileList = $scope.tempfilename;*/
                $scope.tempfiles.push(row);
            }
        })
    }
    
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    } 
    
  
});

app.factory('vendorMasterService',function($http){

    return{
        exchangeRate : function(currencyCode){
            var url = 'app/vendorMaster/exchangeRate?currencyCode=' + currencyCode;
            return $http.get(url).then(function(result){
                return result;
            });
        },
        
        dropDownList :function(){
            return $http.get('app/vendorMaster/dropDownList').then(function(result){
                return result;
            });
        }
        
    }
    
});

/**
 * typeahead suggest ***********************
 */
'use strict';
app.filter('concatVendorName', function() {
    return function(input, viewValue) {       
        if (input && input.length) {            
            var obj = {};
            obj.vendorName = viewValue;
            if (input.indexOf(viewValue) === -1) {
                input.unshift(obj);                
            }
            return input;
        } else {
            return [];
        }
    };
});