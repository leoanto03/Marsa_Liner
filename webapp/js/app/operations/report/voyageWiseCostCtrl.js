'use strict';
app.controller('voyageWiseCostingCtrl', function($scope, $stateParams, $filter, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, ngDialog) {
    $scope.correction = [];
    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.rowCollection = [];
    $scope.excelBean = [];
    $scope.displayedCollection = [];
    $scope.companyList=[];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon = true;
    $scope.cancelloadingsummary = function() {
        $state.go("app.operations.loading.loadingsummary");
    }
    $scope.robreport = {
        fromDate : '',
        toDate : '',
        requestCorr : '',
        vesselId : '',
        voyageNo : '',
        pol : '',
        pod : '',
        status : '',
        companyCode :'',
        formCode : '',
        robCode: ''
    }
    
    
    $http.get('app/freightmanifest/service').success(function(data) {
        // alert("Service");
         console.log("sector");
         $scope.sectorList=[];
         console.log(data);
         $scope.sectorList = data;
   //      $scope.freightManifest.sectorId = data[0].sectorName;
     }).error(function(data) {
     });
    
    
    
    // export voyage wise costing
    
    $scope.voyageCosting = {
            vesselId : '',
            vesselName : '',
            voyageNo : '',
            fileName :'',
            isEdit : false,
            isCheck : false
        };
    
    
    $scope.exportVoyageCosting = function(bean) {
        
        $scope.voyageCosting.filePath="filePath/VoyageWiseCosting-"+bean.sectorId+".xlsx";
        $scope.voyageCosting.fileName="VoyageWiseCosting-"+bean.sectorId+".xlsx";
        
        if (bean.fromDate != null && bean.fromDate != undefined && bean.fromDate!= "" && bean.toDate  != null && bean.toDate  != undefined && bean.toDate  != "") {
            
            if ( bean.sectorId != null &&  bean.sectorId != undefined &  bean.sectorId != "") {
        
        var url = 'voyageCosting/exportExcelVoyageWise?fromDate=' +bean.fromDate +'&toDate='+ bean.toDate +
        '&service='+ bean.sectorId ;
        $http.get(url).success(function(data) {
            console.log(data);
            console.log(data.fileName);
            if (data.success == true) {
                logger.logSuccess("Report Exported successfully!");
                $("#voyCostXLExport").bind('click', function() {
                });
                $('#voyCostXLExport').simulateClick('click');
               
            }
       }).error(function(data) {
            logger.logError("Error Please Try Again");
           
        });
        
            }
            else{
                
                logger.logError("Please select Service");
                
            }
            
        
        }else{
            
            logger.logError("Please select From date and To Date");
            
        }
        
        
    }
    
    
    

    $scope.defaultvesselist = [];
    $scope.defaultvoyageList = [];

    // Get Vessel dropDown
    var formCode = $('#form_code_id').val();
    $http.post('portCosting/vessel', formCode).success(function(data) {
        $scope.defaultvesselist = data.vesselList;
    });
    
  
    
    $scope.$watch('robreport.voyageNo', function(newValue, oldValue) {
        $scope.portList = [];
        if (newValue != '') {
            $scope.FetchPort($scope.robreport.voyageNo);
        } else {
            $scope.polList = [];
        }
    });
    
    $scope.$watch('robreport.vesselId', function(newValue, oldValue) {
        $scope.robreport.voyageNo = '';
        $scope.voyageList = [];
        if (newValue != '') {
            $scope.onChangeVessel($scope.robreport.vesselId);
            $scope.polList = [];
            $scope.robreport.pol='';
        } 
    });

    $scope.onChangeVessel = function(vesselId) {
        $http.get('app/loadingSummary/getVoyageList?vesselId='+vesselId+'&formCode='+formCode).success(function(data) {
            $scope.voyageList = data.voyageList;
        });
    };

    //Get Pol dropDown 
    $scope.FetchPort = function(voyageNo) {
        
        
        $http.get('app/loadingSummary/voyagePort?voyageCode='+ voyageNo).success(function(datas) {
            $scope.polList= datas.listPolList;
            $scope.podList= datas.listPodList;
            console.log(datas.listPolList);
            console.log(datas.listPodList);
            
            }).error(function(data) {
            });
    
    };
    $scope.requestForCorrection = function(robreport) {
        $scope.robreport = robreport;
        $scope.robreport.reference = formCode;
        var polTemp='';
        var podTemp='';
        /*if ($scope.robreport.pol != null && $scope.robreport.pol != undefined) {
            polTemp=angular.copy($scope.robreport.pol);
            if ($scope.robreport.pol.indexOf("-") != -1) {
                var portArr = $scope.loadingSummary.pol.split("-");
                $scope.loadingSummary.pol = portArr[1];
            }
        }
        if ($scope.loadingSummary.pod != null && $scope.loadingSummary.pod != undefined) {
            podTemp=angular.copy($scope.loadingSummary.pod);
            if ($scope.loadingSummary.pod.indexOf("-") != -1) {
                var portArr = $scope.loadingSummary.pod.split("-");
                $scope.loadingSummary.pod = portArr[1];
            }
        }*/
        $http.post('app/robcod/requestForReport', $scope.robreport).success(function(result) {
            $scope.correction = result.getreportList;
           
        }).error(function(data) {
        });
    }
    //excel export 
    
    $scope.excel = function(){
        debugger;
        var objWholeData = {
                'lforexcel' : $scope.correction,
            }
       
        $http.post("app/robcod/generateExcel", $scope.robreport).success(function(response) {
                if(response){
                    debugger;
                    $("#exportXl").bind('click', function() {
                    });
                    $('#exportXl').simulateClick('click');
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
    
    
    
    
   /* 
    $scope.excel = function() {
        var objWholeData = {
            'lforexcel' : $scope.correction,
        }
        $http.post("app/robcod/generateExcel", $scope.robreport).success(function(response) {
            $('#exportXl').append('<a id="exportXl" stype="display:none" href="filePath/RobReport.xlsx" download="RobReport.xlsx"></a>');
            $("#tbExcelExport").bind('click', function() {
            });
            $('#tbExcelExport').simulateClick('click');
            $scope.requestForCorrection($scope.robreport);
        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });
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
    };*/
    /*
    $scope.excelDetail = function() {

        $http.post('app/loadingSummary/correctionExcel', $scope.loadingSummary).success(function(response) {
            $('#exportDtlxl').append('<a id="excelExport" stype="display:none" href="filePath/CorrectionAdvice.xlsx" download="CorrectionAdvice.xlsx"></a>');
            $("#excelExport").bind('click', function() {
            });
            $('#excelExport').simulateClick('click');
            $scope.requestForCorrection($scope.loadingSummary);
        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });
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
    };
    $scope.loadSubList=function(rowIndex){
        if(!$scope.correction[rowIndex].isSubList){
                $scope.correction[rowIndex].isSubList=true;
        }else{
            $scope.correction[rowIndex].isSubList=false;
        }
        
      };*/
});
