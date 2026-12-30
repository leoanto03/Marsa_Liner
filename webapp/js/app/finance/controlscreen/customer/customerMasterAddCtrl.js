
app.controller('CustomerMasterAddCtrl',  function($scope,toaster, $rootScope, $http, $location, logger,
        utilsService, $state, sharedProperties, $window , validationService, $controller,ngDialog,$timeout,$stateParams,$filter) {

    
/*    $scope.$validationOptions = {
            isolatedScope : $scope
        };*/
    $scope.isEdit = false;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.disabled= false;
    $scope.checkCategory = false;
    $scope.editdata = false;
    $scope.newFile = false;
        
    
    $scope.userId = '';
    $http.post('app/dashboard/getUserObj').success(function(datas) {
        $scope.userId = datas.userId;
    }).error(function(datas) {
    });
    
    
    $scope.saveData = function(CustomerMasterForm,CustomerMasterData,displayedCollection) {
     //   if (new validationService().checkFormValidity($scope.CustomerMasterForm)) {
            if(!$rootScope.isEdit){
                $scope.submit(CustomerMasterForm,CustomerMasterData,displayedCollection);
            }else{
                $scope.update(CustomerMasterForm,CustomerMasterData,displayedCollection);                
            }
       /* } else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.CustomerMasterForm.$validationSummary), 555000, 'trustedHtml');
        }*/
    };
    
    $scope.checkCateHistory = function(values) {
        $scope.custCode = values;
            if($scope.custCode != '' && $scope.custCode != null && $scope.custCode != undefined) {
                  $http.get('app/customer/getCustCatHistory?customerCode=' + $scope.custCode).success(function(data) {
                   if(data.success && (data.customerList != null)){
                       $scope.objDtl  = data.customerList;
                       ngDialog.open({
                       scope : $scope,
                       template : 'views/finance/controlscreen/customer/customerMasterCatHistory',
                       controller : $controller('custCatHistoryCtrl', {
                           $stateParams :$stateParams,
                           $scope : $scope, 
                           $rootScope :$rootScope, 
                           $http:$http, 
                           $location:$location,
                           logger:logger, 
                           utilsService:utilsService, 
                           $state:$state, 
                           $window:$window
                       }),
                       showClose : false,
                       closeByDocument : false,
                       closeByEscape : false,
                       preCloseCallback : $scope.getTranslationListUtil
                   });
                       
                   } else if (!data.success && data.customerList == null) {
                       logger.logError('No History available for this MLO');
                   } else{
                       logger.logError('Something Wrong!');
                   }
                });
            }else{
                logger.logError('Enter the Reason for deleting...!');
            }
        
    };
   

    $scope.isShow = '';
    $scope.customerTypeHeadList = [];
    $scope.portList = [];
    $scope.payerList = [];
    $scope.rowCollection = [];
    $scope.countryList = [];
    $scope.currencyList = [];
    $scope.paymentCenterList = [];
    $scope.cityList=[]  ;
    $scope.customerShortNameList=[];
    $scope.employeeList = [];
    $scope.rowCollectionFollowup=[];
    $scope.referralList=[];
    
    
    $scope.typeofCustomerList=[{id:'MLO',text:'CUSTOMER'},{id:'PAYER',text:'PAYER'}];
    $scope.customerCategoryList=[{id:'CAT_A',text:'CAT A'},{id:'CAT_B_NVOCC',text:'CAT B NVOCC'},{id:'CAT_B_MLO',text:'CAT B MLO'},{id:'CAT_C_SPL',text:'CAT C SPL'},
                                 {id:'CAT_C',text:'CAT C'}];
    $scope.categoryWiseList=[{id:'NV1',text:'NV-1'},{id:'NV2',text:'NV-2'},{id:'NV3',text:'NV-3'},{id:'NV4',text:'NV-4'},
                             {id:'NV5',text:'NV-5'},{id:'MLO',text:'Customer'},{id:'JVP',text:'JVP'},{id:'AGENT',text:'AGENT'}];
    $scope.controllingAgentList=[{id:'IND',text:'IND AGENT'},{id:'PAK',text:'PAK AGENT'},{id:'KWT',text:'KWT AGENT'},{id:'DMM',text:'DMM AGENT'},
                             {id:'CMB',text:'CMB AGENT'},{id:'BAH',text:'BAH AGENT'},{id:'QTR',text:'QTR AGENT'},{id:'PKL',text:'PKL AGENT'},
                             {id:'SIN',text:'SIN AGENT'},{id:'MCT',text:'MCT AGENT'},{id:'BAB',text:'BAB AGENT'},{id:'MUN',text:'MUN AGENT'},{id:'DXB',text:'DXB AGENT'}]
    
    $scope.isCustomFollowEdit = false;
    $scope.isCustCategoryEdit = false;
    
    var date  = new Date();
    var dateString =  date.getDate() + "/" + date.getMonth() + "/" + date.getFullYear() + " " + date.getHours() + ":" + date.getMinutes();
  
    $scope.rowCollectionFollowup = [];
    $scope.customComm = {
        customCommunicate : '',
        customBound : '',
        subject : '',
        message : '',
        meetCallDate : dateString,
        customId: '',
        customCommId : '',
        referral:'',
        nextFollowUpDate:'',
        assignedTo:''
    };
    
    $scope.CustomerMasterData = {
            customerName : '',
            address : '',
            area : '',
            countryName : '',
            faxNo : '',
            email : '',
            territoryCode: '',
            sales:'',
            currency : '',
            bookingCntctPrsn : '',
            pricingCntctPrsn : '',
            operationsCntctPrsn : '',
            financeCntctPrsn : '',
            teleNumber : '',
            shipper : '',
            consignee : '',
            notifyParty : '',
            agreementParty : '',
            jVPartner : '',
            shareOfRVC : '',
            slotSwap : '',
            costRevenueSpaceShare : '',
            deadFreight : '',
            paymentCenter : '',
            active : "Y",
            centralizedactive: "N",
            slotOperator : "N",
            subSlot : "N",
            emailBooking : '',
            emailPricing : '',
            emailOperations : '',
            emailFinance : '',
            blRelated : "N",
            city : '',
            attachFileGroup : "P",
            isVesselGrp : "N",
            customerShortName : '',
            address1 : '',
            typeofCustomer : 'MLO',
            telOfficeNum : '',
            telexNum : '',
            crLimit : '',
            exchangeRate : '',
            bookingCntctPrsnEmail : '',
            pricingCntctPrsnEmail : '',
            operationsCntctPrsnEmail : '',
            financeCntctPrsnEmail : '',
            arrivalnoticeEmail:'',
            faxNum : '',
            vatNo : '',
            customer_category : '',
            fromDate : '',
            toDate : '',
            creditCustType : "N",
            typeOfCustGrp : "P",
            depositAmt : '',
            companyTypeGrp : "MLO",
            categoryWise : '',
            controllingAgent : '',
            customerVoyageList : [],            
            customerCode:'',
            leadStatus:false,
            oldCategory : '',
            leadId:'',
            edit:false,
            checkCategory : false,
            remarks: '',
            files:[],
            fileList:[],
            fileListCCA:[],
            legalapprove:'N',
            savepayer:'N'
    };
    
   /* $scope.customerCategory = {
            customId : '',
            fromDate : '',
            toDate : '',
            customerCategoryList : [],
            lCustomerCategory : [],
            customer_category : ''
        };*/
    
    $scope.tabs = [
                   {title:"Customer Details", active: true},
                   {title:"KYC", active:false, disabled: true},
                   {title:"CCA", active:false, disabled: true},
                  // {title:"Customer Category Updation", active:false, disabled: true}
    ];
    
    /**
     * Dropdown Functionality...........
     */
    var manager = {id:"Manager", text: "Manager"};
    var media = {id:"Media", text: "Media"};
    $scope.getListOfDropdowns = function() {
        $http.get('app/customer/getListOfDropdowns').success(function(data) {
            if (data.success == true) {
                $scope.customerShortNameList=data.customerNames;
                $scope.countryList=data.countryList;
                $scope.currencyList=data.currencyList;
                $scope.paymentCenterList=data.paymentCenterList;
                $scope.portList = data.portList;
                $scope.payerList = data.payerList;              
                $scope.employeeList = data.employeeList;
                $scope.referralList = (data.referralList);
                $scope.referralList.push(manager);
                $scope.referralList.push(media);
                if(!$scope.CustomerMasterEditData.conIdEdit){                    
                    var customer = {
                        email : "",
                        polCode : "",
                        podCode : "",
                        payerCode : "",
                        checked : ""
                   };               
                }
            }
        });
        
        var url = 'app/customer/customerList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.customerTypeHeadList = data.customerList;   
                console.log($scope.customerTypeHeadList);
            }
        }).error(function(data) {
            $scope.customerTypeHeadList = [];
        });
    };
    $scope.getListOfDropdowns();

    /**
     * Fetch the value from auto suggest text box --- 'Customer Name' field
     */
    $scope.fetchSelectedCustomerName = function($model,CustomerMasterData){
        if($scope.customerTypeHeadList.length>0){
            angular.forEach($scope.customerTypeHeadList, function(key,index){
                if ($model === key.customerName){
                    CustomerMasterData.customerName = key.customerName;    
                }else{
                    CustomerMasterData.customerName=$model;
                }  
            })
              
            
        }else{
            CustomerMasterData.customerName=$model;
        }
        return CustomerMasterData.customerName;
      }
    /**
     * Fetch the value from auto suggest text box --- 'Customer Short Name' field
     */  
 
    $scope.fetchSelectedCustomerShortName = function($model,CustomerMasterData){
        if($scope.customerTypeHeadList.length>0){
            angular.forEach($scope.customerTypeHeadList, function(key,index){
                if ($model === key.customerShortName){
                    CustomerMasterData.customerShortName = key.customerShortName;    
                }else{
                    CustomerMasterData.customerShortName=$model;
                }  
            })
              
            
        }else{
            CustomerMasterData.customerShortName=$model;
        }
        return CustomerMasterData.customerShortName;
      }
    
    $scope.formatLabel = function(model) {
        for (var i=0; i< $scope.employeeList.length; i++) {
          if (model === $scope.employeeList[i].text)
          {
              $scope.customComm.assignedTo = $scope.employeeList[i].id;    
            return $scope.employeeList[i].text;
          }
        }
      }
    
    $scope.addRow = function() {
        var customer = {
                email : "",
                polCode : "",
                podCode : "",
                payerCode : "",
                checked : ""
            };
  
        $scope.rowCollection.push(customer);
        console.log($scope.rowCollection);
    };
    
    $scope.addFollowUpRow = function() {
        $scope.customComm = {
                customCommunicate : '',
                customBound : '',
                subject : '',
                message : '',
                meetCallDate : dateString,
                customId: '',
                customCommId : '',
                referral:'',
                nextFollowUpDate:'',
                assignedTo:''
        };
        
       $scope.isShow = false;
        //$scope.rowCollectionFollowup.push(followUp1);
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
            obj = $filter('filter')($scope.CustomerMasterData.fileList, {
                filename: $scope.excelfile.name
            }, true);
        }


		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		}
		else {
			if ($scope.CustomerMasterData.fileList == null) {
				$scope.CustomerMasterData.fileList = [];
			}
			obj = $filter('filter')($scope.CustomerMasterData.fileList, {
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
							$scope.CustomerMasterData.fileList.push({
								filename: $scope.excelfile.name,
								filepath: '',
								customerCode: ''
							});
						}, 1000);

					}
				}
			});

		}

	}
    
    
    
    
    $scope.$watch('CustomerMasterData.countryName',function(newValue, oldValue) {
		if (newValue != ''&& newValue != undefined) {
			$scope.territoryCodeList=[];
			$http.get( 'app/commonUtility/getTerritoryCodeList?country='+ newValue).success(
					function(datas) {
						$scope.regionval = newValue;
						if(datas.length != 0){
							$scope.territoryCodeList = datas;
							console.log(datas);
						}
						else{
							logger.logError("No territoryCode found for the selected country. ");
	                        
							$scope.CustomerMasterData.territoryCode='';
						}
						

					})
		} 
	});
    
    
    
    
    $scope.$watch('CustomerMasterData.territoryCode', function(newVal) {

        if (!newVal || !$scope.territoryCodeList) return;

        var selected = $scope.territoryCodeList.find(function(item) {
            return item.id === newVal || item.text === newVal;
        });

        if (selected) {
            $scope.CustomerMasterData.salesPerson = selected.salesPerson;  
           
        }
    });
    
    
    
    $scope.deleteuploadfiles = function(filename,index) {
        var customerCode = $location.search().customerCode;
        if($scope.CustomerMasterData.active == 'N'){
        var customerCode=$location.search().customerCodeactive
        }
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        $scope.CustomerMasterData.filename=filename;
        $scope.CustomerMasterData.customerCode=customerCode
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            } 
        }); 
        var myURL = 'app/customer/delete';
        $http({
            method : 'post',
            url : myURL,
            data : $scope.CustomerMasterData,
        }).success(function(data) {
            if (data == true) {
                $scope.CustomerMasterData.fileList.splice(index, 1);
              /*  $scope.files = $scope.tempfiles;
                $scope.CustomerMasterData.fileList = $scope.tempfilename;*/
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
    
    
    
    // For CCA File Upload - Start //
    
    $scope.filesCCA = [];
    //$scope.reasonField = true;
    $scope.adduploadfilesCCA = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.CustomerMasterData.fileListCCA, {
                filename: $scope.excelfile.name
            }, true);
        }


		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		}
		else {
			if ($scope.CustomerMasterData.fileListCCA == null) {
				$scope.CustomerMasterData.fileListCCA = [];
			}
			obj = $filter('filter')($scope.CustomerMasterData.fileListCCA, {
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
							$scope.filesCCA.push($scope.excelfile);
							$scope.CustomerMasterData.fileListCCA.push({
								filename: $scope.excelfile.name,
								filepath: '',
								customerCode: '',
								passkey:'',
								newFile: true
							});
						}, 1000);

					}
				}
			});

		}

	}
    
    $scope.deleteuploadfilesCCA = function(filename,index) {
        var customerCode = $location.search().customerCode;
        if($scope.CustomerMasterData.active == 'N'){
        var customerCode=$location.search().customerCodeactive
        }
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        $scope.CustomerMasterData.filename=filename;
        $scope.CustomerMasterData.customerCode=customerCode
        angular.forEach($scope.filesCCA, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            } 
        }); 
        var myURL = 'app/customer/deleteCCA';
        $http({
            method : 'post',
            url : myURL,
            data : $scope.CustomerMasterData,
        }).success(function(data) {
            if (data == true) {
                $scope.CustomerMasterData.fileListCCA.splice(index, 1);
              /*  $scope.files = $scope.tempfiles;
                $scope.CustomerMasterData.fileList = $scope.tempfilename;*/
                $scope.tempfiles.push(row);
            }
        })
    };
    
    $scope.error = false;
	$scope.uploadCCA = function(customermasterdata) {

		if ($scope.filesCCA.length > 0) {
			
			console.log(customermasterdata.customerCode);
			console.log($scope.filesCCA);

			angular.forEach($scope.filesCCA, function(files, index) {
				
				var ObjectNew = $scope.CustomerMasterData.fileListCCA.filter(item =>
					item.filename === files.name
				);
				
				if(ObjectNew[0].passkey != undefined && ObjectNew[0].passkey != ''){
				
				var frmData = new FormData();
				frmData.append("file", files);
				frmData.append("customercode", customermasterdata.customerCode);
				frmData.append("passkey",ObjectNew[0].passkey)
				$.ajax({
					type: "POST",
					url: "app/customer/saveuploadfileCCA",
					data: frmData,
					contentType: false,
					processData: false,
					success: function(result) {
						//logger.logSuccess("File Uploaded Sucessfully!");
						// $location.path("/invoice/purchaseinvoice/PurchaseInvoiceList");
					}
				});
				
				} else {
					$scope.error = true;
					return(logger.logError("Please provide the Pass key for the files!"));
				}
			});

		}
		
		if(!$scope.error){
		logger.logSuccess("Files Uploaded successfully");
		$state.go('app.finance.controlscreen.customer');
		}

	};
	
	$scope.resetCCA = function() {

		$scope.CustomerMasterData.fileListCCA = [];
		$scope.filesCCA = [];

	};
	
	$scope.file_list = {};
	$scope.file_name = '';
	$scope.file_index = '';
	$scope.passkeyTemp = '';
		
	$scope.passCheck = function(filelist,filename,index) {
		
		$scope.file_list = filelist;
		$scope.file_name = filename;
		$scope.file_index = index;
		
		ngDialog.open({
            template : 'CCA_PASS_CHECK',
            scope : $scope,

        });
    };
    
	$scope.downloadFile = function(passkeyTemp) {

		if ($scope.file_list.orgpasskey === passkeyTemp) {

			var fileUrl = window.location.origin + "/MARSALINER/reportFile/Customer/" + 
                  encodeURIComponent($scope.file_list.customerCode) + "/" + 
                  encodeURIComponent($scope.file_list.filename);

			// Create a temporary anchor element
			var downloadLink = document.createElement("a");
			downloadLink.href = fileUrl;
			downloadLink.download = $scope.file_list.filename;

			// Append to body, trigger click, and remove the element
			document.body.appendChild(downloadLink);
			downloadLink.click();
			document.body.removeChild(downloadLink);

			ngDialog.close();			
			logger.logSuccess("File Downloaded Successfully..!");
		} else {
			logger.logError("Provided Pass Key is Invalid!");
		}

	};
    
	$scope.closePopUp = function() {
		ngDialog.close();
	}
    
    
    // For CCA File Upload END //
    
   
    
    /*$scope.loadTable = function() {

        var table = {};
        table.row = [{
            siNo: 1,
            fromDate : '',
            toDate : '',
            customer_category : ""
        }];
        
        $scope.customerCategory.customerCategoryList.push(table);
        $timeout(function() {
            $('#subValidfromDate0').datetimepicker({
                format :'DD/MM/YYYY',   
                
                });

            $("#subValidfromDate0").on("dp.change", function(e) {
                var to = $("#toDate0").val();
                    if(to !== ""){
                        var date = to.split("/");
                        to = new Date(date[2].substring(0, 4), date[1] - 1, date[0]);
                        var from = e.date._d;
                        if (to < from) {
                            logger.logError("Please Select Valid From less then  Valid To");
                            $("#fromDate0").val('')
                        }

                    }

            });

            $('#subValidToDate0').datetimepicker({
                format : 'DD/MM/YYYY'
            });

            $("#subValidToDate0").on("dp.change", function(e) {
                var from = $("#fromDate0").val();
                var date = from.split("/");
                from = new Date(date[2].substring(0, 4), date[1] - 1, date[0]);
                var to = e.date._d;
                if (to < from) {
                    logger.logError("Please Select Valid To greater then  Valid From");
                    $("#toDate0").val('')
                }

            });

        }, 500);

    }

    $scope.loadTable();
    
    $scope.addRowCategory = function(customerCategoryList){
        var len =  customerCategoryList.row.length;
        var i = len - 1;
        var custCategory = {
                siNo: 1,
                fromDate : $('#toDate' + i).val(),
                toDate : "",
                customer_category : ""
        }
        custCategory.siNo = len+1;
        customerCategoryList.row.push(custCategory)
        $scope.rowCollectionCategory.push(custCategory);
        console.log($scope.rowCollectionCategory);
       
        $timeout(function() {
            $('#subValidfromDate' + len).datetimepicker({
                format :'DD/MM/YYYY', 
            })
            $('#subValidfromDate' + len).on("dp.change", function(e) {
                var to = $('#toDate' + len).val();
                var date = to.split("/");
                to = new Date(date[2].substring(0, 4), date[1] - 1, date[0]);

                var from = e.date._d;
                if (to < from) {
                    logger.logError("Please Select Valid From less then  Valid To");
                    $('#fromDate' + len).val('')
                }

            });
            $('#subValidToDate' + len).datetimepicker({
                format :'DD/MM/YYYY', 
            });
            $('#subValidToDate' + len).on("dp.change", function(e) {
                var from = $('#fromDate' + len).val();
                var date = from.split("/");
                from = new Date(date[2].substring(0, 4), date[1] - 1, date[0]);
                var to = e.date._d;
                if (to < from) {
                    logger.logError("Please Select Valid To greater then  Valid From");
                    $('#toDate' + len).val('');
                }

            });
            $('#subValidfromDate' + len).datetimepicker({
                format :'DD/MM/YYYY',
            });

            $('#subValidfromDate' + len).on("dp.change", function(e) {
                var to = $('#toDate' + len).val();
                var dates = to.split("/");
                to = new Date(dates[2].substring(0, 4), dates[1] - 1, dates[0]);

                var from = e.date._d;
                if (to > from) {
                    logger.logError("Please Select Valid From Greater then previous  Valid To");
                    $('#fromDate' + len).val('')
                }

            });

        }, 500);
    };
   
    $scope.removeRowForm = function(table,index) {
        if (table.row.length > 1) {
            $scope.customerCategory.customerCategoryList[0].row.splice( index, 1); 
        } else {
            logger.logError("Minimum 1!");

        }
    }*/
    
   
   
    
    /**
     * on change - from currency
     */
    $scope.$watch('CustomerMasterData.currency', function(value, oldValue) {
        if(oldValue!=value){
            if(value != '' && value!=undefined)
                $scope.getCurrency(value);
        }
    }, true);
    
    $scope.getCurrency = function(currencyCode) {
        $http({
            url : "app/customer/getCurrency",
            method : "GET",
            params : {
                "currencyCode" : currencyCode
            }
        }).success(function(data) {
            if(data != "0"){
                $scope.CustomerMasterData.exchangeRate = data;    
            } else {
                $scope.CustomerMasterData.exchangeRate = '';
            }          
        });
    };

    /**
     * Save functionality ****************************
     */
    $scope.submit = function(CustomerMasterForm, CustomerMasterData,displayedCollection) {
      CustomerMasterData.customerVoyageList=displayedCollection;
     // CustomerMasterData.customerCategoryList=displayedCollectionCategory;
        $scope.Duplicate(CustomerMasterData,CustomerMasterForm);
    };
    
        
    $scope.success = function(message, CustomerMasterData) {
        $scope.save($scope.CustomerMasterData,CustomerMasterForm);
    };
    $scope.error = function(message) {
        console.log(sharedProperties.getErrorObject())
        toaster.pop('error', "Please correct the errors", logger.getErrorHtml(sharedProperties.getErrorObject()), 555000, 'trustedHtml');

    };
    $scope.checkundefined=function(value){
        var invalid=false;
        if(value==undefined || value=='undefined' || value==null || value=='null' || value=='' ){
            invalid=true;
        }
        return invalid;
        
    }
    
    var Temails;
    $scope.checkEmails = function()
    {
        var emails = document.getElementById("email").value;
        if(emails.split(" ").join("").length == 0)
            return true;
        else
         {
            Temails = emails.split(' ').join('');
            Temails = Temails.split(':').join(',');
            Temails = Temails.split(' ').join(',');
            Temails = Temails.split('\n').join(',');
            Temails = Temails.split(';').join(',');
            Temails = Temails.split(',,').join(',');
            Temails = removeLastComma(Temails);
            //replace(/ /g,',')
            
            console.log("Temails+++++" + Temails)
        var emailArray = Temails.split(",");
            
            console.log("emailArray++++" + emailArray)
         if(emailArray[emailArray.length-1] == "" )
             {
             logger.logError("Email Ids not ended properly .")
             }
         else
             {
             var a = true;
             for(var i = 0; i < emailArray.length; i++){
                 var check= emailArray[i];
                 if (a) {
                     a = checkEmail(check);
                 }
             }
             return a;
             
             }  
         }
    }
    var bookingemails;
    $scope.checkbookingEmails = function()
    {
        var emails = document.getElementById("bookingCntctPrsnEmail").value;
        if(emails.split(" ").join("").length == 0)
            return true;
        else
         {
            bookingemails = emails.split(' ').join('');
            bookingemails = bookingemails.split(':').join(',');
            bookingemails = bookingemails.split(' ').join(',');
            bookingemails = bookingemails.split('\n').join(',');
            bookingemails = bookingemails.split(';').join(',');
            bookingemails = bookingemails.split(',,').join(',');
            bookingemails = removeLastComma(bookingemails);
            //replace(/ /g,',')
            
            console.log("bookingemails+++++" + bookingemails)
        var emailArray = bookingemails.split(",");
            
            console.log("emailArray++++" + emailArray)
         if(emailArray[emailArray.length-1] == "" )
             {
             logger.logError("Booking Email Ids not ended properly .")
             }
         else
             {
             var a = true;
             for(var i = 0; i < emailArray.length; i++){
                 var check= emailArray[i];
                 if (a) {
                     a = checkEmail(check);
                 }
              }
             return a;
             
             }  
         }
    }
    
    var pricingemails;
    $scope.checkpricingEmails = function()
    {
        var emails = document.getElementById("pricingCntctPrsnEmail").value;
        if(emails.split(" ").join("").length == 0)
            return true;
        else
         {
            pricingemails = emails.split(' ').join('');
            pricingemails = pricingemails.split(':').join(',');
            pricingemails = pricingemails.split(' ').join(',');
            pricingemails = pricingemails.split('\n').join(',');
            pricingemails = pricingemails.split(';').join(',');
            pricingemails = pricingemails.split(',,').join(',');
            pricingemails = removeLastComma(pricingemails);
            //replace(/ /g,',')
            
            console.log("pricingemails+++++" + pricingemails)
        var emailArray = pricingemails.split(",");
            
            console.log("emailArray++++" + emailArray)
         if(emailArray[emailArray.length-1] == "" )
             {
             logger.logError("Pricing Email Ids not ended properly .")
             }
         else
             {
             var a = true;
             for(var i = 0; i < emailArray.length; i++){
                 var check= emailArray[i];
                 if (a) {
                     a = checkEmail(check);
                 }
             }
             return a;
             
             }  
         }
    }
    
    var operationemails;
    $scope.checkoperationEmails = function()
    {
        var emails = document.getElementById("operationsCntctPrsnEmail").value;
        if(emails.split(" ").join("").length == 0)
            return true;
        else
         {
            operationemails = emails.split(' ').join('');
            operationemails = operationemails.split(':').join(',');
            operationemails = operationemails.split(' ').join(',');
            operationemails = operationemails.split('\n').join(',');
            operationemails = operationemails.split(';').join(',');
            operationemails = operationemails.split(',,').join(',');
            operationemails = removeLastComma(operationemails);
            //replace(/ /g,',')
            
            console.log("operationemails+++++" + operationemails)
        var emailArray = operationemails.split(",");
            
            console.log("emailArray++++" + emailArray)
         if(emailArray[emailArray.length-1] == "" )
             {
             logger.logError("Operation Email Ids not ended properly .")
             }
         else
             {
             var a = true;
             for(var i = 0; i < emailArray.length; i++){
                 var check= emailArray[i];
                 if (a) {
                     a = checkEmail(check);
                 }
             }
             return a;
             
             }  
         }
    }
    function removeLastComma(strng){ 
        var lastCharValue = strng.slice(-1);
        if (lastCharValue == ',' ) { 
            var a = strng.substring(0,-1); 
        } else {
            var a = strng;
        }
        return a;
    }
    
    var financeemails;
    $scope.checkfinanceEmails = function()
    {
        var emails = document.getElementById("financeCntctPrsnEmail").value;
        if(emails.split(" ").join("").length == 0)
            return true;
        else
         {
            financeemails = emails.split(' ').join('');
            financeemails = financeemails.split(':').join(',');
            financeemails = financeemails.split(';').join(',');
            financeemails = financeemails.split(' ').join(',');
            financeemails = financeemails.split('\n').join(',');
            financeemails = financeemails.split(',,').join(',');
            financeemails = removeLastComma(financeemails);
            //replace(/ /g,',')
            
            console.log("financeemails+++++" + financeemails)
        var emailArray = financeemails.split(",");
            
            console.log("emailArray++++" + emailArray)
         if(emailArray[emailArray.length-1] == "" )
             {
             logger.logError("Financial Email Ids not ended properly .")
             }
         else
             {
             var a = true;
             for(var i = 0; i < emailArray.length; i++){
                 var check= emailArray[i];
                 if (a) {
                     a = checkEmail(check);
                 }
             }
             return a;
             
             }  
         }
    }
    
    var arrivalmails;
    $scope.checkarrivalmails = function()
    {
        var emails = document.getElementById("arrivalnoticeEmail").value;
        if(emails.split(" ").join("").length == 0)
            return true;
        else
         {
            arrivalmails = emails.split(' ').join('');
            arrivalmails = arrivalmails.split(':').join(',');
            arrivalmails = arrivalmails.split(';').join(',');
            arrivalmails = arrivalmails.split(' ').join(',');
            arrivalmails = arrivalmails.split('\n').join(',');
            arrivalmails = arrivalmails.split(',,').join(',');
            arrivalmails = removeLastComma(arrivalmails);
            //replace(/ /g,',')
            
            console.log("arrivalmails+++++" + arrivalmails)
        var emailArray = arrivalmails.split(",");
            
            console.log("emailArray++++" + emailArray)
         if(emailArray[emailArray.length-1] == "" )
             {
             logger.logError("Financial Email Ids not ended properly .")
             }
         else
             {
             var a = true;
             for(var i = 0; i < emailArray.length; i++){
                 var check= emailArray[i];
                 if (a) {
                     a = checkEmail(check);
                 }
             }
             return a;
             
             }  
         }
    }
    var invoiceToemails;
    $scope.checkinvoiceToEmails = function()
    {
        var emails = document.getElementById("invoiceEmailId").value;
        if(emails.split(" ").join("").length == 0)
            return true;
        else
         {
            invoiceToemails = emails.split(' ').join('');
            invoiceToemails = invoiceToemails.split(':').join(',');
            invoiceToemails = invoiceToemails.split(' ').join(',');
            invoiceToemails = invoiceToemails.split('\n').join(',');
            invoiceToemails = invoiceToemails.split(';').join(',');
            invoiceToemails = invoiceToemails.split(',,').join(',');
            invoiceToemails = removeLastComma(invoiceToemails);
            //replace(/ /g,',')
            
            console.log("invoiceToemails+++++" + invoiceToemails)
        var emailArray = invoiceToemails.split(",");
            
            console.log("emailArray++++" + emailArray)
         if(emailArray[emailArray.length-1] == "" )
             {
             logger.logError("Invoice Email Ids not ended properly .")
             }
         else
             {
             var a = true;
             for(var i = 0; i < emailArray.length; i++){
                 var check= emailArray[i];
                 if (a) {
                     a = checkEmail(check);
                 }
             }
             return a;
             
             }  
         }
    }
    function checkEmail(email) {
        debugger
        var regExp =  /^[-_a-zA-Z0-9,]+(\.[-_a-zA-Z0-9]+)*@[a-zA-Z0-9-]+(\.[a-zA-Z0-9-]+)*(\.[a-zA-Z]{2,})$/;
        
        var test = regExp.test(email);
        if(test)
            return true;
        else
            {
            logger.logError("Please correct the email " + email );
            return false;
            }
    } 
    
    $scope.save = function(CustomerMasterData,CustomerMasterForm) {
        
        
        console.log("entered data");
        console.log( $scope.CustomerMasterData.customerVoyageList);
      //  console.log( $scope.CustomerMasterData.customerCategoryList);
     $scope.CustomerMasterForm = CustomerMasterForm;
    
         
    if (new validationService().checkFormValidity($scope.CustomerMasterForm)) {

        var b = $scope.checkEmails();
        var c = $scope.checkbookingEmails(); 
        var d = $scope.checkpricingEmails(); 
        var e = $scope.checkoperationEmails();   
        var f = $scope.checkfinanceEmails();   
        var g = $scope.checkinvoiceToEmails(); 
        var a = $scope.checkarrivalmails(); 
        
         $scope.childList = $scope.CustomerMasterData.customerVoyageList 
        $scope.childListcomp = $scope.CustomerMasterData.customerVoyageList 
        var tempAry = [];
        var tempObj = {};
        if($scope.childList != undefined)
        for(  i=0;i< $scope.childList.length; i++)
            {
            var count = 0;
            for( j=0;j< $scope.childListcomp.length; j++)
                {   if(i!=j){
                    if(($scope.childList[i].polCode == $scope.childListcomp[j].polCode) 
                            && ($scope.childList[i].podCode == $scope.childListcomp[j].podCode) 
                            && ($scope.childList[i].payerCode == $scope.childListcomp[j].payerCode))
                               {
                              count++;
                              console.log($scope.childList[i].polCode +'=='+ $scope.childListcomp[j].polCode);
                              console.log($scope.childList[i].podCode +'=='+ $scope.childListcomp[j].podCode);
                              console.log($scope.childList[i].payerCode +'=='+ $scope.childListcomp[j].payerCode);
                              var message = (i+1) + "and " +(j+1)+" Line's has repeation of pol,pod and payer combination.<br>";
                              logger.logError(message);
                              return false;
                               }
                }}
                
            }
        console.log(tempAry)
        if(tempAry.length > 0){
            var message = "The POL-POD-PAYER combinations are repeated.<br>";
  /*          for(var index in tempAry){
                message += tempAry[index].polCode+'-'+tempAry[index].podCode+'-'+tempAry[index].payerCode+'<br>';
               
            }*/
            logger.logError(message);
        
        }
        else
            {
             var name = $scope.CustomerMasterData.customerShortName
        var sname = $scope.CustomerMasterData.customerName
        var nam =    name.toUpperCase();
        var snam =   sname.toUpperCase();
        $scope.CustomerMasterData.customerShortName = nam;
        $scope.CustomerMasterData.customerName = snam;
       // $scope.oldCategory = $scope.CustomerMasterData.customer_category;
        /*
         * changes regarding Amend Customer Code and Changes to Customer Module 
         *   Do not allow Company Type “MLO” to be selected if Customer Category is “A” or “C”. MLO can only be CAT B
         * */
        var re = /^[a-zA-Z]+$/;
        if($scope.CustomerMasterData.customer_category.indexOf('CAT_B')==-1 && $scope.CustomerMasterData.companyTypeGrp=='MLO')
            {
            logger.logError("Company Type MLO not allow for Category "+$scope.CustomerMasterData.customer_category);
            }
        else if(($scope.checkundefined($scope.CustomerMasterData.customerShortName.trim().match(re)) || $scope.CustomerMasterData.customerShortName.trim().match(re).length==0) && $scope.isEdit ==false){
            logger.logError("Please enter alphabetical characters in customer short name");
        } 
        else{
            if (b && c && d && e && f && g) {
   $http.post('app/customer/saveCustomer',  $scope.CustomerMasterData).success(function(result) {
          if(result.success){
        	  
                if(!$scope.CustomerMasterData.edit){
                     $scope.CustomerMasterData.customerCode = result.customerCode;
                     if ($scope.files.length > 0) {
                         
                         angular.forEach($scope.files, function(files, index) {
                             var frmData = new FormData();
                             frmData.append("file", files);
                             frmData.append("customercode", result.customerCode);
                             $.ajax({
                                 type : "POST",
                                 url : "app/customer/saveuploadfile",
                                 data : frmData,
                                 contentType : false,
                                 processData : false,
                                 success : function(result) {
                                     logger.logSuccess("File Uploaded Sucessfully!");
                                    // $location.path("/invoice/purchaseinvoice/PurchaseInvoiceList");
                                 }
                             });
                         });

                     }
                    logger.logSuccess("Customer added successfully");
                    $scope.tabs[1].active = true;
                    
                }else{
                    $scope.CustomerMasterForm = CustomerMasterForm;
                    if (new validationService().checkFormValidity($scope.CustomerMasterForm)) {
                        $scope.childList = $scope.CustomerMasterData.customerVoyageList 
                        $scope.childListcomp = $scope.CustomerMasterData.customerVoyageList 
                        
                        
                        
                        var tempAry = [];
                        var tempObj = {};
                        if($scope.childList != undefined)
                        for(  i=0;i< $scope.childList.length; i++)
                            {
                            var count = 0;
                            for( j=0;j< $scope.childListcomp.length; j++)
                                {   if(i!=j){
                                    if(($scope.childList[i].polCode == $scope.childListcomp[j].polCode) 
                                            && ($scope.childList[i].podCode == $scope.childListcomp[j].podCode) 
                                            && ($scope.childList[i].payerCode == $scope.childListcomp[j].payerCode))
                                               {
                                              count++;
                                              console.log($scope.childList[i].polCode +'=='+ $scope.childListcomp[j].polCode);
                                              console.log($scope.childList[i].podCode +'=='+ $scope.childListcomp[j].podCode);
                                              console.log($scope.childList[i].payerCode +'=='+ $scope.childListcomp[j].payerCode);
                                              var message = (i+1) + "and " +(j+1)+" Line's has repeation of pol,pod and payer combination.<br>";
                                              logger.logError(message);
                                              return false;
                                               }
                                }}
                                
                            }
     
                        if(tempAry.length > 0){
                            debugger;
                            var message = "The POL-POD-PAYER combinations are repeated.<br>";
                            for(var index in tempAry){
                                message += tempAry[index].polCode+'-'+tempAry[index].podCode+'-'+tempAry[index].payerCode+'<br>';
                               
                            }
                      
                    
                    }
                }
                $scope.tabs[1].active = true;
                angular.forEach($scope.files, function(files, index) {
                    var frmData = new FormData();
                    frmData.append("file", files);
                    frmData.append("customercode", result.customerCode);
                    $.ajax({
                        type : "POST",
                        url : "app/customer/saveuploadfile",
                        data : frmData,
                        contentType : false,
                        processData : false,
                        success : function(result) {
                            logger.logSuccess("File Uploaded Sucessfully!");
                           // $location.path("/invoice/purchaseinvoice/PurchaseInvoiceList");
                        }
                    });
                });
                logger.logSuccess("Customer updated successfully");
             //  $location.path("/controlscreen/customer");
            }
                if ($scope.CustomerMasterData.savepayer === 'Y') {
                	$scope.PayerDuplicate($scope.CustomerMasterData,$scope.CustomerMasterForm);
                }
          }else{
              logger.logError(result.message);
                logger.logError("Customer not added");
                return false;
            }
     

        });
            }    
            }
            }
    } else {
         toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.CustomerMasterForm.$validationSummary), 555000, 'trustedHtml');
     }
           
    };
    $scope.Duplicate = function(CustomerMasterData,CustomerMasterForm) {
        $http.post('app/customer/checkCustomerExist',CustomerMasterData).success(function(result) {
            if(result.success){
                debugger;
                if(result.isExists  && result.customerNameExists ){
                    logger.logError("Customer Name And Customer Short Name Already Exist");
                }
                else if(result.isExists){
                    logger.logError("Customer Short Name Already Exist");
                }
                else if(result.customerNameExists){
                    logger.logError("Customer Name Already Exist");
                    }
                else{
                    /*sharedProperties.clearObject();
                    $validationProvider.validate(CustomerMasterForm).success($scope.success).error($scope.error);*/
                    $scope.save($scope.CustomerMasterData,CustomerMasterForm);
                }
            }else{
                return false;
            }
        }).error(function(response){
            return false;
        });
    };
    
    $scope.CustomerMasterEditData = {
        conIdEdit : false,
        isEdit : false
    };
    /**
     * Edit Functionality *********************************************
     */
    $scope.reasonFieldforAddress = false;
    $scope.$watch('CustomerMasterData.address', function(newValue, oldValue) {
        if (newValue != null && newValue != undefined && newValue != '') {
            if (newValue != oldValue && oldValue != '' && oldValue != null && oldValue != undefined) {
                if ($scope.CustomerMasterData.addressDuplicate != newValue) {
                    $scope.reasonFieldforAddress = true;     
                } else {
                    $scope.reasonFieldforAddress = false;                      
                }           
            } else {
                $scope.reasonFieldforAddress = false;                   
            }
        }
    })
    $scope.reasonFieldforActive = false;
    $scope.$watch('CustomerMasterData.active', function(newValue, oldValue) {
        if (newValue != null && newValue != undefined && newValue != '') {
            if (newValue == 'N' && oldValue != '' && oldValue != null && oldValue != undefined) {
                    $scope.reasonFieldforActive = true;  
            } else {
                $scope.reasonFieldforActive = false;                     
            }      
        }
    })
    
    $scope.checkCategory = false;
    $scope.$watch('CustomerMasterData.customer_category', function(newValue, oldValue) {
        if (newValue != null && newValue != undefined && newValue != '') {
            if (newValue != oldValue && oldValue != '' && oldValue != null && oldValue != undefined) {
                if($scope.CustomerMasterData.oldCategory == newValue){
                    $scope.checkCategory = false;
                    $scope.CustomerMasterData.checkCategory = false;
                    $scope.CustomerMasterData.fromDate = '';
                }else{
                    $scope.checkCategory = true;
                    $scope.CustomerMasterData.checkCategory = true;
                }
                   
            } else {
                $scope.checkCategory = false;                     
            }      
        }
    })
    
    $scope.checkFlag = false;
     $scope.reasonField = false;
    var customerCode = $location.search().customerCode;
    var leadId = $location.search().leadId;
        if(customerCode!=undefined && !customerCode.startsWith('CP')){
            $scope.reasonField = true; 
            $scope.checkFlag = true;
            $scope.editdata = true;           
            //var editUrl = 'app/customer/editCustomer';
            var editUrl = 'app/customer/viewCustomer';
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
                
                
                
                
                if(data.active == 'N'){
                    
                    
                    $location.url('/controlscreen/customer/addactive?customerCodeactive='+customerCode);
                   
                   
                    
                }else{
                    $scope.CustomerMasterData = data;
                    $scope.CustomerMasterData.fileList=data.fileList;
                    $scope.CustomerMasterData.fileListCCA=data.fileListCCA;
                    $scope.CustomerMasterData.oldCategory = $scope.CustomerMasterData.customer_category;
                    $scope.CustomerMasterData.addressDuplicate = data.address;
                    $scope.rowCollection = $scope.CustomerMasterData.customerVoyageList;
                    $scope.rowCollectionFollowup = data.customerMasterCommDetails;
//                    $scope.customerCategory.customerCategoryList[0].row = data.lCustomerCategory;
                    
                    if($scope.rowCollectionFollowup!=undefined && $scope.rowCollectionFollowup.length!=undefined && $scope.rowCollectionFollowup.length > 0){
                        $scope.isShow = true;
                    }
                }
                
                
              
            });
            $scope.CustomerMasterEditData.isEdit = true;
            $scope.CustomerMasterEditData.conIdEdit = true;
            
            $scope.isEdit= true;
        }
        else if(customerCode!=undefined && customerCode.startsWith('CP')){
            $scope.reasonField = true;   
            $scope.editdata = true;      
            //var editUrl = 'app/customer/editCustomer';
            var editUrl = 'app/customer/viewCustomer';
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
                
                    $scope.CustomerMasterData = data;
              
            });
            $scope.CustomerMasterEditData.isEdit = true;
            $scope.CustomerMasterEditData.conIdEdit = true;
            
            $scope.isEdit= true;
        }
        else if(leadId != undefined){
            var editUrl = 'app/lead/viewLeadCustomer';
            $http({
                url : editUrl,
                params : {
                    "leadId" : leadId
                },
                method : "GET",
                datatype : 'JSON',
                'Accept' : 'application/json',
                headers : {
                    'Content-Type' : 'application/json'
                }

            }).success(function(data) { 
                $scope.CustomerMasterData = data;
                if ($scope.CustomerMasterData.paymentCenter == null) {
                    $scope.CustomerMasterData.paymentCenter= "";
                }
                if ($scope.CustomerMasterData.typeofCustomer == null) {
                    $scope.CustomerMasterData.typeofCustomer= "";
                }
                if ($scope.CustomerMasterData.controllingAgent == null) {
                    $scope.CustomerMasterData.controllingAgent= "";
                }
                if ($scope.CustomerMasterData.customer_category == null) {
                    $scope.CustomerMasterData.customer_category= "";
                }
                if ($scope.CustomerMasterData.currency == null) {
                    $scope.CustomerMasterData.currency= "";
                }
                if ($scope.CustomerMasterData.active == null) {
                    $scope.CustomerMasterData.active = "Y";
                }
                if ($scope.CustomerMasterData.slotOperator == null) {
                    $scope.CustomerMasterData.slotOperator ="N";
                }
                
                if ($scope.CustomerMasterData.subSlot == null) {
                    $scope.CustomerMasterData.subSlot ="N";
                }
                if ($scope.CustomerMasterData.blRelated == null) {
                    $scope.CustomerMasterData.blRelated="N";
                }
                if ($scope.CustomerMasterData.attachFileGroup == null) {
                    $scope.CustomerMasterData.attachFileGroup = "P";
                }
                if ($scope.CustomerMasterData.isVesselGrp == null) {
                    $scope.CustomerMasterData.isVesselGrp = "N";
                }
                if ($scope.CustomerMasterData.creditCustType == null) {
                    $scope.CustomerMasterData.creditCustType = "N";
                }
                if ($scope.CustomerMasterData.typeOfCustGrp == null) {
                    $scope.CustomerMasterData.typeOfCustGrp = "P";
                }
                if ($scope.CustomerMasterData.companyTypeGrp == null) {
                    $scope.CustomerMasterData.companyTypeGrp = "MLO";
                }
                $scope.rowCollection = $scope.CustomerMasterData.customerVoyageList;
//                $scope.customerCategory.customerCategoryList[0].row = data.lCustomerCategory;
                $scope.CustomerMasterData.leadStatus = true;
            });
            //$scope.CustomerMasterEditData.isEdit = true;
            //$scope.CustomerMasterEditData.conIdEdit = true;
        }
        else{
                $scope.CustomerMasterEditData.isEdit = false;
                $scope.CustomerMasterEditData.conIdEdit = false;
        }        
        
        
        var customerCodeactive = $location.search().customerCodeactive;
        var leadId = $location.search().leadId;
            if(customerCodeactive!=undefined){
                //var editUrl = 'app/customer/editCustomer';
                var editUrl = 'app/customer/viewCustomer';
                $http({
                    url : editUrl,
                    params : {
                        "customerCode" : customerCodeactive
                    },
                    method : "GET",
                    datatype : 'JSON',
                    'Accept' : 'application/json',
                    headers : {
                        'Content-Type' : 'application/json'
                    }

                }).success(function(data) {
                    
                    
                        
                        
                        
                        
                        $scope.CustomerMasterData = data;
                        $scope.CustomerMasterData.oldCategory = $scope.CustomerMasterData.customer_category;
                        $scope.CustomerMasterData.addressDuplicate = data.address;
                        $scope.rowCollection = $scope.CustomerMasterData.customerVoyageList;
                        $scope.rowCollectionFollowup = data.customerMasterCommDetails;
//                        $scope.customerCategory.customerCategoryList[0].row = data.lCustomerCategory;
                       
                        if($scope.rowCollectionFollowup!=undefined && $scope.rowCollectionFollowup.length!=undefined && $scope.rowCollectionFollowup.length > 0){
                            $scope.isShow = true;
                        }
                    
                    
                  
                });
                $scope.CustomerMasterEditData.isEdit = true;
                $scope.CustomerMasterEditData.conIdEdit = true;
            }
            else if(leadId != undefined){
                var editUrl = 'app/lead/viewLeadCustomer';
                $http({
                    url : editUrl,
                    params : {
                        "leadId" : leadId
                    },
                    method : "GET",
                    datatype : 'JSON',
                    'Accept' : 'application/json',
                    headers : {
                        'Content-Type' : 'application/json'
                    }

                }).success(function(data) { 
                    $scope.CustomerMasterData = data;
                    if ($scope.CustomerMasterData.paymentCenter == null) {
                        $scope.CustomerMasterData.paymentCenter= "";
                    }
                    if ($scope.CustomerMasterData.typeofCustomer == null) {
                        $scope.CustomerMasterData.typeofCustomer= "";
                    }
                    if ($scope.CustomerMasterData.controllingAgent == null) {
                        $scope.CustomerMasterData.controllingAgent= "";
                    }
                    if ($scope.CustomerMasterData.customer_category == null) {
                        $scope.CustomerMasterData.customer_category= "";
                    }
                    if ($scope.CustomerMasterData.currency == null) {
                        $scope.CustomerMasterData.currency= "";
                    }
                    if ($scope.CustomerMasterData.active == null) {
                        $scope.CustomerMasterData.active = "Y";
                    }
                    if ($scope.CustomerMasterData.slotOperator == null) {
                        $scope.CustomerMasterData.slotOperator ="N";
                    }
                    
                    if ($scope.CustomerMasterData.subSlot == null) {
                        $scope.CustomerMasterData.subSlot ="N";
                    }
                    if ($scope.CustomerMasterData.blRelated == null) {
                        $scope.CustomerMasterData.blRelated="N";
                    }
                    if ($scope.CustomerMasterData.attachFileGroup == null) {
                        $scope.CustomerMasterData.attachFileGroup = "P";
                    }
                    if ($scope.CustomerMasterData.isVesselGrp == null) {
                        $scope.CustomerMasterData.isVesselGrp = "N";
                    }
                    if ($scope.CustomerMasterData.creditCustType == null) {
                        $scope.CustomerMasterData.creditCustType = "N";
                    }
                    if ($scope.CustomerMasterData.typeOfCustGrp == null) {
                        $scope.CustomerMasterData.typeOfCustGrp = "P";
                    }
                    if ($scope.CustomerMasterData.companyTypeGrp == null) {
                        $scope.CustomerMasterData.companyTypeGrp = "MLO";
                    }
                    $scope.rowCollection = $scope.CustomerMasterData.customerVoyageList;
//                    $scope.rowCollectionCategory = $scope.CustomerMasterData.customerCategoryList;
                    $scope.CustomerMasterData.leadStatus = true;
                });
                //$scope.CustomerMasterEditData.isEdit = true;
                //$scope.CustomerMasterEditData.conIdEdit = true;
            }
            else{
                    $scope.CustomerMasterEditData.isEdit = false;
                    $scope.CustomerMasterEditData.conIdEdit = false;
            }
        
        
        
        
        
        
        
        
        
        
        
        
        
        if(customerCode!=undefined){
                var url = 'app/customer/checkRights';
                $http.get(url).success(function(data) {
                    if (data) {
                        $scope.disabled= true;
                    }else{
                        $scope.disabled= false;
                    }
                }).error(function(data) {
                    $scope.customerTypeHeadList = [];
                });
                
        }
        
    $scope.checkPOLPODDup = function(customerVoyage) {

        for (var i = 0; i < $scope.rowCollection.length; i++) {
            for (var j = 0; j < $scope.rowCollection.length; j++) {
                console.log($scope.rowCollection[i]);
                if (i != j) {
                    if ( $scope.rowCollection[i].polCode != "" && $scope.rowCollection[i].podCode != ""&&$scope.rowCollection[i].polCode == $scope.rowCollection[j].polCode && $scope.rowCollection[i].podCode == $scope.rowCollection[j].podCode) {
                        logger.logError("Duplicates Of POL and POD not allowed");
                        $scope.rowCollection[j].podCode = "";
                        return false;
                    }
                } else {
                    if ( $scope.rowCollection[i].polCode != "" && $scope.rowCollection[i].podCode != ""&&$scope.rowCollection[i].polCode == $scope.rowCollection[i].podCode) {
                        logger.logError("Same Of POL and POD not allowed");
                        $scope.rowCollection[i].podCode = "";
                        return false;
                    }
                }

            }
        }
    };

    $scope.deleteAll = function(displayedCollection) {
        
        debugger
        console.log(displayedCollection)
       for (var i = 0; i < displayedCollection.length; i++) {
         if (displayedCollection[i].checked && displayedCollection.length >= 1) {
               displayedCollection.splice(i, 1);
                $scope.rowCollection.splice(i, 1);
                i = i - 1;
            }
            if (displayedCollection.length == 1 && displayedCollection[0].checked) {
            //  logger.logError("Atleast one POL and POD required");
                return false;
            }
        }
    };

    $scope.cancel = function() {
        $state.go('app.finance.controlscreen.customer');
    };
    
    $scope.cancelCustomDetail = function(){
        if($scope.rowCollectionFollowup.length > 0)
        {  
            //$scope.isLead = false; 
            $scope.isShow = true;
            }
        else
            $state.go('app.finance.controlscreen.customer');
        
    }
    
    /*$scope.cancelCategoryDetail = function(){
        if($scope.rowCollectionCategory.length > 0)
        {  
            //$scope.isLead = false; 
            $scope.isShowCategory = true;
            }
        else
            $state.go('app.finance.controlscreen.customer');
        
    }*/
    
    $scope.submitDetail = function(CommDetails){
        
        CommDetails.customId = $scope.CustomerMasterData.customerCode ;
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
        if($scope.CustomerMasterData.customerCode !='' && $scope.CustomerMasterData.customerCode !=undefined)
        {  
        if(!$scope.isCustomFollowEdit && CommDetails.meetCallDate != "" && CommDetails.referral != null && CommDetails.referral.length>0){
            console.log(CommDetails);
            debugger
            $http.post('app/customer/saveCustomerDetail', CommDetails).success(function(result) {
              
                if(result.success){
                    $scope.rowCollectionFollowup = result.customerMasterCommDetails;
                    $scope.isShow = true; 
                    $scope.tabs[2].active = true;
                    logger.logSuccess("Customer Communication added successfully");
                }else{
                    $scope.isShow = true; 
                    logger.logError("Customer not added");
                    return false;
                }
            }); 
        }
        else if (CommDetails.meetCallDate != "" && CommDetails.referral != null && CommDetails.referral.length>0){
            $http.post('app/customer/updateCustomerDetail', CommDetails).success(function(result) {
                console.log(result);
                if(result.success){
                    $scope.rowCollectionFollowup = result.customerMasterCommDetails;
                    $scope.isShow = true; 
                    logger.logSuccess("Customer Communication updated successfully");
                    
                }else{
                    $scope.isShow = true; 
                    logger.logError("Customer not updated");
                    return false;
                }
            });
            $scope.isCustomFollowEdit = false;
        }
        else if(CommDetails.meetCallDate.length == 0){
            logger.logError("Please Select The Meeting Call Date.");
          }  
        else{
             if(CommDetails.meetCallDate.length > 0){logger.logError("Please Assign a Referal Name.")}
             else{logger.logError("Please Select The Meeting Call Date and Assign a Refferal Name.")}
        }  
        //$scope.isShow = true;
        if($scope.status == '')
        {
        $scope.status = 0;
        }
       } 
        else{
            logger.logError("Please Fill Customer the Details First.");
        }
        
    }
    $scope.editFollowRow = function(objLeadItem,index){
        $scope.isCustomFollowEdit = true;
        angular.copy(objLeadItem,$scope.customComm);
        $scope.isShow = false; 
    }
    $scope.deleteFollow = function(customId,index){
        var url='app/customer/deleteCustomerComm?customCommId='+index+'&customId='+customId;
        $http.get(url).success(function(data){
            if(data.success){
                logger.logSuccess("Customer Communication deleted successfully");
                $scope.rowCollectionFollowup = data.customerMasterCommDetails;
                if(!$scope.rowCollectionFollowup.length > 0)
                    $scope.addFollowUpRow(); 
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logSuccess("Error in Delete!");
        });
    }
   
   
    $scope.algorithmView = function(){
        ngDialog.close();
        ngDialog.open({
            template : 'algorithmModal',
            scope : $scope,
            controller : $controller('algorithmModalCtrl', {
                $scope : $scope
            })
        });
    }
    
    
    /**
     * Save customer as Payer Functionality *********************************************
     */
    
    $scope.PayerDuplicate = function(CustomerMasterData,customerMasterForm) {
//      debugger;
    	
      $http.post('app/payer/checkCustomerExist', CustomerMasterData).success(function(result) {
//          debugger;
          if (result.success === true) {
              if (result.isExists && result.customerNameExists) {
                  logger.logError("Payer Name And Customer Short Name Already Exist");
              }
              else if (result.customerNameExists) {
                  logger.logError("Payer Name Already Exist");
              }
              else if (result.isExists) {
                  logger.logError("Payer Short Name Already Exist");
              } 
              else {
              	if (new validationService().checkFormValidity(customerMasterForm)) {
                      var b = $scope.checkEmails();
                      var c = $scope.checkbookingEmails(); 
                      var d = $scope.checkpricingEmails(); 
                      var e = $scope.checkoperationEmails();   
                      var f = $scope.checkfinanceEmails(); 
                       
                       if(b && c && d && e && f){ 
//                       console.log("send data")
//                       console.log(CustomerMasterData)
                       
                    /*   if(!$scope.checkundefined(CustomerMasterData.typeOfCustGrp) && CustomerMasterData.typeOfCustGrp!='P'  && ($scope.checkundefined(CustomerMasterData.crLimit) || CustomerMasterData.crLimit==0)){
                           logger.logError("Please enter the Cr-Limit(USD)");
                       }
                       else{*/
                     
                       
                       if (!$rootScope.isEdit) {
                           $scope.Payersave(customerMasterForm, CustomerMasterData);
                       } else {
                           $scope.update(customerMasterForm, CustomerMasterData);
                       }
                       
                       
                      /* }*/
                       }
                   } else {
                       toaster.pop(
                           'error',
                           "Please fill the required fields",
                           logger.getErrorHtmlNew(customerMasterForm.$validationSummary),
                           555000,
                           'trustedHtml'
                       );
                   }
              }
          } else {
              return false;
          }
      }).error(function(response) {
          return false;
      });
  };
  
  
  $scope.Payersave = function(customerMasterForm, CustomerMasterData) {
      
      $scope.CustomerMasterData.email = Temails;
      $scope.CustomerMasterData.bookingCntctPrsnEmail = bookingemails;
      $scope.CustomerMasterData.pricingCntctPrsnEmail = pricingemails;
      $scope.CustomerMasterData.operationsCntctPrsnEmail = operationemails;
      $scope.CustomerMasterData.financeCntctPrsnEmail = financeemails;
      
      var res = $scope.CustomerMasterData.customerShortName
      var short = res.toUpperCase();
      var name = $scope.CustomerMasterData.customerName
      var sname = name.toUpperCase();
      $scope.CustomerMasterData.customerShortName = short;
      $scope.CustomerMasterData.customerName = sname;
//      alert("hi");
      $http.post('app/payer/saveCustomer', $scope.CustomerMasterData).success(function(result) {

//          console.log("result");
//          console.log(result);
          if (result.success) {
              if (!$scope.CustomerMasterData.edit) {
                  $scope.CustomerMasterData.customerCode = result.customerCode;
                  angular.forEach($scope.files, function(files, index) {
                      var frmData = new FormData();
                      frmData.append("file", files);
                      frmData.append("customercode", result.customerCode);
                      $.ajax({
                          type : "POST",
                          url : "app/payer/saveuploadfile",
                          data : frmData,
                          contentType : false,
                          processData : false,
                          success : function(result) {
                              logger.logSuccess("File Uploaded Sucessfully!");
                             // $location.path("/invoice/purchaseinvoice/PurchaseInvoiceList");
                          }
                      });
                  });
                  logger.logSuccess("Payer added successfully");

              } else {
                  
                  angular.forEach($scope.files, function(files, index) {
                      var frmData = new FormData();
                      frmData.append("file", files);
                      frmData.append("customercode", result.customerCode);
                      $.ajax({
                          type : "POST",
                          url : "app/payer/saveuploadfile",
                          data : frmData,
                          contentType : false,
                          processData : false,
                          success : function(result) {
                              logger.logSuccess("File Uploaded Sucessfully!");
                             // $location.path("/invoice/purchaseinvoice/PurchaseInvoiceList");
                          }
                      });
                  });
                  logger.logSuccess("Payer updated successfully");
              }
              
          } else {

              logger.logError("Payer not saved.");
              return false;
          }
      });

  };
  
  
  
  
  
  
  
  
  
    
 });

app.controller('algorithmModalCtrl', function($scope, $http, ngDialog, logger, $location) {

    $scope.closeHelpDialog = function() {
        ngDialog.close();
    };
});
/**
 * typeahead suggest ***********************
 */
'use strict';
app.filter('concatCustomerName', function() {
    return function(input, viewValue) {       
        if (input && input.length) {            
            var obj = {};
            obj.customerName = viewValue;
            if (input.indexOf(viewValue) === -1) {
                input.unshift(obj);                
            }
            return input;
        } else {
            return [];
        }
    };
});
app.filter('concatCustomerShortName', function(){
    return function(input, viewValue) {       
        if (input && input.length) {            
            var obj = {};
            obj.id = viewValue;
            if (input.indexOf(viewValue) === -1) {
                input.unshift(obj);                
            }
            return input;
        } else {
            return [];
        }
    };
});
app.filter('concatAssignedTo',function(){
    return function(input, viewValue) {       
        if (input && input.length) {            
            var obj = {};
            obj.text = viewValue;
            if (input.indexOf(viewValue) === -1) {
                input.unshift(obj);                
            }
            return input;
        } else {
            return [];
        }
    };
});



app.controller('custCatHistoryCtrl', function($stateParams , $scope , $rootScope, $http, $location,logger, utilsService, $state, $window,ngDialog) {
    
    $scope.rowCollectionCatHistory = [];
        $scope.cancelPopup = function() {
            ngDialog.close();    
        };
        $scope.rowCollectionCatHistory = $scope.objDtl;
        
      
});
