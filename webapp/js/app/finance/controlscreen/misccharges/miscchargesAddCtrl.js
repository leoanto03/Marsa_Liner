app.controller('miscchargesAddCtrl', function($scope, $rootScope,$stateParams,$state, $http, logger, $log, ngDialog, $modal, $location, $timeout, $filter, utilsService,validationService,toaster) {
    
  
    
    $scope.cancel = function() {
        $location.path("/controlscreen/misccharges/list");
    };

    $scope.reset=function(){
        $scope.misc=[];
       
    }

    $scope.isEdit = false;
    $scope.misc = {
            id:'',
            mlo :'',    
            customer : '',
            validFrom : '',
            validTo : '',
           payer:'',
           d20rate:0.0,
           d40rate:0.0,
           m20rate:0.0,
           m40rate:0.0,
           active :"true",
           d20hour:24,
           d40hour:24,
           m20hour:24,
           m40hour:24,
          

        }
 
 $scope.clearData=function(obj){
        
        if(obj=='MLO'){
            $scope.stackcost.mlo='';
            $('#mlo_id .selectivityId').click();
        }else if(obj=='PAYER'){
            $scope.stackcost.payer='';
            $('#payer_id .selectivityId').click();
        }
      
       
    }

 $scope.mloList =[];
 //$scope.dropdown=function(){
    
     $http.get('app/Quotation/getMloMaster').success(function(datas) {
         $scope.mloList = datas.lQuotationBean;
     }).error(function(data) {

     }); 
 //}
 $scope.payerList=[];
 $scope.$watch('misc.mlo', function(newValue, oldValue) {
     if (newValue != '' && newValue != undefined) {
         $http.post('app/Quotation/getPayerForMLO', newValue).success(function(datas) {
             $scope.payerList = datas;
         }).error(function(data) {

         });
     } else {

     }
 });
 
 $scope.chargeList=[{
     id:'EGB CHARGES',
     text:'EGB CHARGES'
 },
 {
     id:'REEFER MONITORING CHARGES',
     text:'REEFER MONITORING CHARGES'
 }]
    

    
    $scope.save = function(TenderCalenderForm,tenderCalendar) {
  
    
            if (new validationService().checkFormValidity($scope.TenderCalenderForm)) {
          
            
            var SaveData = $scope.misc;
            console.log("Save Detail");
            console.log(SaveData);
            
            var myURL = 'app/misccharges/add';
            $http({
                url : myURL,
                data : SaveData,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                debugger;
                if(data.success==true){
                    logger.logSuccess(" Added Successfully");
                    $location.path("/controlscreen/misccharges/list");
              }
              else{
                  logger.logError(data.message);
              }
            }).error(function(data) {
                logger.logSuccess("Unable to Save");
            });
        
        
        }else{
            
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.TenderCalenderForm.$validationSummary), 555000, 'trustedHtml');
                       
        }
               
    };
    
    
    
    

});

app.controller('miscchargesEditCtrl', function($timeout,$scope,$state,$filter, $rootScope, $http, $location, logger, $log, ngDialog, utilsService,toaster,validationService) {
    //CKEDITOR.loadFullCoreTimeout = 5;
    var path = $location.path();
    var splitPath = path.split("/");
    var id = splitPath[splitPath.length - 1];
    $scope.misc = {
            id:'',
            mlo :'',    
            customer : '',
            validFrom : '',
            validTo : '',
           payer:'',
           d20rate:0.0,
           d40rate:0.0,
           m20rate:0.0,
           m40rate:0.0,
           active :"true",
           d20hour:24,
           d40hour:24,
           m20hour:24,
           m40hour:24,

        }

    $scope.clearData=function(obj){
           
           if(obj=='MLO'){
               $scope.stackcost.mlo='';
               $('#mlo_id .selectivityId').click();
           }else if(obj=='PAYER'){
               $scope.stackcost.payer='';
               $('#payer_id .selectivityId').click();
           }
         
          
       }

    $scope.mloList =[];
    //$scope.dropdown=function(){
       
        $http.get('app/Quotation/getMloMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;
        }).error(function(data) {

        }); 
    //}
    $scope.payerList=[];
    $scope.$watch('misc.mlo', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.post('app/Quotation/getPayerForMLO', newValue).success(function(datas) {
                $scope.payerList = datas;
            }).error(function(data) {

            });
        } else {

        }
    });
    
    
    $scope.cancel = function() {
        $location.path("/controlscreen/misccharges/list");
    };

    $scope.isEdit = true;
   //$timeout(function() {
        var url = 'app/misccharges/edit?id=' + id;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                debugger;
                console.log("EDIT data"); 
               
                
                $scope.chargeList=[{
                    id:'EGB CHARGES',
                    text:'EGB CHARGES'
                },
                {
                    id:'REEFER MONITORING CHARGES',
                    text:'REEFER MONITORING CHARGES'
                }]
                   
                $scope.misc   =  data.miscChargesBean;
       
                $scope.misc.isEdit = data.isEdit;                
            }
             
        });
  
  
      
    $scope.reset = function() {
        $scope.misc=[];
        var url = 'app/misc/edit?dbCode=' + dbCode;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                debugger;
                console.log("edit data");     
                $scope.chargeList=[{
                    id:'EGB Charges',
                    text:'EGB Charges'
                },
                {
                    id:'REEFER MONITORING CHARGES',
                    text:'REEFER MONITORING CHARGES'
                }]
                console.log(data);
                $scope.misc   =  data.miscBean;
               
              //  $scope.tenderCalendar.isEdit = data.isEdit;                
            }
             
        });

    };
    $scope.update = function(TenderCalenderForm,tenderCalendar) {
    
    
        if (new validationService().checkFormValidity($scope.TenderCalenderForm)) {
        var updateData = $scope.misc;
        console.log("update data")
        console.log(updateData)
        
     var myURL = 'app/misccharges/update';
        $http({
            url : myURL,
            data : updateData,
            method : 'post',
            dataType : 'json',
            headers : {
                'Accept' : 'application/json',
                'Content-Type' : 'application/json'
            }
        }).success(function(data) {
            if(data.success == true){
                logger.logSuccess(" Updated Successfully");
                $location.path("/controlscreen/misccharges/list");
            }else{
                logger.logError(data.message);
            }
        }).error(function(data) {
            logger.logSuccess("Error!");
        });
        }
        
        else{
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.TenderCalenderForm.$validationSummary), 555000, 'trustedHtml');
                       }

    };
});