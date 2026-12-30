app.controller('tradeDraftctrl', function($scope, $rootScope,$state, $http, logger, $timeout, $log, $localStorage,ngDialog, $modal, $location, $filter, utilsService,$window) {
    
    $scope.emailService={
            customer:'',
            custcategory:'',
            emailId:'',
            mailcontent:'',
            subject:''
            
    }
    $scope.checkundefined=function(value){
        var invalid=false;
        if(value==undefined || value=='undefined' || value==null || value=='null' || value=='' ){
            invalid=true;
        }
        return invalid;
        
    }
    $scope.generateSel=function(id){
        $("#"+id).multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            disableIfEmpty: true,
            enableCaseInsensitiveFiltering: true,
            onDropdownHide: function (event) {
                
            }
          });
    }
    $scope.cleardata=function(id){
        $timeout(function() {
            $("#"+id).multiselect('deselectAll', false);
            $("#"+id).multiselect('updateButtonText');
            $("#"+id).multiselect('rebuild');
        
        }, 2, false);
    }
    $scope.generateSel('customer_id');
    $scope.generateSel('custcategory_id');
    
 
    $scope.$watch('customer', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.emailService.customer=newValue.join("','");
          
            $http.post('app/commonUtility/getTrademailid',$scope.emailService).success(function(datas) {               
                $scope.emailService.emailId = datas.emailid;             
            }).error(function(data) {

            });
        } else {
          
        }

    });
    $scope.$watch('custcategory', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.emailService.custcategory=newValue.join("','");          
            $scope.mloList=[];
            $scope.cleardata('customer_id');       
            angular.forEach(newValue, function(row, index) {               
                    var  obj = $filter('filter')($scope.tempMloList, {
                        mloCategory : row
                    }, true);
              $scope.mloList=$scope.mloList.concat(obj);
            });
            
            $http.post('app/commonUtility/getTrademailid',$scope.emailService).success(function(datas) {               
                $scope.emailService.emailId = datas.emailid;             
            }).error(function(data) {

            });
        } else {
            $scope.cleardata('customer_id');       
            $scope.mloList=angular.copy($scope.tempMloList);
        }

    });
    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1;

    var yyyy = today.getFullYear();
    if (dd < 10) {
        dd = '0' + dd
    }
    if (mm < 10) {
        mm = '0' + mm
    }
    var today = dd + '/' + mm + '/' + yyyy;
    $http.get('app/Quotation/getMloMaster').success(function(datas) {
        $scope.cleardata('customer_id');       
        $scope.mloList = datas.lQuotationBean;
        $scope.tempMloList =  angular.copy(datas.lQuotationBean);
    }).error(function(data) {

    });
    $scope.custCategoryList = [];
    $http.get('app/jvTariffcategory/custCategory').success(function(datascat) {
        $scope.cleardata('custcategory_id');
        $scope.custCategoryList = datascat.lJvTariffBean;       
    }).error(function(data) {

    });
   $scope.displayedCollection=[];
   $http.get('app/Quotation/getTradeNoiceDraft').success(function(datascat) {     
        $scope.rowCollection = datascat.tradeNotice;       
    }).error(function(data) {

    });

 /*  $scope.sendmail=function(objPorttariffItem){
         $http.post('app/Quotation/tradeNotice1', objPorttariffItem).success(function(datas) {
           if (datas.success == true) {
               logger.logSuccess("Mail Sent Successfully");
              // $state.go('app.salesmarketing.pricing.tradenoticelist');
           } else {
               if(!$scope.checkundefined(datas.message)){
                   logger.logError(datas.message);
               }else{
                   logger.logError("Unable to sent mail");
               }
               
           }
       }).error(function(data) {
           logger.logError("Unable to sent mail");
       });
        
   }*/
  $scope.refresh = function() {    
       setTimeout(function () {
           location.reload()
       }, 1000);
   }

    $scope.draft=function(){
        var keys = Object.keys(CKEDITOR.instances);
         $scope.emailService.mailcontent = CKEDITOR.instances[keys[0]].getData();
        $scope.emailService.customer =$scope.checkundefined($scope.customer)?'':$scope.customer.join(",");
        $scope.emailService.custcategory =$scope.checkundefined($scope.custcategory)?'':$scope.custcategory.join(",");
      
         if($scope.checkundefined($scope.emailService.customer)){
            logger.logError("Please select customer");
        }else if($scope.checkundefined($scope.emailService.emailId)){
            logger.logError("Please add EMAIL ID");
        }else  if($scope.checkundefined($scope.emailService.subject)){
            logger.logError("Please enter subject");
        }
        else{
        $scope.emailService.emailId=$scope.emailService.emailId+",appsupport@marsaocean.com";
        $http.post('app/Quotation/tradeNoticeDraft', $scope.emailService).success(function(datas) {
            if (datas.success == true) {
                logger.logSuccess("Drafted Successfully");
                $scope.refresh();
            } else {
                if(!$scope.checkundefined(datas.message)){
                    logger.logError(datas.message);
                }else{
                    logger.logError("Unable to sent mail");
                }
                
            }
        }).error(function(data) {
            logger.logError("Unable to sent mail");
        });
        }
    }
    
    $scope.draftList = function(){
        $state.go('app.salesmarketing.pricing.tradenoticelist'); 
    }
    $scope.emailService.mailcontent = " <h3 style='padding-left:50%'><strong style='background-color:yellow'>NOTICE TO TRADE</strong></h3>"+

"<p>&nbsp;</p>"+

"<p><strong>Date :</strong><strong>"+today+"</strong></p>"+

"<p><strong>Dear Valued Customer,</strong></p>"+

"<p>&nbsp;</p>"+

"<p>&nbsp;</p>"+

"<p>&nbsp;</p>"+ 

"<p><strong>Best Regards</strong></p>"+ 

"<p><strong>Pricing Department</strong></p>"+

"<p><strong>Marsa Liner Shipping LLC</strong></p>"+

"<p><strong>Tel : 00971 4 2105105</strong></p>"+

"<p><strong>www.marsaocean.com</strong></p>"+

"<p>&nbsp;</p>"+

"<p>&nbsp;</p>";
 
  
    
});









