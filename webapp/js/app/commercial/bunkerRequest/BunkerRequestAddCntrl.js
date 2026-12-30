'use strict';

app.controller('BunkerRequestAddCntrl',function($scope, $rootScope, $http, $location, 
        logger, $log, ngDialog, $modal, utilsService,$filter, $window,$stateParams,$state,sharedProperties,
        validationService,toaster){
  
    $scope.vesselList=[];
   
    $scope.voyageList=[];
    $scope.portofSupplyList=[];
    /*HFO, FO 380 CST, FO 180 CST */
    $scope.isoStandardList =[{id:'HFO', text:'HFO'},{id:'FO 380 CST', text:'FO 380 CST'},{id:'FO 180 CST', text:'FO 180 CST'}];
    $scope.bunkerRequestData={            
            requestDate : '', vessel:'', vesselId : '', voyage:'', requiredDate:'', portofSupply:'',
            currentVesselPosition:'', remarks:'', vesselType:'', requiredDateTo:'', portofSupply1:'',
            noofSailingDaysPriorSupply:'', vesselCode:'', requestNo:'',
            breqtables: []    
    }
    $scope.edit=false;
    $('#requisitionDatePick').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false,
    });
    
    $("#requiredDatePick").datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false,
    }); 
    
    $("#requiredDateToPick").datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false,
    }); 
    
    $scope.getCurrentDate=function(){
        var today = new Date();
        var dd = today.getDate();
        var mm = today.getMonth() + 1; //January is 0!

        var yyyy = today.getFullYear();
        if (dd < 10) {
            dd = '0' + dd
        }
        if (mm < 10) {
            mm = '0' + mm
        }
        var today = dd + '/' + mm + '/' + yyyy;
        $scope.bunkerRequestData.requestDate = today;
    }
    $scope.getCurrentDate();
            
   /**
    * Dropdown functionality
    */
 
    $scope.getDropdownData=function(){
        //Get Vessel dropDown
        $http.get('bunkerRequest/vessel?formCode='+$('#form_code_id').val()).success(function(data) {
            $scope.vesselList = data.vesselList;
        });
    }
    $scope.getDropdownData();
    
    $scope.$watch('bunkerRequestData.vesselCode', function(newValue, oldValue) {
        if(newValue != '' && newValue != undefined && newValue != null){
           // $scope.onChangeVessel($scope.bunkerRequestData.vesselCode);
            $scope.onChangeVessel1($scope.bunkerRequestData.vesselCode);
        }else{
            $scope.bunkerRequestData.voyage = ''
            $scope.bunkerRequestData.vesselType=''
            $scope.voyageList = [];
        }       
    });
   
   /* *//**
     * get Voyage List
     *//*
    $scope.onChangeVessel = function(vesselId) {
        $http.post('bunkerRequest/voyage', vesselId).success(function(data) {
            $scope.voyageList = data.voyageList;
        });
    };
  
    *//**
     * get Vessel Type
     *//*
    $scope.onChangeVessel1 = function(vesselId) {
        $http.post('bunkerRequest/getFlag',vesselId).success(function(data) {
           $scope.bunkerRequestData.vesselType = data.vesselType;
        })
    }*/
    
    $scope.onChangeVessel1 = function(vesselId) {
        $http.post('bunkerRequest/getFlag',vesselId).success(function(data) {
           $scope.bunkerRequestData.vesselType = data.vesselType;
           
           $scope.onChangeVessel( $scope.bunkerRequestData.vesselCode, $scope.bunkerRequestData.vesselType);
        })
    }
    

    $scope.onChangeVessel = function(vesselId, vesselType) {
       if( vesselType== 'Third Party' ){
           $scope.voyageList ='';
           
           $scope.voyageList = [ {
               "id" : "TP_VOYAGE",
               "text" : "TP_VOYAGE"
           }, {
               "id" : "OWN_VOYAGE",
               "text" : "OWN_VOYAGE"
           } ];

           
          

       }else{
        $http.get('app/commonUtility/voyageList?vesselCode=' + vesselId).success(function(data) {
            $scope.voyageList = data;
        });
       }
    };
         
          
    /**
     * get Port
     */
   $scope.getDropdownvalue1 = function() {       
         $http.get('bunkerRequest/getport').success(function(datas) {           
             $scope.portofSupplyList = datas.portofSupplyList;
            }).error(function(datas) {
         });
     }
     $scope.getDropdownvalue1();
     
     /**
      *  Load Detail Table
      */
     $scope.loadCrTable = function() {        
         var crtablerow1 = {} ;
         
         crtablerow1 = { 
            type:'Fuel Oil (HS)', grade : '', qty : '', rob:''             
         };
         $scope.bunkerRequestData.breqtables.push(crtablerow1);

         crtablerow1= {
            type:'Gas Oil', grade : '', qty : '', rob:''           
         };
         $scope.bunkerRequestData.breqtables.push(crtablerow1); 

//         crtablerow1     = {
//            type:'Industrial', grade : '', qty : '', rob:''
//         }; 
//         $scope.bunkerRequestData.breqtables.push(crtablerow1);
         
         crtablerow1     = {
                 type:'LS MGO', grade : '', qty : '', rob:''
              }; 
         $scope.bunkerRequestData.breqtables.push(crtablerow1);
         
//         crtablerow1     = {
//                 type:'Fuel Oil (HS)', grade : '', qty : '', rob:''
//              }; 
//         $scope.bunkerRequestData.breqtables.push(crtablerow1);
         
    /*     crtablerow1     = {
                 type:'LS Fuel Oil', grade : '', qty : '', rob:''
              }; 
         $scope.bunkerRequestData.breqtables.push(crtablerow1);*/
         
         crtablerow1     = {
                 type:'Fuel Oil (VLS)', grade : '', qty : '', rob:''
              }; 
         $scope.bunkerRequestData.breqtables.push(crtablerow1);
         
         crtablerow1     = {
                 type:'Fuel Oil (ULS)', grade : '', qty : '', rob:''
              }; 
         $scope.bunkerRequestData.breqtables.push(crtablerow1);
     }
   
       $scope.loadCrTable();
     
       $scope.validate = function(bunkerRequestAddForm,bunkerRequestData) {
//           bunkerRequestData.requestDate = $('#requestDate').val();
//           bunkerRequestData.requiredDate = $('#requiredDate').val();
//           bunkerRequestData.requiredDateTo = $('#requiredDateTo').val();  
           
           var pattern = /^(0[1-9]|[12][0-9]|3[01])[\- \/.](?:(0[1-9]|1[012])[\- \/.](19|20)[0-9]{2})$/;
            if (!bunkerRequestData.requiredDate.match(pattern) || !bunkerRequestData.requestDate.match(pattern) || !bunkerRequestData.requiredDateTo.match(pattern)) {
               logger.logError("Date Format Should be DD/MM/YYYY !");
               return false;
           }
           else {
                
           
           
           if(bunkerRequestData.vesselType != 'Owners Trading' || bunkerRequestData.vesselType != 'Owners - ThirdParty' || bunkerRequestData.vesselType != 'Third Party'){
           
           if (new validationService().checkFormValidity($scope.bunkerRequestAddForm)) {
               $scope.savebunkerRequest(bunkerRequestAddForm,bunkerRequestData);
           } else {
               toaster.pop('error', "Please fill the required fields", 
                       logger.getErrorHtmlNew($scope.bunkerRequestAddForm.$validationSummary), 5500, 'trustedHtml');
           }
       }else{
           $scope.savebunkerRequest(bunkerRequestAddForm,bunkerRequestData);
           
           }
           }
       }
       /**
        * save and update functionality
        */
       
       $scope.savebunkerRequest = function(bunkerRequestAddForm,bunkerRequestData) {
           if ($scope.edit) {
                        
                  var updateRowData =bunkerRequestData;
                
                  $http.post('bunkerRequest/update', updateRowData).success(function(result) {
                      if (result==true) {
                          logger.logSuccess("Updated successfully!");
                          $state.go('app.commercial.bunkerRequest.list');
                      } else {
                          logger.logError("Not Updated!");
                      }
                  }).error(function(data) {
                      console.log("data" + data);
                  });
           }
           else {
//               $scope.bunkerRequestData.requestDate = $('#requestDate').val();
//               $scope.bunkerRequestData.requiredDate = $('#requiredDate').val();
//               $scope.bunkerRequestData.requiredDateTo = $('#requiredDateTo').val();
               var addRowData = bunkerRequestData;
               console.log($scope.bunkerRequestData);
               $http.post('bunkerRequest/add', $scope.bunkerRequestData).success(function(result) {
                   if (result.objBunkerBean.saveSuccess) {
                       console.log(result);
                       logger.logSuccess("Saved successfully!");
                   $state.go('app.commercial.bunkerRequest.list');
                   } else {
                       //alert("nt saved");
                       logger.logError("Not Saved!");
                   }
               }).error(function(result) {
                   console.log("data" + result);
               });
           }
       }
       
   
       /**
        * cancel functionality
        */
       $scope.cancel = function() {
          // $scope.containerData = angular.copy($scope.containerDataClear);
             $state.go('app.commercial.bunkerRequest.list');
       }
 
       /**
        * Edit Functionality
        */

       var reqNo=$stateParams.requestNo;
       if(reqNo == undefined || reqNo == null || reqNo ==""){
      
       }else{
           $http.post('bunkerRequest/edit',reqNo).success(function(result) {
               $scope.edit = true;               
               $scope.bunkerRequestData=result;
           }).error(function(result) {
               console.log("data" + result);
           });
       }
  
      
       /**
        * confirm bunker request
        */
       $scope.confirmbunkerRequest =function(requestno){
           var requestNo= requestno;
            var myURL = 'bunkerRequest/approve';
            $http({
                url : myURL,
                data : requestNo,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }}).success(function(result) {
                    if(result==true){
                        $state.go('app.operations.bunkerRequestApproval.list');
                    }
                })
        }
       
      /* $scope.cancelConfirm = function(){
           $state.go('app.operations.bunkerRequestApproval.list');
       }*/
         
});

