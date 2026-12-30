app.controller('worstPerformanceCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,$timeout,validationService, toaster) {
    
    $scope.itemsByPage = 150;
    
    $scope.vesselPerf={
            fromDate : '',
            toDate : '',
            vesselCode : '',
            voyageCode : '',
            portCode : '',
            portISO : '',
            portCodeISO : '',
            objSectorCodes : [],
            service:''
    }
    
    $scope.vesselList = [];
    $scope.voaygeList = [];
    $scope.rowCollection = [];
    $scope.chartData = [];
    $scope.serviceList=[];
    $scope.port=[];
    $scope.waitingTime=[];
    $scope.idleBerth=[];
    $scope.idlePostTime=[];
    $scope.idleUnBerth=[];
    $scope.terminalProd=[];
    $scope.berthProd=[];
    $scope.totLoad=[];
    $scope.totDischarge=[];
    $scope.loadtotal20=[];
    $scope.bmph=[];
    $scope.cmph=[];
    $scope.loadtotal40=[];
    $scope.dischargetotal20=[];
    $scope.dischargetotal40=[];
    $scope.berthingDelay=[];
    $scope.shiftingDelay=[];
    $scope.sectorValues = [];
    $scope.portStay = [];
    $scope.berthStay = [];
    $scope.totalMoves = [];
    $scope.loadteus = [];
    $scope.dischargeteus = [];
    $scope.totalTeus = [];
    $scope.loadtonnage = [];
    $scope.disctonnage = [];
    $scope.totaltonnage = [];
    $scope.title = "";
    
    $scope.orderAscending1 = true;
    $scope.orderAscending2 = true;
    $scope.orderAscending3 = true;
    $scope.orderAscending4 = true;
    $scope.orderAscending5 = true;
    $scope.orderAscending6 = true;
    
    $("#toggle1").hide();
    $("#toggle2").hide();
    $("#toggle3").hide();
    $("#toggle4").hide();
    $("#toggle5").hide();
    $("#toggle6").hide();
    $("#toggle7").hide();
    
    $("#container1").hide();
    $("#container2").hide();
    $("#container3").hide();
    $("#container4").hide();
    $("#container5").hide();
    $("#container6").hide();
    $("#container7").hide();
    
    $("#prodButton").hide();
    $("#sailButton").hide();
    $("#idlePostButton").hide();
    $("#portStayButton").hide();
    $("#birthStayButton").hide();
    $("#teusButton").hide();
    
    $("#prodbackButton").hide();
    $("#sailbackButton").hide();
    $("#idlePostbackButton").hide();
    $("#portStaybackButton").hide();
    $("#birthStayBackButton").hide();  
    $("#teusBackButton").hide();
    
    $scope.xAxis = "";
    
    $scope.berthDelayPort = [];
    $scope.prodPort = [];
    $scope.sailingPort = [];
    $scope.idlePort = [];
    $scope.portStayPort = [];
    $scope.berthStayPort = [];
    $scope.teusPort = [];
    
    $scope.berthDelayDrilldown = [];
    $scope.productivityDrilldown = [];
    $scope.sailingDrilldown = [];
    $scope.idleTimeDrilldown = [];
    $scope.portStayDrilldown = [];
    $scope.berthStayDrilldown = [];
    $scope.teusDrilldown = [];
    $scope.dropDownList=function(){
        $http.post('app/operations/arrivalreport/vesselList').success(function(arrivalReportResultBean) {
            $scope.vesselList = arrivalReportResultBean.vesselList;
            $scope.optrList = arrivalReportResultBean.vslOptrList;
        }).error(function(data) {
            //logger.logError("Error Please Try Again");
        });
        
        
    };
    
    $scope.dropDownList();
    
     
    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1; // January is 0!

    var yyyy = today.getFullYear();
    if (dd < 10) {
        dd = '0' + dd
    }
    if (mm < 10) {
        mm = '0' + mm
    }
    var today = dd + '/' + mm + '/' + yyyy;
    
    $timeout(function() {
        $("#fromDate").datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false
        })
    }, 500);
    
    $timeout(function() {
        $("#toDate").datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false
        })
    }, 500);
    
    $scope.vesselPerf.fromDate = today;  
    $scope.vesselPerf.toDate = today; 
    
    $scope.polList = [];
    $http.get('app/commonUtility/getPortList').success(function(datas) {
        $scope.polList = datas;
    });
    
    $scope.portISOList = [];
    $http.get('app/commonUtility/getPortISO_portList').success(function(datas) {
        $scope.portISOList = datas;
    }).error(function(datas) {
    });
    
    $http.get('app/commonUtility/getSector').success(function(datas) {
        $scope.serviceList=[];
        $scope.serviceList = datas.commonUtilityBean;
        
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
                  if($scope.vesselPerf.objSectorCodes.length>0){
                      angular.forEach($scope.vesselPerf.objSectorCodes, function (item, key) {
                          debugger;
                          if($scope.vesselPerf.objSectorCodes.length>0){
                              debugger;
                              if($scope.vesselPerf.objSectorCodes[key]!=undefined){
                                  
                                  var companyCode = item.id;
                                  
                                  if (sectorCodes == "") {
                                      sectorCodes = "" + item.id + "";
                                  } else {
                                      sectorCodes += "," + item.id + "";
                                  }
                                  $scope.vesselPerf.service = sectorCodes; 
                              }                             
                          }                              
                      });
                  }else{
                      $scope.vesselPerf.service = '';
                  }
                  console.log($scope.vesselPerf.service);
                }
              });
            $("#txtGroupCode").multiselect('refresh');
            $("#txtGroupCode").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
        }, 2, false);
        
     }).error(function(datas) {
    });

    $scope.$watch('vesselPerf.portISO',function(newValue,oldValue){
        $scope.vesselPerf.portCodeISO = '';
        if(newValue != '' && newValue != null){
            angular.forEach($scope.portISOList, function (item, key){
                if(newValue == item.id)
                    $scope.vesselPerf.portCodeISO = item.text;
                    
            });
        }
    });
    
 
    //vessel by port 
    $scope.$watch('vesselPerf.portCode',function(newValue,oldValue){ 
        
        if(newValue != '' && newValue != null){
            var url='app/operations/arrivalreport/vesselListByPort?port='+newValue; 
           $http.get(url).success(function(data) {
               $scope.vesselList = data.vesselList;
            }).error(function(data) {
            });
       }
   });
    
    $scope.$watch('vesselPerf.vesselId',function(newValue,oldValue){
        if(newValue!=''&&newValue!=null){
            $scope.vesselPerfChartData();
        }
    });
    
    $scope.reset = function(){
        $scope.vesselPerf.vesselCode=""; 
        $scope.vesselPerf.voyageCode="";
        $scope.vesselPerf.portCode="";
        $scope.vesselPerf.portISO="";
        $scope.vesselPerf.toDate="";  
        $scope.vesselPerf.fromDate=""; 
        $scope.vesselPerf.vesselOptr="";
    }
 
    
     $scope.chartfunction1 = function(){ 
        $scope.title = "";
        $scope.sectorValues = [];
        $scope.vesselPerf.fromDate = $('#txtfromDate').val();
        $scope.vesselPerf.toDate = $('#txttoDate').val();
        $scope.title="<b>From Date:</b> " + $scope.vesselPerf.fromDate + ", "+"<b>To Date:</b> " + $scope.vesselPerf.toDate;
        if($scope.vesselPerf.fromDate!= "" && $scope.vesselPerf.toDate!= ""){
            $http.post('app/operations/arrivalreport/worstPerformerChart',$scope.vesselPerf).success(function(response) { 
                 
                  
                if($scope.vesselPerf.objSectorCodes.length != 0){
                    $.each($scope.vesselPerf.objSectorCodes, function( index, value ) {
                        $scope.sectorValues.push(value.sectorCode);
                    });
                    let sectorValuesAsString = $scope.sectorValues.join(', ');
                    if(sectorValuesAsString.length > 50) {
						sectorValuesAsString = sectorValuesAsString.slice(0, 45).concat("...");
					}
					console.log("ADDED LOG : " + sectorValuesAsString);
                    $scope.title = $scope.title +", " + "<b>Service:</b> "+sectorValuesAsString;
                }
                
                console.log($scope.title);
                $scope.port=[];
                $scope.idleBerth=[];
                $scope.idlePostTime=[]; 
                $scope.berthingDelay=[];
                $scope.berthProd=[]; 
                $scope.portStay = [];
                $scope.berthStay = []; 
                $scope.totalTeus = []; 
                
                $scope.berthDelayPort = [];
                $scope.prodPort = [];
                $scope.sailingPort = [];
                $scope.idlePort = [];
                $scope.portStayPort = [];
                $scope.berthStayPort = [];
                $scope.chartData = response.searchListdata;
                 $scope.xAxis = response.xAxisText;
                 $scope.tootip = ''; 
                 $scope.berthDelayDrilldown = [];
                 $scope.productivityDrilldown = [];
                 $scope.sailingDrilldown = [];
                 $scope.idleTimeDrilldown = [];
                 $scope.portStayDrilldown = [];
                 $scope.berthStayDrilldown = [];
                 $scope.teusDrilldown = [];
                 if(response.searchListdata.length >0){
                    var colors = ['#FFA07A', '#98FB98', '#DDA0DD', '#87CEEB', '#FFD700', '#B0E0E6', '#FF6347', '#C71585', '#00FA9A', '#F08080'];
					var colorIndex = 0;
                     // berthing delay
                     for(i=0;i<response.searchList.length;i++){
                         var array = [];
                         for(j=0;j<response.searchListdata.length;j++){
                             if(response.searchList[i].portCode == response.searchListdata[j].portCode){
									
                                 array.push({
							                name: response.searchListdata[j].voyageCode,
							                y: response.searchListdata[j].berthingDelay1,
							                color: colors[colorIndex],
							                anchoredDate: response.searchListdata[j].anchored
							            });
							            
							     colorIndex = (colorIndex + 1) % colors.length; // Move to the next color, and loop if needed
                              }
                         } 
                      /* array.sort((a, b) => {
					        if (a.name !== b.name) {
					            return b.name.localeCompare(a.name);
					        } else {
					            return b.y - a.y;
					        }
					    });
					  */
						 
					    
					    console.log(array); 
					    
					     
                         $scope.berthDelayDrilldown.push({
                             name:response.searchList[i].portCode,
                             id:response.searchList[i].portCode,
                             data:array, 
                         })
                     } 
                     // productivity 
                     var colors1 = ['#FFA07A', '#98FB98', '#DDA0DD', '#87CEEB', '#FFD700', '#B0E0E6', '#FF6347', '#C71585', '#00FA9A', '#F08080'];
					var colorIndex1 = 0;
					var groupedData = {};
                     for(i=0;i<response.searchList.length;i++){
                         var array = [];
                         for(j=0;j<response.searchListdata.length;j++){
                             if(response.searchList[i].portCode == response.searchListdata[j].portCode){
	
										array.push({
							                name: response.searchListdata[j].voyageCode,
							                y: response.searchListdata[j].berthProd,
							                color: colors1[colorIndex1]
							            });
							            
							     colorIndex1 = (colorIndex1 + 1) % colors1.length;
                                 
                              }
                         } 
					     /*array.sort((a, b) => {
					        if (a.name !== b.name) {
					            return b.name.localeCompare(a.name);
					        } else {
					            return b.y - a.y;
					        }
					    });*/
                          $scope.productivityDrilldown.push({
                             name:response.searchList[i].portCode,
                             id:response.searchList[i].portCode,
                             data:array, 
                         })
                     } 
                     
                  // sailing delay 
                    var colors2 = ['#FFA07A', '#98FB98', '#DDA0DD', '#87CEEB', '#FFD700', '#B0E0E6', '#FF6347', '#C71585', '#00FA9A', '#F08080'];
					var colorIndex2 = 0;
                     for(i=0;i<response.searchList.length;i++){
                         var array = [];
                         for(j=0;j<response.searchListdata.length;j++){
                             if(response.searchList[i].portCode == response.searchListdata[j].portCode){
	
										array.push({
							                name: response.searchListdata[j].voyageCode,
							                y: response.searchListdata[j].idleBerth,
							                color: colors2[colorIndex2]
							            });
							            
							     colorIndex2 = (colorIndex2 + 1) % colors2.length;
                               }
                         } 
  					    /* array.sort((a, b) => {
					        if (a.name !== b.name) {
					            return b.name.localeCompare(a.name);
					        } else {
					            return b.y - a.y;
					        }
					    }); */                      
                         $scope.sailingDrilldown.push({
                             name:response.searchList[i].portCode,
                             id:response.searchList[i].portCode,
                             data:array, 
                         })
                     } 
                     
                  // idle Post Time  
                   var colors3 = ['#FFA07A', '#98FB98', '#DDA0DD', '#87CEEB', '#FFD700', '#B0E0E6', '#FF6347', '#C71585', '#00FA9A', '#F08080'];
					var colorIndex3 = 0;
                     for(i=0;i<response.searchList.length;i++){
                         var array = [];
                         for(j=0;j<response.searchListdata.length;j++){
                             if(response.searchList[i].portCode == response.searchListdata[j].portCode){
	
								array.push({
							                name: response.searchListdata[j].voyageCode,
							                y: response.searchListdata[j].idlePostTime,
							                color: colors3[colorIndex3]
							            });
							            
							     colorIndex3 = (colorIndex3 + 1) % colors3.length;
                               }
                         } 
 					     /*array.sort((a, b) => {
					        if (a.name !== b.name) {
					            return b.name.localeCompare(a.name);
					        } else {
					            return b.y - a.y;
					        }
					    });*/                        
                         $scope.idleTimeDrilldown.push({
                             name:response.searchList[i].portCode,
                             id:response.searchList[i].portCode,
                             data:array, 
                         })
                     }
                     
                  // port Stay  
                  
                   var colors4 = ['#FFA07A', '#98FB98', '#DDA0DD', '#87CEEB', '#FFD700', '#B0E0E6', '#FF6347', '#C71585', '#00FA9A', '#F08080'];
					var colorIndex4 = 0;
                     for(i=0;i<response.searchList.length;i++){
                         var array = [];
                         for(j=0;j<response.searchListdata.length;j++){
                             if(response.searchList[i].portCode == response.searchListdata[j].portCode){
	
								array.push({
							                name: response.searchListdata[j].voyageCode,
							                y: response.searchListdata[j].portStay,
							                color: colors4[colorIndex4]
							            });
							            
							     colorIndex4 = (colorIndex4 + 1) % colors4.length;
                               }
                         } 
 					     /*array.sort((a, b) => {
					        if (a.name !== b.name) {
					            return b.name.localeCompare(a.name);
					        } else {
					            return b.y - a.y;
					        }
					    }); */                       
                         $scope.portStayDrilldown.push({
                             name:response.searchList[i].portCode,
                             id:response.searchList[i].portCode,
                             data:array, 
                         })
                     }
                     
                  // berth Stay  
                   var colors5 = ['#FFA07A', '#98FB98', '#DDA0DD', '#87CEEB', '#FFD700', '#B0E0E6', '#FF6347', '#C71585', '#00FA9A', '#F08080'];
					var colorIndex5 = 0;
                     for(i=0;i<response.searchList.length;i++){
                         var array = [];
                         for(j=0;j<response.searchListdata.length;j++){
                             if(response.searchList[i].portCode == response.searchListdata[j].portCode){
	
								array.push({
							                name: response.searchListdata[j].voyageCode,
							                y: response.searchListdata[j].berthStay,
							                color: colors5[colorIndex5]
							            });
							            
							     colorIndex5 = (colorIndex5 + 1) % colors5.length;
                               }
                         } 
					     /*array.sort((a, b) => {
					        if (a.name !== b.name) {
					            return b.name.localeCompare(a.name);
					        } else {
					            return b.y - a.y;
					        }
					    });*/                         
                         $scope.berthStayDrilldown.push({
                             name:response.searchList[i].portCode,
                             id:response.searchList[i].portCode,
                             data:array, 
                         })
                     }
                     
                     // teus
                      var colors6 = ['#FFA07A', '#98FB98', '#DDA0DD', '#87CEEB', '#FFD700', '#B0E0E6', '#FF6347', '#C71585', '#00FA9A', '#F08080'];
					var colorIndex6 = 0;
                     for(i=0;i<response.searchList.length;i++){
                         var array = [];
                         for(j=0;j<response.searchListdata.length;j++){
                             if(response.searchList[i].portCode == response.searchListdata[j].portCode){
	
									array.push({
							                name: response.searchListdata[j].voyageCode,
							                y: response.searchListdata[j].totalTeus,
							                color: colors6[colorIndex6]
							            });
							            
							     colorIndex6 = (colorIndex6 + 1) % colors6.length;
                               }
                         }  
 					     /*array.sort((a, b) => {
					        if (a.name !== b.name) {
					            return b.name.localeCompare(a.name);
					        } else {
					            return b.y - a.y;
					        }
					    }); */                       
                         $scope.teusDrilldown.push({
                             name:response.searchList[i].portCode,
                             id:response.searchList[i].portCode,
                             data:array, 
                         })
                     }
                  }
                 
                 
                 
                 // ---------------------------------------------------------------//
                ///////////  sailing 
                 var idleBerthAndPort = [];
                 if(response.searchList.length >0){
                     
                     
                     $.each(response.searchList, function(index, value) {
                         idleBerthAndPort.push({
                             idleBerth: value.idleBerth,
                             portCode: value.portCode
                         });
                     });
                     //
                      idleBerthAndPort.sort(function(a, b) {
                         return b.idleBerth - a.idleBerth;
                     });
                     //
                     $scope.sailingPort = idleBerthAndPort.map(function(item) {
                         return item.portCode;
                     });
                     $scope.idleBerth = idleBerthAndPort.map(function(item) {
                         return item.idleBerth;
                     });
                     
                     ////////////////////////////////// idle post time
                     var idlePostTimeAndPort = [];
                     $.each(response.searchList, function(index, value) {
                         idlePostTimeAndPort.push({
                             idlePostTime: value.idlePostTime,
                             portCode: value.portCode
                         });
                     });
                     //
                     idlePostTimeAndPort.sort(function(a, b) {
                         return b.idlePostTime - a.idlePostTime;
                     });
                     //
                     $scope.idlePort = idlePostTimeAndPort.map(function(item) {
                         return item.portCode;
                     });
                     $scope.idlePostTime = idlePostTimeAndPort.map(function(item) {
                         return item.idlePostTime;
                     });
                     
                     
                     ////////////////////////////////// berthing delay
                     var birthdelayAndPort = [];
                     $.each(response.searchList, function(index, value) {
                         birthdelayAndPort.push({
                             berthingDelay: value.berthingDelay1,
                             portCode: value.portCode
                         });
                     });
                     //
                     birthdelayAndPort.sort(function(a, b) {
                         return b.berthingDelay - a.berthingDelay;
                     });
                     //
                     $scope.berthDelayPort = birthdelayAndPort.map(function(item) {
                         return item.portCode;
                     });
                     $scope.berthingDelay = birthdelayAndPort.map(function(item) {
                         return item.berthingDelay;
                     });
                     
                     
                 
                     
                     /////////////////////////////////// berth productivity
                     var productivityandPort = [];
                     $.each(response.searchList, function(index, value) {
                         productivityandPort.push({
                             berthProd: value.berthProd,
                             portCode: value.portCode
                         });
                     });
                     //
                     productivityandPort.sort(function(a, b) {
                         return b.berthProd - a.berthProd;
                     });
                     //
                     $scope.prodPort = productivityandPort.map(function(item) {
                         return item.portCode;
                     });
                     $scope.berthProd = productivityandPort.map(function(item) {
                         return item.berthProd;
                     });
                     
                     
                    ///////////////////////  port stay
                     var portStayandPort = [];
                     $.each(response.searchList, function(index, value) {
                         portStayandPort.push({
                             portStay: value.portStay,
                             portCode: value.portCode
                         });
                     });
                     //
                     portStayandPort.sort(function(a, b) {
                         return b.portStay - a.portStay;
                     });
                     //
                     $scope.portStayPort = portStayandPort.map(function(item) {
                         return item.portCode;
                     });
                     $scope.portStay = portStayandPort.map(function(item) {
                         return item.portStay;
                     });
                     
                     ///////////////////////////// berth stay
                     var berthStayandPort = [];
                     $.each(response.searchList, function(index, value) {
                         berthStayandPort.push({
                             berthStay: value.berthStay,
                             portCode: value.portCode
                         });
                     });
                     //
                     berthStayandPort.sort(function(a, b) {
                         return b.berthStay - a.berthStay;
                     });
                     //
                     $scope.berthStayPort = berthStayandPort.map(function(item) {
                         return item.portCode;
                     });
                     $scope.berthStay = berthStayandPort.map(function(item) {
                         return item.berthStay;
                     });
                     
                     ///////////////////////////// tues
                     var totalteusPort = [];
                     $.each(response.searchList, function(index, value) {
                         totalteusPort.push({
                             totalTeus: value.totalTeus,
                             portCode: value.portCode
                         });
                     });
                     //
                     totalteusPort.sort(function(a, b) {
                         return b.totalTeus - a.totalTeus;
                     });
                     //
                     $scope.teusPort = totalteusPort.map(function(item) {
                         return item.portCode;
                     });
                     $scope.totalTeus = totalteusPort.map(function(item) {
                         return item.totalTeus;
                     });
                      
               
                     $("#container1").show();
                     $("#container2").hide();
                     $("#container3").hide();
                     $("#container4").hide();
                     $("#container5").hide();
                     $("#container6").hide();
                     $("#container7").hide();
                     
                     $("#prodButton").show();
                     $("#sailButton").show();
                     $("#idlePostButton").show();
                     $("#portStayButton").show();
                     $("#birthStayButton").show();
                     $("#teusButton").show();
                     
                     $("#prodbackButton").hide();
                     $("#sailbackButton").hide();
                     $("#idlePostbackButton").hide();
                     $("#portStaybackButton").hide();
                     $("#birthStayBackButton").hide(); 
                     $("#teusBackButton").hide(); 
                     
                     $("#toggle1").show();
                     $("#toggle2").hide();
                     $("#toggle3").hide();
                     $("#toggle4").hide();
                     $("#toggle5").hide();
                     $("#toggle6").hide();
                     $("#toggle7").hide();
                     $scope.chart1();
                 } 
            }).error(function(data) {
                //logger.logError("Error Please Try Again");
            }); 
            
        }else{
            logger.logError("Please select Sector");
        } 
    }
    
  
 $scope.toggleOrder1 = function () { 
   $scope.berthDelayPort.reverse();
   $scope.berthingDelay.reverse();    
   $scope.chart1();
 };
 
 $scope.toggleOrder2 = function () { 
     $scope.prodPort.reverse();
     $scope.berthProd.reverse();    
     $scope.prodChart();
   };
   
  $scope.toggleOrder3 = function () { 
       $scope.sailingPort.reverse();
       $scope.idleBerth.reverse();    
       $scope.sailingChart();
     }; 
  
  $scope.toggleOrder4 = function () { 
         $scope.idlePort.reverse();
         $scope.idlePostTime.reverse();    
         $scope.idlePostChart();
  };
  
  $scope.toggleOrder5 = function () { 
      $scope.portStayPort.reverse();
      $scope.portStay.reverse();    
      $scope.portStayChart();
};

$scope.toggleOrder6 = function () { 
    $scope.berthStayPort.reverse();
    $scope.berthStay.reverse();    
    $scope.birthStayChart();
};

$scope.toggleOrder7 = function () { 
    $scope.teusPort.reverse();
    $scope.totalTeus.reverse();    
    $scope.Teus();
};
    
    $scope.prodChartbtn = function(){ 
        $("#container1").hide();
        $("#container2").show();
        $("#container3").hide();
        $("#container4").hide();
        $("#container5").hide();
        $("#container6").hide();
        $("#container7").hide();
        
        $("#prodButton").hide();
        $("#sailButton").hide();
        $("#idlePostButton").hide();
        $("#portStayButton").hide();
        $("#birthStayButton").hide();
        $("#teusButton").hide();
        
        $("#prodbackButton").show();
        $("#sailbackButton").hide();
        $("#idlePostbackButton").hide();
        $("#portStaybackButton").hide();
        $("#birthStayBackButton").hide();
        $("#teusBackButton").hide();
        
        $("#toggle1").hide();
        $("#toggle2").show();
        $("#toggle3").hide();
        $("#toggle4").hide();
        $("#toggle5").hide();
        $("#toggle6").hide();
        $("#toggle7").hide();
         $scope.prodChart();
    }
    
    $scope.sailingChartbtn = function(){ 
        $("#container1").hide();
        $("#container2").hide();
        $("#container3").show();
        $("#container4").hide();
        $("#container5").hide();
        $("#container6").hide();
        $("#container7").hide();
        
        $("#prodButton").hide();
        $("#sailButton").hide();
        $("#idlePostButton").hide();
        $("#portStayButton").hide();
        $("#birthStayButton").hide();
        $("#teusButton").hide();
        
        $("#prodbackButton").hide();
        $("#sailbackButton").show();
        $("#idlePostbackButton").hide();
        $("#portStaybackButton").hide();
        $("#birthStayBackButton").hide(); 
        $("#teusBackButton").hide();
        
        $("#toggle1").hide();
        $("#toggle2").hide();
        $("#toggle3").show();
        $("#toggle4").hide();
        $("#toggle5").hide();
        $("#toggle6").hide();
        $("#toggle7").hide();
         $scope.sailingChart();
    }
    
    $scope.idlePostChartbtn = function(){ 
        $("#container1").hide();
        $("#container2").hide();
        $("#container3").hide();
        $("#container4").show();
        $("#container5").hide();
        $("#container6").hide();
        $("#container7").hide();
        $("#teusButton").hide();
        $("#teusBackButton").hide();
        $("#toggle7").hide();
        
        $("#prodButton").hide();
        $("#sailButton").hide();
        $("#idlePostButton").hide();
        $("#portStayButton").hide();
        $("#birthStayButton").hide();
        
        $("#prodbackButton").hide();
        $("#sailbackButton").hide();
        $("#idlePostbackButton").show();
        $("#portStaybackButton").hide();
        $("#birthStayBackButton").hide(); 
        
        $("#toggle1").hide();
        $("#toggle2").hide();
        $("#toggle3").hide();
        $("#toggle4").show();
        $("#toggle5").hide();
        $("#toggle6").hide();
         $scope.idlePostChart();
    }
    
    
    $scope.portStayChartbtn = function(){ 
        $("#container1").hide();
        $("#container2").hide();
        $("#container3").hide();
        $("#container4").hide();
        $("#container5").show();
        $("#container6").hide();
        
        $("#prodButton").hide();
        $("#sailButton").hide();
        $("#idlePostButton").hide();
        $("#portStayButton").hide();
        $("#birthStayButton").hide();
        
        $("#prodbackButton").hide();
        $("#sailbackButton").hide();
        $("#idlePostbackButton").hide();
        $("#portStaybackButton").show();
        $("#birthStayBackButton").hide(); 
        
        $("#toggle1").hide();
        $("#toggle2").hide();
        $("#toggle3").hide();
        $("#toggle4").hide();
        $("#toggle5").show();
        $("#toggle6").hide();
        $("#container7").hide();
        $("#teusButton").hide();
        $("#teusBackButton").hide();
        $("#toggle7").hide();
         $scope.portStayChart();
    }
    
    $scope.birthStayChartbtn = function(){ 
        $("#container1").hide();
        $("#container2").hide();
        $("#container3").hide();
        $("#container4").hide();
        $("#container5").hide();
        $("#container6").show();
        
        $("#prodButton").hide();
        $("#sailButton").hide();
        $("#idlePostButton").hide();
        $("#portStayButton").hide();
        $("#birthStayButton").hide();
        
        $("#prodbackButton").hide();
        $("#sailbackButton").hide();
        $("#idlePostbackButton").hide();
        $("#portStaybackButton").hide();
        $("#birthStayBackButton").show(); 
        
        $("#toggle1").hide();
        $("#toggle2").hide();
        $("#toggle3").hide();
        $("#toggle4").hide();
        $("#toggle5").hide();
        $("#toggle6").show();
        $("#container7").hide();
        $("#teusButton").hide();
        $("#teusBackButton").hide();
        $("#toggle7").hide();
         $scope.birthStayChart();
    }
    
    $scope.teusChartbtn = function(){ 
        $("#container1").hide();
        $("#container2").hide();
        $("#container3").hide();
        $("#container4").hide();
        $("#container5").hide();
        $("#container6").hide();
        
        $("#prodButton").hide();
        $("#sailButton").hide();
        $("#idlePostButton").hide();
        $("#portStayButton").hide();
        $("#birthStayButton").hide();
        
        $("#prodbackButton").hide();
        $("#sailbackButton").hide();
        $("#idlePostbackButton").hide();
        $("#portStaybackButton").hide();
        $("#birthStayBackButton").hide(); 
        
        $("#toggle1").hide();
        $("#toggle2").hide();
        $("#toggle3").hide();
        $("#toggle4").hide();
        $("#toggle5").hide();
        $("#toggle6").hide();
        $("#container7").show();
        $("#teusButton").hide();
        $("#teusBackButton").show();
        $("#toggle7").show();
         $scope.Teus();
    }
    
    $scope.backToLinechart = function(){ 
        $("#container1").show();
        $("#container2").hide();
        $("#container3").hide();
        $("#container4").hide();
        $("#container5").hide();
        $("#container6").hide();
        
        $("#prodButton").show();
        $("#sailButton").show();
        $("#idlePostButton").show();
        $("#portStayButton").show();
        $("#birthStayButton").show();
        
        $("#prodbackButton").hide();
        $("#sailbackButton").hide();
        $("#idlePostbackButton").hide();
        $("#portStaybackButton").hide();
        $("#birthStayBackButton").hide(); 
        
        $("#toggle1").show();
        $("#toggle2").hide();
        $("#toggle3").hide();
        $("#toggle4").hide();
        $("#toggle5").hide();
        $("#toggle6").hide();
        
        $("#container7").hide();
        $("#teusButton").show();
        $("#teusBackButton").hide();
        $("#toggle7").hide();
         $scope.chart1();
    }
    
     
    
    //container 1  
    $scope.chart1 = function() {
        var Data = [];
        for (var i = 0; i < $scope.berthDelayPort.length; i++) {
            Data.push({
                name: $scope.berthDelayPort[i],
                y: $scope.berthingDelay[i],
                drilldown: $scope.berthDelayPort[i] 
            });
        }  
        Highcharts.chart('container1', {
            chart: {
                type: 'column'
            },
            title: {
                text: '<b>Berthing Delay</b>',
                align: 'center'
            }, 
            subtitle: {
                text: $scope.title,
                align: 'center'
            },
            accessibility: {
                announceNewData: {
                    enabled: true
                }
            },
            xAxis: {
                type: 'category'
            },
            yAxis: {
                title: {
                    text: 'Hours'
                }

            },
            legend: {
                enabled: false
            },
            plotOptions: {
                series: {
                    borderWidth: 0,
                    dataLabels: {
                        enabled: true, 
                    }
                }
            },

            tooltip: {
                pointFormat: 'Berthing Delay: <b>{point.y:.1f} Hrs</b>'
            },

            series: [
                {
                    name: 'Berthing Delay',
                    colorByPoint: true,
                    data: Data
                }
            ],
            drilldown: {
                breadcrumbs: {
                    position: {
                        align: 'right'
                    }
                },
                series: $scope.berthDelayDrilldown
            }
        });
    }
    
     
    $scope.prodChart= function(){

        var Data = [];
        for (var i = 0; i < $scope.prodPort.length; i++) {
            Data.push({
                name: $scope.prodPort[i],
                y: $scope.berthProd[i],
                drilldown: $scope.prodPort[i] 
            });
        }  
        Highcharts.chart('container2', {
            chart: {
                type: 'column'
            },
            title: {
                text: '<b>Berth Productivity</b>',
                align: 'center'
            }, 
            subtitle: {
                text: $scope.title,
                align: 'center'
            },
            accessibility: {
                announceNewData: {
                    enabled: true
                }
            },
            xAxis: {
                type: 'category'
            },
            yAxis: {
                title: {
                    text: 'Mover Per Hr'
                }

            },
            legend: {
                enabled: false
            },
            plotOptions: {
                series: {
                    borderWidth: 0,
                    dataLabels: {
                        enabled: true, 
                    }
                }
            },

            tooltip: {
                pointFormat: 'Berth Productivity: <b>{point.y:.1f} Moves Per Hr</b>'
            },

            series: [
                {
                    name: 'Berth Productivity',
                    colorByPoint: true,
                    data: Data
                }
            ],
            drilldown: {
                breadcrumbs: {
                    position: {
                        align: 'right'
                    }
                },
                series: $scope.productivityDrilldown
            }
        });
    
    }
    
  
    $scope.sailingChart= function(){

        var Data = [];
        for (var i = 0; i < $scope.sailingPort.length; i++) {
            Data.push({
                name: $scope.sailingPort[i],
                y: $scope.idleBerth[i],
                drilldown: $scope.sailingPort[i] 
            });
        }  
        Highcharts.chart('container3', {
            chart: {
                type: 'column'
            },
            title: {
                text: '<b>Sailing Delay</b>',
                align: 'center'
            }, 
            subtitle: {
                text: $scope.title,
                align: 'center'
            },
            accessibility: {
                announceNewData: {
                    enabled: true
                }
            },
            xAxis: {
                type: 'category'
            },
            yAxis: {
                title: {
                    text: 'Hours'
                }

            },
            legend: {
                enabled: false
            },
            plotOptions: {
                series: {
                    borderWidth: 0,
                    dataLabels: {
                        enabled: true, 
                    }
                }
            },

            tooltip: {
                pointFormat: 'Sailing Delay: <b>{point.y:.1f} Hrs</b>'
            },

            series: [
                {
                    name: 'Sailing Delay',
                    colorByPoint: true,
                    data: Data
                }
            ],
            drilldown: {
                breadcrumbs: {
                    position: {
                        align: 'right'
                    }
                },
                series: $scope.sailingDrilldown
            }
        });
    
    }
    
    
    $scope.idlePostChart= function(){

        var Data = [];
        for (var i = 0; i < $scope.idlePort.length; i++) {
            Data.push({
                name: $scope.idlePort[i],
                y: $scope.idlePostTime[i],
                drilldown: $scope.idlePort[i] 
            });
        }  
        Highcharts.chart('container4', {
            chart: {
                type: 'column'
            },
            title: {
                text: '<b>Idling Time-Post Berthing</b>',
                align: 'center'
            }, 
            subtitle: {
                text: $scope.title,
                align: 'center'
            },
            accessibility: {
                announceNewData: {
                    enabled: true
                }
            },
            xAxis: {
                type: 'category'
            },
            yAxis: {
                title: {
                    text: 'Hours'
                }

            },
            legend: {
                enabled: false
            },
            plotOptions: {
                series: {
                    borderWidth: 0,
                    dataLabels: {
                        enabled: true, 
                    }
                }
            },

            tooltip: {
                pointFormat: 'Idling Time-Post Berthing: <b>{point.y:.1f} Hrs</b>'
            },

            series: [
                {
                    name: 'Idling Time-Post Berthing',
                    colorByPoint: true,
                    data: Data
                }
            ],
            drilldown: {
                breadcrumbs: {
                    position: {
                        align: 'right'
                    }
                },
                series: $scope.idleTimeDrilldown
            }
        });
    
    }
    
     
    
    $scope.portStayChart= function(){ 

        var Data = [];
        for (var i = 0; i < $scope.portStayPort.length; i++) {
            Data.push({
                name: $scope.portStayPort[i],
                y: $scope.portStay[i],
                drilldown: $scope.portStayPort[i] 
            });
        }  
        Highcharts.chart('container5', {
            chart: {
                type: 'column'
            },
            title: {
                text: '<b>Port Stay</b>',
                align: 'center'
            }, 
            subtitle: {
                text: $scope.title,
                align: 'center'
            },
            accessibility: {
                announceNewData: {
                    enabled: true
                }
            },
            xAxis: {
                type: 'category'
            },
            yAxis: {
                title: {
                    text: 'Hours'
                }

            },
            legend: {
                enabled: false
            },
            plotOptions: {
                series: {
                    borderWidth: 0,
                    dataLabels: {
                        enabled: true, 
                    }
                }
            },

            tooltip: {
                pointFormat: 'Port Stay: <b>{point.y:.1f} Hrs</b>'
            },

            series: [
                {
                    name: 'Port Stay',
                    colorByPoint: true,
                    data: Data
                }
            ],
            drilldown: {
                breadcrumbs: {
                    position: {
                        align: 'right'
                    }
                },
                series: $scope.portStayDrilldown
            }
        });
    
    
    }
    
    
    $scope.birthStayChart= function(){  
        var Data = [];
        for (var i = 0; i < $scope.berthStayPort.length; i++) {
            Data.push({
                name: $scope.berthStayPort[i],
                y: $scope.berthStay[i],
                drilldown: $scope.berthStayPort[i] 
            });
        }  
        Highcharts.chart('container6', {
            chart: {
                type: 'column'
            },
            title: {
                text: '<b>Berth Stay</b>',
                align: 'center'
            }, 
            subtitle: {
                text: $scope.title,
                align: 'center'
            },
            accessibility: {
                announceNewData: {
                    enabled: true
                }
            },
            xAxis: {
                type: 'category'
            },
            yAxis: {
                title: {
                    text: 'Hours'
                }

            },
            legend: {
                enabled: false
            },
            plotOptions: {
                series: {
                    borderWidth: 0,
                    dataLabels: {
                        enabled: true, 
                    }
                }
            },

            tooltip: {
                pointFormat: 'Berth Stay: <b>{point.y:.1f} Hrs</b>'
            },

            series: [
                {
                    name: 'Berth Stay',
                    colorByPoint: true,
                    data: Data
                }
            ],
            drilldown: {
                breadcrumbs: {
                    position: {
                        align: 'right'
                    }
                },
                series: $scope.berthStayDrilldown
            }
        });
    
    
    }
    
    $scope.Teus= function(){
        var Data = [];
        for (var i = 0; i < $scope.teusPort.length; i++) {
            Data.push({
                name: $scope.teusPort[i],
                y: $scope.totalTeus[i],
                drilldown: $scope.teusPort[i] 
            });
        }  
        Highcharts.chart('container7', {
            chart: {
                type: 'column'
            },
            title: {
                text: '<b>TEUS</b>',
                align: 'center'
            }, 
            subtitle: {
                text: $scope.title,
                align: 'center'
            },
            accessibility: {
                announceNewData: {
                    enabled: true
                }
            },
            xAxis: {
                type: 'category'
            },
            yAxis: {
                title: {
                    text: 'Teus'
                }

            },
            legend: {
                enabled: false
            },
            plotOptions: {
                series: {
                    borderWidth: 0,
                    dataLabels: {
                        enabled: true, 
                    }
                }
            },

            tooltip: {
                pointFormat: 'TEUS: <b>{point.y:.1f}</b>'
            },

            series: [
                {
                    name: 'TEUS',
                    colorByPoint: true,
                    data: Data
                }
            ],
            drilldown: {
                breadcrumbs: {
                    position: {
                        align: 'right'
                    }
                },
                series: $scope.teusDrilldown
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
    }
    
    $scope.exportExcel = function(){
        $scope.vesselPerf.fromDate = $('#txtfromDate').val();
        $scope.vesselPerf.toDate = $('#txttoDate').val();
        if(($scope.vesselPerf.portCode != "")&&($scope.vesselPerf.portISO != ""))
            logger.logError("Please select either Port or Port ISO");
        else{
        $http.post('app/operations/arrivalreport/exportExcel',$scope.vesselPerf).success(function(data) {
            if(data){
                debugger;
                $("#excel").bind('click', function() {
                });
                $('#excel').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            }else{
                logger.logError("Failed to export");
            }
        });
        }
    }
    
    $scope.exportExcelForRef = function(){
        $scope.vesselPerf.fromDate = $('#txtfromDate').val();
        $scope.vesselPerf.toDate = $('#txttoDate').val();
        if(($scope.vesselPerf.portCode != "")&&($scope.vesselPerf.portISO != ""))
            logger.logError("Please select either Port or Port ISO");
        else{
            $http.post('app/operations/arrivalreport/exportExcelForRef',$scope.vesselPerf).success(function(data) {
                if(data){
                    debugger;
                    $("#excelForRef").bind('click', function() {
                    });
                    $('#excelForRef').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logError("Failed to export");
                }
            });
        }
    }
    
});
