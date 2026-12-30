'use strict';
app.controller('stackusagecareportListCtrl', function($scope, $stateParams, $filter, $rootScope, $http, $location, logger, utilsService,
        $state, sharedProperties, $window, ngDialog) {
    $scope.correction = [];
    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.rowCollection = [];
    $scope.excelBean = [];
    $scope.displayedCollection = [];
    $scope.displayedCollection1 = [];

    $scope.companyList=[];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon = true;
    $scope.cancelloadingsummary = function() {
        $state.go("app.operations.loading.loadingsummary");
    }
    $scope.loadingSummary = {
        fromDate : '',
        toDate : '',
        requestCorr : '',
        vesselId : '',
        voyageNo : '',
        pol : '',
        pod : '',
        status : 'B',
        companyCode :'',
        correctionId : '',
        formCode : '',
    }

    $scope.defaultvesselist = [];
    $scope.defaultvoyageList = [];

    // Get Vessel dropDown
    var formCode = $('#form_code_id').val();
    $http.post('portCosting/vessel', formCode).success(function(data) {
        $scope.defaultvesselist = data.vesselList;
    });
    
    $http.get('app/commonUtility/getSectorCompany').success(function(data) {
        $scope.companyList = data;
    });
    
    $scope.getAllPol = function(){
        if($scope.loadingSummary.vesselId==""){
            $http.post('app/loadingSummary/getAllPol', formCode).success(function(response) {
                $scope.polList = response.listPolList;
            });
        }else{
            $scope.polList = [];
        }
    };
    
    $scope.$watch('loadingSummary.voyageNo', function(newValue, oldValue) {
        $scope.portList = [];
        if (newValue != '') {
            $scope.FetchPort($scope.loadingSummary.voyageNo);
        } else {
            $scope.polList = [];
        }
    });
    
    $scope.$watch('loadingSummary.vesselId', function(newValue, oldValue) {
        $scope.loadingSummary.voyageNo = '';
        $scope.voyageList = [];
        if (newValue != '') {
            $scope.onChangeVessel($scope.loadingSummary.vesselId);
            $scope.polList = [];
            $scope.podList = [];

            $scope.loadingSummary.pol='';
            $scope.loadingSummary.pod='';

        } else {
            $scope.getAllPol();
        }
    });

    $scope.onChangeVessel = function(vesselId) {
        $http.get('app/loadingSummary/getVoyageList?vesselId='+vesselId+'&formCode='+formCode).success(function(data) {
            $scope.voyageList = data.voyageList;
        });
    };

    //Get Pol dropDown 
    $scope.FetchPort = function(voyageNo) {
        $http.post('booking/summary/pol', voyageNo).success(function(data) {
            $scope.hansonpol = [];
            angular.forEach(data.polList, function(value, key) {
                $scope.hansonpol.push(value.id);
            });
            $scope.polList = angular.copy($scope.hansonpol);
        });
        
    $http.post('booking/summary/pod', voyageNo).success(function(data) {
            $scope.hansonpod = [];
            angular.forEach(data.podList, function(value, key) {
                $scope.hansonpod.push(value.id);
            });
            $scope.podList = angular.copy($scope.hansonpod);
        });
    };
    
    
    
    
    //LIST
   /* $scope.getList = function() {
                    $http.post('app/stackusageca/list',$scope.loadingSummary).success(function(response) {
                            $scope.correction = response;
                     
                    })
};
              $scope.getList();*/
              
              
             
              //LIST
  $scope.getsubList = function() {
                              $http.post('app/stackusageca/sublist',$scope.loadingSummary).success(function(response) {
                                      $scope.objcorrection = response;
                               
                              })
          };
                        $scope.getsubList();
                        
                        

                        $scope.onSearchca = function() {
                     
                         $http.post('app/stackusageca/searchlist',$scope.loadingSummary).success(function(datas) {
                                console.log(datas);
                                $scope.correction = datas.searchList;
                                $scope.details = false;
                                }).error(function(datas) {
                            });

                        }
                        $scope.onSearchca();
                        
                        
                        
                        
                        $scope.exportExcel = function(){

                            $http.post('app/stackusageca/ExportExcel', $scope.loadingSummary).success(function(response) {
                                if(response){
                                    debugger;
                                    $("#stackcaExport").bind('click', function() {
                                    });
                                    $('#stackcaExport').simulateClick('click');
                                    logger.logSuccess("Exported successfully!");
                                }else{
                                    logger.logError("Failed to export");
                                }
                                
                            }).error(function(response) {
                                logger.logError("Error Please Try Again");
                            });

                            }


                        $.fn.simulateClick = function() {
                        return this.each(function() {
                            if ('createEvent' in document) {
                                var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                                evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                                this.dispatchEvent(evt);
                            } else {
                                this.click(); // IE
                            }
                        });
                        }

                        
         
    $scope.loadSubListCA=function(rowIndex){
        if(!$scope.correction[rowIndex].isSubList){
                $scope.correction[rowIndex].isSubList=true;
        }else{
            $scope.correction[rowIndex].isSubList=false;
        }
        
      };
});
