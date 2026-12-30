app.controller('vesselPerformanceCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,$timeout,validationService, toaster) {
    
    $scope.itemsByPage = 150;
    $scope.optionFlag = false;
    $scope.ConsolidateOptionFlag = false;
    $scope.vesselPerf={
            fromDate : '',
            toDate : '',
            vesselCode : '',
            voyageCode : '',
            portCode : '',
            portISO : '',
            portCodeISO : '',
            objSectorCodes : [],
            service:'',
            option:'',
            consolidateOption : ''
    }
    
    /* Formula legend behind the info icon under the charts.
       Keep in sync with VesselArrivalReportQueryUtil (GET_LIST_BY_SEARCH /
       GET_LIST_BY_SEARCH_REF) and VesselArrivalReportDaoImpl. */
    $scope.showFormula = false;
    $scope.formulaList = [
        { column: 'ARRIVED (EOSP)', formula: 'Vessel Arrived Harbour, from the Vessel Arrival entry' },
        { column: 'POB', formula: 'Pilot On Board, from the Vessel Arrival entry' },
        { column: 'OPS COMMENCED', formula: 'The earlier of Commenced Discharge and Commenced Loading' },
        { column: 'OPS COMPLETED', formula: 'The later of Completed Discharge and Completed Loading' },
        { column: 'BERTHING DELAY', formula: 'POB - Arrived (EOSP)   (hrs)' },
        { column: 'IDLING TIME-POST BERTHING', formula: 'Ops Commenced - Berthed   (hrs)' },
        { column: 'SAILING DELAY', formula: 'Sailed - Ops Completed   (hrs)' },
        { column: 'OPS HRS', formula: 'Ops Completed - Ops Commenced   (hrs)' },
        { column: 'BERTH STAY', formula: 'Sailed - Berthed   (hrs)' },
        { column: 'PORT STAY', formula: 'COSP - Arrived (EOSP)   (hrs)' },
        { column: 'OUT OF WINDOW', formula: 'POB - Window (WFM); 0 when the call has no window' },
        { column: 'DISCHARGE / LOAD MOVES', formula: 'Moves booked for that voyage at that port' },
        { column: 'TOTAL MOVES', formula: 'Discharge Moves + Load Moves' },
        { column: 'EXCESS MOVES', formula: 'Total Moves - Window Moves (0 when not above the window)' },
        { column: 'TERMINAL PRODUCTIVITY', formula: 'Total Moves / Ops Hrs' },
        { column: 'BMPH (BMPH chart)', formula: 'Total Moves / Berth Stay  - note this is berth productivity, a different number from Terminal Productivity above' },
        { column: 'NO. OF CRANES (CRNS)', formula: 'Number of cranes entered on the Vessel Departure entry for that port call' },
        { column: 'CMPH', formula: '(Total Moves / Ops Hrs) / No. of Cranes; 0 when no crane is entered or Ops Hrs is 0' },
        { column: 'TEUS', formula: '20ft x 1 + 40ft x 2, plus slot loss' },
        { column: 'WEEK NO', formula: 'Week number of the sailing date' }
    ];

    $scope.vesselList = [];
    $scope.voaygeList = [];
    $scope.rowCollection = [];
    $scope.chartData = [];
    $scope.serviceList=[];
    $scope.week=[];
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
    $scope.totalteus = [];
    $scope.loadtonnage = [];
    $scope.disctonnage = [];
    $scope.totaltonnage = [];
	$scope.arrtugused = [];
	$scope.arrmandtugused = [];
	$scope.arrbowthrusters = [];
	$scope.deptugused = [];
	$scope.depmandtugused = [];
	$scope.depbowthrusters = [];
    
    $scope.totalladen = [];
    $scope.totalmty = [];
    $scope.loadmty20= [];
	$scope.loadmty40= [];
	$scope.loadladen20 = [];
	$scope.loadladen40 = [];
	$scope.dismty20 = [];
	$scope.dismty40 = [];
	$scope.disladen20 = [];
	$scope.disladen40 = [];
    // tool tips
    $scope.loadTeusTooltip = [];
    $scope.loadDiscTooltip = [];
    $scope.loadTotalTooltip = [];
    $scope.voyageidleBerth = [];
    $scope.voyageidleUnBerth = [];
    $scope.voyageidlePostTime = [];
    $scope.voyageberthingDelay = [];
    $scope.voyageopshrs = [];
    $scope.voyageberthProd = [];
    $scope.voyageloadtotal20 = [];
    $scope.voyageloadtotal40 = [];
    $scope.voyagedischargetotal20 = [];
    $scope.voyagedischargetotal40 = [];
    $scope.voyagetotalMoves = [];
    $scope.voyageidtotLoad = [];
    $scope.voyagetotDischarge = [];
    $scope.voyagedismoves = [];
    $scope.voyagebmph = [];
    $scope.voyagecmph = [];
    $scope.voyageshiftingDelay = [];
    $scope.voyageloadmoves = [];
    $scope.voyageportStay = [];
    $scope.voyageberthStay = [];
    $scope.voyageloadtonnage = [];
    $scope.voyagedisctonnage = [];
    $scope.voyagetotaltonnage = []; 
	$scope.voyagearrtugused = [];
	$scope.voyagearrmandtugused = [];
	$scope.voyagearrbowthrusters = [];
	$scope.voyagedeptugused = [];
	$scope.voyagedepmandtugused = [];
	$scope.voyagedepbowthrusters = [];
    
    $scope.voyagetotalladen = [];
    $scope.voyagetotalmty = [];
    $scope.voyageloadmty20= [];
	$scope.voyageloadmty40= [];
	$scope.voyageloadladen20 = [];
	$scope.voyageloadladen40 = [];
	$scope.voyagedismty20 = [];
	$scope.voyagedismty40 = [];
	$scope.voyagedisladen20 = [];
	$scope.voyagedisladen40 = [];
    
    // avg arrays
    $scope.avgidleBerth= [];
	$scope.avgidlePostTime= [];
	$scope.avgidleUnBerth= [];
	$scope.avgberthingDelay= [];
	$scope.avgloadtotal20= [];
	$scope.avgloadtotal40= [];
	$scope.avgdischargetotal20= [];
	$scope.avgdischargetotal40= [];
	$scope.avgtotalmoves= [];
	$scope.avgtotLoad= [];
	$scope.avgtotDischarge= [];
	$scope.avgloadteus= [];
	$scope.avgdischargeteus= [];
	$scope.avgtotalteus= [];
	$scope.avgloadtonnage= [];
	$scope.avgdisctonnage= [];
	$scope.avgtotaltonnage= [];
	$scope.avgportStay= [];
	$scope.avgberthStay= [];
	
	$scope.avgtotalladen= [];
	$scope.avgtotalmty= [];
	$scope.avgloadmty20= [];
	$scope.avgloadmty40= [];
	$scope.avgloadladen20 = [];
	$scope.avgloadladen40 = [];
	$scope.avgdismty20 = [];
	$scope.avgdismty40 = [];
	$scope.avgdisladen20 = [];
	$scope.avgdisladen40 = [];
	
	// temp arrays
	
	$scope.tempidleBerth=[];
	$scope.tempberthingDelay=[];
	$scope.tempidlePostTime=[];
	$scope.tempberthStay=[];
	$scope.tempportStay=[];
	$scope.temploadtotal20=[];
	$scope.temploadtotal40 =[];
	$scope.temptotLoad =[];
	$scope.temptotDischarge =[];
	$scope.temptotalMoves =[];
	$scope.tempdischargetotal20 =[];
	$scope.tempdischargetotal40 =[];
	$scope.temploadteus = [];
	$scope.temptotalteus = [];
	$scope.tempdischargeteus = [];
	$scope.temploadtonnage = [];
	$scope.tempdisctonnage = [];
	$scope.temptotaltonnage = [];
	
	$scope.temptotalladen= [];
	$scope.temptotalmty= [];
	$scope.temploadmty20= [];
	$scope.temploadmty40= [];
	$scope.temploadladen20 = [];
	$scope.temploadladen40 = [];
	$scope.tempdismty20 = [];
	$scope.tempdismty40 = [];
	$scope.tempdisladen20 = [];
	$scope.tempdisladen40 = [];
	
	
	
    // avg and sum buttons 
    
    $("#container1Sum").hide();
    $("#container1Avg").hide();
    $("#container2Avg").hide();
    $("#container2Sum").hide();
    $("#container4Avg").hide();
    $("#container4Sum").hide();
    $("#container6Avg").hide();
	$("#container6Sum").hide();
	$("#container7Avg").hide();
    $("#container7Sum").hide();
    
     // Consolidate avg and sum buttons 
     $("#Consolidatecontainer1Sum").hide();
     $("#Consolidatecontainer1Avg").hide();
     $("#Consolidatecontainer2Sum").hide();
     $("#Consolidatecontainer2Avg").hide();
     $("#Consolidatecontainer4Sum").hide();
     $("#Consolidatecontainer4Avg").hide();
     $("#Consolidatecontainer6Sum").hide();
     $("#Consolidatecontainer6Avg").hide();
     $("#Consolidatecontainer7Sum").hide();
     $("#Consolidatecontainer7Avg").hide();
    
    $scope.title = "";
    $("#container").hide();
    $("#container1").hide();
    $("#container2").hide();
    $("#tueButton").hide();
    $("#backButton").hide();
    $("#container3").hide();
    $("#container4").hide();
    $("#container5").hide();
    $("#container8").hide();
    $("#mphButton").hide();
    $("#mphbackButton").hide();
    $("#dischargeButton").hide();
    $("#loadButton").hide();
    $("#dischargebackButton").hide();
    $("#prodButton").hide();
    $("#prodbackButton").hide();
    $("#container6").hide();
    $("#container7").hide();
    $("#tuesButton").hide();
    $("#tuesBackButton").hide();
    $("#tonButton").hide();
    $("#tonBackButton").hide();
    $("#tugsButton").hide();
    $("#tugsbackButton").hide();
    
    
    $("#Consolidatecontainer").hide();
    $("#Consolidatecontainer1").hide();
    $("#Consolidatecontainer2").hide();
    $("#ConsolidatetueButton").hide();
    $("#ConsolidatebackButton").hide();
    $("#Consolidatecontainer3").hide();
    $("#Consolidatecontainer4").hide();
    $("#Consolidatecontainer5").hide();
    $("#Consolidatecontainer6").hide();
    $("#Consolidatecontainer7").hide();
    $("#tonnageButton").hide();
    $("#tonnageBackButton").hide();
    $("#ConsolidatemphButton").hide();
    $("#ConsolidateTeusButton").hide(); 
    $("#ConsolidatemphbackButton").hide();
    $("#ConsolidatedischargeButton").hide();
    $("#ConsolidateloadButton").hide();
    $("#ConsolidatedischargebackButton").hide();
    $("#ConsolidateprodButton").hide();
    $("#ConsolidateprodbackButton").hide();
    $("#ConsolidateTeusbackButton").hide();
    $scope.xAxis = "";
    
    
    $scope.dropDownList=function(){
        $http.post('app/operations/arrivalreport/vesselList').success(function(arrivalReportResultBean) {
            $scope.vesselList = arrivalReportResultBean.vesselList;
            $scope.optrList = arrivalReportResultBean.vslOptrList;
        }).error(function(data) {
            //logger.logError("Error Please Try Again");
        });
        
        
    };
    
    $scope.dropDownList();
    
    $scope.$watch('vesselPerf.vesselCode', function(newValue, oldValue) {
        $http.post('app/operations/arrivalreport/voyageList',$scope.vesselPerf).success(function(arrivalReportResultBean) {
            $scope.voaygeList = arrivalReportResultBean.voyageList;
        }).error(function(data) {
            //logger.logError("Error Please Try Again");
        });
    });
    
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
                                      sectorCodes = "'" + item.id + "'";
                                  } else {
                                      sectorCodes += ",'" + item.id + "'";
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

    $scope.search = function(vesselPerfForm){
        $scope.vesselPerf.fromDate = $('#txtfromDate').val();
        $scope.vesselPerf.toDate = $('#txttoDate').val();
        if($scope.vesselPerf.fromDate!= "" && $scope.vesselPerf.toDate!= ""){
            if(($scope.vesselPerf.portCode != "")&&($scope.vesselPerf.portISO != ""))
                logger.logError("Please select either Port or Port ISO");
            else{
            //if (new validationService().checkFormValidity($scope.vesselPerfForm)) {
                $scope.CompiledChartfunction(null);
                $http.post('app/operations/arrivalreport/search',$scope.vesselPerf).success(function(arrivalReportResultBean) {
                    console.log("&&&&&&&&&&&&&")
                    console.log(arrivalReportResultBean)
                    $scope.rowCollection = arrivalReportResultBean.searchList; 
                }).error(function(data) {
                    //logger.logError("Error Please Try Again");
                });
           /* }else {
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.vesselPerfForm.$validationSummary), 555000, 'trustedHtml');
            }*/
            } 
        }else{
            logger.logError("Please select From Date and To Date");
        }
       
    }
    
    
    $scope.chartfunction = function(){
        $scope.title = "";
        $scope.sectorValues = [];
        $scope.vesselPerf.fromDate = $('#txtfromDate').val();
        $scope.vesselPerf.toDate = $('#txttoDate').val();
        $scope.title="<b>From Date:</b> " + $scope.vesselPerf.fromDate + ", "+"<b>To Date:</b> " + $scope.vesselPerf.toDate; 
        if($scope.vesselPerf.fromDate!= "" && $scope.vesselPerf.toDate!= ""){
            $http.post('app/operations/arrivalreport/chartSearch',$scope.vesselPerf).success(function(response) {
                
                if($scope.vesselPerf.vesselCode !=""){
                    $scope.title = $scope.title +", " +"<b>Vessel:</b> "+$scope.vesselPerf.vesselCode;
                }
                if($scope.vesselPerf.voyageCode !=""){
                    $scope.title = $scope.title +", " + "<b>Voyage:</b> "+$scope.vesselPerf.voyageCode;
                }
                if($scope.vesselPerf.portCode !=""){
                    $scope.title = $scope.title +", " + "<b>Port:</b> "+$scope.vesselPerf.portCode;
                }
                if($scope.vesselPerf.portISO !=""){
                    $scope.title = $scope.title +", " + "<b>PortISO:</b> "+$scope.vesselPerf.portISO;
                }
                if($scope.vesselPerf.vesselOptr !="" && $scope.vesselPerf.vesselOptr != undefined){
                    $scope.title = $scope.title +", " + "<b>Vessel Optr:</b> "+$scope.vesselPerf.vesselOptr;
                }
                if($scope.vesselPerf.objSectorCodes.length != 0){
                    $.each($scope.vesselPerf.objSectorCodes, function( index, value ) {
                        $scope.sectorValues.push(value.sectorCode);
                    });
                    const sectorValuesAsString = $scope.sectorValues.join(', ');
                    $scope.title = $scope.title +", " + "<b>Service:</b> "+sectorValuesAsString;
                }
                $scope.week=[];
                $scope.waitingTime=[];
                $scope.idleBerth=[];
                $scope.idlePostTime=[];
                $scope.idleUnBerth=[];
                $scope.terminalProd=[];
                $scope.berthProd=[];
                $scope.totLoad=[];
                $scope.bmph=[];
                $scope.cmph=[];
                $scope.totDischarge=[];
                $scope.loadtotal20=[];
                $scope.loadtotal40=[];
                $scope.dischargetotal20=[];
				$scope.dischargetotal40 = [];
				$scope.arrtugused = [];
				$scope.arrmandtugused = [];
				$scope.arrbowthrusters = [];
				$scope.deptugused = [];
				$scope.depmandtugused = [];
				$scope.depbowthrusters = [];
                $scope.chart();
                 $scope.chartData = response.searchChartList;
                 $scope.xAxis = response.xAxisText;
                 $scope.tootip = '';
                 if($scope.xAxis == "Week and Year"){
                     $scope.tootip = '(Wk)';
                 }
                if($scope.xAxis == "Voyage"){
                    $scope.tootip = '';     
                  }
                if($scope.xAxis == "Port"){
                    $scope.tootip = '';
                }
                 
                 if(response.searchChartList.length >0){
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.week.push(value.weekAndYear);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.totLoad.push(value.totLoad);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.totDischarge.push(value.totDischarge);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.idleBerth.push(value.idleBerth);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.idleUnBerth.push(value.idleUnBerth);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.idlePostTime.push(value.idlePostTime);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.berthProd.push(value.berthProd);
                     });
                     
                      $.each(response.searchChartList, function( index, value ) {
						  $scope.arrtugused.push(value.arrtugused);
						  $scope.arrmandtugused.push(value.arrmandtugused);
						  $scope.arrbowthrusters.push(value.arrbowthrusters);
						  $scope.deptugused.push(value.deptugused);
						  $scope.depmandtugused.push(value.depmandtugused);
						  $scope.depbowthrusters.push(value.depbowthrusters);
                     }); 
                     
                     $("#container").show();
                     $("#container1").hide();
                     $("#container2").hide();
                     $("#backButton").hide();
                     $("#dischargeButton").hide();
                     $("#loadButton").hide();
                     $("#dischargebackButton").hide();
                     $scope.chart(); 
                 } 
            }).error(function(data) {
                //logger.logError("Error Please Try Again");
            }); 
            
        }else{
            logger.logError("Please select From Date and To Date");
        }
        
    }
    $scope.chartfunction1 = function(optionValue){ 
        $scope.ConsolidateOptionFlag = false;
        $scope.title = "";
        $scope.sectorValues = [];
        $scope.vesselPerf.option = optionValue;
        $scope.vesselPerf.fromDate = $('#txtfromDate').val();
        $scope.vesselPerf.toDate = $('#txttoDate').val();
        $scope.title="<b>From Date:</b> " + $scope.vesselPerf.fromDate + ", "+"<b>To Date:</b> " + $scope.vesselPerf.toDate;
        if($scope.vesselPerf.fromDate!= "" && $scope.vesselPerf.toDate!= ""){
            $http.post('app/operations/arrivalreport/chartSearch',$scope.vesselPerf).success(function(response) { 
                if($scope.vesselPerf.vesselCode !=""){
                    $scope.title = $scope.title +", " +"<b>Vessel:</b> "+$scope.vesselPerf.vesselCode;
                }
                if($scope.vesselPerf.voyageCode !=""){
                    $scope.title = $scope.title +", " + "<b>Voyage:</b> "+$scope.vesselPerf.voyageCode;
                }
                if($scope.vesselPerf.portCode !=""){
                    $scope.title = $scope.title +", " + "<b>Port:</b> "+$scope.vesselPerf.portCode;
                }
                if($scope.vesselPerf.portISO !=""){
                    $scope.title = $scope.title +", " + "<b>PortISO:</b> "+$scope.vesselPerf.portISO;
                }
                if($scope.vesselPerf.vesselOptr !="" && $scope.vesselPerf.vesselOptr != undefined){
                    $scope.title = $scope.title +", " + "<b>Vessel Optr:</b> "+$scope.vesselPerf.vesselOptr;
                }
                if($scope.vesselPerf.objSectorCodes.length != 0){
                    $.each($scope.vesselPerf.objSectorCodes, function( index, value ) {
                        $scope.sectorValues.push(value.sectorCode);
                    });
                    let sectorValuesAsString = $scope.sectorValues.join(', ');
                    if(sectorValuesAsString.length > 50) {
						sectorValuesAsString = sectorValuesAsString.slice(0, 45).concat("...");
					}
                    $scope.title = $scope.title +", " + "<b>Service:</b> "+sectorValuesAsString;
                }
                
                console.log($scope.title);
                $scope.week=[];
                $scope.waitingTime=[];
                $scope.idleBerth=[];
                $scope.idlePostTime=[];
                $scope.idleUnBerth=[];
                $scope.terminalProd=[];
                $scope.berthingDelay=[];
                $scope.berthProd=[];
                $scope.totLoad=[];
                $scope.bmph=[];
                $scope.cmph=[];
                $scope.totDischarge=[];
                $scope.loadtotal20=[];
                $scope.loadtotal40=[];
                $scope.dischargetotal20=[];
                $scope.dischargetotal40=[];
                $scope.totalMoves = [];
                $scope.portStay = [];
                $scope.berthStay = [];
                $scope.loadteus = [];
                $scope.dischargeteus = [];
                $scope.totalteus = [];
                $scope.loadtonnage = [];
                $scope.disctonnage = [];
                $scope.totaltonnage = [];
                $scope.totalladen = [];
    			$scope.totalmty = [];
    			$scope.loadmty20= [];
				$scope.loadmty40= [];
				$scope.loadladen20 = [];
				$scope.loadladen40 = [];
				$scope.dismty20 = [];
				$scope.dismty40 = [];
				$scope.disladen20 = [];
				$scope.disladen40 = [];
				$scope.arrtugused = [];
				$scope.arrmandtugused = [];
				$scope.arrbowthrusters = [];
				$scope.deptugused = [];
				$scope.depmandtugused = [];
				$scope.depbowthrusters = [];
                
                $scope.loadTeusTooltip = [];
                $scope.loadDiscTooltip = [];
                $scope.loadTotalTooltip = [];
                $scope.voyageidleBerth = [];
                $scope.voyageidleUnBerth = [];
                $scope.voyageidlePostTime = [];
                $scope.voyageberthingDelay = [];
                $scope.voyageopshrs = [];
                $scope.voyageberthProd = [];
                $scope.voyageloadtotal20 = [];
                $scope.voyageloadtotal40 = [];
                $scope.voyagedischargetotal20 = [];
                $scope.voyagedischargetotal40 = [];
                $scope.voyagetotalMoves = [];
                $scope.voyageidtotLoad = [];
                $scope.voyagetotDischarge = [];
                $scope.voyagedismoves = [];
                $scope.voyagebmph = [];
                $scope.voyagecmph = [];
                $scope.voyageshiftingDelay = [];
                $scope.voyageloadmoves = [];
                $scope.voyageportStay = [];
                $scope.voyageberthStay = [];
                $scope.voyageloadtonnage = [];
                $scope.voyagedisctonnage = [];
                $scope.voyagetotaltonnage = [];
                $scope.voyagetotalladen = [];
   				$scope.voyagetotalmty = [];
   				$scope.voyageloadmty20= [];
				$scope.voyageloadmty40= [];
				$scope.voyageloadladen20 = [];
				$scope.voyageloadladen40 = [];
				$scope.voyagedismty20 = [];
				$scope.voyagedismty40 = [];
				$scope.voyagedisladen20 = [];
				$scope.voyagedisladen40 = [];
				$scope.voyagearrtugused = [];
				$scope.voyagearrmandtugused = [];
				$scope.voyagearrbowthrusters = [];
				$scope.voyagedeptugused = [];
				$scope.voyagedepmandtugused = [];
				$scope.voyagedepbowthrusters = [];
                //avg values 
                
	            $scope.avgidleBerth= [];
				$scope.avgidlePostTime= [];
				$scope.avgidleUnBerth= [];
				$scope.avgberthingDelay= [];
				$scope.avgloadtotal20= [];
				$scope.avgloadtotal40= [];
				$scope.avgdischargetotal20= [];
				$scope.avgdischargetotal40= [];
				$scope.avgtotalmoves= [];
				$scope.avgtotLoad= [];
				$scope.avgtotDischarge= [];
				$scope.avgloadteus= [];
				$scope.avgdischargeteus= [];
				$scope.avgtotalteus= [];
				$scope.avgloadtonnage= [];
				$scope.avgdisctonnage= [];
				$scope.avgtotaltonnage= [];
				$scope.avgportStay= [];
				$scope.avgberthStay= [];
				$scope.avgtotalladen= [];
				$scope.avgtotalmty= [];
				$scope.avgtotalladen= [];
				$scope.avgtotalmty= [];
				$scope.avgloadmty20= [];
				$scope.avgloadmty40= [];
				$scope.avgloadladen20 = [];
				$scope.avgloadladen40 = [];
				$scope.avgdismty20 = [];
				$scope.avgdismty40 = [];
				$scope.avgdisladen20 = [];
				$scope.avgdisladen40 = [];
				
				
				// temp arrays
				
				$scope.tempidleBerth=[];
				$scope.tempberthingDelay=[];
				$scope.tempidlePostTime=[];
				$scope.tempberthStay=[];
				$scope.tempportStay=[];
				$scope.temploadtotal20=[];
				$scope.temploadtotal40 =[];
				$scope.temptotLoad =[];
				$scope.temptotDischarge =[];
				$scope.temptotalMoves =[];
				$scope.tempdischargetotal20 =[];
				$scope.tempdischargetotal40 =[];
				$scope.temploadteus = [];
				$scope.temptotalteus = [];
				$scope.tempdischargeteus = [];
				$scope.temploadtonnage = [];
				$scope.tempdisctonnage = [];
				$scope.temptotaltonnage = [];
				$scope.temptotalladen= [];
				$scope.temptotalmty= [];
				$scope.temptotalladen= [];
			 	$scope.temploadmty20= [];
				$scope.temploadmty40= [];
				$scope.temploadladen20 = [];
				$scope.temploadladen40 = [];
				$scope.tempdismty20 = [];
				$scope.tempdismty40 = [];
				$scope.tempdisladen20 = [];
				$scope.tempdisladen40 = [];
			                
                
                $scope.chart();
                 $scope.chartData = response.searchChartList;
                 $scope.xAxis = response.xAxisText;
                 $scope.tootip = '';
                 $scope.extraTooltip = [];
                 if($scope.xAxis == "Year and Week"){
                     $scope.tootip = '';
                     $scope.optionFlag = true;
                     $scope.vesselPerf.option = '1'; 
                 }
                if($scope.xAxis == "Voyage"){
                    $scope.tootip = '';
                    $scope.optionFlag = false;
                  }
                if($scope.xAxis == "Port"){
                    $scope.tootip = '';
                    $scope.optionFlag = false;
                }
                //voyage option 
                if($scope.xAxis == "Year and Week_Voyage"){
                    $scope.xAxis = "Voyage"
                    $scope.tootip = '';
                    $scope.optionFlag = true;
                    $scope.vesselPerf.option = '2';

                }
                //service option
                if($scope.xAxis == "Year and Week_Service"){
                    $scope.xAxis = "Service"
                    $scope.tootip = '';
                    $scope.optionFlag = true;
                    $scope.vesselPerf.option = '3';
                }
                 
                 if(response.searchChartList.length >0){
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.week.push(value.weekAndYear);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.loadtotal20.push(value.loadtotal20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.loadtotal40.push(value.loadtotal40);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.dischargetotal20.push(value.dischargetotal20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.dischargetotal40.push(value.dischargetotal40);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.idleBerth.push(value.idleBerth);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.idleUnBerth.push(value.idleUnBerth);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.idlePostTime.push(value.idlePostTime);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.berthProd.push(value.berthProd);
                     });
                     
					 $.each(response.searchChartList, function(index, value) {
						 $scope.arrtugused.push(value.arrtugused);
						 $scope.arrmandtugused.push(value.arrmandtugused);
						 $scope.arrbowthrusters.push(value.arrbowthrusters);
						 $scope.deptugused.push(value.deptugused);
						 $scope.depmandtugused.push(value.depmandtugused);
						 $scope.depbowthrusters.push(value.depbowthrusters);
					 }); 
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.bmph.push(value.bmph);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.cmph.push(value.cmph);
                     });
                     
                     $.each(response.searchChartList, function(index, value) {
                         var berthingDelay = parseFloat(value.berthingDelay);
                         $scope.berthingDelay.push(berthingDelay);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.totLoad.push(parseInt(value.totLoad));
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.totDischarge.push(value.totDischarge);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.totalMoves.push(value.totalMoves);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.portStay.push(value.portStay);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.berthStay.push(value.berthStay);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.loadteus.push(value.loadTeus);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.dischargeteus.push(value.dischargeTeus);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.totalteus.push(value.totalTeus);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.loadtonnage.push(value.loadtonnage);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.disctonnage.push(value.disctonnage);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.totaltonnage.push(value.totaltonnage);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.totalladen.push(value.totalladen);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.totalmty.push(value.totalmty);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.loadmty20.push(value.loadmty20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.loadmty40.push(value.loadmty40);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.loadladen20.push(value.loadladen20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.loadladen40.push(value.loadladen40);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.dismty20.push(value.dismty20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.dismty40.push(value.dismty40);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.disladen20.push(value.disladen20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.disladen40.push(value.disladen40);
                     });
                     
                     
                     
                     // tool tips
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.loadTeusTooltip.push(value.voyageloadT);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.loadDiscTooltip.push(value.voyagediscT);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.loadTotalTooltip.push(value.voyagetotalT);
                     }); 
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageidleBerth.push(value.voyageidleBerth);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageidleUnBerth.push(value.voyageidleUnBerth);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageidlePostTime.push(value.voyageidlePostTime);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageberthingDelay.push(value.voyageberthingDelay);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageopshrs.push(value.voyageopshrs);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageberthProd.push(value.voyageberthProd);
                     });

					 $.each(response.searchChartList, function(index, value) {
						 $scope.voyagearrtugused.push(value.voyagearrtugused);
						 $scope.voyagearrmandtugused.push(value.voyagearrmandtugused);
						 $scope.voyagearrbowthrusters.push(value.voyagearrbowthrusters);
						 $scope.voyagedeptugused.push(value.voyagedeptugused);
						 $scope.voyagedepmandtugused.push(value.voyagedepmandtugused);
						 $scope.voyagedepbowthrusters.push(value.voyagedepbowthrusters);
					 }); 
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageloadtotal20.push(value.voyageloadtotal20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageloadtotal40.push(value.voyageloadtotal40);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagedischargetotal20.push(value.voyagedischargetotal20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagedischargetotal40.push(value.voyagedischargetotal40);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagetotalMoves.push(value.voyagetotalMoves);
                     });
                      
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageidtotLoad.push(value.voyageidtotLoad);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagetotDischarge.push(value.voyagetotDischarge);
                     });
                      
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagebmph.push(value.voyagebmph);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagecmph.push(value.voyagecmph);
                     });
                      
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageportStay.push(value.voyageportStay);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageberthStay.push(value.voyageberthStay);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageloadtonnage.push(value.voyageloadtonnage);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagedisctonnage.push(value.voyagedisctonnage);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagetotaltonnage.push(value.voyagetotaltonnage);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagetotalladen.push(value.voyagetotalladen);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagetotalmty.push(value.voyagetotalmty);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageloadmty20.push(value.voyageloadmty20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageloadmty40.push(value.voyageloadmty40);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageloadladen20.push(value.voyageloadladen20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageloadladen40.push(value.voyageloadladen40);
                     });
                     
                       $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagedismty20.push(value.voyagedismty20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagedismty40.push(value.voyagedismty40);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagedisladen20.push(value.voyagedisladen20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagedisladen40.push(value.voyagedisladen40);
                     });
                     
                     // new avg values 
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgidleBerth.push(value.avgidleBerth);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgidlePostTime.push(value.avgidlePostTime);
                     });
                     
                      $.each(response.searchChartList, function( index, value ) {
                         $scope.avgidleUnBerth.push(value.avgidleUnBerth);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgberthingDelay.push(value.avgberthingDelay);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgloadtotal20.push(value.avgloadtotal20);
                     });
                     
                      $.each(response.searchChartList, function( index, value ) {
                         $scope.avgloadtotal40.push(value.avgloadtotal40);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgdischargetotal20.push(value.avgdischargetotal20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgdischargetotal40.push(value.avgdischargetotal40);
                     });
                     
                      $.each(response.searchChartList, function( index, value ) {
                         $scope.avgtotalmoves.push(value.avgtotalmoves);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgtotLoad.push(value.avgtotLoad);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgtotDischarge.push(value.avgtotDischarge);
                     });
                     
                      $.each(response.searchChartList, function( index, value ) {
                         $scope.avgloadteus.push(value.avgloadteus);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgdischargeteus.push(value.avgdischargeteus);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgtotalteus.push(value.avgtotalteus);
                     });
                     
                      $.each(response.searchChartList, function( index, value ) {
                         $scope.avgloadtonnage.push(value.avgloadtonnage);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgdisctonnage.push(value.avgdisctonnage);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgtotaltonnage.push(value.avgtotaltonnage);
                     });
                     
                      $.each(response.searchChartList, function( index, value ) {
                         $scope.avgportStay.push(value.avgportStay);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgberthStay.push(value.avgberthStay);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgtotalladen.push(value.avgtotalladen);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgtotalmty.push(value.avgtotalmty);
                     });
                     
                      $.each(response.searchChartList, function( index, value ) {
                         $scope.avgloadmty20.push(value.avgloadmty20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgloadmty40.push(value.avgloadmty40);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgloadladen20.push(value.avgloadladen20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgloadladen40.push(value.avgloadladen40);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgdismty20.push(value.avgdismty20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgdismty40.push(value.avgdismty40);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgdisladen20.push(value.avgdisladen20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgdisladen40.push(value.avgdisladen40);
                     });
                     
                     $("#container1Sum").hide();
				    $("#container1Avg").hide();
				    $("#container2Avg").hide();
				    $("#container2Sum").hide();
				    $("#container4Avg").hide();
				    $("#container4Sum").hide();
				    $("#container6Avg").hide();
					$("#container6Sum").hide();
					$("#container7Avg").hide();
				    $("#container7Sum").hide();
                      
                     $("#Consolidatecontainer1Avg").hide();
				     $("#Consolidatecontainer2Sum").hide();
				     $("#Consolidatecontainer2Avg").hide();
				     $("#Consolidatecontainer4Sum").hide();
				     $("#Consolidatecontainer4Avg").hide();
				     $("#Consolidatecontainer6Sum").hide();
				     $("#Consolidatecontainer6Avg").hide();
				     $("#Consolidatecontainer7Sum").hide();
				     $("#Consolidatecontainer7Avg").hide();
                     
                     
                     $("#container").hide();
                     $("#container1").show();
                     $("#container2").hide();
                     $("#container3").hide();
                     $("#container4").hide();
					 $("#container5").hide();
					 $("#container8").hide();
                     $("#container6").hide();
                     $("#container7").hide();
                     $("#tuesButton").show();
                     $("#tuesBackButton").hide();
                     $("#tonButton").show();
                     $("#tonBackButton").hide();
                     $("#dischargeButton").show();
                     $("#loadButton").show();
                     $("#mphButton").show();
                     $("#prodButton").show();
                     $("#prodbackButton").hide();
                     $("#mphbackButton").hide();
                     $("#dischargebackButton").hide();
					 $("#backButton").hide();
					 $("#tugsButton").show();
					 $("#tugsbackButton").hide();
                      
                      $("#Consolidatecontainer1").hide();
                      $("#Consolidatecontainer2").hide();
                      $("#Consolidatecontainer3").hide();
                      $("#Consolidatecontainer4").hide();
                      $("#Consolidatecontainer5").hide();
                      $("#Consolidatecontainer6").hide();
                      $("#ConsolidatedischargeButton").hide();
                      $("#ConsolidateloadButton").hide();
                      $("#ConsolidatemphButton").hide();
                      $("#ConsolidateprodButton").hide();
                      $("#ConsolidateprodbackButton").hide();
                      $("#ConsolidateTeusbackButton").hide();
                      $("#ConsolidateTeusButton").hide();
                      $("#ConsolidatemphbackButton").hide();
                      $("#ConsolidatedischargebackButton").hide();
                      $("#ConsolidatebackButton").hide();
                      $("#Consolidatecontainer7").hide();
                      $("#tonnageButton").hide();
                      $("#tonnageBackButton").hide();
                       $scope.avgMainchart('sum');
                       $scope.chart1();
                       
                 } 
            }).error(function(data) {
                //logger.logError("Error Please Try Again");
            }); 
            
        }else{
            logger.logError("Please select From Date and To Date");
        } 
    }
    
    $scope.avgMainchart = function(value){
	if(value == "sum"){ 
        $("#container1Avg").show();
        $("#container1Sum").hide();
		$scope.tempidleBerth = $scope.idleBerth;
		$scope.tempberthingDelay = $scope.berthingDelay;
		$scope.tempidlePostTime = $scope.idlePostTime;
		$scope.tempberthStay = $scope.berthStay;
		$scope.tempportStay = $scope.portStay;
		$scope.chart1();
	}else{
		$("#container1Sum").show();
		$("#container1Avg").hide();
		$scope.tempidleBerth = $scope.avgidleBerth;
		$scope.tempberthingDelay = $scope.avgberthingDelay;
		$scope.tempidlePostTime = $scope.avgidlePostTime;
		$scope.tempberthStay = $scope.avgberthStay;
		$scope.tempportStay = $scope.avgportStay;	
		$scope.chart1();
	}
	
	}
    
    $scope.CompiledChartfunction = function(optionValue){
        $scope.optionFlag = false;
        $scope.title = "";
        $scope.sectorValues = [];
        $scope.consolidateOption = optionValue;
        // The bean field is what the server reads, and ng-model on a radio only updates
        // after ng-click has run - so set it here from the clicked value.
        if (optionValue != undefined) {
            $scope.vesselPerf.consolidateOption = optionValue;
        }
        $scope.vesselPerf.fromDate = $('#txtfromDate').val();
        $scope.vesselPerf.toDate = $('#txttoDate').val();
        $scope.title="<b>From Date:</b> " + $scope.vesselPerf.fromDate + ", "+"<b>To Date:</b> " + $scope.vesselPerf.toDate;
        if($scope.vesselPerf.fromDate!= "" && $scope.vesselPerf.toDate!= ""){
            $http.post('app/operations/arrivalreport/compiledChartSearch',$scope.vesselPerf).success(function(response) { 
                if($scope.vesselPerf.vesselCode !=""){
                    $scope.title = $scope.title +", " +"<b>Vessel:</b> "+$scope.vesselPerf.vesselCode;
                }
                if($scope.vesselPerf.voyageCode !=""){
                    $scope.title = $scope.title +", " + "<b>Voyage:</b> "+$scope.vesselPerf.voyageCode;
                }
                if($scope.vesselPerf.portCode !=""){
                    $scope.title = $scope.title +", " + "<b>Port:</b> "+$scope.vesselPerf.portCode;
                }
                if($scope.vesselPerf.portISO !=""){
                    $scope.title = $scope.title +", " + "<b>PortISO:</b> "+$scope.vesselPerf.portISO;
                }
                if($scope.vesselPerf.vesselOptr !="" && $scope.vesselPerf.vesselOptr != undefined){
                    $scope.title = $scope.title +", " + "<b>Vessel Optr:</b> "+$scope.vesselPerf.vesselOptr;
                }
                if($scope.vesselPerf.objSectorCodes.length != 0){
                    $.each($scope.vesselPerf.objSectorCodes, function( index, value ) {
                        $scope.sectorValues.push(value.sectorCode);
                    });
                    let sectorValuesAsString = $scope.sectorValues.join(', ');
                    if(sectorValuesAsString.length > 50) {
						sectorValuesAsString = sectorValuesAsString.slice(0, 45).concat("...");
					}
                    $scope.title = $scope.title +", " + "<b>Service:</b> "+sectorValuesAsString;
                }
                
                console.log($scope.title);
                $scope.week=[];
                $scope.waitingTime=[];
                $scope.idleBerth=[];
                $scope.idlePostTime=[];
                $scope.idleUnBerth=[];
                $scope.terminalProd=[];
                $scope.berthingDelay=[];
                $scope.berthProd=[];
                $scope.totLoad=[];
                $scope.bmph=[];
                $scope.cmph=[];
                $scope.totDischarge=[];
                $scope.loadtotal20=[];
                $scope.loadtotal40=[];
                $scope.shiftingDelay=[];
                $scope.dischargetotal20=[];
                $scope.dischargetotal40=[];
                $scope.totalMoves = [];
                $scope.portStay = [];
                $scope.berthStay = [];
                $scope.totalMoves = [];
                $scope.loadteus = [];
                $scope.dischargeteus = [];
                $scope.totalteus = [];
                $scope.loadtonnage = [];
                $scope.disctonnage = [];
                $scope.totaltonnage = [];
                $scope.totalladen = [];
    			$scope.totalmty = [];
    			$scope.loadmty20= [];
				$scope.loadmty40= [];
				$scope.loadladen20 = [];
				$scope.loadladen40 = [];
				$scope.dismty20 = [];
				$scope.dismty40 = [];
				$scope.disladen20 = [];
				$scope.disladen40 = [];
				$scope.arrtugused = [];
				$scope.arrmandtugused = [];
				$scope.arrbowthrusters = [];
				$scope.deptugused = [];
				$scope.depmandtugused = [];
				$scope.depbowthrusters = [];
                
                
                $scope.loadTeusTooltip = [];
                $scope.loadDiscTooltip = [];
                $scope.loadTotalTooltip = [];
                $scope.voyageidleBerth = [];
                $scope.voyageidleUnBerth = [];
                $scope.voyageidlePostTime = [];
                $scope.voyageberthingDelay = [];
                $scope.voyageopshrs = [];
                $scope.voyageberthProd = [];
                $scope.voyageloadtotal20 = [];
                $scope.voyageloadtotal40 = [];
                $scope.voyagedischargetotal20 = [];
                $scope.voyagedischargetotal40 = [];
                $scope.voyagetotalMoves = [];
                $scope.voyageidtotLoad = [];
                $scope.voyagetotDischarge = [];
                $scope.voyagedismoves = [];
                $scope.voyagebmph = [];
                $scope.voyagecmph = [];
                $scope.voyageshiftingDelay = [];
                $scope.voyageloadmoves = [];
                $scope.voyageportStay = [];
                $scope.voyageberthStay = [];
                $scope.voyageloadtonnage = [];
                $scope.voyagedisctonnage = [];
                $scope.voyagetotaltonnage = [];
                $scope.voyagetotalladen = [];
    			$scope.voyagetotalmty = [];
    			$scope.voyageloadmty20= [];
				$scope.voyageloadmty40= [];
				$scope.voyageloadladen20 = [];
				$scope.voyageloadladen40 = [];
				$scope.voyagedismty20 = [];
				$scope.voyagedismty40 = [];
				$scope.voyagedisladen20 = [];
				$scope.voyagedisladen40 = [];
				$scope.voyagearrtugused = [];
				$scope.voyagearrmandtugused = [];
				$scope.voyagearrbowthrusters = [];
				$scope.voyagedeptugused = [];
				$scope.voyagedepmandtugused = [];
				$scope.voyagedepbowthrusters = [];
                
                
                 //avg values 
                
	            $scope.avgidleBerth= [];
				$scope.avgidlePostTime= [];
				$scope.avgidleUnBerth= [];
				$scope.avgberthingDelay= [];
				$scope.avgloadtotal20= [];
				$scope.avgloadtotal40= [];
				$scope.avgdischargetotal20= [];
				$scope.avgdischargetotal40= [];
				$scope.avgtotalmoves= [];
				$scope.avgtotLoad= [];
				$scope.avgtotDischarge= [];
				$scope.avgloadteus= [];
				$scope.avgdischargeteus= [];
				$scope.avgtotalteus= [];
				$scope.avgloadtonnage= [];
				$scope.avgdisctonnage= [];
				$scope.avgtotaltonnage= [];
				$scope.avgportStay= [];
				$scope.avgberthStay= [];
				$scope.avgtotalladen= [];
				$scope.avgtotalmty= [];
				$scope.avgloadmty20= [];
				$scope.avgloadmty40= [];
				$scope.avgloadladen20 = [];
				$scope.avgloadladen40 = [];
				$scope.avgdismty20 = [];
				$scope.avgdismty40 = [];
				$scope.avgdisladen20 = [];
				$scope.avgdisladen40 = [];
				
				
				// temp arrays
				
				$scope.tempidleBerth=[];
				$scope.tempberthingDelay=[];
				$scope.tempidlePostTime=[];
				$scope.tempberthStay=[];
				$scope.tempportStay=[];
				$scope.temploadtotal20=[];
				$scope.temploadtotal40 =[];
				$scope.temptotLoad =[];
				$scope.temptotDischarge =[];
				$scope.temptotalMoves =[];
				$scope.tempdischargetotal20 =[];
				$scope.tempdischargetotal40 =[];
				$scope.temploadteus = [];
				$scope.temptotalteus = [];
				$scope.tempdischargeteus = [];
				$scope.temploadtonnage = [];
				$scope.tempdisctonnage = [];
				$scope.temptotaltonnage = [];
				$scope.temptotalladen= [];
				$scope.temptotalmty= [];
				$scope.temploadmty20= [];
				$scope.temploadmty40= [];
				$scope.temploadladen20 = [];
				$scope.temploadladen40 = [];
				$scope.tempdismty20 = [];
				$scope.tempdismty40 = [];
				$scope.tempdisladen20 = [];
				$scope.tempdisladen40 = [];
				$scope.temptugused = [];
				$scope.tempmandtugused = [];
				$scope.tempbowthrusters = [];
                
                
                $scope.chart();
                 $scope.chartData = response.searchChartList;
                 $scope.xAxis = response.xAxisText;
                 $scope.tootip = '';
                 if($scope.xAxis == "Year and Week"){
                     $scope.tootip = '';
                     $scope.ConsolidateOptionFlag = true;
                     $scope.vesselPerf.consolidateOption = '1'; 
                 }
                if($scope.xAxis == "Voyage"){
                    $scope.tootip = '';     
                    $scope.ConsolidateOptionFlag = false;
                  }
                if($scope.xAxis == "Port"){
                    $scope.tootip = '';
                    $scope.ConsolidateOptionFlag = false;
                }
              //voyage option 
                if($scope.xAxis == "Year and Week_Voyage"){
                    $scope.xAxis = "Voyage"
                    $scope.tootip = '';
                    $scope.ConsolidateOptionFlag = true;
                    $scope.vesselPerf.consolidateOption = '2';

                }
                //service option
                if($scope.xAxis == "Year and Week_Service"){
                    $scope.xAxis = "Service"
                    $scope.tootip = '';
                    $scope.ConsolidateOptionFlag = true;
                    $scope.vesselPerf.consolidateOption = '3';
                }
                 
                 if(response.searchChartList.length >0){
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.week.push(value.weekAndYear);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.loadtotal20.push(value.loadtotal20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.loadtotal40.push(value.loadtotal40);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.dischargetotal20.push(value.dischargetotal20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.dischargetotal40.push(value.dischargetotal40);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.idleBerth.push(value.idleBerth);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.idleUnBerth.push(value.idleUnBerth);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.idlePostTime.push(value.idlePostTime);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.berthProd.push(value.berthProd);
                     });

					 $.each(response.searchChartList, function(index, value) {
						 $scope.arrtugused.push(value.arrtugused);
						 $scope.arrmandtugused.push(value.arrmandtugused);
						 $scope.arrbowthrusters.push(value.arrbowthrusters);
						 $scope.deptugused.push(value.deptugused);
						 $scope.depmandtugused.push(value.depmandtugused);
						 $scope.depbowthrusters.push(value.depbowthrusters);
					 }); 
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.bmph.push(value.bmph);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.cmph.push(value.cmph);
                     });
                     
                     $.each(response.searchChartList, function(index, value) {
                         var berthingDelay = parseFloat(value.berthingDelay);
                         $scope.berthingDelay.push(berthingDelay);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.totLoad.push(value.totLoad);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.totDischarge.push(value.totDischarge);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.shiftingDelay.push(value.shiftingDelay);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.totalMoves.push(value.totalMoves);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.portStay.push(value.portStay);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.loadteus.push(value.loadTeus);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.dischargeteus.push(value.dischargeTeus);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.totalteus.push(value.totalTeus);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.berthStay.push(value.berthStay);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.loadtonnage.push(value.loadtonnage);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.disctonnage.push(value.disctonnage);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.totaltonnage.push(value.totaltonnage);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.totalladen.push(value.totalladen);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.totalmty.push(value.totalmty);
                     });
                     
                      $.each(response.searchChartList, function( index, value ) {
                         $scope.loadmty20.push(value.loadmty20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.loadmty40.push(value.loadmty40);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.loadladen20.push(value.loadladen20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.loadladen40.push(value.loadladen40);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.dismty20.push(value.dismty20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.dismty40.push(value.dismty40);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.disladen20.push(value.disladen20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.disladen40.push(value.disladen40);
                     });
                     
                     // tool tips
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.loadTeusTooltip.push(value.voyageloadT);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.loadDiscTooltip.push(value.voyagediscT);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.loadTotalTooltip.push(value.voyagetotalT);
                     });
                     //
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageidleBerth.push(value.voyageidleBerth);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageidleUnBerth.push(value.voyageidleUnBerth);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageidlePostTime.push(value.voyageidlePostTime);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageberthingDelay.push(value.voyageberthingDelay);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageopshrs.push(value.voyageopshrs);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageberthProd.push(value.voyageberthProd);
                     });

					 $.each(response.searchChartList, function(index, value) {
						 $scope.voyagearrtugused.push(value.voyagearrtugused);
						 $scope.voyagearrmandtugused.push(value.voyagearrmandtugused);
						 $scope.voyagearrbowthrusters.push(value.voyagearrbowthrusters);
						 $scope.voyagedeptugused.push(value.voyagedeptugused);
						 $scope.voyagedepmandtugused.push(value.voyagedepmandtugused);
						 $scope.voyagedepbowthrusters.push(value.voyagedepbowthrusters);
					 }); 
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageloadtotal20.push(value.voyageloadtotal20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageloadtotal40.push(value.voyageloadtotal40);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagedischargetotal20.push(value.voyagedischargetotal20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagedischargetotal40.push(value.voyagedischargetotal40);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagetotalMoves.push(value.voyagetotalMoves);
                     });
                     
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageidtotLoad.push(value.voyageidtotLoad);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagetotDischarge.push(value.voyagetotDischarge);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagedismoves.push(value.voyagedismoves);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagebmph.push(value.voyagebmph);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagecmph.push(value.voyagecmph);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageshiftingDelay.push(value.voyageshiftingDelay);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageloadmoves.push(value.voyageloadmoves);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageportStay.push(value.voyageportStay);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageberthStay.push(value.voyageberthStay);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageloadtonnage.push(value.voyageloadtonnage);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagedisctonnage.push(value.voyagedisctonnage);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagetotaltonnage.push(value.voyagetotaltonnage);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagetotalladen.push(value.voyagetotalladen);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagetotalmty.push(value.voyagetotalmty);
                     });
                     
                      $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageloadmty20.push(value.voyageloadmty20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageloadmty40.push(value.voyageloadmty40);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageloadladen20.push(value.voyageloadladen20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyageloadladen40.push(value.voyageloadladen40);
                     });
                     
                       $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagedismty20.push(value.voyagedismty20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagedismty40.push(value.voyagedismty40);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagedisladen20.push(value.voyagedisladen20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.voyagedisladen40.push(value.voyagedisladen40);
                     });
                     
                      // new avg values 
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgidleBerth.push(value.avgidleBerth);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgidlePostTime.push(value.avgidlePostTime);
                     });
                      
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgberthingDelay.push(value.avgberthingDelay);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgloadtotal20.push(value.avgloadtotal20);
                     });
                     
                      $.each(response.searchChartList, function( index, value ) {
                         $scope.avgloadtotal40.push(value.avgloadtotal40);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgdischargetotal20.push(value.avgdischargetotal20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgdischargetotal40.push(value.avgdischargetotal40);
                     });
                     
                      $.each(response.searchChartList, function( index, value ) {
                         $scope.avgtotalmoves.push(value.avgtotalmoves);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgtotLoad.push(value.avgtotLoad);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgtotDischarge.push(value.avgtotDischarge);
                     });
                     
                      $.each(response.searchChartList, function( index, value ) {
                         $scope.avgloadteus.push(value.avgloadteus);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgdischargeteus.push(value.avgdischargeteus);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgtotalteus.push(value.avgtotalteus);
                     });
                     
                      $.each(response.searchChartList, function( index, value ) {
                         $scope.avgloadtonnage.push(value.avgloadtonnage);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgdisctonnage.push(value.avgdisctonnage);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgtotaltonnage.push(value.avgtotaltonnage);
                     });
                     
                      $.each(response.searchChartList, function( index, value ) {
                         $scope.avgportStay.push(value.avgportStay);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgberthStay.push(value.avgberthStay);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgtotalladen.push(value.avgtotalladen);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgtotalmty.push(value.avgtotalmty);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgloadmty20.push(value.avgloadmty20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgloadmty40.push(value.avgloadmty40);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgloadladen20.push(value.avgloadladen20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgloadladen40.push(value.avgloadladen40);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgdismty20.push(value.avgdismty20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgdismty40.push(value.avgdismty40);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgdisladen20.push(value.avgdisladen20);
                     });
                     
                     $.each(response.searchChartList, function( index, value ) {
                         $scope.avgdisladen40.push(value.avgdisladen40);
                     });
                      
                      
                      $("#container1Sum").hide();
				     $("#container1Avg").hide();
				     $("#container2Avg").hide();
			 	     $("#container2Sum").hide();
			  	     $("#container4Avg").hide();
				     $("#container4Sum").hide();
			 	     $("#container6Avg").hide();
				  	 $("#container6Sum").hide();
				   	 $("#container7Avg").hide();
				     $("#container7Sum").hide();
				     
				     $("#Consolidatecontainer1Sum").hide();
				     $("#Consolidatecontainer1Avg").hide();
				     $("#Consolidatecontainer2Sum").hide();
				     $("#Consolidatecontainer2Avg").hide();
				     $("#Consolidatecontainer4Sum").hide();
				     $("#Consolidatecontainer4Avg").hide();
				     $("#Consolidatecontainer6Sum").hide();
				     $("#Consolidatecontainer6Avg").hide();
				     $("#Consolidatecontainer7Sum").hide();
				     $("#Consolidatecontainer7Avg").hide();
           
                     $("#Consolidatecontainer1").show();
                     $("#Consolidatecontainer2").hide();
                     $("#Consolidatecontainer3").hide();
                     $("#Consolidatecontainer4").hide();
                     $("#Consolidatecontainer5").hide();
                     $("#Consolidatecontainer6").hide();
                     $("#Consolidatecontainer7").hide();
                     $("#tonnageButton").show();
                     $("#tonnageBackButton").hide();
                     $("#ConsolidatedischargeButton").show();
                     $("#ConsolidateloadButton").show();
                     $("#ConsolidatemphButton").show();
                     $("#ConsolidateTeusButton").show(); 
                     $("#ConsolidateprodButton").show();
                     $("#ConsolidateprodbackButton").hide();
                     $("#ConsolidateTeusbackButton").hide();
                     $("#ConsolidatemphbackButton").hide();
                     $("#ConsolidatedischargebackButton").hide();
                     $("#ConsolidatebackButton").hide();
                     $("#Consolidatecontainer1Sum").hide();
                     $("#Consolidatecontainer1Avg").show();
                     $scope.avgConMainchart('sum');
                     $scope.Consolidatechart1();
                     
                     
				     
				     
                     $("#container").hide();
                     $("#container1").hide();
                     $("#container2").hide();
                     $("#container3").hide();
                     $("#container4").hide();
					 $("#container5").hide();
					 $("#container8").hide();
                     $("#container6").hide();
                     $("#container7").hide();
                     $("#tuesButton").hide();
                     $("#tuesBackButton").hide();
                     $("#tonButton").hide();
                     $("#tonBackButton").hide();
                     $("#dischargeButton").hide();
                     $("#loadButton").hide();
                     $("#mphButton").hide();
                     $("#prodButton").hide();
                     $("#prodbackButton").hide();
                     $("#mphbackButton").hide();
                     $("#dischargebackButton").hide();
					 $("#backButton").hide();
					 $("#tugsButton").hide();
					 $("#tugsbackButton").hide();
                 } 
            }).error(function(data) {
                //logger.logError("Error Please Try Again");
            }); 
            
        }else{
            logger.logError("Please select From Date and To Date");
        } 
    }
    
    $scope.avgConMainchart = function(value){
	if(value == "sum"){ 
        $("#Consolidatecontainer1Avg").show();
        $("#Consolidatecontainer1Sum").hide();
		$scope.tempidleBerth = $scope.idleBerth;
		$scope.tempberthingDelay = $scope.berthingDelay;
		$scope.tempidlePostTime = $scope.idlePostTime;
		$scope.tempberthStay = $scope.berthStay;
		$scope.tempportStay = $scope.portStay;
		$scope.Consolidatechart1();
	}else{
		$("#Consolidatecontainer1Sum").show();
		$("#Consolidatecontainer1Avg").hide();
		$scope.tempidleBerth = $scope.avgidleBerth;
		$scope.tempberthingDelay = $scope.avgberthingDelay;
		$scope.tempidlePostTime = $scope.avgidlePostTime;
		$scope.tempberthStay = $scope.avgberthStay;
		$scope.tempportStay = $scope.avgportStay;	
		$scope.Consolidatechart1();
	}
	
}
    
    $scope.loadMovesChart = function(){ 
        $("#container").hide();
        $("#container1").hide();
        $("#container2").show();
        $("#container3").hide();
        $("#container6").hide();
        $("#container7").hide();
        $("#tuesButton").hide();
        $("#tuesBackButton").hide();
        $("#tonButton").hide();
        $("#tonBackButton").hide();
        $("#dischargeButton").hide();
        $("#dischargebackButton").hide();
        $("#loadButton").hide();
        $("#mphButton").hide();
        $("#backButton").show();
        $("#mphbackButton").hide();
        $("#prodButton").hide();
        $("#prodbackButton").hide();
        $("#container1Sum").hide();
        $("#container1Avg").hide();
        $("#container2Avg").show();
		$("#container2Sum").hide();
		$("#tugsButton").hide();
		$("#tugsbackButton").hide();
         $scope.avgLoadchart('sum');
         $scope.loadMove();
        
    }
    
    $scope.avgLoadchart = function(value){
		
		if(value == "sum"){
			$("#container2Avg").show();
            $("#container2Sum").hide();
			$scope.temploadtotal20 = $scope.loadtotal20;
			$scope.temploadtotal40 = $scope.loadtotal40;
			$scope.temptotLoad = $scope.totLoad;
			$scope.temptotDischarge = $scope.totDischarge;
			$scope.temptotalMoves = $scope.totalMoves;
			$scope.temploadmty20 = $scope.loadmty20;
			$scope.temploadmty40 = $scope.loadmty40; 
			$scope.temploadladen20 = $scope.loadladen20;
			$scope.temploadladen40 = $scope.loadladen40; 
			$scope.loadMove();
		}else{
			$("#container2Avg").hide();
            $("#container2Sum").show();
			$scope.temploadtotal20 = $scope.avgloadtotal20;
			$scope.temploadtotal40 = $scope.avgloadtotal40;
			$scope.temptotLoad = $scope.avgtotLoad;
			$scope.temptotDischarge = $scope.avgtotDischarge;
			$scope.temptotalMoves = $scope.avgtotalmoves;
			$scope.temploadmty20 = $scope.avgloadmty20;
			$scope.temploadmty40 = $scope.avgloadmty40; 
			$scope.temploadladen20 = $scope.avgloadladen20;
			$scope.temploadladen40 = $scope.avgloadladen40;
			$scope.loadMove();
		}
    }
    
    $scope.dischargeMovesChart = function(){ 
        $("#container").hide();
        $("#container1").hide();
        $("#container3").hide();
        $("#container4").show();
        $("#container6").hide();
        $("#container7").hide();
        $("#tuesButton").hide();
        $("#tuesBackButton").hide();
        $("#tonButton").hide();
        $("#tonBackButton").hide();
        $("#dischargeButton").hide();
        $("#loadButton").hide();
        $("#mphButton").hide();
        $("#dischargebackButton").show();
        $("#mphbackButton").hide();
        $("#prodButton").hide();
        $("#prodbackButton").hide();
        $("#container1Sum").hide();
        $("#container1Avg").hide();
        $("#container2Avg").hide();
        $("#container2Sum").hide();
        $("#container4Avg").show();
		$("#container4Sum").hide();
		$("#tugsButton").hide();
		$("#tugsbackButton").hide();
        $scope.avgDischargeChart('sum');
         $scope.dischargeMove();
    }
    
    $scope.avgDischargeChart = function(value){
	
	if(value == "sum"){
			$("#container4Avg").show();
            $("#container4Sum").hide();
			$scope.tempdischargetotal20 = $scope.dischargetotal20;
			$scope.tempdischargetotal40 = $scope.dischargetotal40;
			$scope.temptotLoad = $scope.totLoad;
			$scope.temptotDischarge = $scope.totDischarge;
			$scope.temptotalMoves = $scope.totalMoves; 
			$scope.tempdismty20 = $scope.dismty20;
			$scope.tempdismty40 = $scope.dismty40; 
			$scope.tempdisladen20 = $scope.disladen20;
			$scope.tempdisladen40 = $scope.disladen40; 
			$scope.dischargeMove();
		}else{
			$("#container4Avg").hide();
            $("#container4Sum").show();
			$scope.tempdischargetotal20 = $scope.avgdischargetotal20;
			$scope.tempdischargetotal40 = $scope.avgdischargetotal40;
			$scope.temptotLoad = $scope.avgtotLoad;
			$scope.temptotDischarge = $scope.avgtotDischarge;
			$scope.temptotalMoves = $scope.avgtotalmoves;
			$scope.tempdismty20 = $scope.avgdismty20;
			$scope.tempdismty40 = $scope.avgdismty40; 
			$scope.tempdisladen20 = $scope.avgdisladen20;
			$scope.tempdisladen40 = $scope.avgdisladen40; 
			$scope.dischargeMove();
		}
}
    
    $scope.mphChart = function(){ 
        $("#container").hide();
        $("#container1").hide();
        $("#container2").hide();
        $("#container3").show();
        $("#container6").hide();
        $("#container7").hide();
        $("#tuesButton").hide();
        $("#tuesBackButton").hide();
        $("#tonButton").hide();
        $("#tonBackButton").hide();
        $("#dischargeButton").hide();
        $("#loadButton").hide();
        $("#mphButton").hide();
        $("#dischargebackButton").hide();
        $("#backButton").hide();
        $("#mphbackButton").show();
        $("#prodButton").hide();
        $("#prodbackButton").hide();
        $("#container1Sum").hide();
	    $("#container1Avg").hide();
	    $("#container2Avg").hide();
	    $("#container2Sum").hide();
	    $("#container4Avg").hide();
	    $("#container4Sum").hide();
	    $("#container6Avg").hide();
		$("#container6Sum").hide();
		$("#container7Avg").hide();
		$("#container7Sum").hide();
		$("#tugsButton").hide();
		$("#tugsbackButton").hide();
         $scope.mph();
    }
    
    
    $scope.prodChart = function(){ 
        $("#container").hide();
        $("#container1").hide();
        $("#container2").hide();
        $("#container3").hide();
        $("#container5").show();
        $("#container6").hide();
        $("#container7").hide();
		$("#container8").hide();
        $("#tuesButton").hide();
        $("#tuesBackButton").hide();
        $("#tonButton").hide();
        $("#tonBackButton").hide();
        $("#dischargeButton").hide();
        $("#loadButton").hide();
        $("#mphButton").hide();
        $("#dischargebackButton").hide();
        $("#backButton").hide();
        $("#mphbackButton").hide();
        $("#prodButton").hide();
        $("#prodbackButton").show();
        $("#container1Sum").hide();
	    $("#container1Avg").hide();
	    $("#container2Avg").hide();
	    $("#container2Sum").hide();
	    $("#container4Avg").hide();
	    $("#container4Sum").hide();
	    $("#container6Avg").hide();
		$("#container6Sum").hide();
		$("#container7Avg").hide();
		$("#container7Sum").hide();
		$("#tugsButton").hide();
		$("#tugsbackButton").hide();
         $scope.productivitychart();
    }
    
    $scope.tugsChart = function(){ 
        $("#container").hide();
        $("#container1").hide();
        $("#container2").hide();
        $("#container3").hide();
        $("#container5").hide();
        $("#container6").hide();
        $("#container7").hide();
        $("#container8").show();
        $("#tuesButton").hide();
        $("#tuesBackButton").hide();
        $("#tonButton").hide();
        $("#tonBackButton").hide();
        $("#dischargeButton").hide();
        $("#loadButton").hide();
        $("#mphButton").hide();
        $("#dischargebackButton").hide();
        $("#backButton").hide();
        $("#mphbackButton").hide();
        $("#prodButton").hide();
        $("#prodbackButton").hide();
        $("#container1Sum").hide();
	    $("#container1Avg").hide();
	    $("#container2Avg").hide();
	    $("#container2Sum").hide();
	    $("#container4Avg").hide();
	    $("#container4Sum").hide();
	    $("#container6Avg").hide();
		$("#container6Sum").hide();
		$("#container7Avg").hide();
		$("#container7Sum").hide();
		$("#tugsButton").hide();
		$("#tugsbackButton").show();
         $scope.tugUsedChart();
    }
    
    $scope.backToLinechart = function(){ 
        $("#container").hide();
        $("#container1").show();
        $("#container2").hide();
        $("#container3").hide();
        $("#container4").hide();
        $("#container5").hide();
        $("#container6").hide();
        $("#container7").hide();
		$("#container8").hide();
        $("#tuesButton").show();
        $("#tuesBackButton").hide();
        $("#tonButton").show();
        $("#tonBackButton").hide();
        $("#dischargebackButton").hide();
        $("#dischargeButton").show();
        $("#loadButton").show();
        $("#mphButton").show();
        $("#prodButton").show(); 
        $("#backButton").hide();
        $("#mphbackButton").hide();
        $("#prodbackButton").hide();
        $("#container1Sum").hide();
        $("#container1Avg").show();
        $("#container2Avg").hide();
        $("#container2Sum").hide();
        $("#container4Avg").hide();
        $("#container4Sum").hide();
        $("#container6Avg").hide();
	    $("#container6Sum").hide();
	    $("#container7Avg").hide();
        $("#container7Sum").hide();
		$("#tugsButton").show();
        $("#tugsbackButton").hide();
        $scope.avgMainChart('sum');
         $scope.chart1();
    }
    
    
    $scope.TeusChart = function(){ 
        $("#container").hide();
        $("#container1").hide();
        $("#container2").hide();
        $("#container3").hide();
        $("#container5").hide();
        $("#container6").show();
        $("#container7").hide();
		$("#container8").hide();
        $("#tuesButton").hide();
        $("#tuesBackButton").show();
        $("#tonButton").hide();
        $("#tonBackButton").hide();
        $("#dischargeButton").hide();
        $("#loadButton").hide();
        $("#mphButton").hide();
        $("#dischargebackButton").hide();
        $("#backButton").hide();
        $("#mphbackButton").hide();
        $("#prodButton").hide();
        $("#prodbackButton").hide();
        $("#container1Sum").hide();
        $("#container1Avg").hide();
        $("#container2Avg").hide();
        $("#container2Sum").hide();
        $("#container4Avg").hide();
        $("#container4Sum").hide();
        $("#container6Avg").show();
        $("#container6Sum").hide();
        $("#container7Avg").hide();
        $("#container7Sum").hide();
		$("#tugsButton").hide();
		$("#tugsbackButton").hide();
         $scope.avgTeusChart('sum');
         $scope.Teus();
    }
    
     $scope.avgTeusChart = function(value){
	if(value == "sum"){
			$("#container6Avg").show();
            $("#container6Sum").hide();
			$scope.temploadteus = $scope.loadteus;
			$scope.temptotalteus = $scope.totalteus;
			$scope.tempdischargeteus = $scope.dischargeteus;  
			$scope.Teus();
		}else{
			$("#container6Avg").hide();
            $("#container6Sum").show();
			$scope.temploadteus = $scope.avgloadteus;
			$scope.temptotalteus = $scope.avgtotalteus;
			$scope.tempdischargeteus = $scope.avgdischargeteus;  
			$scope.Teus();
		}
     }
    
    $scope.Tonnage = function(){ 
        $("#container").hide();
        $("#container1").hide();
        $("#container2").hide();
        $("#container3").hide();
        $("#container5").hide();
        $("#container6").hide();
        $("#container7").show();
		$("#container8").hide();
        $("#tuesButton").hide();
        $("#tuesBackButton").hide();
        $("#tonButton").hide();
        $("#tonBackButton").show();
        $("#dischargeButton").hide();
        $("#loadButton").hide();
        $("#mphButton").hide();
        $("#dischargebackButton").hide();
        $("#backButton").hide();
        $("#mphbackButton").hide();
        $("#prodButton").hide();
        $("#prodbackButton").hide();
        $("#container1Sum").hide();
        $("#container1Avg").hide();
        $("#container2Avg").hide();
        $("#container2Sum").hide();
        $("#container4Avg").hide();
        $("#container4Sum").hide();
        $("#container6Avg").hide();
        $("#container6Sum").hide();
        $("#container7Avg").show();
        $("#container7Sum").hide();
		$("#tugsButton").hide();
		$("#tugsbackButton").hide();
         $scope.avgTonChart('sum');
         $scope.TonnageChart();
    }
    
    $scope.avgTonChart = function(value){
	if(value == "sum"){
			$("#container7Avg").show();
            $("#container7Sum").hide();
			$scope.temploadtonnage = $scope.loadtonnage;
			$scope.tempdisctonnage = $scope.disctonnage;
			$scope.temptotaltonnage = $scope.totaltonnage; 
			$scope.TonnageChart();
		}else{
			$("#container7Avg").hide();
            $("#container7Sum").show();
			$scope.temploadtonnage = $scope.avgloadtonnage;
			$scope.tempdisctonnage = $scope.avgdisctonnage;
			$scope.temptotaltonnage = $scope.avgtotaltonnage;  
			$scope.TonnageChart();
		}
   }
    
    
//    Consolidate chart
    
    
    $scope.ConsolidateloadMovesChart = function(){ 
        $("#Consolidatecontainer").hide();
        $("#Consolidatecontainer1").hide();
        $("#Consolidatecontainer2").show();
        $("#Consolidatecontainer3").hide();
        $("#ConsolidatedischargeButton").hide();
        $("#ConsolidatedischargebackButton").hide();
        $("#ConsolidateloadButton").hide();
        $("#ConsolidatemphButton").hide();
        $("#ConsolidateTeusButton").hide();
        $("#ConsolidatebackButton").show();
        $("#ConsolidatemphbackButton").hide();
        $("#ConsolidateprodButton").hide();
        $("#ConsolidateprodbackButton").hide();
        $("#tonnageButton").hide();
        $("#tonnageBackButton").hide();
        $("#Consolidatecontainer1Sum").hide();
        $("#Consolidatecontainer1Avg").hide();
        $("#Consolidatecontainer2Sum").hide();
        $("#Consolidatecontainer2Avg").show();
        $scope.avgConsolidateloadMove('sum');
         $scope.ConsolidateloadMove();
    }
    
    $scope.avgConsolidateloadMove = function(value){
	if(value == "sum"){
			$("#Consolidatecontainer2Avg").show();
            $("#Consolidatecontainer2Sum").hide();
			$scope.temploadtotal20 = $scope.loadtotal20;
			$scope.temploadtotal40 = $scope.loadtotal40;
			$scope.temptotLoad = $scope.totLoad;
			$scope.temptotDischarge = $scope.totDischarge;
			$scope.temptotalMoves = $scope.totalMoves;
			$scope.temploadmty20 = $scope.loadmty20;
			$scope.temploadmty40 = $scope.loadmty40; 
			$scope.temploadladen20 = $scope.loadladen20;
			$scope.temploadladen40 = $scope.loadladen40; 
			$scope.ConsolidateloadMove();
		}else{
			$("#Consolidatecontainer2Avg").hide();
            $("#Consolidatecontainer2Sum").show();
			$scope.temploadtotal20 = $scope.avgloadtotal20;
			$scope.temploadtotal40 = $scope.avgloadtotal40;
			$scope.temptotLoad = $scope.avgtotLoad;
			$scope.temptotDischarge = $scope.avgtotDischarge;
			$scope.temptotalMoves = $scope.avgtotalmoves;
			$scope.temploadmty20 = $scope.avgloadmty20;
			$scope.temploadmty40 = $scope.avgloadmty40; 
			$scope.temploadladen20 = $scope.avgloadladen20;
			$scope.temploadladen40 = $scope.avgloadladen40;
			$scope.ConsolidateloadMove();
		}
  }
    
    $scope.ConsolidatedischargeMovesChart = function(){ 
        $("#Consolidatecontainer").hide();
        $("#Consolidatecontainer1").hide();
        $("#Consolidatecontainer3").hide();
        $("#Consolidatecontainer4").show();
        $("#ConsolidatedischargeButton").hide();
        $("#ConsolidateloadButton").hide();
        $("#ConsolidatemphButton").hide();
        $("#ConsolidatedischargebackButton").show();
        $("#ConsolidatemphbackButton").hide();
        $("#ConsolidateTeusButton").hide();
        $("#ConsolidateprodButton").hide();
        $("#ConsolidateprodbackButton").hide();
        $("#tonnageButton").hide();
        $("#tonnageBackButton").hide();
        $("#Consolidatecontainer1Sum").hide();
        $("#Consolidatecontainer1Avg").hide();
        $("#Consolidatecontainer2Sum").hide();
        $("#Consolidatecontainer2Avg").hide();
        $("#Consolidatecontainer4Sum").hide();
        $("#Consolidatecontainer4Avg").show();
        $scope.avgConsolidateDisMove('sum');
         $scope.ConsolidatedischargeMove();
    }
    
 $scope.avgConsolidateDisMove = function(value){
	
	if(value == "sum"){
			$("#Consolidatecontainer4Avg").show();
            $("#Consolidatecontainer4Sum").hide();
			$scope.tempdischargetotal20 = $scope.dischargetotal20;
			$scope.tempdischargetotal40 = $scope.dischargetotal40;
			$scope.temptotLoad = $scope.totLoad;
			$scope.temptotDischarge = $scope.totDischarge;
			$scope.temptotalMoves = $scope.totalMoves;
			$scope.tempdismty20 = $scope.dismty20;
			$scope.tempdismty40 = $scope.dismty40; 
			$scope.tempdisladen20 = $scope.disladen20;
			$scope.tempdisladen40 = $scope.disladen40;
			$scope.ConsolidatedischargeMove();
		}else{
			$("#Consolidatecontainer4Avg").hide();
            $("#Consolidatecontainer4Sum").show();
			$scope.tempdischargetotal20 = $scope.avgdischargetotal20;
			$scope.tempdischargetotal40 = $scope.avgdischargetotal40;
			$scope.temptotLoad = $scope.avgtotLoad;
			$scope.temptotDischarge = $scope.avgtotDischarge;
			$scope.temptotalMoves = $scope.avgtotalmoves;
			$scope.tempdismty20 = $scope.avgdismty20;
			$scope.tempdismty40 = $scope.avgdismty40; 
			$scope.tempdisladen20 = $scope.avgdisladen20;
			$scope.tempdisladen40 = $scope.avgdisladen40;
			$scope.ConsolidatedischargeMove();
		}
}
    
    $scope.ConsolidatemphChart = function(){ 
        $("#Consolidatecontainer").hide();
        $("#Consolidatecontainer1").hide();
        $("#Consolidatecontainer2").hide();
        $("#Consolidatecontainer3").show();
        $("#ConsolidatedischargeButton").hide();
        $("#ConsolidateloadButton").hide();
        $("#ConsolidatemphButton").hide();
        $("#ConsolidatedischargebackButton").hide();
        $("#ConsolidatebackButton").hide();
        $("#ConsolidatemphbackButton").show();
        $("#ConsolidateTeusButton").hide();
        $("#ConsolidateprodButton").hide();
        $("#ConsolidateprodbackButton").hide();
        $("#tonnageButton").hide();
        $("#tonnageBackButton").hide();
        $("#Consolidatecontainer1Sum").hide();
        $("#Consolidatecontainer1Avg").hide();
        $("#Consolidatecontainer2Sum").hide();
        $("#Consolidatecontainer2Avg").hide();
        $("#Consolidatecontainer4Sum").hide();
        $("#Consolidatecontainer4Avg").hide();
        $("#Consolidatecontainer6Sum").hide();
        $("#Consolidatecontainer6Avg").hide();
         $("#Consolidatecontainer7Sum").hide();
        $("#Consolidatecontainer7Avg").hide();
         $scope.Consolidatemph();
    }
    
    
    $scope.ConsolidateprodChart = function(){ 
        $("#Consolidatecontainer").hide();
        $("#Consolidatecontainer1").hide();
        $("#Consolidatecontainer2").hide();
        $("#Consolidatecontainer3").hide();
        $("#Consolidatecontainer5").show();
        $("#ConsolidatedischargeButton").hide();
        $("#ConsolidateloadButton").hide();
        $("#ConsolidatemphButton").hide();
        $("#ConsolidatedischargebackButton").hide();
        $("#ConsolidatebackButton").hide();
        $("#ConsolidatemphbackButton").hide();
        $("#ConsolidateprodButton").hide();
        $("#ConsolidateTeusButton").hide();
        $("#ConsolidateprodbackButton").show();
        $("#tonnageButton").hide();
        $("#tonnageBackButton").hide();
        $("#Consolidatecontainer1Sum").hide();
	     $("#Consolidatecontainer1Avg").hide();
	     $("#Consolidatecontainer2Sum").hide();
	     $("#Consolidatecontainer2Avg").hide();
	     $("#Consolidatecontainer4Sum").hide();
	     $("#Consolidatecontainer4Avg").hide();
	     $("#Consolidatecontainer6Sum").hide();
	     $("#Consolidatecontainer6Avg").hide();
	     $("#Consolidatecontainer7Sum").hide();
	     $("#Consolidatecontainer7Avg").hide();
         $scope.Consolidateproductivitychart();
    }
    
    $scope.ConsolidateTeusChart = function(){ 
        $("#Consolidatecontainer").hide();
        $("#Consolidatecontainer1").hide();
        $("#Consolidatecontainer2").hide();
        $("#Consolidatecontainer3").hide();
        $("#Consolidatecontainer5").hide();
        $("#Consolidatecontainer6").show();
        $("#ConsolidateTeusbackButton").show();
        $("#ConsolidatedischargeButton").hide();
        $("#ConsolidateloadButton").hide();
        $("#ConsolidatemphButton").hide();
        $("#ConsolidatedischargebackButton").hide();
        $("#ConsolidatebackButton").hide();
        $("#ConsolidatemphbackButton").hide();
        $("#ConsolidateprodButton").hide();
        $("#ConsolidateTeusButton").hide();
        $("#ConsolidateprodbackButton").hide();
        $("#tonnageButton").hide();
        $("#tonnageBackButton").hide();
         $("#Consolidatecontainer1Sum").hide();
        $("#Consolidatecontainer1Avg").hide();
        $("#Consolidatecontainer2Sum").hide();
        $("#Consolidatecontainer2Avg").hide();
        $("#Consolidatecontainer4Sum").hide();
        $("#Consolidatecontainer4Avg").hide();
        $("#Consolidatecontainer6Sum").hide();
        $("#Consolidatecontainer6Avg").show();
        $("#Consolidatecontainer7Sum").hide();
        $("#Consolidatecontainer7Avg").hide();
        $scope.avgConsolidateTeus('sum');
         $scope.ConsolidateTeus();
    }
    
    
    $scope.avgConsolidateTeus = function(value){
	if(value == "sum"){
			$("#Consolidatecontainer6Avg").show();
            $("#Consolidatecontainer6Sum").hide();
			$scope.temploadteus = $scope.loadteus;
			$scope.temptotalteus = $scope.totalteus;
			$scope.tempdischargeteus = $scope.dischargeteus; 
			$scope.ConsolidateTeus();
		}else{
			$("#Consolidatecontainer6Avg").hide();
            $("#Consolidatecontainer6Sum").show();
			$scope.temploadteus = $scope.avgloadteus;
			$scope.temptotalteus = $scope.avgtotalteus;
			$scope.tempdischargeteus = $scope.avgdischargeteus;  
			$scope.ConsolidateTeus();
		}
}
    
    $scope.ConsolidateTonnage = function(){ 
        $("#Consolidatecontainer").hide();
        $("#Consolidatecontainer1").hide();
        $("#Consolidatecontainer2").hide();
        $("#Consolidatecontainer3").hide();
        $("#Consolidatecontainer5").hide();
        $("#Consolidatecontainer6").hide();
        $("#Consolidatecontainer7").show();
        $("#tonnageButton").hide();
        $("#tonnageBackButton").show();
        $("#ConsolidateTeusbackButton").hide();
        $("#ConsolidatedischargeButton").hide();
        $("#ConsolidateloadButton").hide();
        $("#ConsolidatemphButton").hide();
        $("#ConsolidatedischargebackButton").hide();
        $("#ConsolidatebackButton").hide();
        $("#ConsolidatemphbackButton").hide();
        $("#ConsolidateprodButton").hide();
        $("#ConsolidateTeusButton").hide();
        $("#ConsolidateprodbackButton").hide();
         $("#Consolidatecontainer1Sum").hide();
        $("#Consolidatecontainer1Avg").hide();
        $("#Consolidatecontainer2Sum").hide();
        $("#Consolidatecontainer2Avg").hide();
        $("#Consolidatecontainer4Sum").hide();
        $("#Consolidatecontainer4Avg").hide();
        $("#Consolidatecontainer6Sum").hide();
        $("#Consolidatecontainer6Avg").hide();
        $("#Consolidatecontainer7Sum").show();
        $("#Consolidatecontainer7Avg").hide();
        $scope.avgConsolidateTonnage('sum');
         $scope.ConsolidateTonnageChart();
    }
    
    
    $scope.avgConsolidateTonnage = function(value){
	if(value == "sum"){
			$("#Consolidatecontainer7Avg").show();
            $("#Consolidatecontainer7Sum").hide();
			$scope.temploadtonnage = $scope.loadtonnage;
			$scope.tempdisctonnage = $scope.disctonnage;
			$scope.temptotaltonnage = $scope.totaltonnage; 
			$scope.ConsolidateTonnageChart();
		}else{
			$("#Consolidatecontainer7Avg").hide();
            $("#Consolidatecontainer7Sum").show();
			$scope.temploadtonnage = $scope.avgloadtonnage;
			$scope.tempdisctonnage = $scope.avgdisctonnage;
			$scope.temptotaltonnage = $scope.avgtotaltonnage; 
			$scope.ConsolidateTonnageChart();
		}
}
    
    $scope.ConsolidatebackToLinechart = function(){ 
        $("#Consolidatecontainer").hide();
        $("#Consolidatecontainer1").show();
        $("#Consolidatecontainer2").hide();
        $("#Consolidatecontainer3").hide();
        $("#Consolidatecontainer4").hide();
        $("#Consolidatecontainer5").hide();
        $("#Consolidatecontainer6").hide();
        $("#Consolidatecontainer7").hide();
        $("#tonnageButton").show();
        $("#tonnageBackButton").hide();
        $("#ConsolidatedischargebackButton").hide();
        $("#ConsolidatedischargeButton").show();
        $("#ConsolidateloadButton").show();
        $("#ConsolidatemphButton").show();
        $("#ConsolidateprodButton").show();
        $("#ConsolidateTeusButton").show(); 
        $("#ConsolidatebackButton").hide();
        $("#ConsolidatemphbackButton").hide();
        $("#ConsolidateTeusbackButton").hide();
        $("#ConsolidateprodbackButton").hide();
     $("#Consolidatecontainer1Sum").hide();
     $("#Consolidatecontainer1Avg").show();
     $("#Consolidatecontainer2Sum").hide();
     $("#Consolidatecontainer2Avg").hide();
     $("#Consolidatecontainer4Sum").hide();
     $("#Consolidatecontainer4Avg").hide();
     $("#Consolidatecontainer6Sum").hide();
     $("#Consolidatecontainer6Avg").hide();
     $("#Consolidatecontainer7Sum").hide();
     $("#Consolidatecontainer7Avg").hide();
         $scope.Consolidatechart1();
    }
    
     $scope.chart= function(){
        Highcharts.chart('container', {

            chart: {
                type: 'column'
            },

            title: {
                text: '<b>PORT PRODUCTIVITY</b>',
                align: 'center'
            },
            subtitle: {
                text: $scope.title,
                align: 'center'
            },
            xAxis: {
                categories: $scope.week,
                align: 'center',
                title: {
                    text: $scope.xAxis,
                }
               
            },

            yAxis: {
                allowDecimals: false,
                min: 0,
                title: {
                    text: 'Hours'
                }
            },

            tooltip: {
                formatter: function () {
                    return '<b>'+ $scope.tootip + this.x + '</b><br/>' +
                        this.series.name + ': ' + this.y + '<br/>';
                }
            },

            plotOptions: {
                column: {
                    stacking: 'normal',
                        dataLabels: {
                            enabled: true,
                            style: {
                                fontSize: '10px'
                              }
                        } 
                }
            },

            series: [
                /*{
                name: 'Waiting Time',
                data: $scope.waitingTime,
                //stack: 'North America'
            },*/
            {
                name: 'Sailing Delay',
                data: $scope.idleBerth,
                
            },
           /* {
                name: 'Idle Time at Unberth',
                data: $scope.idleUnBerth,
                
            },*/ 
            {
                name: 'Berth Productivity',
                data: $scope.berthProd,
               
            }, {
                name: 'Idling Time-Post Berthing',
                data: $scope.idlePostTime,
             }, ]
        }); 
 }
   

    
    //container 1 
     $scope.chart1 = function() {
         var selectedSeries = ['Sailing Delay', 'Berthing Delay', 'Idling Time-Post Berthing', 'Total Port Stay','Total Berth Stay'];

         var chart = Highcharts.chart('container1', {
             title: {
                 text: getChartTitle(selectedSeries),
                 align: 'center'
             },
             yAxis: {
                 title: {
                     text: 'Hours'
                 }
             },
             xAxis: {
                 categories: $scope.week,
                 align: 'center',
                 title: {
                     text: $scope.xAxis,
                 }
             },
             legend: {
                 layout: 'horizontal',
                 align: 'center',
                 verticalAlign: 'bottom'
             },
             subtitle: {
                 text: $scope.title,
                 align: 'center'
             },
             tooltip: {
                 formatter: function () {
                     var tooltipText = '<b>' + $scope.tootip + this.x + '</b><br/>';
                     tooltipText += this.series.name + ': ' + this.y + '<br/>'; 
                     
                      var index = $scope.week.indexOf(this.x); 
                      
                      if (index !== -1 && selectedSeries.indexOf(this.series.name) !== -1) { 
                          if (this.series.name === 'Sailing Delay') {
                             tooltipText += 'Voyage: ' + $scope.voyageidleBerth[index] + '<br/>';
                         } else if (this.series.name === 'Berthing Delay') {
                             tooltipText += 'Voyage: ' + $scope.voyageberthingDelay[index] + '<br/>';
                         } else if (this.series.name === 'Idling Time-Post Berthing') {
                             tooltipText += 'Voyage: ' + $scope.voyageidlePostTime[index] + '<br/>';
                         }else if (this.series.name === 'Total Port Stay') {
                             tooltipText += 'Voyage: ' + $scope.voyageportStay[index] + '<br/>';
                         }else if (this.series.name === 'Total Berth Stay') {
                             tooltipText += 'Voyage: ' + $scope.voyageberthStay[index] + '<br/>';
                         }
                         
                      }

                     return tooltipText;
                 }
             },
             plotOptions: {
                 line: {
                     dataLabels: {
                         enabled: true,
                         style: {
                             fontSize: '10px'
                         }
                     },
                     enableMouseTracking: true,
                     events: {
                         legendItemClick: function() {
                             var seriesName = this.name;
                             var index = selectedSeries.indexOf(seriesName);
                             if (index !== -1) {
                                 selectedSeries.splice(index, 1);
                             } else {
                                 selectedSeries.push(seriesName);
                             }
                             chart.update({
                                 title: {
                                     text: getChartTitle(selectedSeries)
                                 },
                                 series: [{
                                         name: 'Sailing Delay',
                                         data: $scope.tempidleBerth,
                                      },
                                     {
                                         name: 'Berthing Delay',
                                         data: $scope.tempberthingDelay,
                                      },
                                     {
                                         name: 'Idling Time-Post Berthing',
                                         data: $scope.tempidlePostTime,
                                      },
                                      {
                                          name: 'Total Port Stay',
                                          data: $scope.tempportStay,
                                       },
                                       {
                                           name: 'Total Berth Stay',
                                           data: $scope.tempberthStay,
                                        }
                                 ]
                             });
                         }
                     }
                 }
             },
             series: [{
                     name: 'Sailing Delay',
                     data: $scope.tempidleBerth,
                  },
                 {
                     name: 'Berthing Delay',
                     data: $scope.tempberthingDelay,
                  },
                 {
                     name: 'Idling Time-Post Berthing',
                     data: $scope.tempidlePostTime,
                  },
                  {
                      name: 'Total Port Stay',
                      data: $scope.tempportStay,
                   },
                   {
                       name: 'Total Berth Stay',
                       data: $scope.tempberthStay,
                    }
             ],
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

         // Function to get the chart title based on selected series names
         function getChartTitle(selectedSeries) {
             if (selectedSeries.length === 0) {
                 return '<b>PORT PRODUCTIVITY</b>';
             } else if (selectedSeries.length === 5) {
                 return '<b>PORT PRODUCTIVITY</b>';
             } else {
                 return '<b>PORT PRODUCTIVITY:</b> ' + selectedSeries.join(', ');
             }
         }
     }


    
    
    
    
    $scope.loadMove= function(){
        var selectedSeries = ['Load 20', 'Load 40', 'Total Load', 'Total Discharge','Total Moves','Load Mty 20','Load Mty 40','Load Laden 20','Load Laden 40'];

        var chart = Highcharts.chart('container2', {

            title: {
                text: '<b>LOAD MOVES</b>',
                align: 'center'
            }, 
            subtitle: {
                text: $scope.title,
                align: 'center'
            },
            yAxis: {
                title: {
                    text: 'Moves'
                } 
            },

            xAxis: {
                categories: $scope.week,
                align: 'center', 
                title: {
                    text: $scope.xAxis,
                } 
            },

            legend: {
                layout: 'horizontal',
                align: 'center',
                verticalAlign: 'bottom'
            }, 
            tooltip: {
                formatter: function () {
                    var tooltipText = '<b>' + $scope.tootip + this.x + '</b><br/>';
                    tooltipText += this.series.name + ': ' + this.y + '<br/>'; 
                    
                     var index = $scope.week.indexOf(this.x); 
                     
                     if (index !== -1 && selectedSeries.indexOf(this.series.name) !== -1) { 
                         if (this.series.name === 'Load 20') {
                            tooltipText += 'Voyage: ' + $scope.voyageloadtotal20[index] + '<br/>';
                        } else if (this.series.name === 'Load 40') {
                            tooltipText += 'Voyage: ' + $scope.voyageloadtotal40[index] + '<br/>';
                        } else if (this.series.name === 'Total Load') {
                            tooltipText += 'Voyage: ' + $scope.voyageidtotLoad[index] + '<br/>';
                        }else if (this.series.name === 'Total Discharge') {
                            tooltipText += 'Voyage: ' + $scope.voyagetotDischarge[index] + '<br/>';
                        }else if (this.series.name === 'Total Moves') {
                            tooltipText += 'Voyage: ' + $scope.voyagetotalMoves[index] + '<br/>';
                        }else if (this.series.name === 'Load Mty 20') {
                            tooltipText += 'Voyage: ' + $scope.voyageloadmty20[index] + '<br/>';
                        }else if (this.series.name === 'Load Mty 40') {
                            tooltipText += 'Voyage: ' + $scope.voyageloadmty40[index] + '<br/>';
                        }else if (this.series.name === 'Load Laden 20') {
                            tooltipText += 'Voyage: ' + $scope.voyageloadladen20[index] + '<br/>';
                        }else if (this.series.name === 'Load Laden 40') {
                            tooltipText += 'Voyage: ' + $scope.voyageloadladen40[index] + '<br/>';
                        }
                        
                     }

                    return tooltipText;
                }
            },
            
            plotOptions: {
                line: {
                         dataLabels: {
                            enabled: true,
                            style: {
                                fontSize: '10px'
                              }
                        } ,
                        enableMouseTracking: true,
                        events: {
                            legendItemClick: function() {
                                var seriesName = this.name;
                                var index = selectedSeries.indexOf(seriesName);
                                if (index !== -1) {
                                    selectedSeries.splice(index, 1);
                                } else {
                                    selectedSeries.push(seriesName);
                                }
                                chart.update({
                                    title: {
                                        text: getChartTitle(selectedSeries)
                                    },
                                    series: [ 
                                        {
                                            name: 'Load 20',
                                            data: $scope.temploadtotal20,
                                            
                                        },   
                                        {
                                            name: 'Load 40',
                                            data: $scope.temploadtotal40,
                                           
                                        },
                                        {
                                            name: 'Total Load',
                                            data: $scope.temptotLoad,
                                            
                                        },{
                                            name: 'Total Discharge',
                                            data: $scope.temptotDischarge,
                                           
                                        },{
                                            name: 'Total Moves',
                                            data: $scope.temptotalMoves,
                                           
                                        },{
                                            name: 'Load Mty 20',
                                            data: $scope.temploadmty20,
                                           
                                        },{
                                            name: 'Load Mty 40',
                                            data: $scope.temploadmty40,
                                           
                                        },{
                                            name: 'Load Laden 20',
                                            data: $scope.temploadladen20,
                                           
                                        },{
                                            name: 'Load Laden 40',
                                            data: $scope.temploadladen40,
                                           
                                        }]
                                });
                            }
                        }
                }
            },

            series: [ 
            {
                name: 'Load 20',
                data: $scope.temploadtotal20,
                
            },   
            {
                name: 'Load 40',
                data: $scope.temploadtotal40,
               
            },
            {
                name: 'Total Load',
                data: $scope.temptotLoad,
                
            },
            {
                name: 'Total Discharge',
                data: $scope.temptotDischarge,
                
            },{
                name: 'Total Moves',
                data: $scope.temptotalMoves,
               
            },{
               name: 'Load Mty 20',
               data: $scope.temploadmty20,
                                           
            },{
                name: 'Load Mty 40',
                 data: $scope.temploadmty40,
                                           
             },{
               name: 'Load Laden 20',
               data: $scope.temploadladen20,
                                           
            },{
                name: 'Load Laden 40',
                 data: $scope.temploadladen40,
                                           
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
        
        // Function to get the chart title based on selected series names
        function getChartTitle(selectedSeries) {
            if (selectedSeries.length === 0) {
                return '<b>LOAD MOVES</b>';
            } else if (selectedSeries.length === 5) {
                return '<b>LOAD MOVES</b>';
            } else {
                return '<b>LOAD MOVES:</b> ' + selectedSeries.join(', ');
            }
        }

        }
    
    
    $scope.dischargeMove= function(){
        var selectedSeries = ['Discharge 20', 'Discharge 40', 'Total Discharge', 'Total Load','Total Moves','Disc Mty 20','Disc Mty 40','Disc Laden 20','Disc Laden 40'];

        var chart =  Highcharts.chart('container4', {

            title: {
                text: '<b>DISCHARGE MOVES</b>',
                align: 'center'
            }, 
            subtitle: {
                text: $scope.title,
                align: 'center'
            },
            yAxis: {
                title: {
                    text: 'Moves'
                } 
            },

            xAxis: {
                categories: $scope.week,
                align: 'center', 
                title: {
                    text: $scope.xAxis,
                } 
            },

            legend: {
                layout: 'horizontal',
                align: 'center',
                verticalAlign: 'bottom'
            }, 
            tooltip: {
                formatter: function () {
                    var tooltipText = '<b>' + $scope.tootip + this.x + '</b><br/>';
                    tooltipText += this.series.name + ': ' + this.y + '<br/>'; 
                    
                     var index = $scope.week.indexOf(this.x); 
                     
                     if (index !== -1 && selectedSeries.indexOf(this.series.name) !== -1) { 
                         if (this.series.name === 'Discharge 20') {
                            tooltipText += 'Voyage: ' + $scope.voyagedischargetotal20[index] + '<br/>';
                        } else if (this.series.name === 'Discharge 40') {
                            tooltipText += 'Voyage: ' + $scope.voyagedischargetotal40[index] + '<br/>';
                        } else if (this.series.name === 'Total Discharge') {
                            tooltipText += 'Voyage: ' + $scope.voyagetotDischarge[index] + '<br/>';
                        }else if (this.series.name === 'Total Load') {
                            tooltipText += 'Voyage: ' + $scope.voyageidtotLoad[index] + '<br/>';
                        }else if (this.series.name === 'Total Moves') {
                            tooltipText += 'Voyage: ' + $scope.voyagetotalMoves[index] + '<br/>';
                        }else if (this.series.name === 'Disc Mty 20') {
                            tooltipText += 'Voyage: ' + $scope.voyagedismty20[index] + '<br/>';
                        }else if (this.series.name === 'Disc Mty 40') {
                            tooltipText += 'Voyage: ' + $scope.voyagedismty40[index] + '<br/>';
                        }else if (this.series.name === 'Disc Laden 20') {
                            tooltipText += 'Voyage: ' + $scope.voyagedisladen20[index] + '<br/>';
                        }else if (this.series.name === 'Disc Laden 40') {
                            tooltipText += 'Voyage: ' + $scope.voyagedisladen40[index] + '<br/>';
                        }
                        
                     }

                    return tooltipText;
                }
            },
            
            plotOptions: {
                line: {
                         dataLabels: {
                            enabled: true,
                            style: {
                                fontSize: '10px'
                              }
                        } ,
                        enableMouseTracking: true,
                        events: {
                            legendItemClick: function() {
                                var seriesName = this.name;
                                var index = selectedSeries.indexOf(seriesName);
                                if (index !== -1) {
                                    selectedSeries.splice(index, 1);
                                } else {
                                    selectedSeries.push(seriesName);
                                }
                                chart.update({
                                    title: {
                                        text: getChartTitle(selectedSeries)
                                    },
                                    series: [  
                                        {
                                            name: 'Discharge 20',
                                            data: $scope.tempdischargetotal20,
                                            
                                        },   
                                        {
                                            name: 'Discharge 40',
                                            data: $scope.tempdischargetotal40,
                                           
                                        },{
                                            name: 'Total Discharge',
                                            data: $scope.temptotDischarge,
                                           
                                        },{
                                            name: 'Total Load',
                                            data: $scope.temptotLoad,
                                           
                                        },{
                                            name: 'Total Moves',
                                            data: $scope.temptotalMoves,
                                           
                                        },{
                                            name: 'Disc Mty 20',
                                            data: $scope.tempdismty20,
                                           
                                        },{
                                            name: 'Disc Mty 40',
                                            data: $scope.tempdismty40,
                                           
                                        },{
                                            name: 'Disc Laden 20',
                                            data: $scope.tempdisladen20,
                                           
                                        },{
                                            name: 'Disc Laden 40',
                                            data: $scope.tempdisladen40,
                                           
                                        }]
                                });
                            }
                        }
                }
            },

            series: [  
            {
                name: 'Discharge 20',
                data: $scope.tempdischargetotal20,
                
            },   
            {
                name: 'Discharge 40',
                data: $scope.tempdischargetotal40,
               
            },{
                name: 'Total Discharge',
                data: $scope.temptotDischarge,
               
            },{
                name: 'Total Load',
                data: $scope.temptotLoad,
               
            },{
                name: 'Total Moves',
                data: $scope.temptotalMoves,
               
            },{
                name: 'Disc Mty 20',
                data: $scope.tempdismty20,
                                           
             },{
                name: 'Disc Mty 40',
                data: $scope.tempdismty40,
                                           
           },{
               name: 'Disc Laden 20',
               data: $scope.tempdisladen20,
                                           
           },{
              name: 'Disc Laden 40',
             data: $scope.tempdisladen40,
                                           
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
        
        
        // Function to get the chart title based on selected series names
        function getChartTitle(selectedSeries) {
            if (selectedSeries.length === 0) {
                return '<b>DISCHARGE MOVES</b>';
            } else if (selectedSeries.length === 5) {
                return '<b>DISCHARGE MOVES</b>';
            } else {
                return '<b>DISCHARGE MOVES:</b> ' + selectedSeries.join(', ');
            }
        }

        }
    
    
    $scope.mph= function(){
		//Change the BMPH name to Terminal productivity based on antony request
        var selectedSeries = ['TERMINAL PRODUCTIVITY', 'CMPH'];

        var chart = Highcharts.chart('container3', {

            title: {
                text: '<b>TERMINAL PRODUCTIVITY/CMPH</b>',
                align: 'center'
            }, 
            subtitle: {
                text: $scope.title,
                align: 'center'
            },
            yAxis: {
                title: {
                    text: 'Per Hour'
                } 
            },

            xAxis: {
                categories: $scope.week,
                align: 'center', 
                title: {
                    text: $scope.xAxis,
                } 
            },

            legend: {
                layout: 'horizontal',
                align: 'center',
                verticalAlign: 'bottom'
            }, 
            tooltip: {
                formatter: function () {
                    var tooltipText = '<b>' + $scope.tootip + this.x + '</b><br/>';
                    tooltipText += this.series.name + ': ' + this.y + '<br/>'; 
                    
                     var index = $scope.week.indexOf(this.x); 
                     
                     if (index !== -1 && selectedSeries.indexOf(this.series.name) !== -1) { 
                         if (this.series.name === 'TERMINAL PRODUCTIVITY') {
                            tooltipText += 'Voyage: ' + $scope.voyagebmph[index] + '<br/>';
                        } else if (this.series.name === 'CMPH') {
                            tooltipText += 'Voyage: ' + $scope.voyagecmph[index] + '<br/>';
                        }
                        
                     }

                    return tooltipText;
                }
            },
            
            plotOptions: {
                line: {
                         dataLabels: {
                            enabled: true,
                            style: {
                                fontSize: '10px'
                              }
                        } ,
                        enableMouseTracking: true,
                        events: {
                            legendItemClick: function() {
                                var seriesName = this.name;
                                var index = selectedSeries.indexOf(seriesName);
                                if (index !== -1) {
                                    selectedSeries.splice(index, 1);
                                } else {
                                    selectedSeries.push(seriesName);
                                }
                                chart.update({
                                    title: {
                                        text: getChartTitle(selectedSeries)
                                    },
                                    series: [ 
                                        {
											//Change the BMPH name to Terminal productivity based on antony request
                                           name: 'TERMINAL PRODUCTIVITY', 
                                            data: $scope.bmph,
                                            
                                        },   
                                        {
                                            name: 'CMPH',
                                            data: $scope.cmph,
                                           
                                        }]
                                });
                            }
                        }
                }
            },

            series: [ 
            {
				//Change the BMPH name to Terminal productivity based on antony request
                name: 'TERMINAL PRODUCTIVITY',
                data: $scope.bmph,
                
            },   
            {
                name: 'CMPH',
                data: $scope.cmph,
               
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

        
        // Function to get the chart title based on selected series names
        function getChartTitle(selectedSeries) {
            if (selectedSeries.length === 0) {
                return '<b>TERMINAL PRODUCTIVITY/CMPH</b>';
            } else if (selectedSeries.length === 1 && selectedSeries == 'TERMINAL PRODUCTIVITY') {
                return '<b>TERMINAL PRODUCTIVITY</b>';
            } else if (selectedSeries.length === 1 && selectedSeries == 'CMPH'){
                return '<b>CMPH</b>';
            }else{
                return '<b>TERMINAL PRODUCTIVITY/CMPH</b>';
            }
        }
        }
    
    
    
    $scope.productivitychart= function(){
        Highcharts.chart('container5', {

            title: {
                text: '<b>BMPH</b>',
                align: 'center'
            }, 
            subtitle: {
                text: $scope.title,
                align: 'center'
            },
            yAxis: {
                title: {
                    text: 'Moves Per Hr'
                } 
            },

            xAxis: {
                categories: $scope.week,
                align: 'center', 
                title: {
                    text: $scope.xAxis,
                } 
            },

            legend: {
                layout: 'horizontal',
                align: 'center',
                verticalAlign: 'bottom'
            }, 
            tooltip: {
                formatter: function () {
                    var tooltipText = '<b>' + $scope.tootip + this.x + '</b><br/>';
                    tooltipText += this.series.name + ': ' + this.y + '<br/>'; 
                    
                     var index = $scope.week.indexOf(this.x); 
                     
                     if (index !== -1) { 
                         if (this.series.name === 'BMPH') {
                            tooltipText += 'Voyage: ' + $scope.voyageberthProd[index] + '<br/>';
                        } 
                        
                     }

                    return tooltipText;
                }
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

            series: [  
            {
				 //Change the Berth Productivity name to BMPH based on antony request
                 name: 'BMPH',
                data: $scope.berthProd,
               
            } ],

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

	// TUG CHart

	$scope.tugUsedChart = function() {
		var selectedSeries = ['Arrival Total Tugs', 'Arrival Mandatory Tugs', 'Arrival Bow Thrusters', 'Departure Total Tugs', 'Departure Mandatory Tugs', 'Departure Bow Thrusters'];

		var charttug = Highcharts.chart("container8", {
			chart: {
				type: "line",
			},
			title: {
				text: "Total No. of Tugs and Bow Thrusters used",
			},
			subtitle: {
				text: $scope.title,
				align: 'center'
			},
			xAxis: {
				categories: $scope.week,
				align: 'center',
				title: {
					text: $scope.xAxis,
				}
			},
			yAxis: {
				min: 0,
				title: {
					text: "No. of Tugs or Bow Thrusters Used",
				},
			}, legend: {
				layout: 'horizontal',
				align: 'center',
				verticalAlign: 'bottom'
			},
			tooltip: {
				formatter: function() {
					var tooltipText = '<b>' + $scope.tootip + this.x + '</b><br/>';
					tooltipText += this.series.name + ': ' + this.y + '<br/>';

					var index = $scope.week.indexOf(this.x);

					if (index !== -1 && selectedSeries.indexOf(this.series.name) !== -1) {
						if (this.series.name === 'Arrival Total Tugs') {
							tooltipText += 'Voyage: ' + $scope.voyagearrtugused[index] + '<br/>';
						} else if (this.series.name === 'Arrival Mandatory Tugs') {
							tooltipText += 'Voyage: ' + $scope.voyagearrmandtugused[index] + '<br/>';
						} else if (this.series.name === 'Arrival Bow Thrusters') {
							tooltipText += 'Voyage: ' + $scope.voyagearrbowthrusters[index] + '<br/>';
						} else if (this.series.name === 'Departure Total Tugs') {
							tooltipText += 'Voyage: ' + $scope.voyagedeptugused[index] + '<br/>';
						} else if (this.series.name === 'Departure Mandatory Tugs') {
							tooltipText += 'Voyage: ' + $scope.voyagedepmandtugused[index] + '<br/>';
						} else if (this.series.name === 'Departure Bow Thrusters') {
							tooltipText += 'Voyage: ' + $scope.voyagedepbowthrusters[index] + '<br/>';
						}

					}

					return tooltipText;
				}
			},

			plotOptions: {
				line: {
					dataLabels: {
						enabled: true,
						style: {
							fontSize: '10px'
						}
					},
					enableMouseTracking: true,
					events: {
						legendItemClick: function() {
							var seriesName = this.name;
							var index = selectedSeries.indexOf(seriesName);
							if (index !== -1) {
								selectedSeries.splice(index, 1);
							} else {
								selectedSeries.push(seriesName);
							}
							charttug.update({
								title: {
									text: "Total No. of Tugs and Bow Thrusters used",
								},
//								subtitle: {
//									text: getChartTitle(selectedSeries)
//								},
								series: [{
									type: 'column',
									name: 'Arrival Total Tugs',
									data: $scope.arrtugused
								}, {
									type: 'column',
									name: 'Departure Total Tugs',
									data: $scope.deptugused
								}, {
									type: 'line',
									step: 'center',
									name: 'Arrival Mandatory Tugs',
									data: $scope.arrmandtugused,
									marker: {
										lineWidth: 2,
										lineColor: "#33A1FF",
										fillColor: 'var(--highcharts-background-color, white)'
									}
								}, {
									type: 'line',
									step: 'center',
									name: 'Departure Mandatory Tugs',
									data: $scope.depmandtugused,
									marker: {
										lineWidth: 2,
										lineColor: "#D221A2",
										fillColor: 'var(--highcharts-background-color, white)'
									}
								}, {
									type: 'line',
									step: 'center',
									name: 'Arrival Bow Thruster',
									data: $scope.arrbowthrusters,
									marker: {
										lineWidth: 2,
										lineColor: "#28A745",
										fillColor: 'var(--highcharts-background-color, white)'
									}
								}, {
									type: 'line',
									step: 'center',
									name: 'Departure Bow Thruster',
									data: $scope.depbowthrusters,
									marker: {
										lineWidth: 2,
										lineColor: "#3EC2EE",
										fillColor: 'var(--highcharts-background-color, white)'
									}
								}]
							});
						}
					}
				}
			},
			series: [{
				type: 'column',
				name: 'Arrival Total Tugs',
				data: $scope.arrtugused
			}, {
				type: 'column',
				name: 'Departure Total Tugs',
				data: $scope.deptugused
			}, {
				type: 'line',
				step: 'center',
				name: 'Arrival Mandatory Tugs',
				data: $scope.arrmandtugused,
				marker: {
					lineWidth: 2,
					lineColor: "#33A1FF",
					fillColor: 'var(--highcharts-background-color, white)'
				}
			}, {
				type: 'line',
				step: 'center',
				name: 'Departure Mandatory Tugs',
				data: $scope.depmandtugused,
				marker: {
					lineWidth: 2,
					lineColor: "#D221A2",
					fillColor: 'var(--highcharts-background-color, white)'
				}
			}, {
				type: 'line',
				step: 'center',
				name: 'Arrival Bow Thruster',
				data: $scope.arrbowthrusters,
				marker: {
					lineWidth: 2,
					lineColor: "#28A745",
					fillColor: 'var(--highcharts-background-color, white)'
				}
			}, {
				type: 'line',
				step: 'center',
				name: 'Departure Bow Thruster',
				data: $scope.depbowthrusters,
				marker: {
					lineWidth: 2,
					lineColor: "#3EC2EE",
					fillColor: 'var(--highcharts-background-color, white)'
				}
			}]
			, responsive: {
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
		})
		
//		// Function to get the chart title based on selected series names
//        function getChartTitle(selectedSeries) {
//            if (selectedSeries.length === 0) {
//                return '<b></b>';
//            } else if (selectedSeries.length === 6) {
//                return '<b></b>';
//            } else {
//                return '<b>TEUS:</b> ' + selectedSeries.join(', ');
//            }
//        }



	}


    // teus chart
    
    
    $scope.Teus= function(){
        var selectedSeries = ['Load TEUS', 'Discharge TEUS', 'Total TEUS'];

        var chart =  Highcharts.chart('container6', {

            title: {
                text: '<b>TEUS</b>',
                align: 'center'
            }, 
            subtitle: {
                text: $scope.title,
                align: 'center'
            },
            yAxis: {
                title: {
                    text: 'Teus'
                } 
            },

            xAxis: {
                categories: $scope.week,
                align: 'center', 
                title: {
                    text: $scope.xAxis,
                } 
            },

            legend: {
                layout: 'horizontal',
                align: 'center',
                verticalAlign: 'bottom'
            }, 
            tooltip: {
                formatter: function () {
                    var tooltipText = '<b>' + $scope.tootip + this.x + '</b><br/>';
                    tooltipText += this.series.name + ': ' + this.y + '<br/>'; 
                    
                     var index = $scope.week.indexOf(this.x); 
                     
                     if (index !== -1 && selectedSeries.indexOf(this.series.name) !== -1) { 
                         if (this.series.name === 'Load TEUS') {
                            tooltipText += 'Voyage: ' + $scope.loadTeusTooltip[index] + '<br/>';
                        } else if (this.series.name === 'Discharge TEUS') {
                            tooltipText += 'Voyage: ' + $scope.loadDiscTooltip[index] + '<br/>';
                        } else if (this.series.name === 'Total TEUS') {
                            tooltipText += 'Voyage: ' + $scope.loadTotalTooltip[index] + '<br/>';
                        }
                        
                     }

                    return tooltipText;
                }
            },
            
            plotOptions: {
                line: {
                         dataLabels: {
                            enabled: true,
                            style: {
                                fontSize: '10px'
                              }
                        } ,
                        enableMouseTracking: true,
                        events: {
                            legendItemClick: function() {
                                var seriesName = this.name;
                                var index = selectedSeries.indexOf(seriesName);
                                if (index !== -1) {
                                    selectedSeries.splice(index, 1);
                                } else {
                                    selectedSeries.push(seriesName);
                                }
                                chart.update({
                                    title: {
                                        text: getChartTitle(selectedSeries)
                                    },
                                    series: [  
                                        {
                                            name: 'Load TEUS',
                                            data: $scope.temploadteus,
                                            
                                        },   
                                        {
                                            name: 'Discharge TEUS',
                                            data: $scope.tempdischargeteus,
                                           
                                        },{
                                            name: 'Total TEUS',
                                            data: $scope.temptotalteus,
                                           
                                        } ]
                                });
                            }
                        }
                }
            },

            series: [  
            {
                name: 'Load TEUS',
                data: $scope.temploadteus,
                
            },   
            {
                name: 'Discharge TEUS',
                data: $scope.tempdischargeteus,
               
            },{
                name: 'Total TEUS',
                data: $scope.temptotalteus,
               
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
        
        
        // Function to get the chart title based on selected series names
        function getChartTitle(selectedSeries) {
            if (selectedSeries.length === 0) {
                return '<b>TEUS</b>';
            } else if (selectedSeries.length === 3) {
                return '<b>TEUS</b>';
            } else {
                return '<b>TEUS:</b> ' + selectedSeries.join(', ');
            }
        }

        }
    
    
    
   //  Tonnage Chart
    
    
    $scope.TonnageChart= function(){
        var selectedSeries = ['Load Tonnage', 'Discharge Tonnage', 'Total Tonnage'];
        
        Highcharts.setOptions({
			lang: {
		  	thousandsSep: ','
		  }
		})

        var chart =  Highcharts.chart('container7', {

            title: {
                text: '<b>TONNAGE</b>',
                align: 'center'
            }, 
            subtitle: {
                text: $scope.title,
                align: 'center'
            },
            yAxis: {
                title: {
                    text: 'Ton'
                } 
            },

            xAxis: {
                categories: $scope.week,
                align: 'center', 
                title: {
                    text: $scope.xAxis,
                } 
            },

            legend: {
                layout: 'horizontal',
                align: 'center',
                verticalAlign: 'bottom'
            }, 
            tooltip: {
                formatter: function () {
                    var tooltipText = '<b>' + $scope.tootip + this.x + '</b><br/>';
                    tooltipText += this.series.name + ': ' + this.y + '<br/>'; 
                    
                     var index = $scope.week.indexOf(this.x); 
                     
                     if (index !== -1 && selectedSeries.indexOf(this.series.name) !== -1) { 
                         if (this.series.name === 'Load Tonnage') {
                            tooltipText += 'Voyage: ' + $scope.voyageloadtonnage[index] + '<br/>';
                        } else if (this.series.name === 'Discharge Tonnage') {
                            tooltipText += 'Voyage: ' + $scope.voyagedisctonnage[index] + '<br/>';
                        } else if (this.series.name === 'Total Tonnage') {
                            tooltipText += 'Voyage: ' + $scope.voyagetotaltonnage[index] + '<br/>';
                        }
                        
                     }

                    return tooltipText;
                }
            },
            
            plotOptions: {
                line: {
                         dataLabels: {
                            enabled: true,
                            style: {
                                fontSize: '10px'
                              }
                        } ,
                        enableMouseTracking: true,
                        events: {
                            legendItemClick: function() {
                                var seriesName = this.name;
                                var index = selectedSeries.indexOf(seriesName);
                                if (index !== -1) {
                                    selectedSeries.splice(index, 1);
                                } else {
                                    selectedSeries.push(seriesName);
                                }
                                chart.update({
                                    title: {
                                        text: getChartTitle(selectedSeries)
                                    },
                                    series: [  
                                        {
                                            name: 'Load Tonnage',
                                            data: $scope.temploadtonnage,
                                            
                                        },   
                                        {
                                            name: 'Discharge Tonnage',
                                            data: $scope.tempdisctonnage,
                                           
                                        },{
                                            name: 'Total Tonnage',
                                            data: $scope.temptotaltonnage,
                                           
                                        } ]
                                });
                            }
                        }
                }
            },

            series: [  
            {
                name: 'Load Tonnage',
                data: $scope.temploadtonnage,
                
            },   
            {
                name: 'Discharge Tonnage',
                data: $scope.tempdisctonnage,
               
            },{
                name: 'Total Tonnage',
                data: $scope.temptotaltonnage,
               
            } ],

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
        
        
        // Function to get the chart title based on selected series names
        function getChartTitle(selectedSeries) {
            if (selectedSeries.length === 0) {
                return '<b>TONNAGE</b>';
            } else if (selectedSeries.length === 3) {
                return '<b>TONNAGE</b>';
            } else {
                return '<b>TONNAGE:</b> ' + selectedSeries.join(', ');
            }
        }

        }
    
    
    
    
    
    // Consolidate chart 
    
    
    //container 1 
    $scope.Consolidatechart1 = function() {
        var selectedSeries = ['Sailing Delay', 'Berthing Delay', 'Idling Time-Post Berthing', 'Total Port Stay','Total Berth Stay'];

        var chart = Highcharts.chart('Consolidatecontainer1', {
            title: {
                text: getChartTitle(selectedSeries),
                align: 'center'
            },
            yAxis: {
                title: {
                    text: 'Hours'
                }
            },
            xAxis: {
                categories: $scope.week,
                align: 'center',
                title: {
                    text: $scope.xAxis,
                }
            },
            legend: {
                layout: 'horizontal',
                align: 'center',
                verticalAlign: 'bottom'
            },
            subtitle: {
                text: $scope.title,
                align: 'center'
            },
            tooltip: {
                formatter: function () {
                    var tooltipText = '<b>' + $scope.tootip + this.x + '</b><br/>';
                    tooltipText += this.series.name + ': ' + this.y + '<br/>'; 
                    
                     var index = $scope.week.indexOf(this.x); 
                     
                     if (index !== -1 && selectedSeries.indexOf(this.series.name) !== -1) { 
                         if (this.series.name === 'Sailing Delay') {
                            tooltipText += 'Voyage: ' + $scope.voyageidleBerth[index] + '<br/>';
                        } else if (this.series.name === 'Berthing Delay') {
                            tooltipText += 'Voyage: ' + $scope.voyageberthingDelay[index] + '<br/>';
                        } else if (this.series.name === 'Idling Time-Post Berthing') {
                            tooltipText += 'Voyage: ' + $scope.voyageidlePostTime[index] + '<br/>';
                        }else if (this.series.name === 'Total Port Stay') {
                            tooltipText += 'Voyage: ' + $scope.voyageportStay[index] + '<br/>';
                        }else if (this.series.name === 'Total Berth Stay') {
                            tooltipText += 'Voyage: ' + $scope.voyageberthStay[index] + '<br/>';
                        }
                        
                     }

                    return tooltipText;
                }
            },
            plotOptions: {
                line: {
                    dataLabels: {
                        enabled: true,
                        style: {
                            fontSize: '10px'
                        }
                    },
                    enableMouseTracking: true,
                    events: {
                        legendItemClick: function() {
                            var seriesName = this.name;
                            var index = selectedSeries.indexOf(seriesName);
                            if (index !== -1) {
                                selectedSeries.splice(index, 1);
                            } else {
                                selectedSeries.push(seriesName);
                            }
                            chart.update({
                                title: {
                                    text: getChartTitle(selectedSeries)
                                },
                                series: [{
                                        name: 'Sailing Delay',
                                        data: $scope.tempidleBerth,
                                     },
                                    {
                                        name: 'Berthing Delay',
                                        data: $scope.tempberthingDelay,
                                     },
                                    {
                                        name: 'Idling Time-Post Berthing',
                                        data: $scope.tempidlePostTime,
                                     },
                                     {
                                         name: 'Total Port Stay',
                                         data: $scope.tempportStay,
                                      },
                                      {
                                          name: 'Total Berth Stay',
                                          data: $scope.tempberthStay,
                                       }
                                ]
                            });
                        }
                    }
                }
            },
            series: [{
                    name: 'Sailing Delay',
                    data: $scope.tempidleBerth,
                 },
                {
                    name: 'Berthing Delay',
                    data: $scope.tempberthingDelay,
                 },
                {
                    name: 'Idling Time-Post Berthing',
                    data: $scope.tempidlePostTime,
                 },
                 {
                     name: 'Total Port Stay',
                     data: $scope.tempportStay,
                  },{
                      name: 'Total Berth Stay',
                      data: $scope.tempberthStay,
                   }
            ],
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

        // Function to get the chart title based on selected series names
        function getChartTitle(selectedSeries) {
            if (selectedSeries.length === 0) {
                return '<b>COMPILED - PORT PRODUCTIVITY</b>';
            } else if (selectedSeries.length === 5) {
                return '<b>COMPILED - PORT PRODUCTIVITY</b>';
            } else {
                return '<b>COMPILED - PORT PRODUCTIVITY:</b> ' + selectedSeries.join(', ');
            }
        }
    }


   
   
   
   
   $scope.ConsolidateloadMove= function(){
       var selectedSeries = ['Load 20', 'Load 40', 'Total Load', 'Total Discharge','Total Moves','Load Mty 20','Load Mty 40','Load Laden 20','Load Laden 40'];

       var chart = Highcharts.chart('Consolidatecontainer2', {

           title: {
               text: '<b>COMPILED - LOAD MOVES</b>',
               align: 'center'
           }, 
           subtitle: {
               text: $scope.title,
               align: 'center'
           },
           yAxis: {
               title: {
                   text: 'Moves'
               } 
           },

           xAxis: {
               categories: $scope.week,
               align: 'center', 
               title: {
                   text: $scope.xAxis,
               } 
           },

           legend: {
               layout: 'horizontal',
               align: 'center',
               verticalAlign: 'bottom'
           }, 
           tooltip: {
               formatter: function () {
                   var tooltipText = '<b>' + $scope.tootip + this.x + '</b><br/>';
                   tooltipText += this.series.name + ': ' + this.y + '<br/>'; 
                   
                    var index = $scope.week.indexOf(this.x); 
                    
                    if (index !== -1 && selectedSeries.indexOf(this.series.name) !== -1) { 
                        if (this.series.name === 'Load 20') {
                           tooltipText += 'Voyage: ' + $scope.voyageloadtotal20[index] + '<br/>';
                       } else if (this.series.name === 'Load 40') {
                           tooltipText += 'Voyage: ' + $scope.voyageloadtotal40[index] + '<br/>';
                       } else if (this.series.name === 'Total Load') {
                           tooltipText += 'Voyage: ' + $scope.voyageidtotLoad[index] + '<br/>';
                       }else if (this.series.name === 'Total Discharge') {
                           tooltipText += 'Voyage: ' + $scope.voyagetotDischarge[index] + '<br/>';
                       }else if (this.series.name === 'Total Moves') {
                           tooltipText += 'Voyage: ' + $scope.voyagetotalMoves[index] + '<br/>';
                       }else if (this.series.name === 'Load Mty 20') {
                            tooltipText += 'Voyage: ' + $scope.voyageloadmty20[index] + '<br/>';
                        }else if (this.series.name === 'Load Mty 40') {
                            tooltipText += 'Voyage: ' + $scope.voyageloadmty40[index] + '<br/>';
                        }else if (this.series.name === 'Load Laden 20') {
                            tooltipText += 'Voyage: ' + $scope.voyageloadladen20[index] + '<br/>';
                        }else if (this.series.name === 'Load Laden 40') {
                            tooltipText += 'Voyage: ' + $scope.voyageloadladen40[index] + '<br/>';
                        }
                       
                    }

                   return tooltipText;
               }
           },
           
           plotOptions: {
               line: {
                        dataLabels: {
                           enabled: true,
                           style: {
                               fontSize: '10px'
                             }
                       } ,
                       enableMouseTracking: true,
                       events: {
                           legendItemClick: function() {
                               var seriesName = this.name;
                               var index = selectedSeries.indexOf(seriesName);
                               if (index !== -1) {
                                   selectedSeries.splice(index, 1);
                               } else {
                                   selectedSeries.push(seriesName);
                               }
                               chart.update({
                                   title: {
                                       text: getChartTitle(selectedSeries)
                                   },
                                   series: [ 
                                       {
                                           name: 'Load 20',
                                           data: $scope.temploadtotal20,
                                           
                                       },   
                                       {
                                           name: 'Load 40',
                                           data: $scope.temploadtotal40,
                                          
                                       },
                                       {
                                           name: 'Total Load',
                                           data: $scope.temptotLoad,
                                           
                                       },{
                                           name: 'Total Discharge',
                                           data: $scope.temptotDischarge,
                                          
                                       },{
                                           name: 'Total Moves',
                                           data: $scope.temptotalMoves,
                                          
                                       },{
                                            name: 'Load Mty 20',
                                            data: $scope.temploadmty20,
                                           
                                        },{
                                            name: 'Load Mty 40',
                                            data: $scope.temploadmty40,
                                           
                                        },{
                                            name: 'Load Laden 20',
                                            data: $scope.temploadladen20,
                                           
                                        },{
                                            name: 'Load Laden 40',
                                            data: $scope.temploadladen40,
                                           
                                        }]
                               });
                           }
                       }
               }
           },

           series: [ 
           {
               name: 'Load 20',
               data: $scope.temploadtotal20,
               
           },   
           {
               name: 'Load 40',
               data: $scope.temploadtotal40,
              
           },
           {
               name: 'Total Load',
               data: $scope.temptotLoad,
               
           },
           {
               name: 'Total Discharge',
               data: $scope.temptotDischarge,
               
           },{
               name: 'Total Moves',
               data: $scope.temptotalMoves,
              
           },{
               name: 'Load Mty 20',
               data: $scope.temploadmty20,
                                           
            },{
                name: 'Load Mty 40',
                 data: $scope.temploadmty40,
                                           
             },{
               name: 'Load Laden 20',
               data: $scope.temploadladen20,
                                           
            },{
                name: 'Load Laden 40',
                 data: $scope.temploadladen40,
                                           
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
       
       // Function to get the chart title based on selected series names
       function getChartTitle(selectedSeries) {
           if (selectedSeries.length === 0) {
               return '<b>COMPILED - LOAD MOVES</b>';
           } else if (selectedSeries.length === 5) {
               return '<b>COMPILED - LOAD MOVES</b>';
           } else {
               return '<b>COMPILED - LOAD MOVES:</b> ' + selectedSeries.join(', ');
           }
       }

       }
   
   
   $scope.ConsolidatedischargeMove= function(){
       var selectedSeries = ['Discharge 20', 'Discharge 40', 'Total Discharge', 'Total Load','Total Moves','Disc Mty 20','Disc Mty 40','Disc Laden 20','Disc Laden 40'];

       var chart =  Highcharts.chart('Consolidatecontainer4', {

           title: {
               text: '<b>COMPILED - DISCHARGE MOVES</b>',
               align: 'center'
           }, 
           subtitle: {
               text: $scope.title,
               align: 'center'
           },
           yAxis: {
               title: {
                   text: 'Moves'
               } 
           },

           xAxis: {
               categories: $scope.week,
               align: 'center', 
               title: {
                   text: $scope.xAxis,
               } 
           },

           legend: {
               layout: 'horizontal',
               align: 'center',
               verticalAlign: 'bottom'
           }, 
           tooltip: {
               formatter: function () {
                   var tooltipText = '<b>' + $scope.tootip + this.x + '</b><br/>';
                   tooltipText += this.series.name + ': ' + this.y + '<br/>'; 
                   
                    var index = $scope.week.indexOf(this.x); 
                    
                    if (index !== -1 && selectedSeries.indexOf(this.series.name) !== -1) { 
                        if (this.series.name === 'Discharge 20') {
                           tooltipText += 'Voyage: ' + $scope.voyagedischargetotal20[index] + '<br/>';
                       } else if (this.series.name === 'Discharge 40') {
                           tooltipText += 'Voyage: ' + $scope.voyagedischargetotal40[index] + '<br/>';
                       } else if (this.series.name === 'Total Discharge') {
                           tooltipText += 'Voyage: ' + $scope.voyagetotDischarge[index] + '<br/>';
                       }else if (this.series.name === 'Total Load') {
                           tooltipText += 'Voyage: ' + $scope.voyageidtotLoad[index] + '<br/>';
                       }else if (this.series.name === 'Total Moves') {
                           tooltipText += 'Voyage: ' + $scope.voyagetotalMoves[index] + '<br/>';
                       }else if (this.series.name === 'Disc Mty 20') {
                            tooltipText += 'Voyage: ' + $scope.voyagedismty20[index] + '<br/>';
                        }else if (this.series.name === 'Disc Mty 40') {
                            tooltipText += 'Voyage: ' + $scope.voyagedismty40[index] + '<br/>';
                        }else if (this.series.name === 'Disc Laden 20') {
                            tooltipText += 'Voyage: ' + $scope.voyagedisladen20[index] + '<br/>';
                        }else if (this.series.name === 'Disc Laden 40') {
                            tooltipText += 'Voyage: ' + $scope.voyagedisladen40[index] + '<br/>';
                        }
                       
                    }

                   return tooltipText;
               }
           },
           
           plotOptions: {
               line: {
                        dataLabels: {
                           enabled: true,
                           style: {
                               fontSize: '10px'
                             }
                       } ,
                       enableMouseTracking: true,
                       events: {
                           legendItemClick: function() {
                               var seriesName = this.name;
                               var index = selectedSeries.indexOf(seriesName);
                               if (index !== -1) {
                                   selectedSeries.splice(index, 1);
                               } else {
                                   selectedSeries.push(seriesName);
                               }
                               chart.update({
                                   title: {
                                       text: getChartTitle(selectedSeries)
                                   },
                                   series: [  
                                       {
                                           name: 'Discharge 20',
                                           data: $scope.tempdischargetotal20,
                                           
                                       },   
                                       {
                                           name: 'Discharge 40',
                                           data: $scope.tempdischargetotal40,
                                          
                                       },{
                                           name: 'Total Discharge',
                                           data: $scope.temptotDischarge,
                                          
                                       },{
                                           name: 'Total Load',
                                           data: $scope.temptotLoad,
                                          
                                       },{
                                           name: 'Total Moves',
                                           data: $scope.temptotalMoves,
                                          
                                       },{
                                            name: 'Disc Mty 20',
                                            data: $scope.tempdismty20,
                                           
                                        },{
                                            name: 'Disc Mty 40',
                                            data: $scope.tempdismty40,
                                           
                                        },{
                                            name: 'Disc Laden 20',
                                            data: $scope.tempdisladen20,
                                           
                                        },{
                                            name: 'Disc Laden 40',
                                            data: $scope.tempdisladen40,
                                           
                                        }]
                               });
                           }
                       }
               }
           },

           series: [  
           {
               name: 'Discharge 20',
               data: $scope.tempdischargetotal20,
               
           },   
           {
               name: 'Discharge 40',
               data: $scope.tempdischargetotal40,
              
           },{
               name: 'Total Discharge',
               data: $scope.temptotDischarge,
              
           },{
               name: 'Total Load',
               data: $scope.temptotLoad,
              
           },{
               name: 'Total Moves',
               data: $scope.temptotalMoves,
              
           },{
                name: 'Disc Mty 20',
                data: $scope.tempdismty20,
                                           
             },{
                name: 'Disc Mty 40',
                data: $scope.tempdismty40,
                                           
           },{
               name: 'Disc Laden 20',
               data: $scope.tempdisladen20,
                                           
           },{
              name: 'Disc Laden 40',
             data: $scope.tempdisladen40,
                                           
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
       
       
       // Function to get the chart title based on selected series names
       function getChartTitle(selectedSeries) {
           if (selectedSeries.length === 0) {
               return '<b>COMPILED - DISCHARGE MOVES</b>';
           } else if (selectedSeries.length === 5) {
               return '<b>COMPILED - DISCHARGE MOVES</b>';
           } else {
               return '<b>COMPILED - DISCHARGE MOVES:</b> ' + selectedSeries.join(', ');
           }
       }

       }
   
   
   $scope.Consolidatemph= function(){
       var selectedSeries = ['TERMINAL PRODUCTIVITY', 'CMPH'];

       var chart = Highcharts.chart('Consolidatecontainer3', {

           title: {
	     		//Change the BMPH name to Terminal productivity based on antony request
               text: '<b>COMPILED - TERMINAL PRODUCTIVITY/CMPH</b>',
               align: 'center'
           }, 
           subtitle: {
               text: $scope.title,
               align: 'center'
           },
           yAxis: {
               title: {
                   text: 'Per Hour'
               } 
           },

           xAxis: {
               categories: $scope.week,
               align: 'center', 
               title: {
                   text: $scope.xAxis,
               } 
           },

           legend: {
               layout: 'horizontal',
               align: 'center',
               verticalAlign: 'bottom'
           }, 
           tooltip: {
               formatter: function () {
                   var tooltipText = '<b>' + $scope.tootip + this.x + '</b><br/>';
                   tooltipText += this.series.name + ': ' + this.y + '<br/>'; 
                   
                    var index = $scope.week.indexOf(this.x); 
                    
                    if (index !== -1 && selectedSeries.indexOf(this.series.name) !== -1) { 
                        if (this.series.name === 'TERMINAL PRODUCTIVITY') {
                           tooltipText += 'Voyage: ' + $scope.voyagebmph[index] + '<br/>';
                       } else if (this.series.name === 'CMPH') {
                           tooltipText += 'Voyage: ' + $scope.voyagecmph[index] + '<br/>';
                       }
                       
                    }

                   return tooltipText;
               }
           },
           
           plotOptions: {
               line: {
                        dataLabels: {
                           enabled: true,
                           style: {
                               fontSize: '10px'
                             }
                       } ,
                       enableMouseTracking: true,
                       events: {
                           legendItemClick: function() {
                               var seriesName = this.name;
                               var index = selectedSeries.indexOf(seriesName);
                               if (index !== -1) {
                                   selectedSeries.splice(index, 1);
                               } else {
                                   selectedSeries.push(seriesName);
                               }
                               chart.update({
                                   title: {
                                       text: getChartTitle(selectedSeries)
                                   },
                                   series: [ 
                                       {
											//Change the BMPH name to Terminal productivity based on antony request
                                           name: 'TERMINAL PRODUCTIVITY',
                                           data: $scope.bmph,
                                           
                                       },   
                                       {
                                           name: 'CMPH',
                                           data: $scope.cmph,
                                          
                                       }]
                               });
                           }
                       }
               }
           },

           series: [ 
           {
               //Change the BMPH name to Terminal productivity based on antony request
               name: 'TERMINAL PRODUCTIVITY',
               data: $scope.bmph,
               
           },   
           {
               name: 'CMPH',
               data: $scope.cmph,
              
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

       
       // Function to get the chart title based on selected series names
       function getChartTitle(selectedSeries) {
           if (selectedSeries.length === 0) {
               return '<b>COMPILED - TERMINAL PRODUCTIVITY/CMPH</b>';
           } else if (selectedSeries.length === 1 && selectedSeries == 'TERMINAL PRODUCTIVITY') {
               return '<b>COMPILED</b> - TERMINAL PRODUCTIVITY';
           } else if (selectedSeries.length === 1 && selectedSeries == 'CMPH'){
               return '<b>COMPILED</b> - CMPH';
           }else{
               return '<b>COMPILED - TERMINAL PRODUCTIVITY/CMPH</b>';
           }
       }
       }
   
   
   
   $scope.Consolidateproductivitychart= function(){
       
       var selectedSeries = ['BMPH', 'Shifting Delay'];
       
       var chart = Highcharts.chart('Consolidatecontainer5', {

           title: {
               text: '<b>COMPILED - PRODUCTIVITY</b>',
               align: 'center'
           }, 
           subtitle: {
               text: $scope.title,
               align: 'center'
           },
           yAxis: {
               title: {
                   text: 'Moves Per Hr'
               } 
           },

           xAxis: {
               categories: $scope.week,
               align: 'center', 
               title: {
                   text: $scope.xAxis,
               } 
           },

           legend: {
               layout: 'horizontal',
               align: 'center',
               verticalAlign: 'bottom'
           }, 
           tooltip: {
               formatter: function () {
                   var tooltipText = '<b>' + $scope.tootip + this.x + '</b><br/>';
                   tooltipText += this.series.name + ': ' + this.y + '<br/>'; 
                   
                    var index = $scope.week.indexOf(this.x); 
                    
                    if (index !== -1 && selectedSeries.indexOf(this.series.name) !== -1) { 
                        if (this.series.name === 'BMPH') {
                           tooltipText += 'Voyage: ' + $scope.voyageberthProd[index] + '<br/>';
                       } else if (this.series.name === 'Shifting Delay') {
                           tooltipText += 'Voyage: ' + $scope.voyageshiftingDelay[index] + '<br/>';
                       }
                       
                    }

                   return tooltipText;
               }
           },
           
           plotOptions: {
               line: {
                        dataLabels: {
                           enabled: true,
                           style: {
                               fontSize: '10px'
                             }
                       } ,
                       enableMouseTracking: true,
                       events: {
                           legendItemClick: function() {
                               var seriesName = this.name;
                               var index = selectedSeries.indexOf(seriesName);
                               if (index !== -1) {
                                   selectedSeries.splice(index, 1);
                               } else {
                                   selectedSeries.push(seriesName);
                               }
                               chart.update({
                                   title: {
                                       text: getChartTitle(selectedSeries)
                                   },
                                   series: [ 
                                       {
										   //Change the Berth Productivity name to BMPH based on antony request
                                           name: 'BMPH',
                                           data: $scope.berthProd,
                                           
                                       },   
                                       {
                                           name: 'Shifting Delay',
                                           data: $scope.shiftingDelay,
                                          
                                       }]
                               });
                           }
                       }
               }
           },


           series: [  
           {
              //Change the Berth Productivity name to BMPH based on antony request
               name: 'BMPH',
               data: $scope.berthProd,
              
           },
           {
               name: 'Shifting Delay',
               data: $scope.shiftingDelay,
              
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
       
       
       // Function to get the chart title based on selected series names
       function getChartTitle(selectedSeries) {
           if (selectedSeries.length === 0) {
               return '<b>COMPILED - PRODUCTIVITY</b>';
           } else if (selectedSeries.length === 1 && selectedSeries == 'BMPH') {
               return '<b>COMPILED</b> - BMPH';
           } else if (selectedSeries.length === 1 && selectedSeries == 'Shifting Delay'){
               return '<b>COMPILED</b> - SHIFTING DELAY';
           }else{
               return '<b>COMPILED - PRODUCTIVITY';
           }
       }

       }
   
   // teus chart
   
   
   $scope.ConsolidateTeus= function(){
       var selectedSeries = ['Load TEUS', 'Discharge TEUS', 'Total TEUS'];
			 Highcharts.setOptions({
				lang: {
			  	thousandsSep: ','
			  }
			})
       var chart =  Highcharts.chart('Consolidatecontainer6', {

           title: {
               text: '<b>COMPILED - TEUS</b>',
               align: 'center'
           }, 
           subtitle: {
               text: $scope.title,
               align: 'center'
           },
           yAxis: {
               title: {
                   text: 'Teus'
               } 
           },

           xAxis: {
               categories: $scope.week,
               align: 'center', 
               title: {
                   text: $scope.xAxis,
               } 
           },

           legend: {
               layout: 'horizontal',
               align: 'center',
               verticalAlign: 'bottom'
           }, 
           
           tooltip: {
               formatter: function () {
                   var tooltipText = '<b>' + $scope.tootip + this.x + '</b><br/>';
                   tooltipText += this.series.name + ': ' + this.y + '<br/>'; 
                   
                    var index = $scope.week.indexOf(this.x); 
                    
                    if (index !== -1 && selectedSeries.indexOf(this.series.name) !== -1) { 
                        if (this.series.name === 'Load TEUS') {
                           tooltipText += 'Voyage: ' + $scope.loadTeusTooltip[index] + '<br/>';
                       } else if (this.series.name === 'Discharge TEUS') {
                           tooltipText += 'Voyage: ' + $scope.loadDiscTooltip[index] + '<br/>';
                       } else if (this.series.name === 'Total TEUS') {
                           tooltipText += 'Voyage: ' + $scope.loadTotalTooltip[index] + '<br/>';
                       } 
                       
                    }

                   return tooltipText;
               }
           },

           
           plotOptions: {
               line: {
                        dataLabels: {
                           enabled: true,
                           style: {
                               fontSize: '10px'
                             }
                       } ,
                       enableMouseTracking: true,
                       events: {
                           legendItemClick: function() {
                               var seriesName = this.name;
                               var index = selectedSeries.indexOf(seriesName);
                               if (index !== -1) {
                                   selectedSeries.splice(index, 1);
                               } else {
                                   selectedSeries.push(seriesName);
                               }
                               chart.update({
                                   title: {
                                       text: getChartTitle(selectedSeries)
                                   },
                                   series: [  
                                       {
                                           name: 'Load TEUS',
                                           data: $scope.temploadteus,
                                           
                                       },   
                                       {
                                           name: 'Discharge TEUS',
                                           data: $scope.tempdischargeteus,
                                          
                                       },{
                                           name: 'Total TEUS',
                                           data: $scope.temptotalteus,
                                          
                                       }  ]
                               });
                           }
                       }
               }
           },

           series: [  
           {
               name: 'Load TEUS',
               data: $scope.temploadteus,
               
           },   
           {
               name: 'Discharge TEUS',
               data: $scope.tempdischargeteus,
              
           },{
               name: 'Total TEUS',
               data: $scope.temptotalteus,
              
           }  ],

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
       
       
       // Function to get the chart title based on selected series names
       function getChartTitle(selectedSeries) {
           if (selectedSeries.length === 0) {
               return '<b>COMPILED - TEUS</b>';
           } else if (selectedSeries.length === 3) {
               return '<b>COMPILED - TEUS</b>';
           } else {
               return '<b>COMPILED - TEUS:</b> ' + selectedSeries.join(', ');
           }
       }

       }
   
   
   
  // Consolidate Tonnage Chart
   
   
   $scope.ConsolidateTonnageChart= function(){
       var selectedSeries = ['Load Tonnage', 'Discharge Tonnage', 'Total Tonnage'];
			Highcharts.setOptions({
				lang: {
			  	thousandsSep: ','
			  }
			})
       var chart =  Highcharts.chart('Consolidatecontainer7', {

           title: {
               text: '<b>COMPILED - TONNAGE</b>',
               align: 'center'
           }, 
           subtitle: {
               text: $scope.title,
               align: 'center'
           },
           yAxis: {
               title: {
                   text: 'Ton'
               } 
           },

           xAxis: {
               categories: $scope.week,
               align: 'center', 
               title: {
                   text: $scope.xAxis,
               } 
           },

           legend: {
               layout: 'horizontal',
               align: 'center',
               verticalAlign: 'bottom'
           }, 
           tooltip: {
               formatter: function () {
                   var tooltipText = '<b>' + $scope.tootip + this.x + '</b><br/>';
                   tooltipText += this.series.name + ': ' + this.y + '<br/>'; 
                   
                    var index = $scope.week.indexOf(this.x); 
                    
                    if (index !== -1 && selectedSeries.indexOf(this.series.name) !== -1) { 
                        if (this.series.name === 'Load Tonnage') {
                           tooltipText += 'Voyage: ' + $scope.voyageloadtonnage[index] + '<br/>';
                       } else if (this.series.name === 'Discharge Tonnage') {
                           tooltipText += 'Voyage: ' + $scope.voyagedisctonnage[index] + '<br/>';
                       } else if (this.series.name === 'Total Tonnage') {
                           tooltipText += 'Voyage: ' + $scope.voyagetotaltonnage[index] + '<br/>';
                       } 
                       
                    }

                   return tooltipText;
               }
           },
           
           plotOptions: {
               line: {
                        dataLabels: {
                           enabled: true,
                           style: {
                               fontSize: '10px'
                             }
                       } ,
                       enableMouseTracking: true,
                       events: {
                           legendItemClick: function() {
                               var seriesName = this.name;
                               var index = selectedSeries.indexOf(seriesName);
                               if (index !== -1) {
                                   selectedSeries.splice(index, 1);
                               } else {
                                   selectedSeries.push(seriesName);
                               }
                               chart.update({
                                   title: {
                                       text: getChartTitle(selectedSeries)
                                   },
                                   series: [  
                                       {
                                           name: 'Load Tonnage',
                                           data: $scope.temploadtonnage,
                                           
                                       },   
                                       {
                                           name: 'Discharge Tonnage',
                                           data: $scope.tempdisctonnage,
                                          
                                       },{
                                           name: 'Total Tonnage',
                                           data: $scope.temptotaltonnage,
                                          
                                       }]
                               });
                           }
                       }
               }
           },

           series: [  
           {
               name: 'Load Tonnage',
               data: $scope.temploadtonnage,
               
           },   
           {
               name: 'Discharge Tonnage',
               data: $scope.tempdisctonnage,
              
           },{
               name: 'Total Tonnage',
               data: $scope.temptotaltonnage,
              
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
       
       
       // Function to get the chart title based on selected series names
       function getChartTitle(selectedSeries) {
           if (selectedSeries.length === 0) {
               return '<b>COMPILED - TONNAGE</b>';
           } else if (selectedSeries.length === 3) {
               return '<b>COMPILED - TONNAGE</b>';
           } else {
               return '<b>COMPILED - TONNAGE:</b> ' + selectedSeries.join(', ');
           }
       }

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
app.controller('voyagePerformanceCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService) {
    $scope.voyagePerf={
            vesselId:''
    };
    $scope.getVesselList=function(){
        var url='app/dashboard/getVesselList';
        $http.get(url).success(function(datas){
            $scope.lVesselList=datas.vesselList;
            if($scope.lVesselList.length > 0){
                $scope.voyagePerf.vesselId = $scope.lVesselList[0].id;
              }
        }).error(function(datas){
            logger.logError("Error");
        });
    };
    $scope.getVesselList();
    $scope.voyagePerfChartData=function(){
        var url='app/dashboard/voyMinMaxPerfChart?vesselId='+$scope.voyagePerf.vesselId;
        $http.get(url).success(function(datas){
            console.log(datas);
            $scope.createVoBarChart('voyageInProgressBar',datas.chartBean.chartLabel,datas.chartBean.chartMeasures);
        }).error(function(datas){
            logger.logError("Error");
        });
    
    };
    $scope.$watch('voyagePerf.vesselId',function(newValue,oldValue){
        if(newValue!=''&&newValue!=null){
            $scope.voyagePerfChartData();
        }
    });
    
    var vobarChart;
    $scope.voisIntialized = false;
    $scope.createVoBarChart = function(id, barLabel, barData){
       
        if(!$scope.voisIntialized){
            $scope.voisIntialized = true;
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
            vobarChart= new Chart(surveryInProgressBar).Bar(surveryInProgressBarData,{
            pointDotRadius: 10,
            scaleOverride:true,
            scaleStartValue:0,
            scaleStepWidth:10,
            scaleSteps:10
        });
      }else{
          vobarChart.destroy();
          $scope.voisIntialized = false;
          $scope.createVoBarChart(id,barLabel,barData);
      } 
    };
    
});
app.controller('vesselUtilizationCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,$timeout) {
    $scope.vesselUtil={
            vesselId:'',
            voyageId : '',
            vesselli:'',
            voyageli : '',
            slotId : '',
            slotl:'',
            slotname : ''
    };
    $scope.lVoyageList = [];
    $scope.lslotList=[];
    $scope.getVesselList=function(){
      /*  var url='app/utilization/getVesselList';
        $http.get(url).success(function(datas){
            $scope.lVesselList=datas.vesselList;
            if($scope.lVesselList.length > 0){
                $scope.vesselUtil.vesselId = $scope.lVesselList[0].id;
              }
        }).error(function(datas){
            logger.logError("Error");
        });*/

var url='app/commonUtility/getSector';
        $http.get(url).success(function(datas){
	
            $scope.lsectorList=datas.lCommonUtilityBean;
            if($scope.lsectorList.length > 0){
                $scope.vesselUtil.sectorId = $scope.lsectorList[0].id;
              }
        }).error(function(datas){
            logger.logError("Error");
        });
        $http.get('app/utilization/slotList').success(function(result) {
            $scope.lslotList = result.slotList;
            console.log($scope.lslotList);
            $scope.vesselUtil.slotId='0';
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
							$scope.vesselUtil.slotId = '';
							angular.forEach($scope.vesselUtil.slotl, function(item, key) {
								if (ct == "") {
									ct = "'" + item.id + "'";
								} else {
									ct += ",'" + item.id + "'";
								}
								$scope.vesselUtil.slotId = ct;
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
		var url = 'app/utilization/getVoyageList?vesselId=' + $scope.vesselUtil.vesselId+'&sector='+$scope.vesselUtil.sectorId;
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
							$scope.vesselUtil.voyageId = '';
							angular.forEach($scope.vesselUtil.voyageli, function(item, key) {
								if (ct == "") {
									ct = "'" + item.id + "'";
								} else {
									ct += ",'" + item.id + "'";
								}
								$scope.vesselUtil.voyageId = ct;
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
        var url='app/utilization/getServiceVoyageList?serviceId='+$scope.vesselUtil.sectorId;
        $http.get(url).success(function(datas){
            console.log(datas);
          //  $('.LoadingIndicator').show();
         
      $scope.lVesselListNew=datas.vesselList;
//            if($scope.lVesselList.length > 0){
//                $scope.vesselUtil.vesselId = $scope.lVesselList[0].id;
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
							$scope.vesselUtil.vesselId = '';
							angular.forEach($scope.vesselUtil.vesselli, function(item, key) {
								if (ct == "") {
									ct = "'" + item.id + "'";
								} else {
									ct += ",'" + item.id + "'";
								}
								$scope.vesselUtil.vesselId = ct;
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
    
    $scope.submit=function(vesselUtil){
        console.log(vesselUtil)
        var url='app/utilization/vesselPerfChartData?vesselId='+$scope.vesselUtil.vesselId+'&slotId='+$scope.vesselUtil.slotId;
        $http.get(url).success(function(datas){
            console.log(datas);
            $('.LoadingIndicator').show();
         
            $scope.vPortList = datas.chartBean.voyageList;
            $scope.tempVPortList = datas.chartBean.voyageList;
            //$scope.vesselUtil.voyageId = $scope.vPortList[0].voyage;
            $scope.vesselCapacity=datas.chartBean.initVesselCapacity;
            $scope.vesselWeight=datas.chartBean.initVesselWeight;
            $scope.vesselSector=datas.chartBean.sector;
            $scope.utilizationGrid($scope.tempVPortList);
            $scope.createVBarChart('vesselUtilInProgressBar',datas.chartBean.chartLabel,datas.chartBean.chartMeasures);
            for(var index in $scope.vPortList){
                var voyageId = $scope.vPortList[index].voyage;
                if($scope.vesselUtil.voyageId == voyageId){
                    $scope.createPBarChart('portUtilInProgressBar',$scope.vPortList[index].portChartLabel,$scope.vPortList[index].portChartMeasures);
                    break;
                }
            }
               
                
                $('.LoadingIndicator').hide();
            
           
        }).error(function(datas){
            logger.logError("Error");
        });
        
    }
$scope.$watch('vesselUtil.sectorId',function(newValue,oldValue){
        if(newValue!=''&&newValue!=null){
            $scope.servicePerfChartData();
        }
    });    
//$scope.$watch('vesselUtil.vesselId',function(newValue,oldValue){
//        if(newValue!=''&&newValue!=null){
//            $scope.vesselPerfChartData();
//        }
//    });
    
    $scope.$watch('vesselUtil.slotId',function(newValue,oldValue){
        if(newValue!=''&&newValue!=null){
            $scope.vesselPerfChartData();
        }
    });
    
    $scope.$watch('vesselUtil.voyageId',function(newValue,oldValue){
        if(newValue!=''&&newValue!=null){
            for(var index in $scope.vPortList){
                var voyageId = $scope.vPortList[index].voyage;
                if($scope.vesselUtil.voyageId == voyageId){
                    $scope.createPBarChart('portUtilInProgressBar',$scope.vPortList[index].portChartLabel,$scope.vPortList[index].portChartMeasures);
                    break;
                }
            }
        }
    });
    
    var vbarChart;
    $scope.visIntialized = false;
    $scope.createVBarChart = function(id, barLabel, barData){
        if(!$scope.visIntialized){
            $scope.visIntialized = true;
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
            vbarChart= new Chart(surveryInProgressBar).Bar(surveryInProgressBarData,{
            pointDotRadius: 10,
            scaleOverride:true,
            scaleStartValue:0,
            scaleStepWidth:10,
            scaleSteps:10
        });
      }else{
          vbarChart.destroy();
          $scope.visIntialized = false;
          $scope.createVBarChart(id,barLabel,barData);
      } 
    };
    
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
    
    $scope.utilizationGrid = function(voyageList){
        var data=[];
        $("#vesselUtilGrid").jqGrid("clearGridData");

        $("#vesselUtilGrid").jqGrid({
            data: voyageList,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            width : '100%',
            rowList: [100,200,300],
            multiselect: false,
            gridview:true,
            colNames : [ 'Voyage', 'Vessel Capacity','Vessel Weight','Utilized(TEUs)','Utilized(Weight)','TEUs (%)' ,'Weight (%)','Allocated Capacity','Allocated Weight','Utilized(Alloc.TEUs) (%)','Utilized(Alloc.Weight) (%)'],
            colModel:[
                {name:'voyage',index:'voyage', width:80, align:"left"},
                {name:'vesselCapacity',index:'vesselCapacity', width:40, align:"right"},
                {name:'vesselWeight',index:'vesselWeight', width:40, align:"right"},
                {name:'teus',index:'teus', width:50,align:"right"},
                {name:'weight',index:'weight', width:50,align:"right"},
                {name:'percentage',index:'percentage', width:40,align:"right"},
                {name:'weightPercentage',index:'weightPercentage', width:40,align:"right"},
                {name:'allocatedVesselCapacity',index:'allocatedVesselCapacity', width:60,align:"right"},
                {name:'allocatedVesselWeight',index:'allocatedVesselWeight', width:60,align:"right"},
                {name:'allocatedVesselCapacityPerc',index:'allocatedVesselCapacityPerc', width:80,align:"right"},
                {name:'allocatedVesselWeightPerc',index:'allocatedVesselWeightPerc', width:70,align:"right"}
                ],
            viewrecords: true,
            ignoreCase: true,
            subGrid: true,
            subGridOptions: {
                "plusicon" : 'ui-icon-plus',
                "minusicon" : 'ui-icon-minus'
            },
            subGridRowExpanded: function(subgridid, row_id) {
                var subgrid_table_id, 
                subgrid_table_id = subgridid+"_t";
                     $("#"+subgridid).html("<table id='"+subgrid_table_id+"' class='scroll'></table>");
                     $("#"+subgrid_table_id).jqGrid({
                     datatype: "local",
                     data: $scope.tempVPortList[parseInt(row_id)-1].portList,
                     colNames:['Port','Port Sequence', 'TEUs','Weight', 'TEUs (%)','Weight (%)','Allocated TEUs (%)','Allocated Weight (%)','Port Loaded','Port Efficiency','Port Contribution','Revenue','Cost','Profit & Loss'],
                     colModel:[
                            {name:'pol',index:'pol', width:80, align:"left"},
                            {name:'portSequence',index:'portSequence', width:80, align:"right"},
                            {name:'teus',index:'teus', width:80,align:"right"},
                            {name:'weight',index:'weight', width:80,align:"right"},
                            {name:'percentage',index:'percentage', width:80,align:"right"},
                            {name:'weightPercentage',index:'weightPercentage', width:80,align:"right"},
                            {name:'allocatedVesselCapacityPerc',index:'allocatedVesselCapacityPerc', width:140,align:"right"},
                            {name:'allocatedVesselWeightPerc',index:'allocatedVesselWeightPerc', width:140,align:"right"},
                            {name:'portLoaded',index:'portLoaded', width:140,align:"right"},
                            {name:'portEfficiency',index:'portEfficiency', width:140,align:"right"},
                            {name:'portContribution',index:'portContribution', width:140,align:"right"},
                            {name:'revenue',index:'revenue', width:140,align:"right"},
                            {name:'cost',index:'cost', width:140,align:"right"},
                            {name:'pandL',index:'pandL', width:140,align:"right"},
                            /*{name:'actions',index:'actions', width:200,align:"center"},*/
                        ],
                        height: '100%',
                    gridComplete: function(){
                        var ids = jQuery("#"+subgrid_table_id).jqGrid('getDataIDs');
                        for(var i=0;i < ids.length;i++){
                            var cl = ids[i];
                            be = "<div style='cursor:pointer;align:center;' title=\"Edit\" onclick="+editMethod("'"+cl+"'")+"><span class=\"ui-icon ui-icon-plus\"></span></div>";
                            $("#"+subgrid_table_id).jqGrid('setRowData',ids[i],{actions:be});
                        }
                    }
                }).jqGrid('setGridParam').trigger("reloadGrid");
             }
        }).jqGrid('setGridParam', { data : voyageList }).trigger("reloadGrid");
    };
    function editMethod(id){
        console.log("Bharath"+id);
    };
    
    $scope.excelExport="assets/excelDocument/"+$scope.vesselUtil.vesselId+"_utillizationReport.xlsx";
    $scope.excelExportFileName=$scope.vesselUtil.vesselId+"_utillizationReport.xlsx";
    
    $scope.exportExcel = function(){
            var url='app/utilization/exportExcel?vesselId='+$scope.vesselUtil.vesselId+'&slotId='+$scope.vesselUtil.slotId;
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
        
    $http.post('app/utilization/utilizationExportExcel?vesselId='+$scope.vesselUtil.vesselId+'&voyageId='+$scope.vesselUtil.voyageId+'&slotId='+$scope.vesselUtil.slotId+'&filename='+$scope.filename).success(function(data) {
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
        
    $http.post('app/utilization/performaExportExcel?sectorId='+$scope.vesselUtil.sectorId+'&vesselId='+$scope.vesselUtil.vesselId+'&voyageId='+$scope.vesselUtil.voyageId+'&slotId='+$scope.vesselUtil.slotId+'&filename='+$scope.filename).success(function(data) {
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
