
app.controller('CustomerMasterCCEditCtrl',  function($scope,toaster, $rootScope, $http, $location, logger,
        utilsService, $state, sharedProperties, $window , validationService, $controller,ngDialog,$timeout,$stateParams,$filter) {

    
/*    $scope.$validationOptions = {
            isolatedScope : $scope
        };*/
    $scope.isEdit = false;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.disabled= false;
    $scope.checkCategory = false;
        
    
    $scope.userId = '';
    $http.post('app/dashboard/getUserObj').success(function(datas) {
        $scope.userId = datas.userId;
    }).error(function(datas) {
    });
    
    
    $scope.saveData = function(CustomerMasterForm,CustomerMasterData,displayedCollection) {
        if (new validationService().checkFormValidity(CustomerMasterForm)) {
                if ($scope.CustomerMasterData.typeOfCustGrp != null && $scope.CustomerMasterData.typeOfCustGrp != '' && $scope.CustomerMasterData.typeOfCustGrp != undefined) {
                        $http.post('app/customer/updateCustomerCredtCont',  $scope.CustomerMasterData).success(function(result) {
                            if(result.success){
                                      logger.logSuccess("Customer updated successfully");
                                      $scope.cancel();
                            } else {
                                logger.logError(result.message);
                                logger.logError("Customer not added");
                                return false;
                            }
                      });
                }
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(customerMasterForm.$validationSummary), 555000, 'trustedHtml');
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
            fileList:[]
    };
    
    $scope.tabs = [
                   {title:"Customer Details", active: true},
                   {title:"KYC", active:false, disabled: true},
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
        $scope.excelfile = element.files[0];
    }
    $scope.files = [];
    
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    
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
            Temails = emails.split(';').join(',');
            Temails = Temails.split(':').join(',');
            Temails = Temails.split(' ').join(',');
            Temails = Temails.split('\n').join(',');
            Temails = Temails.split(' ').join('');
            Temails = Temails.split(',,').join(',');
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
            bookingemails = emails.split(';').join(',');
            bookingemails = bookingemails.split(':').join(',');
            bookingemails = bookingemails.split(' ').join(',');
            bookingemails = bookingemails.split('\n').join(',');
            bookingemails = bookingemails.split(' ').join('');
            bookingemails = bookingemails.split(',,').join(',');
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
            pricingemails = emails.split(';').join(',');
            pricingemails = pricingemails.split(':').join(',');
            pricingemails = pricingemails.split(' ').join(',');
            pricingemails = pricingemails.split('\n').join(',');
            pricingemails = pricingemails.split(' ').join('');
            pricingemails = pricingemails.split(',,').join(',');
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
            operationemails = emails.split(';').join(',');
            operationemails = operationemails.split(':').join(',');
            operationemails = operationemails.split(' ').join(',');
            operationemails = operationemails.split('\n').join(',');
            operationemails = operationemails.split(' ').join('');
            operationemails = operationemails.split(',,').join(',');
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
    
    var financeemails;
    $scope.checkfinanceEmails = function()
    {
        var emails = document.getElementById("financeCntctPrsnEmail").value;
        if(emails.split(" ").join("").length == 0)
            return true;
        else
         {
            financeemails = emails.split(';').join(',');
            financeemails = financeemails.split(':').join(',');
            financeemails = financeemails.split(' ').join(',');
            financeemails = financeemails.split('\n').join(',');
            financeemails = financeemails.split(' ').join('');
            financeemails = financeemails.split(',,').join(',');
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
    var invoiceToemails;
    $scope.checkinvoiceToEmails = function()
    {
        var emails = document.getElementById("invoiceEmailId").value;
        if(emails.split(" ").join("").length == 0)
            return true;
        else
         {
            invoiceToemails = emails.split(';').join(',');
            invoiceToemails = invoiceToemails.split(':').join(',');
            invoiceToemails = invoiceToemails.split(' ').join(',');
            invoiceToemails = invoiceToemails.split('\n').join(',');
            invoiceToemails = invoiceToemails.split(' ').join('');
            invoiceToemails = invoiceToemails.split(',,').join(',');
            //replace(/ /g,',')
            
            console.log("invoiceToemails+++++" + invoiceToemails)
        var emailArray = invoiceToemails.split(",");
            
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
    function checkEmail(email) {
        debugger
        var regExp =  /^[-_a-zA-Z0-9,]+(\.[-_a-zA-Z0-9]+)*@[a-zA-Z0-9-]+(\.[a-zA-Z0-9-]+)*(\.[a-zA-Z]{2,5})$/;
        
        var test = regExp.test(email);
        if(test)
            return true;
        else
            {
            logger.logError("Please correct the email " + email );
            return false;
            }
    } 
    
    $scope.Duplicate = function(CustomerMasterData,CustomerMasterForm) {
        $http.post('app/customer/checkCustomerExist',CustomerMasterData).success(function(result) {
            if(result.success=true){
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
    
    
    $scope.reasonField = false;
    var customerCode = $location.search().customerCode;
    var leadId = $location.search().leadId;
        if(customerCode!=undefined){
            $scope.reasonField = true;            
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
                    $scope.CustomerMasterData.OldtypeOfCustGrp = $scope.CustomerMasterData.typeOfCustGrp;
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
                $scope.CustomerMasterData.OldtypeOfCustGrp = $scope.CustomerMasterData.typeOfCustGrp;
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
                        $scope.CustomerMasterData.OldtypeOfCustGrp = $scope.CustomerMasterData.typeOfCustGrp;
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
            
    $scope.cancel = function() {
        $state.go('app.finance.controlscreen.customerCredCont');
    };
   
 });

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
