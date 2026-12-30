'use strict';

app.controller('emailbankAddCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, $controller, ngDialog,$filter) {

    var maybeObject = {};
    maybeObject = sharedProperties.getObject();

    $scope.containerTypeList = [];
    $scope.currencyList = [];
    
    $scope.hideBreadcrumb=true;
    $scope.mloList =[];
    $scope.custCategoryList=[];
    $scope.isEdit=false;

    $scope.containerTypeList = maybeObject.listRateControlBean;

    $scope.rateControlDataClear = {};
    $scope.emailbank = {
            customercategory : '',
        customer : '',
        mailid : ''
        
    };

    
    $scope.$watch('emailbank.customer', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            var  obj = $filter('filter')($scope.mloList, {
                id : newValue
            }, true);
            if (obj != undefined && obj.length > 0) {
                $scope.emailbank.customercategory=obj[0].mloCategory;
            }
          
            
        } else {
            $scope.emailbank.customercategory='';
        }

    });
    
    $http.get('app/Quotation/getMloMaster').success(function(datas) {
        $scope.mloList = datas.lQuotationBean;

    }).error(function(data) {

    });
    
    
    $scope.custCategoryList = [];
    $http.get('app/jvTariffcategory/custCategory').success(function(datascat) {
        $scope.custCategoryList = datascat.lJvTariffBean;
    }).error(function(data) {

    });
    //
    
    $scope.cancel = function() {
        $state.go('app.salesmarketing.pricing.emailbankList');
    };

    $scope.reset = function() {
        $scope.rateControlData.fromdate = data.fromdate;
        $scope.rateControlData.todate = data.todate;
    };
    //Email Check
    
    var Temails;
    $scope.checkEmails = function()
    {
        
        var emails=$scope.emailbank.mailid;
        if(emails.length == 0)
            return true;
        else
         {
            debugger;
            Temails = emails.split(';').join(',');
            Temails = Temails.split(':').join(',');
            Temails = Temails.split(' ').join(',');
            Temails = Temails.split('\n').join(',');
            Temails = Temails.split(' ').join('');
            Temails = Temails.split(',,').join(',');
           
            
            console.log("Temails+++++" + Temails)
        var emailArray = Temails.split(",");
            
            console.log("emailArray++++" + emailArray)
         if(emailArray[emailArray.length-1] == "" )
             {
             logger.logError("Financial Email Ids not ended properly .")
             }
         else
             {
             for(var i = 0; i < emailArray.length; i++){
                 var check= emailArray[i];
                 var a = checkEmail(check);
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
            
            logger.logError("Please correct the email " + email +" in Eamil id");

            return false;
            }
    } 

    

   

    $scope.save = function(rateControlAddForm, emailbank, rateControlValidate) {
        
        var warningMsg = "";
        var isValid = true;
        if ($scope.emailbank.customercategory == ''|| $scope.emailbank.customer=='') {
            warningMsg = "<li>Please Select CustomerCategory Or Customer</li>";
            isValid = false;
        }
        /*if ($scope.emailbank.customercategory == '') {
            warningMsg = "<li>Please Select CustomerCategory </li>";
            isValid = false;
        }
        if ($scope.emailbank.customer=='') {
            warningMsg = "<li>Please Select  Customer</li>";
            isValid = false;
        }*/
        if ($scope.emailbank.mailid == '') {
            warningMsg += "<li>Please Enter Mailid!</li>";
            isValid = false;
        }
       
        

        if (isValid) {
            var b = $scope.checkEmails();
            if(b){
                var objWholeData = {
                        'customerCategory' : emailbank.customercategory,
                        'customer' : emailbank.customer,
                        'emailid' : Temails,
                       
                    };
                $scope.emailbank.mailid=Temails;
                
            }
            

            var myURL = 'app/tsPortCost/save';
            $http({
                url : myURL,
                data : objWholeData,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }

            }).success(function(data) {
                if (data) {
                    logger.logSuccess("Saved successfully!");
                    $state.go('app.salesmarketing.pricing.emailbankList');
                } else {
                    logger.logError("Not Saved!");
                }
            }).error(function(data) {
                logger.logError("Not Saved!");
            });

        } else {
            logger.logError("\n" + warningMsg);
            isValid = true;
        }

    }
    //Edit
    $scope.isEdit=true;
    var serviceCode = $location.search().serviceCode;
    if(serviceCode == undefined){
        $scope.isEdit=false;
     }else {
         $http.get('app/Quotation/getMloMaster').success(function(datas) {
             $scope.mloList = datas.lQuotationBean;

         }).error(function(data) {

         });
         $scope.custCategoryList = [];
         $http.get('app/jvTariffcategory/custCategory').success(function(datascat) {
             $scope.custCategoryList = datascat.lJvTariffBean;
         }).error(function(data) {

         });
         $scope.isEdit=true;
    $http.post('app/tsPortCost/edit',serviceCode).success(function(result) {
        
            $scope.emailbank.customercategory = result.customerCategory;
            $scope.emailbank.customer = result.customer;
            $scope.emailbank.mailid = result.emailid;
            $scope.emailbank.customercode = result.customercode;
       
        
    }).error(function(data) {
        console.log("data" + data);
    });
     }
    
    //update
    
    $scope.update = function(rateControlAddForm, emailbank, rateControlValidate) {

        var isValid = true;
        var warningMsg = "";
           
        if ($scope.emailbank.customercategory == ''|| $scope.emailbank.customer=='') {
            warningMsg = "<li>Please Select CustomerCategory Or Customer</li>";
            isValid = false;
        }
        if ($scope.emailbank.mailid == '') {
            warningMsg += "<li>Please Enter Mailid!</li>";
            isValid = false;
        }
       
        if (isValid) {
            var b = $scope.checkEmails();
            if(b){
                var objWholeData = {
                        'customerCategory' : emailbank.customercategory,
                        'customer' : emailbank.customer,
                        'emailid' : Temails,
                        'customercode' : emailbank.customercode,
                        
                       
                    };
                $scope.emailbank.mailid=Temails;
                
            }

            var myURL = 'app/tsPortCost/update1';
            $http({
                url : myURL,
                data : objWholeData,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }

            }).success(function(data) {
                if (data) {
                    logger.logSuccess("updated successfully!");
                    $state.go('app.salesmarketing.pricing.emailbankList');
                } else {
                    logger.logError("Not Saved!");
                }
            }).error(function(data) {
                logger.logError("Not Saved!");
            });

        } else {
            logger.logError("\n" + warningMsg);
            isValid = true;
        }

    }
   
});
