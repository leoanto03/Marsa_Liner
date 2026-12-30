app.controller('revenuereportCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,$timeout) {
    $scope.revenueReport={
            vesselId:'',
            voyageId : '',
            vesselli:[],
            voyageli : [],
            slotId : '',
            slotl:'',
            slotname : '',
            filename:''
    };
    $scope.lVoyageList = [];
    $scope.lslotList=[];
    $scope.getVesselList=function(){
      /*  var url='app/utilization/getVesselList';
        $http.get(url).success(function(datas){
            $scope.lVesselList=datas.vesselList;
            if($scope.lVesselList.length > 0){
                $scope.revenueReport.vesselId = $scope.lVesselList[0].id;
              }
        }).error(function(datas){
            logger.logError("Error");
        });*/

var url='app/commonUtility/getSector';
        $http.get(url).success(function(datas){
	
            $scope.lsectorList=datas.lCommonUtilityBean;
            if($scope.lsectorList.length > 0){
                $scope.revenueReport.sectorId = $scope.lsectorList[0].id;
              }
        }).error(function(datas){
            logger.logError("Error");
        });
        $http.get('app/utilization/slotList').success(function(result) {
            $scope.lslotList = result.slotList;
            console.log($scope.lslotList);
            $scope.revenueReport.slotId='0';
        }).error(function(datas){
            logger.logError("Error");
        });
    };
    $scope.getVesselList();
    $scope.vPortList = [];
    $scope.tempVPortList =[];
    $scope.vesselCapacity="";
    $scope.vesselWeight="";
    $scope.vesselSector="";
    
    // For Utilization report
    
    $scope.lVoyageListNew = [];
     $scope.lVesselListNew = [];
    $scope.lslotListNew =[];
    
    $http.get('app/utilization/slotList').success(function(datas) {
			 $scope.lslotListNew = datas.slotList;
			 console.log(datas.slotList);
		// Filter out the object
		$scope.lslotListNew = $scope.lslotListNew.filter(item => item.text !== 'All');
			//POL ISO list
			$timeout(function() { // You might need this timeout to be sure
				// its run after DOM render.
				$("#slot_id").multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						console.log(element);
						var ct = "";
						if ($scope.lslotListNew.length > 0) {
							$scope.revenueReport.slotId = '';
							angular.forEach($scope.revenueReport.slotl, function(item, key) {
								if (ct == "") {
									ct = "'" + item.id + "'";
								} else {
									ct += ",'" + item.id + "'";
								}
								$scope.revenueReport.slotId = ct;
							});
						}

						else {
							$scope.lslotListNew = [];
							$scope.lslotListNew = 'Select';
						}
					}
				});
				$("#slot_id").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
			}, 2, false);

		}).error(function(data) {

		});
		
		//For Utilization report end
    
    
	$scope.vesselPerfChartData = function() {
		var url = 'app/utilization/getVoyageList?vesselId=' + $scope.revenueReport.vesselId+'&sector='+$scope.revenueReport.sectorId;
		$http.get(url).success(function(datas) {
			console.log(datas);
			$('.LoadingIndicator').show();

			$scope.lVoyageList = datas.chartBean.chartLabel;
			
			angular.forEach($scope.lVoyageList, function(item, key) {
				var templist = {
					id: item,
					text: item
				}
				$scope.lVoyageListNew.push(templist);

			});

			$timeout(function() { 
				$("#voy_id").multiselect('destroy').multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						console.log(element);
						var ct = "";
						if ($scope.lVoyageListNew.length > 0) {
							$scope.revenueReport.voyageId = '';
							angular.forEach($scope.revenueReport.voyageli, function(item, key) {
								if (ct == "") {
									ct = "'" + item.id + "'";
								} else {
									ct += ",'" + item.id + "'";
								}
								$scope.revenueReport.voyageId = ct;
							});
						}

						else {
							$scope.lVoyageListNew = [];
							$scope.lVoyageListNew = 'Select';
						}
					}
				});
				$("#voy_id").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
			}, 10, false);


			$('.LoadingIndicator').hide();


		}).error(function(datas) {
			logger.logError("Error");
		});

	}
     $scope.servicePerfChartData=function(){
        var url='app/utilization/getServiceVoyageList?serviceId='+$scope.revenueReport.sectorId;
        $http.get(url).success(function(datas){
            console.log(datas);
          //  $('.LoadingIndicator').show();
         
      $scope.lVesselListNew=datas.vesselList;
//            if($scope.lVesselList.length > 0){
//                $scope.revenueReport.vesselId = $scope.lVesselList[0].id;
//              }
      
			$timeout(function() {
				
				$("#ves_id").multiselect('destroy').multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						console.log(element);
						var ct = "";
						if ($scope.lVesselListNew.length > 0) {
							$scope.revenueReport.vesselId = '';
							angular.forEach($scope.revenueReport.vesselli, function(item, key) {
								if (ct == "") {
									ct = "'" + item.id + "'";
								} else {
									ct += ",'" + item.id + "'";
								}
								$scope.revenueReport.vesselId = ct;
							});
							$scope.vesselPerfChartData();
						} else {
							$scope.lVesselListNew = [];
							$scope.lVesselListNew = 'Select';
						}
					}
				});
				$("#ves_id").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
			}, 5, false);

                
           //     $('.LoadingIndicator').hide();
            
           
        }).error(function(datas){
            logger.logError("Error");
        });
    
    }
    
$scope.$watch('revenueReport.sectorId',function(newValue,oldValue){
        if(newValue!=''&&newValue!=null){
            $scope.servicePerfChartData();
        }
    });    

    $scope.$watch('revenueReport.slotId',function(newValue,oldValue){
        if(newValue!=''&&newValue!=null){
            $scope.vesselPerfChartData();
        }
    });
    
    $scope.$watch('revenueReport.voyageId',function(newValue,oldValue){
        if(newValue!=''&&newValue!=null){
            for(var index in $scope.vPortList){
                var voyageId = $scope.vPortList[index].voyage;
                if($scope.revenueReport.voyageId == voyageId){
                    $scope.createPBarChart('portUtilInProgressBar',$scope.vPortList[index].portChartLabel,$scope.vPortList[index].portChartMeasures);
                    break;
                }
            }
        }
    });
 
    
    var pbarChart;
    $scope.pisIntialized = false;
    $scope.createPBarChart = function(id, barLabel, barData){
        if(!$scope.pisIntialized){
            $scope.pisIntialized = true;
            var surveryInProgressBar=document.getElementById(id).getContext("2d");
            var gradient = surveryInProgressBar.createLinearGradient(0, 0, 0, 400);
            gradient.addColorStop(0, 'rgb(255,78,80)');   
            gradient.addColorStop(1, 'rgb(249,212,35)');
            var surveryInProgressBarData = {
                labels: barLabel,
                datasets: [
                    {
                        label: "Completed",
                        fillColor:gradient,
                        strokeColor: "rgba(111,166,215,1)",
                        highlightStroke: "rgba(111,166,215,1)",
                        data: barData
                    }
                ]
            };
            var surveryInProgressBar=document.getElementById(id).getContext("2d");
            pbarChart= new Chart(surveryInProgressBar).Bar(surveryInProgressBarData,{
            pointDotRadius: 10,
            scaleOverride:true,
            scaleStartValue:0,
            scaleStepWidth:10,
            scaleSteps:10
        });
      }else{
          pbarChart.destroy();
          $scope.pisIntialized = false;
          $scope.createPBarChart(id,barLabel,barData);
      } 
    };
    function editMethod(id){
        console.log("Bharath"+id);
    };
    
    $scope.excelExport="assets/excelDocument/"+$scope.revenueReport.vesselId+"_utillizationReport.xlsx";
    $scope.excelExportFileName=$scope.revenueReport.vesselId+"_utillizationReport.xlsx";
    
    
    $scope.exportExcel = function(){           
        var ifSel = false;
        if ($scope.revenueReport.vesselId == '') {
        	logger.logError("Please select Vessel"); 
          }else if ($scope.revenueReport.voyageId == '') {
        	  logger.logError("Please select Voyage"); 
           }else{
                ifSel=true;
            }
        if(ifSel){         
        	 var d = new Date();
             var n = d.getMinutes();
             var s = d.getSeconds();
             var mon=Number(d.getMonth())+1;
             var day=d.getDate();
             var yr=d.getFullYear();
             var ms=d.getMilliseconds();
             
            
             
       $scope.filename="RevenueReport"+day+""+mon+""+yr+""+n+""+s+""+ms+".xls";
             
       $scope.revenueReport.filename="RevenueReport"+day+""+mon+""+yr+""+n+""+s+""+ms;
        	
            $http.post('app/freightmanifest/excelexportRevenueReport',$scope.revenueReport).success(function(data) {
                if (data.success == true) {
                	 
                    $('#exportXl').remove();
                    $('.excel').append('<div id="exportXl"></div>');
                            var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                        
                           $('#exportXl').append(file);
                           $("#tbExcelExport").bind('click', function() {
                           });
                           $('#tbExcelExport').simulateClick('click');
                     logger.logSuccess("Exported successfully!");
              
                }else{
                    logger.logError("Failed to Export!..");
                }
               $scope.isExportingData = false; 
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.isExportingData = false;
            });
        }
    
};

    $scope.exportExcel1 = function(){
            var url='app/freightmanifest/excelexportRevenueReport?voyageId='+$scope.revenueReport.voyageli+'&sectorId='+$scope.revenueReport.sectorId;
            $http.post(url).success(function(data) {
                if(data.success){
                    $('#VUExport').children("a").remove();
                    $('#VUExport').append('<a id="excelExport" stype="display:none" href="'+data.message+'" download></a>');
                    $("#excelExport").bind('click', function() {
                    });
                    $('#excelExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logSuccess("Failed to export");
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
    };
$scope.utilizationExportExcel = function(){
	
	         var d = new Date();
         var n = d.getMinutes();
         var s = d.getSeconds();
         var mon=Number(d.getMonth())+1;
         var day=d.getDate();
         var yr=d.getFullYear();
         var ms=d.getMilliseconds();
         $scope.rsbean = {
                 fileName : ''
         }
         
         $scope.filename="Utilization_w_ROB"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
        
    $http.post('app/utilization/utilizationExportExcel?vesselId='+$scope.revenueReport.vesselId+'&voyageId='+$scope.revenueReport.voyageId+'&slotId='+$scope.revenueReport.slotId+'&filename='+$scope.filename).success(function(data) {
            if(data){
	$('#VUExport').children("a").remove();
                    $('#VUExport').append('<a id="excelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>');
                    $("#excelExport").bind('click', function() {
                    });
                    $('#excelExport').simulateClick('click');



	            
                logger.logSuccess("Exported successfully!");
            }else{
                logger.logError("Failed to export");
            }
        });
     
    }

$scope.performaExportExcel = function(){
	
	         var d = new Date();
         var n = d.getMinutes();
         var s = d.getSeconds();
         var mon=Number(d.getMonth())+1;
         var day=d.getDate();
         var yr=d.getFullYear();
         var ms=d.getMilliseconds();
         $scope.rsbean = {
                 fileName : ''
         }
         
         $scope.filename="PROFORMA_RVC"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
        
    $http.post('app/utilization/performaExportExcel?sectorId='+$scope.revenueReport.sectorId+'&vesselId='+$scope.revenueReport.vesselId+'&voyageId='+$scope.revenueReport.voyageId+'&slotId='+$scope.revenueReport.slotId+'&filename='+$scope.filename).success(function(data) {
            if(data){
	$('#VUExport').children("a").remove();
                    $('#VUExport').append('<a id="excelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>');
                    $("#excelExport").bind('click', function() {
                    });
                    $('#excelExport').simulateClick('click');



	            
                logger.logSuccess("Exported successfully!");
            }else{
                logger.logError("Failed to export");
            }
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
    };
});

   