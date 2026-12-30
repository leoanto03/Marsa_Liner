'use strict';
app.controller('PayerMasterAddCtrl', function($scope, toaster, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, validationService, $controller, ngDialog, $filter,$timeout) {

    /*
     * $scope.$validationOptions = { isolatedScope : $scope };
     */
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.isEdit = false;

    $scope.isShow = '';
    $scope.payerTypeHeadList = [];
    $scope.portList = [];
    $scope.payerList = [];
    $scope.rowCollection = [];
    $scope.countryList = [];
    $scope.currencyList = [];
    $scope.ConnectedCustomerData = [];
    $scope.paymentCenterList = [];
    $scope.cityList = [];
    $scope.customerShortNameList = [];
    $scope.employeeList = [];
    $scope.rowCollectionFollowup = [];
    $scope.referralList = [];
    $scope.locationList = [];
    $scope.editdata = false;
    $scope.typeofCustomerList = [ {
        id : 'MLO',
        text : 'MLO'
    }, {
        id : 'PAYER',
        text : 'PAYER'
    } ];
    $scope.customerCategoryList = [ {
        id : 'CAT_A',
        text : 'CAT A'
    }, {
        id : 'CAT_B_NVOCC',
        text : 'CAT B NVOCC'
    }, {
        id : 'CAT_B_MLO',
        text : 'CAT B MLO'
    }, {
        id : 'CAT_C_SPL',
        text : 'CAT C SPL'
    }, {
        id : 'CAT_C',
        text : 'CAT C'
    } ];
    $scope.categoryWiseList = [ {
        id : 'NV1',
        text : 'NV-1'
    }, {
        id : 'NV2',
        text : 'NV-2'
    }, {
        id : 'NV3',
        text : 'NV-3'
    }, {
        id : 'NV4',
        text : 'NV-4'
    }, {
        id : 'NV5',
        text : 'NV-5'
    }, {
        id : 'MLO',
        text : 'MLO'
    }, {
        id : 'JVP',
        text : 'JVP'
    }, {
        id : 'AGENT',
        text : 'AGENT'
    } ];
    $scope.controllingAgentList = [ {
        id : 'IND',
        text : 'IND AGENT'
    }, {
        id : 'PAK',
        text : 'PAK AGENT'
    }, {
        id : 'KWT',
        text : 'KWT AGENT'
    }, {
        id : 'DMM',
        text : 'DMM AGENT'
    }, {
        id : 'CMB',
        text : 'CMB AGENT'
    }, {
        id : 'BAH',
        text : 'BAH AGENT'
    }, {
        id : 'QTR',
        text : 'QTR AGENT'
    }, {
        id : 'PKL',
        text : 'PKL AGENT'
    }, {
        id : 'SIN',
        text : 'SIN AGENT'
    }, {
        id : 'MCT',
        text : 'MCT AGENT'
    }, {
        id : 'BAB',
        text : 'BAB AGENT'
    }, {
        id : 'MUN',
        text : 'MUN AGENT'
    }, {
        id : 'DXB',
        text : 'DXB AGENT'
    } ]

    $scope.isCustomFollowEdit = false;
    var date = new Date();
    // var dateString = date.getDate() + "/" + date.getMonth() + "/" +
    // date.getFullYear() + " " + date.getHours() + ":" + date.getMinutes();

    // console.log(dateString);
    
    $scope.userId = '';
    $http.post('app/dashboard/getUserObj').success(function(datas) {
        $scope.userId = datas.userId;
    }).error(function(datas) {
    });
  

    $scope.CustomerMasterData = {
        customerName : '',
        address : '',
        area : '',
        countryName : '',
        location : '',
        faxNo : '',
        email : '',
        salesPerson : '',
        salesPersonName : '',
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
        slotOperator : "N",
        emailBooking : '',
        emailPricing : '',
        emailOperations : '',
        emailFinance : '',
        blRelated : "Y",
        city : '',
        attachFileGroup : "PDF",
        isVesselGrp : "N",
        customerShortName : '',
        address1 : '',
        typeofCustomer : '',
        telOfficeNum : '',
        telexNum : '',
        crLimit : '',
        exchangeRate : '',
        bookingCntctPrsnEmail : '',
        pricingCntctPrsnEmail : '',
        operationsCntctPrsnEmail : '',
        financeCntctPrsnEmail : '',
        faxNum : '',
        vatNo : '',
        customer_category : '',
        creditCustType : "N",
        typeOfCustGrp : "P",
        depositAmt : '',
        companyTypeGrp : '',
      //  companyTypeGrp : "MLO",
        categoryWise : '',
        controllingAgent : '',
        customerVoyageList : [],
        customerCode : '',
        leadStatus : false,
        leadId : '',
        edit : false,
        relatedParty:'N',
        remarks:'',
        files:[],
        fileList:[],
        legalapprove:'N'
    };
    $scope.tabs = [ {
        title : "Payer Details",
        active : true
    } ];

    var manager = {
        id : "Manager",
        text : "Manager"
    };
    var media = {
        id : "Media",
        text : "Media"
    };
    $scope.getListOfDropdowns = function() {
        $http.get('app/payer/getListOfDropdowns').success(function(data) {
            if (data.success == true) {
                $scope.customerShortNameList = data.customerNames;
                $scope.countryList = data.countryList;
                $scope.locationList = data.locationList;
//                console.log("country")
//                console.log($scope.countryList)
                $scope.currencyList = data.currencyList;
                $scope.paymentCenterList = data.paymentCenterList;
                //console.log("DUBAI==>>" + $filter('filter')(data.paymentCenterList, { text:  'DUBAI'})[0]);
              /*  $scope.paymentCenterListFilter = [];
                angular.forEach(data.paymentCenterList, function(paymentCenter){console.log(paymentCenter.text);
                    if(paymentCenter.text == "DUBAI" || paymentCenter.text == "SINGAPORE" || paymentCenter.text == "INDIA" || paymentCenter.text == "MALAYSIA" || paymentCenter.text == "SRILANKA" || paymentCenter.text == "OTHERS"){
                        $scope.paymentCenterListFilter.push(paymentCenter);console.log("added");
                    }                        
                });
                $scope.paymentCenterList = $scope.paymentCenterListFilter;*/
                
                if (!$rootScope.isEdit) {
                    $scope.paymentCenterListFilter = [];
                    angular.forEach(data.paymentCenterList, function(paymentCenter){
//                        console.log(paymentCenter.text);
                        if(paymentCenter.text == "DUBAI" || paymentCenter.text == "SINGAPORE" || paymentCenter.text == "INDIA" || paymentCenter.text == "MALAYSIA" || paymentCenter.text == "SRILANKA" || paymentCenter.text == "SERVICE HUB" || paymentCenter.text == "INDONESIA"){
                            $scope.paymentCenterListFilter.push(paymentCenter);
//                            console.log("added");
                        }                        
                    });
                    $scope.paymentCenterList = $scope.paymentCenterListFilter;
                }
                
                $scope.portList = data.portList;
                $scope.payerList = data.payerList;
                // $scope.employeeList = data.employeeList;
//                console.log("emp list")
//                console.log(data)
            }
        });

        $http.get('app/commonUtility/getEmployeeList').success(function(datas) {
            $scope.employeeList = datas;
//            console.log("emplist")
//            console.log($scope.employeeList)
        }).error(function(datas) {
        });

        var url = 'app/payer/payerList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.payerTypeHeadList = data.customerList;
            }
        }).error(function(data) {
            $scope.payerTypeHeadList = [];
        });
    };
    $scope.getListOfDropdowns();

    /**
     * auto suggest text box for 'Payer Name' field
     */
    $scope.fetchSelectedPayerName = function($model, CustomerMasterData) {
        if ($scope.payerTypeHeadList.length > 0) {
            angular.forEach($scope.payerTypeHeadList, function(key, index) {
//                debugger;
                if ($model === key.customerName) {
                    CustomerMasterData.customerName = key.customerName;
                } else {
                    CustomerMasterData.customerName = $model;
                }
            })

        } else {
            CustomerMasterData.customerName = $model;
        }
        return CustomerMasterData.customerName;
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
//            Temails = Temails.split(' ').join(',');
            Temails = Temails.split('\n').join(',');
            Temails = Temails.split(';').join(',');
            Temails = Temails.split(',,').join(',');
            Temails = removeLastComma(Temails);
            //replace(/ /g,',')
            
//            console.log("Temails+++++" + Temails)
        var emailArray = Temails.split(",");
            
//            console.log("emailArray++++" + emailArray)
         if(emailArray[emailArray.length-1] == "" )
             {
             logger.logError("Email Field Ids not ended properly .")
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
//            bookingemails = bookingemails.split(' ').join(',');
            bookingemails = bookingemails.split('\n').join(',');
            bookingemails = bookingemails.split(';').join(',');
            bookingemails = bookingemails.split(',,').join(',');
            bookingemails = removeLastComma(bookingemails);
            //replace(/ /g,',')
            
//            console.log("bookingemails+++++" + bookingemails)
        var emailArray = bookingemails.split(",");
            
//            console.log("emailArray++++" + emailArray)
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
//            pricingemails = pricingemails.split(' ').join(',');
            pricingemails = pricingemails.split('\n').join(',');
            pricingemails = pricingemails.split(';').join(',');
            pricingemails = pricingemails.split(',,').join(',');
            pricingemails = removeLastComma(pricingemails);
            //replace(/ /g,',')
            
//            console.log("pricingemails+++++" + pricingemails)
        var emailArray = pricingemails.split(",");
            
//            console.log("emailArray++++" + emailArray)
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
//            operationemails = operationemails.split(' ').join(',');
            operationemails = operationemails.split('\n').join(',');
            operationemails = operationemails.split(';').join(',');
            operationemails = operationemails.split(',,').join(',');
            operationemails = removeLastComma(operationemails);
            //replace(/ /g,',')
            
//            console.log("operationemails+++++" + operationemails)
        var emailArray = operationemails.split(",");
            
//            console.log("emailArray++++" + emailArray)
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
//            financeemails = financeemails.split(' ').join(',');
            financeemails = financeemails.split('\n').join(',');
            financeemails = financeemails.split(';').join(',');
            financeemails = financeemails.split(',,').join(',');
            financeemails = removeLastComma(financeemails);
            //replace(/ /g,',')
            
//            console.log("financeemails+++++" + financeemails)
        var emailArray = financeemails.split(",");
            
//            console.log("emailArray++++" + emailArray)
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
    
    function checkEmail(email) {
//        debugger
//        if($scope.CustomerMasterData.email != null){
//            $scope.CustomerMasterData.email =  $scope.CustomerMasterData.email.replace(/\n/g , ",");
//        }
//        if($scope.CustomerMasterData.bookingCntctPrsnEmail != null){
//            $scope.CustomerMasterData.bookingCntctPrsnEmail = $scope.CustomerMasterData.bookingCntctPrsnEmail.replace(/\n/g , ",");
//        }
//        if($scope.CustomerMasterData.pricingCntctPrsnEmail != null){
//            $scope.CustomerMasterData.pricingCntctPrsnEmail = $scope.CustomerMasterData.pricingCntctPrsnEmail.replace(/\n/g , ",");
//        }
//        if($scope.CustomerMasterData.operationsCntctPrsnEmail != null){
//            $scope.CustomerMasterData.operationsCntctPrsnEmail = $scope.CustomerMasterData.operationsCntctPrsnEmail.replace(/\n/g , ",");
//        }
//        if($scope.CustomerMasterData.financeCntctPrsnEmail != null){
//            $scope.CustomerMasterData.financeCntctPrsnEmail = $scope.CustomerMasterData.financeCntctPrsnEmail.replace(/\n/g , ",");
//        }
        
      //  var regExp = /(^[a-z]([a-z_\.]*)@([a-z_\.]*)([.][a-z]{3})$)|(^[a-z]([a-z_\.]*)@([a-z_\.]*)(\.[a-z]{3})(\.[a-z]{2})*$)/i;
       var regExp =  /^[-_a-zA-Z0-9,]+(\.[-_a-zA-Z0-9]+)*@[a-zA-Z0-9-]+(\.[a-zA-Z0-9-]+)*(\.[a-zA-Z]{2,})$/;
        
        var test = regExp.test(email);
        if(test)
            return true;
        else
            {
            //logger.logError("Financial Email   "+ email +" is incorrect! Please correct the same")
            logger.logError("Please correct the email " + email );

            return false;
            }
    } 
        
    $scope.$watch('CustomerMasterData.currency', function(value, oldValue) {
        if (oldValue != value && value != '' && value != undefined) {
                $scope.getCurrency(value);
        }
    }, true);

    $scope.getCurrency = function(currencyCode) {
        $http({
            url : "app/payer/getCurrency",
            method : "GET",
            params : {
                "currencyCode" : currencyCode
            }
        }).success(function(data) {
            $scope.CustomerMasterData.exchangeRate = data;
        });
    };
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
		} else {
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
        var myURL = 'app/payer/delete';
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
    $scope.saveData = function(customerMasterForm, CustomerMasterData) {
    	$scope.submit(customerMasterForm, CustomerMasterData);
    };
    
    $scope.saveDataFinance = function(customerMasterForm, CustomerMasterData) {
        
        //if (new validationService().checkFormValidity(customerMasterForm)) {
            var b = $scope.checkEmails();
            if(b){ 
            if (!$rootScope.isEdit) {
                $scope.saveFinance(customerMasterForm, CustomerMasterData);
            } else {
                $scope.saveFinance(customerMasterForm, CustomerMasterData);
            }
            }
        /*} else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(customerMasterForm.$validationSummary), 555000, 'trustedHtml');
        }*/
    };
    
    

    $scope.error = function(message) {
//        console.log(sharedProperties.getErrorObject())
        toaster.pop('error', "Please correct the errors", logger.getErrorHtml(sharedProperties.getErrorObject()), 555000, 'trustedHtml');

    };

    $scope.submit = function(customerMasterForm, CustomerMasterData) {
//        debugger;
        // CustomerMasterData.customerVoyageList=displayedCollection;
     $scope.Duplicate(customerMasterForm, CustomerMasterData);
    };
    
    $scope.save = function(customerMasterForm, CustomerMasterData) {
       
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
//        alert("hi");
        $http.post('app/payer/saveCustomer', $scope.CustomerMasterData).success(function(result) {

//            console.log("result");
//            console.log(result);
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
                $location.path("/controlscreen/payer");
            } else {

                logger.logError("Payer not saved.");
                return false;
            }
        });

    };
    
    $scope.saveFinance = function(customerMasterForm, CustomerMasterData) {
        $scope.CustomerMasterData.financeCntctPrsnEmail = Temails;
        var res = $scope.CustomerMasterData.customerShortName
        var short = res.toUpperCase();
        var name = $scope.CustomerMasterData.customerName
        var sname = name.toUpperCase();
        $scope.CustomerMasterData.customerShortName = short;
        $scope.CustomerMasterData.customerName = sname;
        $http.post('app/payer/updatePayerFinanceDtl', $scope.CustomerMasterData).success(function(result) {

            if (result.success) {
                if (!$scope.CustomerMasterData.edit) {
                    $scope.CustomerMasterData.customerCode = result.customerCode;
                    logger.logSuccess("Payer added successfully");

                } else {
                    logger.logSuccess("Payer updated successfully");
                }
                $location.path("/controlscreen/payer");
            } else {

                logger.logError("Payer not saved.");
                return false;
            }
        });

    };
    
    
    $scope.Duplicate = function(customerMasterForm, CustomerMasterData) {
//        debugger;
        $http.post('app/payer/checkCustomerExist', CustomerMasterData).success(function(result) {
//            debugger;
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
//                         console.log("send data")
//                         console.log(CustomerMasterData)
                         
                      /*   if(!$scope.checkundefined(CustomerMasterData.typeOfCustGrp) && CustomerMasterData.typeOfCustGrp!='P'  && ($scope.checkundefined(CustomerMasterData.crLimit) || CustomerMasterData.crLimit==0)){
                             logger.logError("Please enter the Cr-Limit(USD)");
                         }
                         else{*/
                       
                         
                         if (!$rootScope.isEdit) {
                             $scope.save(customerMasterForm, CustomerMasterData);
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
    $scope.customerMasterEditData = {
        conIdEdit : false,
        isEdit : false,
        activeedit : false
    };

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
    
    $scope.remarksField = false;
    $scope.checkFlag = false;
    // Fetch Values
    $scope.email = '';
    $scope.bookingCntctPrsnEmail = '';
    $scope.pricingCntctPrsnEmail = '';
    $scope.operationsCntctPrsnEmail = '';
    $scope.financeCntctPrsnEmail = '';
    $scope.emailif=false;
    var customerCode = $location.search().customerCode;
    var leadId = $location.search().leadId;
//    debugger
   if (customerCode != undefined && !customerCode.startsWith('CP')) {
        $scope.remarksField = true;
        $scope.checkFlag = true;        
        $scope.editdata= true;     
        // var editUrl = 'app/customer/editCustomer';
        
        var editUrl = 'app/payer/viewCustomer';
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
                
                
                $location.url('/controlscreen/payer/viewactive?customerCodeactive='+customerCode);
                
                
            }else{
                
                $scope.customerMasterEditData.activeedit = false;
//                console.log(" connected data");
//                console.log(data.connectedCustomerList);
                $scope.ConnectedCustomerData = data.connectedCustomerList;
                $scope.CustomerMasterData.fileList=data.fileList;

              
                // $scope.ConnectedCustomerData.salesPerson= data[0].salesPerson;

//                var mystring = "this,is,a,test"
                   
                
                $scope.CustomerMasterData = angular.copy(data);
                $scope.customerMasterEditData.isEdit = true;
                $scope.customerMasterEditData.conIdEdit = true;
                $scope.isEdit= true;
                $scope.CustomerMasterData.addressDuplicate = data.address;
//                debugger
                if($scope.CustomerMasterData.email != null){
                    $scope.emailif=true
                    $scope.email =  $scope.CustomerMasterData.email.replace(/,/g , "\n");
                }
                if($scope.CustomerMasterData.bookingCntctPrsnEmail != null){
                    $scope.emailif=true
                    $scope.bookingCntctPrsnEmail = $scope.CustomerMasterData.bookingCntctPrsnEmail.replace(/,/g , "\n");
                }
                if($scope.CustomerMasterData.pricingCntctPrsnEmail != null){
                    $scope.emailif=true
                    $scope.pricingCntctPrsnEmail = $scope.CustomerMasterData.pricingCntctPrsnEmail.replace(/,/g , "\n");
                }
                if($scope.CustomerMasterData.operationsCntctPrsnEmail != null){
                    $scope.emailif=true
                    $scope.operationsCntctPrsnEmail = $scope.CustomerMasterData.operationsCntctPrsnEmail.replace(/,/g , "\n");
                }
                if($scope.CustomerMasterData.financeCntctPrsnEmail != null){
                    $scope.emailif=true
                    $scope.financeCntctPrsnEmail = $scope.CustomerMasterData.financeCntctPrsnEmail.replace(/,/g , "\n");
                }
                $timeout(function() {
                    $scope.CustomerMasterData.exchangeRate=data.exchangeRate;
                }, 1000);
                
               
                $scope.CustomerMasterData.salesPerson = data.salesPerson;
//                console.log($scope.CustomerMasterData)
            }
            
           
            
            
            
        });
    
    }  else if(customerCode!=undefined && customerCode.startsWith('CP')){
            $scope.reasonField = true; 
            $scope.editdata= true;        
            //var editUrl = 'app/customer/editCustomer';
            var editUrl = 'app/payer/viewCustomer';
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

				$scope.customerMasterEditData.activeedit = false;
				$scope.CustomerMasterData = data;

            });
            $scope.customerMasterEditData.isEdit = true;
            $scope.customerMasterEditData.conIdEdit = true;
            
            $scope.isEdit= true;
        }else {
        $scope.customerMasterEditData.isEdit = false;
        $scope.customerMasterEditData.conIdEdit = false;
    }
    
    
    
    
    
    var customerCodeactive = $location.search().customerCodeactive;
//    debugger
    if (customerCodeactive != undefined) {
        // var editUrl = 'app/customer/editCustomer';
        var editUrl = 'app/payer/viewCustomer';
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
            
            
//            console.log(" connected data");
//            console.log(data.connectedCustomerList);
            $scope.ConnectedCustomerData = data.connectedCustomerList;
            // $scope.ConnectedCustomerData.salesPerson= data[0].salesPerson;

            $scope.CustomerMasterData = angular.copy(data);
            $scope.CustomerMasterData.addressDuplicate = data.address;
            $scope.CustomerMasterData.salesPerson = data.salesPerson;
            $timeout(function() {
                $scope.CustomerMasterData.exchangeRate=data.exchangeRate;
            }, 1000);
//            console.log("$scope.CustomerMasterData")
//            console.log($scope.CustomerMasterData)
            
            
            
        });
        $scope.customerMasterEditData.isEdit = true;
        $scope.customerMasterEditData.conIdEdit = true;
    } else {
        $scope.customerMasterEditData.isEdit = false;
        $scope.customerMasterEditData.conIdEdit = false;
    }


    /**
     * Prefill from Customer Master ("Save as Payer" hand-off).
     *
     * The customer view page stashes its CustomerMasterData in localStorage
     * and opens this page in a new tab with ?prefillFromCustomer=1. We copy
     * shared fields onto the form, strip anything customer-specific, and
     * leave the controller in "add" mode so the existing save path creates
     * a brand-new payer record.
     */
    var prefillFromCustomer = $location.search().prefillFromCustomer;
    if (prefillFromCustomer) {
        try {
            var raw = $window.localStorage.getItem('customerToPayerPrefill');
            if (raw) {
                var prefill = angular.fromJson(raw);

                // ---- Strip per-record / customer-instance unique fields ----
                // Anything that uniquely identifies the *source customer* must
                // not carry over: if it reached the payer save endpoint it
                // could either (a) be misread as an update key, or (b) hit a
                // duplicate-key constraint. A blank field will be auto-
                // generated or re-entered by the user on the payer side.
                //
                // Primary record IDs (the C02921-style code in particular
                // gates INSERT vs UPDATE on the backend - see
                // PayerMasterDAOImpl.saveCustomer):
                delete prefill.customerCode;
                delete prefill.id;
                delete prefill.payerCode;
                delete prefill.acctHead;
                delete prefill.acctHeadCode;

                // Child collections specific to the customer record:
                delete prefill.customerVoyageList;
                delete prefill.customerMasterCommDetails;
                delete prefill.connectedCustomerList;
                delete prefill.fileList;
                delete prefill.files;

                // Customer-only ranking / aggregate metrics:
                delete prefill.customerTeus;
                delete prefill.customerTeusRank;
                delete prefill.customerAmount;
                delete prefill.customerAmountRank;
                delete prefill.customerRank;

                // Lead / approval / audit trail belong to the source record:
                delete prefill.leadId;
                delete prefill.leadStatus;
                delete prefill.createdBy;
                delete prefill.createdDate;
                delete prefill.updatedBy;
                delete prefill.updatedDate;
                delete prefill.modifiedBy;
                delete prefill.modifiedDate;
                delete prefill.lastUpdatedBy;
                delete prefill.lastUpdatedDate;

                // Force "add" semantics on both the frontend and the bean:
                prefill.edit = false;
                prefill.legalapprove = 'N';

                // Merge into the payer's default model so any field the
                // customer record doesn't define keeps the payer default.
                angular.extend($scope.CustomerMasterData, prefill);

                // Mirror the comma-to-newline transform used by the existing
                // edit flow so the email textareas render correctly.
                if ($scope.CustomerMasterData.email) {
                    $scope.email = $scope.CustomerMasterData.email.replace(/,/g, "\n");
                    $scope.emailif = true;
                }
                if ($scope.CustomerMasterData.bookingCntctPrsnEmail) {
                    $scope.bookingCntctPrsnEmail =
                        $scope.CustomerMasterData.bookingCntctPrsnEmail.replace(/,/g, "\n");
                }
                if ($scope.CustomerMasterData.pricingCntctPrsnEmail) {
                    $scope.pricingCntctPrsnEmail =
                        $scope.CustomerMasterData.pricingCntctPrsnEmail.replace(/,/g, "\n");
                }
                if ($scope.CustomerMasterData.operationsCntctPrsnEmail) {
                    $scope.operationsCntctPrsnEmail =
                        $scope.CustomerMasterData.operationsCntctPrsnEmail.replace(/,/g, "\n");
                }
                if ($scope.CustomerMasterData.financeCntctPrsnEmail) {
                    $scope.financeCntctPrsnEmail =
                        $scope.CustomerMasterData.financeCntctPrsnEmail.replace(/,/g, "\n");
                }

                // Stay in "add" mode - this is a new payer, not an edit.
                $scope.customerMasterEditData.isEdit = false;
                $scope.customerMasterEditData.conIdEdit = false;
                $scope.isEdit = false;
            }
            // Always clear the handoff so a refresh / reopen doesn't replay it.
            $window.localStorage.removeItem('customerToPayerPrefill');
        } catch (e) {
            // Bad JSON or storage access denied - fall back to a clean form.
            try { $window.localStorage.removeItem('customerToPayerPrefill'); } catch (ee) {}
        }
    }


    $scope.cancel = function() {
        $state.go('app.finance.controlscreen.payer');
    };

    $scope.algorithmView = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'algorithmModal',
            scope : $scope,
            controller : $controller('algorithmModalCtrl', {
                $scope : $scope
            })
        });
    }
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
app.filter('concatPayerName', function() {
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
'use strict';
app.filter('concatPayerShortName', function() {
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