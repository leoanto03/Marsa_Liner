/**
 * 
 *//**
 * 
 *//**
 * 
 */'use strict';
app.controller('BunkerSurveyorUpdateListCtrl', function($controller,toaster,$scope,$injector, $rootScope, $http, sharedProperties, $location, logger, $log, ngDialog, $state, $modal, utilsService) {
    $scope.showExcel = true;
    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;

    $scope.add = function() {
        $state.go('app.commercial.bunkerSurveyor.add');
    };
    $scope.bunker = {
            type:'',
            surveyorDate:'',
            voyage:'',
            vessel:'',
            port : '',
            bunkerconfNumber : '',
            surveyor : '',
            surveyFee : '',
       //     bunkerCode : ''
         

        }
   
    
    $scope.getList = function() {
        $http.post('app/bunkerSurveyor/updatesurveylist',$scope.bunker).success(function(response) {
            $scope.rowCollection = response;
       
    })
 
    };

    $scope.getList();
   

   
    $scope.bunker.vessel = ''
        $http.get('app/portTariffDetails/vessel?formCode='+$('#form_code_id').val()).success(function(datas) {
            $scope.vesselList = datas.lPortTariffBean;
            $scope.defaultvesselList = datas.lPortTariffBean;
        }).error(function(data) {

        });
    $http.get('app/distance/getPort').success(function(datas) {
        console.log(datas.portList);
        $scope.polList = datas.portList;
        $scope.podList = datas.portList;
    });
    
    $http.get('app/manageSurveyor/getSupplierList').success(function(datas) {
        $scope.surveyorList1 = datas;
        console.log("$scope.supplierList::::::::::::::::::::");
        console.log($scope.supplierList);
        }).error(function(datas) {
    });
    $scope.$watch('bunker.vessel', function(newValue, oldValue) {
        var tempvoyagelist = [];
        
        if (newValue != '' && newValue != undefined) {

            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(datas) {
                $scope.voyageList = datas;
            }).error(function(data) {

            });

            $scope.voyage = '';
        } else {

            $scope.voyageList = [];
            $scope.voyage = '';
            $scope.bunker.voyage = ''
         //   $scope.porttariff.port = '';
          //  $scope.port = '';
       //     $scope.portList = [];
        }
    });
 
    $scope.cancel =function(){
        
        ngDialog.close();
          
    }
    $scope.saveRemarks = function(reportObj) {
        $scope.fulllist = reportObj;
        debugger;
        ngDialog.open({
            template : 'views/commercial/BunkerSurveyor/BunkerSurveyorRemarksPopUp',
            scope : $scope,
            controller : $controller('remarksPopCtrl', {
                $scope : $scope,
                data : $scope.fulllist,
                $http : $http,
                ngDialog : ngDialog,
                logger : logger,
                $injector : $injector,
                sharedProperties : sharedProperties,
                toaster : toaster,
                $rootScope : $rootScope
            }),
            closeByEscape : false,
})  
  
    }  

});

app.controller('remarksPopCtrl', function($scope, $timeout, $stateParams,
        $filter, $rootScope, $http, $location, logger, $state, ngDialog) {
    $scope.itemsByPage = 150;
    $scope.cancel =function(){
        
        ngDialog.close();
          
    }

     $scope.saveRemarkvalue = function(reportObj) {
         debugger;
//         $scope.fulllist = reportObj;
         $scope.bunker.bunkerconfNumber = reportObj.bunkerconfNumber;
         //$scope.list.payerName = reportObj.payerName;
         $scope.bunker.remarks = reportObj.remarks;
 
         if( $scope.bunker.remarks !='')
                 {
     
             $http.post('app/bunkerSurveyor/saveremarks', $scope.bunker).success(function(data)
             {
                
            if(data.success)
                {
                logger.logSuccess("Deleted Successfully!");
                $scope.cancel();
                $http.post('app/bunkerSurveyor/updatesurveylist',$scope.bunker).success(function(response) {
                    $scope.rowCollection = response;
               
            })
                }
            else
                {
                logger.logError("Error occur Please try Again");
                }
             });
             
             }

   }


});

