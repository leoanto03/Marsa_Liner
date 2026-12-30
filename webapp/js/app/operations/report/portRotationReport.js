'use strict';
app.controller('portRotationReportCtrl', function($scope, $stateParams, $filter, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, ngDialog,$timeout) {
    $scope.correction = [];
    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.rowCollection = [];
    $scope.proforma = []; 
    $scope.performed = []; 
    $scope.proformavs = []; 
    $scope.actualvs = []; 
    $scope.sector = []; 
    $scope.excelBean = [];
    $scope.tableList = [];
    $scope.displayedCollection = [];
    $scope.companyList=[];
    $scope.title ="";
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon = true;
    $("#container").hide();
    $("#container1").hide();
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
        robCode: '',
        sectorId:'',
        sectorCode:'',
        objSectorCodes:[]    
    }
    
    
    $http.get('app/freightmanifest/service').success(function(data) {
        // alert("Service");
         console.log("sector");
         $scope.sectorList=[];
         console.log(data);
         $scope.sectorList = data;
   //      $scope.freightManifest.sectorId = data[0].sectorName;         
         $timeout(function() { 
             
             $("#txtGroupCode").multiselect({
                 maxHeight: 400,
                 includeSelectAllOption: true,
                 selectAllText: 'Select All',
                 enableFiltering: true,
                 enableCaseInsensitiveFiltering: true,
                 filterPlaceholder: 'Search',
                 onChange: function(element, checked) {
                     debugger;
                   var sectorCodes = "";
                   if($scope.robreport.objSectorCodes.length>0){
                       angular.forEach($scope.robreport.objSectorCodes, function (item, key) {
                           debugger;
                           if($scope.robreport.objSectorCodes.length>0){
                               debugger;
                               if($scope.robreport.objSectorCodes[key]!=undefined){
                                   
                                   var companyCode = item.id;
                                   
                                   if(sectorCodes==""){
                                       sectorCodes = item.id;
                                   }else{
                                       sectorCodes +=","+ item.id;
                                   }       
                                   $scope.robreport.sectorId = sectorCodes;
                               }                             
                           }                              
                       });
                   }else{
                       $scope.robreport.sectorId = '';
                   }
                   console.log($scope.robreport.sectorId);
                 }
               });
             $("#txtGroupCode").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
             
             }, 2, false);
     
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
        
        $scope.voyageCosting.filePath="filePath/PortRotationReport.xlsx";
        $scope.voyageCosting.fileName="PortRotationReport.xlsx";
        
        
        
        if (bean.fromDate != null && bean.fromDate != undefined && bean.fromDate!= "" && bean.toDate  != null && bean.toDate  != undefined && bean.toDate  != "") {
            
            if ( bean.sectorId != null &&  bean.sectorId != undefined &  bean.sectorId != "") {
                $scope.getchartData1(bean);
        var url = 'voyageCosting/exportPortRotation?fromDate=' +bean.fromDate +'&toDate='+ bean.toDate +
        '&service='+ bean.sectorId +'&vessel='+ bean.vesselId +'&voyage='+ bean.voyageNo ;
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
    
    
    $scope.reset = function(){
        $scope.robreport.fromDate= "";
        $scope.robreport.toDate= "";
        $scope.robreport.vesselId= "";
        $scope.robreport.voyageNo= "";
               
     }
    
    
    $scope.Search = function(bean) { 
        if (bean.fromDate != null && bean.fromDate != undefined && bean.fromDate!= "" && bean.toDate  != null && bean.toDate  != undefined && bean.toDate  != "") {
             if ( bean.sectorId != null &&  bean.sectorId != undefined &  bean.sectorId != "") {
            $http.get('voyageCosting/getSearchValues?fromDate=' +bean.fromDate +'&toDate='+ bean.toDate +
               '&service='+ bean.sectorId+'&vessel='+ bean.vesselId +'&voyage='+ bean.voyageNo ).success(function(datas) {
                   $scope.tableList = datas.searchChartList; 
                 console.log($scope.tableList);  
                 console.log(datas.searchChartList);  
           }).error(function(data) {
           });
       
            }
            else{ 
                logger.logError("Please select Service"); 
            } 
        }else{ 
            logger.logError("Please select From date and To Date"); 
        }
   
   };
    
 $scope.getchartData = function(bean) {
         $scope.title ="";
         $scope.proforma = []; 
         $scope.performed = []; 
         $scope.proformavs = []; 
         $scope.actualvs = [];
         $scope.sector = [];
         if (bean.fromDate != null && bean.fromDate != undefined && bean.fromDate!= "" && bean.toDate  != null && bean.toDate  != undefined && bean.toDate  != "") {
             
             if ( bean.sectorId != null &&  bean.sectorId != undefined &  bean.sectorId != "") {
        $http.get('voyageCosting/getChartValues?fromDate=' +bean.fromDate +'&toDate='+ bean.toDate +
                '&service='+ bean.sectorId + '&vessel=' + bean.vesselId + '&voyage=' + bean.voyageNo).success(function(datas) {
              $scope.chartvalues= datas.searchChartList; 
              
              $scope.title = "<b>From Date:</b>" + bean.fromDate +", "+ "<b>To Date:</b>" + bean.toDate +
              ", " + "<b>Service</b>"+ bean.sectorId
              if(bean.vesselId !=""){
                  $scope.title = $scope.title +", " +"<b>Vessel:</b> "+bean.vesselId;
              }
              if(bean.voyageNo !=""){
                  $scope.title = $scope.title +", " + "<b>Voyage:</b> "+bean.voyageNo;
              }
              
              console.log(datas.searchChartList); 
              if(datas.searchChartList.length >0){
                 
                  $.each(datas.searchChartList, function( index, value ) {
                      $scope.sector.push(value.sector_id);
                  });
                  
                  $.each(datas.searchChartList, function( index, value ) {
                      $scope.proforma.push(parseInt(value.proforma)/ 24);
                  });
                  
                  $.each(datas.searchChartList, function( index, value ) {
                      $scope.performed.push(parseInt(value.performed));
                  });
                  
                  $.each(datas.searchChartList, function( index, value ) {
                      $scope.proformavs.push(parseInt(value.proformavs));
                  });
                  
                  $.each(datas.searchChartList, function( index, value ) {
                      $scope.actualvs.push(parseInt(value.actualvs));
                  });
                  $("#container").show();
                  $("#container1").hide();
                  $scope.chart();
               }
            }).error(function(data) {
            });
        
             }
             else{ 
                 logger.logError("Please select Service"); 
             } 
         }else{ 
             logger.logError("Please select From date and To Date"); 
         }
    
    };
    
    
    $scope.getchartData1 = function(bean) {
        $scope.title ="";
        $scope.proforma = []; 
        $scope.performed = []; 
        $scope.proformavs = []; 
        $scope.actualvs = [];
        $scope.sector = [];
        if (bean.fromDate != null && bean.fromDate != undefined && bean.fromDate!= "" && bean.toDate  != null && bean.toDate  != undefined && bean.toDate  != "") {
            
            if ( bean.sectorId != null &&  bean.sectorId != undefined &  bean.sectorId != "") {
       $http.get('voyageCosting/getChartValues?fromDate=' +bean.fromDate +'&toDate='+ bean.toDate +
               '&service='+ bean.sectorId + '&vessel=' + bean.vesselId + '&voyage=' + bean.voyageNo).success(function(datas) {
             $scope.chartvalues= datas.searchChartList; 
             
             $scope.title = "<b>From Date:</b>" + bean.fromDate +", "+ "<b>To Date:</b>" + bean.toDate +
             ", " + "<b>Service:</b>"+ bean.sectorId
             
             if(bean.vesselId !=""){
                 $scope.title = $scope.title +", " +"<b>Vessel:</b> "+bean.vesselId;
             }
             if(bean.voyageNo !=""){
                 $scope.title = $scope.title +", " + "<b>Voyage:</b> "+bean.voyageNo;
             }
             
             console.log(datas.searchChartList); 
             if(datas.searchChartList.length >0){
                
                 $.each(datas.searchChartList, function( index, value ) {
                     $scope.sector.push(value.sector_id);
                 });
                 
                 $.each(datas.searchChartList, function( index, value ) {
                     $scope.proforma.push(parseInt(value.proforma)/ 24);
                 });
                 
                 $.each(datas.searchChartList, function( index, value ) {
                     $scope.performed.push(parseInt(value.performed));
                 });
                 
                 $.each(datas.searchChartList, function( index, value ) {
                     $scope.proformavs.push(parseInt(value.proformavs));
                 });
                 
                 $.each(datas.searchChartList, function( index, value ) {
                     $scope.actualvs.push(parseInt(value.actualvs));
                 });
                 $("#container").hide();
                 $("#container1").show();
                 $scope.chart1();
              }
           }).error(function(data) {
           });
       
            }
            else{
                
                logger.logError("Please select Service");
                
            }
            
        
        }else{
            
            logger.logError("Please select From date and To Date");
            
        }
   
   };
    
    $scope.chart = function(){
        Highcharts.chart('container', {
            chart: {
                type: 'column'
            },
            title: {
                text: 'PORT ROTATION',
                align: 'center'
            },
            subtitle: {
                text: $scope.title,
                align: 'center'
            },
            xAxis: {
                categories: $scope.sector,
            },
            yAxis: [{
                min: 0,
                title: {
                    text: 'Days'
                }
            }, {
                title: {
                    text: 'Nm/hr'
                },
                opposite: true
            }],
            legend: {
                shadow: false
            },
            tooltip: {
                shared: true
            },
            plotOptions: {
                column: {
                    grouping: false,
                    shadow: false,
                    borderWidth: 0
                }
            },
            series: [{
                name: 'Proforma Duration',
                color: 'rgba(165,170,217,1)',
                data: $scope.proforma,
                pointPadding: 0.3,
                pointPlacement: -0.2
            }, {
                name: 'Actual Duration',
                color: 'rgba(126,86,134,.9)',
                data: $scope.performed,
                pointPadding: 0.4,
                pointPlacement: -0.2
            }, {
                name: 'Proforma Vessel Speed',
                color: 'rgba(248,161,63,1)',
                data: $scope.proformavs,
                pointPadding: 0.3,
                pointPlacement: 0.2,
                yAxis: 1
            }, {
                name: 'Actual Vessel Speed',
                color: 'rgba(186,60,61,.9)',
                data: $scope.actualvs,
                pointPadding: 0.4,
                pointPlacement: 0.2,
                yAxis: 1
            }]
        }); 
    }
    
    
    
    $scope.chart1 = function(){
    Highcharts.chart('container1', {

        title: {
            text: 'PORT ROTATION',
            align: 'center'
        }, 
        subtitle: {
            text: $scope.title,
            align: 'center'
        },
        yAxis: [{
            min: 0,
            title: {
                text: 'Days'
            }
        }, {
            title: {
                text: 'Nm/hr'
            },
            opposite: true
        }],
        xAxis: {
            categories: $scope.sector,
            align: 'center', 
        },

        legend: {
            layout: 'horizontal',
            align: 'center',
            verticalAlign: 'bottom',
            shadow: false
        },  
        tooltip: {
            shared: true
        },
        plotOptions: {
            line: {
                     dataLabels: {
                        enabled: true,
                        style: {
                            fontSize: '10px'
                          }
                    } ,
                    enableMouseTracking: true
            }
        }, 

        series: [{
            name: 'Proforma Duration',
            color: 'rgba(165,170,217,1)',
            data: $scope.proforma,
         }, {
            name: 'Actual Duration',
            color: 'rgba(126,86,134,.9)',
            data: $scope.performed,
         }, {
            name: 'Proforma Vessel Speed',
            color: 'rgba(248,161,63,1)',
            data: $scope.proformavs,
             yAxis: 1
        }, {
            name: 'Actual Vessel Speed',
            color: 'rgba(186,60,61,.9)',
            data: $scope.actualvs,
             yAxis: 1
        }],

        responsive: {
            rules: [{
                condition: {
                    maxWidth: 500
                },
                chartOptions: {
                    legend: {
                        layout: 'horizontal',
                        align: 'center',
                        verticalAlign: 'bottom'
                    }
                }
            }]
        }

    });
    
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
