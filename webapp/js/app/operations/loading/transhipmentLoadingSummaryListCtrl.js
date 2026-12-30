
'use strict';

app.controller('transhipmentLoadingSummaryListCtrl', function(sharedProperties, $scope, $timeout, $rootScope, $http, $location, $state, logger, $log, ngDialog, $modal, utilsService, $window, $filter, $controller) {

    $scope.hideAddIcon=true;
    $scope.hideUploadIcon=true;
    $scope.hideEditIcon=true;
    $scope.hideBreadcrumb=true;
    $scope.pageCounters = [10, 25, 50, 100, 500, 1000 ];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;   
    $scope.rowCollection = [];
    $scope.transhipmentLoadingSummary = {
        vessel : '',
        fpod : '',
        pol: '',
        voyage: '',
        pot: '',
        customer: '',
        noofinstallment: '1',
        typeofcontainer: '',
        fromdate: '',
        todate: '',
        fileName:''
    };
    
    
        $('#fromdateDate').datetimepicker({
            format : 'DD/MM/YYYY'
        })
         $("#fromdateDate").on("dp.change", function(e) {
             $scope.transhipmentLoadingSummary.fromdate= $("#fromdate").val();
         });

        $('#todateDate').datetimepicker({
            format : 'DD/MM/YYYY'
        })
        $("#todateDate").on("dp.change", function(e) {
            $scope.transhipmentLoadingSummary.todate= $("#todate").val();
        });
        
        
        $scope.getDropdownvalue = function() {

            
            //Get Vessel dropDown
            $http.get('app/transLoadingSummaryController/getVessel').success(function(data) {
                console.log(data.vesselList);
                $scope.vesselList = data.vesselList;
            });
            
            $http.get('app/transLoadingSummaryController/getCustomer').success(function(data) {
                console.log("data.customerList");
                console.log(data.customerList);
                $scope.customerList = data.customerList;
            });
            
            $http.get('app/transLoadingSummaryController/getPort').success(function(data) {
                $scope.potList = data.portList;
                $scope.polList = data.portList;
                $scope.fpodList = data.portList;
            });

        };
        
        $scope.$watch('transhipmentLoadingSummary.vessel', function(newValue, oldValue) {
            $scope.transhipmentLoadingSummary.voyageNo = ''
            $scope.voyageList = [];
            if(newValue != ''){
                $scope.onChangeVessel($scope.transhipmentLoadingSummary.vessel);
            }
        });
        
      //Get Voyage dropDown
        $scope.onChangeVessel = function(vessel) {
            var url = 'app/commonUtility/voyageList?vesselCode='+vessel ;
            $http.get(url).success(function(datas) {            
                if(datas.voyageList.length>0){
                    $scope.voyageList = datas;                    
                }else{
                    $scope.voyageList = [];
                    $scope.voyageList = 'Select';
                }   
            });
        };  
        
        $scope.getDropdownvalue();    
        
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
        
 
        $scope.exportData = function() {
            
            if( $scope.transhipmentLoadingSummary.vessel =='' && $scope.transhipmentLoadingSummary.voyage =='' && $scope.transhipmentLoadingSummary.pol ==''){
                logger.logError("Select search Criteria");
            }else if($scope.transhipmentLoadingSummary.vessel =='' ){
                logger.logError("Select Vessel");
            }
            else if($scope.transhipmentLoadingSummary.voyage =='' ){
                logger.logError("Select Voyage");
            }
    else{  
                $http.post('app/transLoadingSummaryController/getDpwEdiTxtFile',$scope.transhipmentLoadingSummary).success(function(result) {
                    console.log(result);
                        $("#tbPdfExport").bind('click', function() {
                            //  alert('clicked');

                        });
                        $('#tbPdfExport').simulateClick('click');
                    
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
         };  
         
        }
        
$scope.discharge = function() {
            
            if( $scope.transhipmentLoadingSummary.vessel =='' && $scope.transhipmentLoadingSummary.voyage =='' && $scope.transhipmentLoadingSummary.pol ==''){
                logger.logError("Select search Criteria");
            }else if($scope.transhipmentLoadingSummary.vessel =='' ){
                logger.logError("Select Vessel");
            }
            else if($scope.transhipmentLoadingSummary.voyage =='' ){
                logger.logError("Select Voyage");
            }
            else{  
                $http.post('app/transLoadingSummaryController/getDischargeTxtFile',$scope.transhipmentLoadingSummary).success(function(result) {
                    console.log(result);
                        $("#tbDischargeExport").bind('click', function() {
                        });
                        $('#tbDischargeExport').simulateClick('click');
                    
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
         };  
         
        }
  

$scope.exportCSV = function() {
    
    if( $scope.transhipmentLoadingSummary.vessel =='' && $scope.transhipmentLoadingSummary.voyage =='' && $scope.transhipmentLoadingSummary.pol ==''){
        logger.logError("Select search Criteria");
    }else if($scope.transhipmentLoadingSummary.vessel =='' ){
        logger.logError("Select Vessel");
    }
    else if($scope.transhipmentLoadingSummary.voyage =='' ){
        logger.logError("Select Voyage");
    }
    else{  
        $http.post('app/transLoadingSummaryController/exportCSV',$scope.transhipmentLoadingSummary).success(function(result) {
            console.log(result);
                $("#csvfileexport").bind('click', function() {
                });
                $('#csvfileexport').simulateClick('click');
            
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
 };  
 
}
        
  
        
        
    });
        

