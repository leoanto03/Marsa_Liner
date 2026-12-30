'use strict'; 
app.controller('portcostCalcListCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService) {
    $scope.porttariff = {
        vessel : null,
        voyage : null,
        port : null,
        portseq : null
    };
    
   
    

    
    $scope.excelDownload = function(tariffCode) {
        debugger;
      //alert( tariffCode);
        //var url = 'app/portTariffDetails/portTariffCalcExcelExport?tariffCode=' + tariffCode ;
        $scope.manaulCalcParam=tariffCode;
        var url = 'app/portTariffDetails/portTariffExcelExport?voyage=' + '' +'&vessel=' + ''+'&manaulCalcParam=' + $scope.manaulCalcParam ;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                logger.logSuccess("Report Exported successfully!");
                //$('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/PortTariffDetails.xls" download="PortTariffDetails.xls"></a>');
                $("#tbExcelExport").bind('click', function() {
                 });
                 $('#tbExcelExport').simulateClick('click');
            }
        }).error(function(data) {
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

    $scope.onSearch = function($item) {
        $scope.rowCollection = [];

        $scope.obj = {
            vesselCode : $scope.porttariff.vessel == undefined || $scope.porttariff.vessel == null || $scope.porttariff.voyage == ""? '' : $scope.porttariff.vessel.vesselCode,
            voyageCode : $scope.porttariff.voyage == undefined || $scope.porttariff.voyage == null || $scope.porttariff.voyage == ""? '' : $scope.porttariff.voyage.id,
            portCode : $scope.porttariff.port == undefined || $scope.porttariff.port == null || $scope.porttariff.port == "" ? '' : $scope.porttariff.port.id,
            portseq : $scope.porttariff.port == undefined || $scope.porttariff.port == null || $scope.porttariff.port == "" ? '' : $scope.porttariff.port.portseq

        }
        console.log($scope.obj);
        $http.post('app/portTariffDetails/searchPortTariffCalcNew', $scope.obj).success(function(datas) {

            if (datas.success == true) {
                debugger;
                $scope.pushTranslationListUtil(datas);
            } else {

                $scope.showEmptyLabel = true;

                logger.logError("Error Please Try Again");
            }

        }).error(function(data) {

        });
    };
    $scope.onSearch();
    $scope.getDropdownvalue = function() {
        $scope.defaultvoyageList = [];
        $http.get('app/portTariffDetails/vesselNew?formCode='+'F3621').success(function(datas) {
            $scope.vesselList = datas.lPortTariffBean;
            $scope.defaultvesselList = datas.lPortTariffBean;
        }).error(function(data) {

        });
        
        $http.post('app/commonUtility/getPortList' ).success(function(datas) {
            $scope.portList = datas;
        }).error(function(data) {

        });
        
        $scope.$watch('porttariff.vessel', function(newValue, oldValue) {
            var tempvoyagelist = [];
            if (newValue != '' && newValue != undefined) {

                $http.get('app/portTariffDetails/voyageNew?vesselCode='+newValue.id).success(function(datas) {
                    $scope.voyageList = datas.lPortTariffBean;
                }).error(function(data) {

                });

                $scope.voyage = '';
            }  
        });
  
       /* $scope.$watch('porttariff.voyage', function(newValue, oldValue) {
            if (newValue != '' && newValue != undefined) {
                $http.post('app/portTariffDetails/port', newValue.id).success(function(datas) {
                    $scope.portList = datas.lPortTariffBean;
                }).error(function(data) {

                });
                $scope.vessel = newValue.vessel;
                $scope.porttariff.port = '';

            } else {
 
                
                $scope.porttariff.port = '';
                $scope.port = '';
                $scope.portList = [];
            }
        });*/

    /*    $scope.$watch('porttariff.port', function(newValue, oldValue) {
            if (newValue != '' && newValue != undefined) {

            } else {

            }
        });*/
        //$scope.onSearch('firstload');
    }
    $scope.getDropdownvalue();

    $scope.resetValue = function() {
        $scope.vessel = '';
        $scope.porttariff.vessel = '';
        $scope.voyageList = [];
        $scope.porttariff.port = '';
        $scope.port = '';
        $scope.portList = [];
        $scope.voyage = '';
        $scope.porttariff.voyage = ''
    }
    $scope.onSelectVoyage = function($item) {
        $scope.portList = [];
        $http.post('app/portTariffDetails/port', $item.voyageCode).success(function(datas) {
            $scope.portList = datas.lPortTariffBean;
        }).error(function(data) {

        });
    };
    
   
    $scope.onSelectPort = function($item) {
        $scope.obj = {
            voyageCode : $scope.porttariff.voyage.voyageCode,
            portCode : $item.portCode
        }
        $scope.portseqList = [];
        $http.post('app/portTariffDetails/portSeq', $scope.obj).success(function(datas) {
            $scope.portseqList = datas.lPortTariffBean;
        }).error(function(data) {

        });
    };

    $scope.addPortTariff = function() {
        debugger;
        $location.path('/portcostCalc/add');

    }
    
    $scope.editRowBtn = function(tariffcode) {
        $location.path('/portcostCalc/edit/' + tariffcode);

    }
    $scope.deleteRow = function(tariffcode, index) {

        ngDialog.openConfirm().then(function() {
            var myURL = 'app/portTariffDetails/deletePortTariffNew';
            $http({
                url : myURL,
                data : tariffcode,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Port Tariff Deleted Successfully");
                } else {
                    logger.logSuccess("Error in Delete Port Tariff!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete Port Tariff!");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };
    $scope.pushTranslationListUtil = function(data) {
        debugger;
        if (utilsService.isUndefinedOrNull(data.lCalcTariffBean)) {

            $scope.showEmptyLabel = true;

        } else {

            $scope.rowCollection = $scope.rowCollection.concat(data.lCalcTariffBean);

        }
    };

});


app.controller('PortCostDetailAddCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService) {
    $scope.vesselList = [];
    $scope.voyageList = [];
    $scope.testcalculaton = [];
    $scope.portTariffUnit = [];
    $scope.edit = false;
    $scope.porttariff = {
        "arrivalDate" : '',
        "berthedDate" : '',
        "departureDate" : '',
        "tugBerthNo" : "",
        "tugUnberthNo" : "",
        "tugHrsBerth" : "",
        "tugHrsUnberth" : "",
        "currency" : "",
        "exchangeRate" : '',
        "othrs" : '',
        "granehrs" : '',
        "distons" : '',
        "loadtons" : '',
        "pilotage" : '',
        "unberth" : '',
        "hatchcover" : '',
        "gearbox" : '',
        "units" : '1',
        "nohrs" : '',
        "nomoves" : '',
        "noday" : '1',
        "na" : '1',
        "grt" : '',
        "nrt" : '',
        "assist" : '1',
        "nocall" : '1',
        "tughrs" : '4',
        "berthhrs" : '',
        "anchhrs" : '',
        "tcall" : '1',
        "loa" : '',
         port :''
    };
    $scope.porttariffs = {
        vessel : '',
        voyage : '',
        port : ''

    }
    $scope.tab = 0;
    $('#arrivalDateTime').datetimepicker({
        format : 'DD/MM/YYYY HH:mm'
    })
    $('#berthedDateTime').datetimepicker({
        format : 'DD/MM/YYYY HH:mm'
    })
    $('#departureDateTime').datetimepicker({
        format : 'DD/MM/YYYY HH:mm'
    })
    $scope.cancel = function() {
        $location.path('/portcostCalc/list');
    }
    $scope.getDropdownvalue = function() {
        $http.post('app/commonUtility/getPortList' ).success(function(datas) {
            $scope.portList = datas;
        }).error(function(data) {

        });

        $scope.$watch('porttariffs.port', function(newValue, oldValue) {
            if (newValue != '' && newValue != undefined) {
              //  if(  $scope.porttariffs.vessel !='' &&  $scope.porttariffs.voyage !='' ){
                //   $scope.onSelectportseq();
              //  }
            } else {

            }
        });
    }

    $scope.getDropdownvalue();
    var hot ;
    $scope.onSubmit = function(porttariff) {
        debugger;
        $scope.porttariff.vesselCode = $scope.porttariff.vesselCode;
        $scope.porttariff.voyageCode = $scope.porttariff.voyageCode;
        $scope.porttariff.portCode = $scope.porttariff.port;
        $http.post('app/portTariffDetails/insertPortTariffCalc', $scope.porttariff).success(function(datas) {
            
                logger.logSuccess("Data Save Successfully");
                $location.path('/portcostCalc/list');
            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    
    $scope.CalculateTariff = function(porttariff) {
        
        if ( porttariff.port != '' &&  porttariff.port != undefined) {
            if(porttariff.grt==''){
                porttariff.grt=0;
            }
            if(porttariff.nohrs==''){
                porttariff.nohrs=0;
            }
            var tariffcode="M-"+ porttariff.port+"-"+porttariff.grt+"-"+porttariff.nohrs;
            $scope.flag="No";
            $scope.manaulCalcParam="M-"+ porttariff.port+"-"+porttariff.grt+"-"+porttariff.nohrs;
            $http.post('app/portTariffDetails/editDetails', tariffcode).success(function(datas) {
                $scope.portTariffdetails = datas.lPortTariffBean;
                $http.get('app/portTariffDetails/portTariffTest?acctHdCode='+$scope.portTariffdetails[0].acctHdCode+"&vessel="+$scope.portTariffdetails[0].vesselCode+"&voyage="
                        +$scope.portTariffdetails[0].voyageCode+"&port="+$scope.portTariffdetails[0].portCode+"&portseq="+$scope.portTariffdetails[0].portseq+"&flag="+$scope.flag+"&manaulCalcParam="+$scope.manaulCalcParam).success(function(handdatas) {
                            
                            handsontableforport(handdatas.listData);
                }).error(function(data) {

                });
              
                if($scope.porttariff.vesselCode ==''){
                $scope.porttariff.vesselCode = '';
                }
                if($scope.porttariff.voyageCode ==''){
                $scope.porttariff.voyageCode = '';
                }
                $scope.porttariff.portCode = $scope.portTariffdetails[0].portCode;
                $scope.porttariff.portseq = $scope.portTariffdetails[0].portseq;
                $scope.vessel = $scope.portTariffdetails[0].vesselCode;
                $scope.voyage = $scope.portTariffdetails[0].voyageCode;
                $scope.port = $scope.portTariffdetails[0].portseq + '-' + $scope.portTariffdetails[0].portCode;
                var obj = $filter('filter')($scope.vesselList, {
                    vesselCode : $scope.portTariffdetails[0].vesselCode
                });
                
                var tag = $scope.porttariff.tugBerthNo;
                var berth = $scope.porttariff.tugHrsBerth;
                var tagsail = $scope.porttariff.tugUnberthNo;
                var unberth = $scope.porttariff.tugHrsUnberth;

                $scope.porttariff.noday = parseInt(Math.ceil($scope.porttariff.nohrs / 24));

                var arr = [];
                arr[0] = berth;
                if (berth != null) {

                    if (berth.indexOf(":") != -1)
                        arr = berth.split(":");
                }

                var BERTHHRS = parseFloat(arr[0] == null || arr[0] == '' ? "1" : arr[0]);
                $scope.porttariff.tugHrsBerth = BERTHHRS;
                var arr = [];
                arr[0] = unberth;
                if (unberth != null) {

                    if (unberth.indexOf(":") != -1)
                        arr = unberth.split(":");
                }

                var UNBERTH = parseFloat(arr[0] == null || arr[0] == '' ? "1" : arr[0]);
                $scope.porttariff.tugHrsUnberth = UNBERTH;
                $scope.porttariff.tughrs = (parseFloat(tag)) + (parseFloat(tagsail));
                $scope.porttariff.tughrs = Math.round($scope.porttariff.tughrs);
                if ($scope.porttariff.tughrs == 0)
                    $scope.porttariff.tughrs = 4;

                $scope.porttariff.arrivalDate = $scope.portTariffdetails[0].arrivalDate;
                $scope.porttariff.berthedDate = $scope.portTariffdetails[0].berthedDate;
                $scope.porttariff.departureDate = $scope.portTariffdetails[0].departureDate;
                $scope.porttariff.tugBerthNo = $scope.portTariffdetails[0].tugBerthNo;
                $scope.porttariff.tugUnberthNo = $scope.portTariffdetails[0].tugUnberthNo;
                $scope.porttariff.tugHrsBerth = $scope.portTariffdetails[0].tugHrsBerth;
                $scope.porttariff.tugHrsUnberth = $scope.portTariffdetails[0].tugHrsUnberth;
                $scope.porttariff.currency = $scope.portTariffdetails[0].currency;
                $scope.porttariff.hatchcover = $scope.portTariffdetails[0].hatchcover;
                $scope.porttariff.gearbox = $scope.portTariffdetails[0].gearbox;
                $scope.porttariff.nohrs = $scope.portTariffdetails[0].nohrs;
                $scope.porttariff.nomoves = $scope.portTariffdetails[0].nomoves;
                $scope.porttariff.grt = $scope.portTariffdetails[0].grt;
                $scope.porttariff.nrt = $scope.portTariffdetails[0].nrt;
                $scope.porttariff.loa = $scope.portTariffdetails[0].loa;
                $scope.porttariff.loadtons = $scope.portTariffdetails[0].loadtons;
                $scope.porttariff.distons = $scope.portTariffdetails[0].distons;
                $scope.porttariff.exchangeRate = $scope.portTariffdetails[0].exchangeRate;

            
            }).error(function(data) {

            });
            
            
    }
    }  
    
    $scope.handsonetable = function(porttariff) {
        debugger;
        console.log(porttariff);
        $scope.porttariffs.vessel='';
        $scope.porttariffs.voyage='';
        $http.post('app/portTariffDetails/portTariffTestNew', porttariff).success(function(handdatas) {
            var booleancheck= false
            if(handdatas.success == true){
                    debugger;
                    $scope.tempdata=[];
                  
                    for(var i=0; i<handdatas.listData.length; i++) {
                        if( i == 0){
                            $scope.tempdata.push(["", "VESSEL", $scope.porttariffs.vessel, "VOYAGE", $scope.porttariffs.voyage, "PORT", $scope.porttariffs.port.id, "","",""]);

                        }else{
 
                           $scope.tempdata.push( handdatas.listData[i]);
                        }
                    }
                    
                 
                 //   alert(3);
                    handsontableforport( $scope.tempdata);
            }
        }).error(function(data) {

        });
    }
    
    
    function handsontableforport(data) {
      
          hot = $("#detailsdata").handsontable({
            data: data,
            minSpareRows: 1,
            colHeaders: true,
            rowHeaders: true,
            contextMenu: true,
            manualColumnResize: true,
            colWidths : [ 50, 150, 150, 150, 150, 150, 150, 150, 150, 150 ],
            formulas: true,
            afterChange: function(changedCells, source) {
                console.log(source, 'changedCells: ', changedCells);
                if(source === 'alter' || source === 'edit' || source === 'autofill' || source === "loadData") {
                    changedCells = JSON.parse(JSON.stringify(changedCells));
                    
                  var handsondata = $("#detailsdata").handsontable("getData");
               /* if(source === 'edit' ){
          
                      $scope.porttariff.valuechange='Y';
                   
                     $scope.handsonetable($scope.porttariff);  
                }*/
                  console.log(handsondata);
           
                  debugger;
                    
                    var rowi, coli, newVal, computedVal;
                    $scope.porttariff.total=0; 
                    $scope.porttariffs.total=0; 
                    $scope.porttariff.totalUsd=0;
                    $scope.porttariffs.totalUsd=0;
                    $scope.porttariff.finalusd=0;
                    $scope.porttariffs.finalusd=0;
                    $scope.tmphandsondata=[];
                    $scope.tmphandsondata=handsondata;
                    
                    for(var i=0; i<handsondata.length; i++) {
                        if(data[i].length>0 && data[i][1]!=null && data[i][1]=="TOTAL"){

                          var  localVal = this.plugin.matrix.getItem(
                                    this.plugin.utils.translateCellCoords({row: i, col: 6})
                            );
                          var  localUsdVal = this.plugin.matrix.getItem(
                                  this.plugin.utils.translateCellCoords({row: i, col: 7})
                          );
                          var  finalusd = this.plugin.matrix.getItem(
                                  this.plugin.utils.translateCellCoords({row: i, col: 9})
                          );
                          
                            if(localVal) {
                                    $scope.porttariff.total=localVal.value; 
                                    $scope.porttariffs.total=localVal.value; 
                            }  
                            if(localUsdVal) {
                                $scope.porttariff.totalUsd=localUsdVal.value;
                                $scope.porttariffs.totalUsd=localUsdVal.value; 
                             
                        }  
                            
                           
                            if(finalusd.value > 0){
                                $scope.porttariff.totalUsd=finalusd.value; 
                                $scope.porttariffs.finalusd=finalusd.value; 
                            }
                            
                     /*       alert($("#detailsdata").handsontable("getData")[i][6] );
                            alert($("#detailsdata").handsontable("getData")[i][7] );
                            alert($("#detailsdata").handsontable("getData")[i][8] );
                            alert($("#detailsdata").handsontable("getData")[i][9] );*/
                       
                         // alert(localVal.value +"-"+$scope.porttariff.totalUsd+"-"+$scope.porttariff.finalusd);
                        }
                    }
                    
                }
            }
          })
    }

   
 
    $scope.grtchange = function() {
        for ( var i=0;i< $("#detailsdata").handsontable("getData").length;i++){
          
            var tlist=$("#detailsdata").handsontable("getData")[i];
            for ( var j=0;j< tlist.length;j++){
          
            var val=$("#detailsdata").handsontable("getData")[i][j];
            if(val == 'GRT'){
                $('#detailsdata').handsontable('setDataAtCell', i, j+1, parseFloat($scope.porttariff.grt).toFixed(2));
                }
            }
        
        }
       // $('#detailsdata').handsontable('setDataAtCell', 3, 1, parseFloat($scope.porttariff.grt).toFixed(2));
       
    }
    $scope.nrtchange = function() {
        for ( var i=0;i< $("#detailsdata").handsontable("getData").length;i++){
          
            var tlist=$("#detailsdata").handsontable("getData")[i];
            for ( var j=0;j< tlist.length;j++){
          
            var val=$("#detailsdata").handsontable("getData")[i][j];
            if(val == 'NRT'){
                $('#detailsdata').handsontable('setDataAtCell', i, j+1, parseFloat($scope.porttariff.nrt).toFixed(2));
                }
            }
        }
     //   $('#detailsdata').handsontable('setDataAtCell', 3, 3, parseFloat($scope.porttariff.nrt).toFixed(2));
    }
    $scope.nohrschange = function() {
        var days = Math.round($scope.porttariff.nohrs / 24)
       // $('#detailsdata').handsontable('setDataAtCell', 1, 1, days.toFixed(2));
       // $('#detailsdata').handsontable('setDataAtCell', 2, 3, parseFloat($scope.porttariff.nohrs).toFixed(2));
        
        for ( var i=0;i< $("#detailsdata").handsontable("getData").length;i++){
          
            var tlist=$("#detailsdata").handsontable("getData")[i];
            for ( var j=0;j< tlist.length;j++){
          
            var val=$("#detailsdata").handsontable("getData")[i][j];
            if(val == 'NODAY'){
                $('#detailsdata').handsontable('setDataAtCell', i, j+1, days.toFixed(2));
                }
            if(val == 'NOHRS'){
                $('#detailsdata').handsontable('setDataAtCell', i, j+1, parseFloat($scope.porttariff.nohrs).toFixed(2));
                }
            }
        }
    }
    $scope.gearboxchange = function() {
        for ( var i=0;i< $("#detailsdata").handsontable("getData").length;i++){
          
            var tlist=$("#detailsdata").handsontable("getData")[i];
            for ( var j=0;j< tlist.length;j++){
          
            var val=$("#detailsdata").handsontable("getData")[i][j];
            if(val == 'GEARBOX'){
                $('#detailsdata').handsontable('setDataAtCell', i, j+1, parseFloat($scope.porttariff.gearbox).toFixed(2));
                }
            }
        }
      //  $('#detailsdata').handsontable('setDataAtCell', 4, 3, parseFloat($scope.porttariff.gearbox).toFixed(2));
    }
    $scope.hatchcoverchange = function() {
        for ( var i=0;i< $("#detailsdata").handsontable("getData").length;i++){
          
            var tlist=$("#detailsdata").handsontable("getData")[i];
            for ( var j=0;j< tlist.length;j++){
          
            var val=$("#detailsdata").handsontable("getData")[i][j];
            if(val == 'HATCHCOVER'){
                $('#detailsdata').handsontable('setDataAtCell', i, j+1, parseFloat($scope.porttariff.hatchcover).toFixed(2));
                }
            }
        }
       // $('#detailsdata').handsontable('setDataAtCell', 4, 1, parseFloat($scope.porttariff.hatchcover).toFixed(2));
    }

    $scope.tugBerthNochange = function() {
        var tughrs = parseInt($scope.porttariff.tugBerthNo) + parseInt($scope.porttariff.tugUnberthNo);
        
        for ( var i=0;i< $("#detailsdata").handsontable("getData").length;i++){
          
            var tlist=$("#detailsdata").handsontable("getData")[i];
            for ( var j=0;j< tlist.length;j++){
          
            var val=$("#detailsdata").handsontable("getData")[i][j];
            if(val == 'TUGHRS'){
                $('#detailsdata').handsontable('setDataAtCell', i, j+1, tughrs.toFixed(2));
                }
            }
        }
        
       // $('#detailsdata').handsontable('setDataAtCell', 1, 3, tughrs.toFixed(2));
    }
    $scope.tugUnberthNochange = function() {
        var tughrs = parseInt($scope.porttariff.tugBerthNo) + parseInt($scope.porttariff.tugUnberthNo);
        for ( var i=0;i< $("#detailsdata").handsontable("getData").length;i++){
          
            var tlist=$("#detailsdata").handsontable("getData")[i];
            for ( var j=0;j< tlist.length;j++){
          
            var val=$("#detailsdata").handsontable("getData")[i][j];
            if(val == 'TUGHRS'){
                $('#detailsdata').handsontable('setDataAtCell', i, j+1, tughrs.toFixed(2));
                }
            }
        }
       // $('#detailsdata').handsontable('setDataAtCell', 1, 3, tughrs.toFixed(2));
    }

    $("#departureDateTime").on("dp.change", function(e) {

    /*    var date1 = new Date($("#departureDate").val());
        var date2 = new Date($("#berthedDate").val());*/
        
        var depDate = $("#departureDate").val()+":00";
        depDate = depDate.split(' ');
        var datee = depDate[0].split(/\//);
        var timee = depDate[1];
        var newDate = datee[1] + '/' + datee[0] + '/' + datee[2] + ' ' + timee;
        var date1 = new Date(newDate);
        
        var berDate = $("#berthedDate").val()+":00";
        berDate = berDate.split(' ');
        var date = berDate[0].split(/\//);
        var time = berDate[1];
        var newDate1 = date[1] + '/' + date[0] + '/' + date[2] + ' ' + time;
        var date2 = new Date(newDate1);
      
        var diff = date1.getTime() - date2.getTime();
        var days = Math.abs(diff / (1000 * 60 * 60 * 24));

        var diffDays = days * 24;

      //  $("#detailsdata").handsontable("setDataAtCell", 2, 3, diffDays.toFixed(2));
      //  $('#detailsdata').handsontable('setDataAtCell', 6, 1, diffDays.toFixed(2));
      //  $('#detailsdata').handsontable('setDataAtCell', 5, 3, $("#departureDate").val());
        
        for ( var i=0;i< $("#detailsdata").handsontable("getData").length;i++){
          
            var tlist=$("#detailsdata").handsontable("getData")[i];
            for ( var j=0;j< tlist.length;j++){
          
            var val=$("#detailsdata").handsontable("getData")[i][j];
            if(val == 'SAILED ON'){
                $('#detailsdata').handsontable('setDataAtCell', i, j+1, $("#departureDate").val());
                }
            if(val == 'NODAY'){
                $('#detailsdata').handsontable('setDataAtCell', i, j+1, diffDays.toFixed(2));
                }
            if(val == 'NOHRS'){
                $('#detailsdata').handsontable('setDataAtCell', i, j+1, days.toFixed(2));
                $scope.porttariff.nohrs= days.toFixed(2)
                }
            }
        }

    });
    $("#arrivalDateTime").on("dp.change", function(e) {

        for ( var i=0;i< $("#detailsdata").handsontable("getData").length;i++){
             var tlist=$("#detailsdata").handsontable("getData")[i];
            for ( var j=0;j< tlist.length;j++){
             var val=$("#detailsdata").handsontable("getData")[i][j];
            if(val == 'ARRIVAL'){
                $('#detailsdata').handsontable('setDataAtCell', i, j+1, $("#arrivalDate").val());
                }
            }
        }
        
       // $('#detailsdata').handsontable('setDataAtCell', 5, 5, $("#arrivalDate").val());
    });

    $("#berthedDateTime").on("dp.change", function(e) {

      /*  var date1 = new Date($("#departureDate").val());
        var date2 = new Date($("#berthedDate").val());
        */
        
        var depDate = $("#departureDate").val()+":00";
        depDate = depDate.split(' ');
        var datee = depDate[0].split(/\//);
        var timee = depDate[1];
        var newDate = datee[1] + '/' + datee[0] + '/' + datee[2] + ' ' + timee;
        var date1 = new Date(newDate);
        
        var berDate = $("#berthedDate").val()+":00";
        berDate = berDate.split(' ');
        var date = berDate[0].split(/\//);
        var time = berDate[1];
        var newDate1 = date[1] + '/' + date[0] + '/' + date[2] + ' ' + time;
        var date2 = new Date(newDate1);
      
        var diff = date1.getTime() - date2.getTime();
        var days = Math.abs(diff / (1000 * 60 * 60 * 24));

        var diffDays = days * 24;
        
        var diff = date1.getTime() - date2.getTime();
        var days = Math.abs(diff / (1000 * 60 * 60 * 24));

        var diffDays = days * 24;

        $("#detailsdata").handsontable("setDataAtCell", 2, 3, diffDays.toFixed(2));
        $('#detailsdata').handsontable('setDataAtCell', 6, 1, diffDays.toFixed(2));
       // $('#detailsdata').handsontable('setDataAtCell', 5, 1, $("#berthedDate").val());
        
        
        for ( var i=0;i< $("#detailsdata").handsontable("getData").length;i++){
             var tlist=$("#detailsdata").handsontable("getData")[i];
            for ( var j=0;j< tlist.length;j++){
             var val=$("#detailsdata").handsontable("getData")[i][j];
            if(val == 'BERTHED ON'){
                $('#detailsdata').handsontable('setDataAtCell', i, j+1, $("#berthedDate").val());
                }
            if(val == 'NODAY'){
                $('#detailsdata').handsontable('setDataAtCell', i, j+1, diffDays.toFixed(2));
                }
            if(val == 'NOHRS'){
                $('#detailsdata').handsontable('setDataAtCell', i, j+1, days.toFixed(2));
                $scope.porttariff.nohrs= days.toFixed(2)
                }
            }
        }
    });
 
   
    function firstRowRenderer(instance, td, row, col, prop, value, cellProperties) {
        Handsontable.renderers.TextRenderer.apply(this, arguments);
        td.style.fontWeight = 'bold';
        td.style.color = '#ffffff';
        td.style.background = '#5F9EA0';
    }
});


app.controller('PortCostDetailEditCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $stateParams) {

    $scope.vesselList = [];
    $scope.voyageList = [];
    $scope.testcalculaton = [];
    $scope.portTariffUnit = [];
    $scope.edit = true;
    $scope.porttariff = {
        "tariffCode" : $stateParams.tariffcode,
        "portCode" : '',
        "arrivalDate" : new Date(),
        "berthedDate" : new Date(),
        "departureDate" : new Date(),
        "tugBerthNo" : "",
        "tugUnberthNo" : "",
        "tugHrsBerth" : "",
        "tugHrsUnberth" : "",
        "currency" : "",
        "exchangeRate" : '',
        "othrs" : '',
        "granehrs" : '',
        "distons" : '',
        "loadtons" : '',
        "pilotage" : '',
        "unberth" : '',
        "hatchcover" : '',
        "gearbox" : '',
        "units" : '1',
        "nohrs" : '',
        "nomoves" : '',
        "noday" : '1',
        "na" : '1',
        "grt" : '',
        "nrt" : '',
        "assist" : '1',
        "nocall" : '1',
        "tughrs" : '4',
        "berthhrs" : '',
        "anchhrs" : '',
        "tcall" : '1',
        "loa" : '',
        "total":0.0,
        "totalUsd":0.0
    };
    $scope.porttariff.vesselCode
    $scope.porttariffs = {
        vessel : '',
        voyage : '',
        port : ''
    }
    $scope.cancel = function() {
        $location.path('/portcostCalc/list');
    }
    $scope.onSearch = function($item) {
        $scope.rowCollection = [];

        $scope.obj = {
            vesselCode : $scope.porttariff.vessel == undefined || $scope.porttariff.vessel == null || $scope.porttariff.voyage == ""? '' : $scope.porttariff.vessel.vesselCode,
            voyageCode : $scope.porttariff.voyage == undefined || $scope.porttariff.voyage == null || $scope.porttariff.voyage == ""? '' : $scope.porttariff.voyage.id,
            portCode : $scope.porttariff.port == undefined || $scope.porttariff.port == null || $scope.porttariff.port == "" ? '' : $scope.porttariff.port.id,
            portseq : $scope.porttariff.port == undefined || $scope.porttariff.port == null || $scope.porttariff.port == "" ? '' : $scope.porttariff.port.portseq

        }
        console.log($scope.obj);
        $http.post('app/portTariffDetails/searchPortTariffCalcNew', $scope.obj).success(function(datas) {

            if (datas.success == true) {
                debugger;
                $scope.pushTranslationListUtil(datas);
            } else {

                $scope.showEmptyLabel = true;

                logger.logError("Error Please Try Again");
            }

        }).error(function(data) {

        });
    };
    $scope.onSearch();
    
    $scope.pushTranslationListUtil = function(data) {
        debugger;
        if (utilsService.isUndefinedOrNull(data.lCalcTariffBean)) {

            $scope.showEmptyLabel = true;

        } else {

            $scope.rowCollection = $scope.rowCollection.concat(data.lCalcTariffBean);

        }
    };
    
    $scope.getDropdownvalue = function() {
        $http.post('app/commonUtility/getPortList' ).success(function(datas) {
            $scope.portList = datas;
        }).error(function(data) {

        });

        $scope.$watch('porttariffs.port', function(newValue, oldValue) {
            if (newValue != '' && newValue != undefined) {
              //  if(  $scope.porttariffs.vessel !='' &&  $scope.porttariffs.voyage !='' ){
                //   $scope.onSelectportseq();
              //  }
            } else {

            }
        });
    }

    $scope.getDropdownvalue();
   
    var hot ;
        debugger;
                                var tariffcode="E-"+$stateParams.tariffcode;
                                $scope.flag="No";
                                $http.post('app/portTariffDetails/editDetails',tariffcode).success(function(datas) {
                                    $scope.portTariffdetails = datas.lPortTariffBean;
                                    $scope.manaulCalcParam="E-";
                                    $scope.manaulCalcParam="M-"+ $scope.portTariffdetails[0].portCode+"-"+$scope.portTariffdetails[0].grt+"-"+$scope.portTariffdetails[0].nohrs;
                                    $http.get('app/portTariffDetails/portTariffTest?acctHdCode='+$scope.portTariffdetails[0].acctHdCode+"&vessel="+$scope.portTariffdetails[0].vesselCode+"&voyage="
                                            +$scope.portTariffdetails[0].voyageCode+"&port="+$scope.portTariffdetails[0].portCode+"&portseq="+$scope.portTariffdetails[0].portseq+"&flag="+$scope.flag+"&manaulCalcParam="+$scope.manaulCalcParam).success(function(handdatas) {
                                         
                                                
                                                handsontableforport(handdatas.listData);
                                    }).error(function(data) {

                                    });
                                  
                                    $scope.porttariff.vesselCode = $scope.portTariffdetails[0].vessel;
                                    $scope.porttariff.voyageCode = $scope.portTariffdetails[0].voyage;
                                    $scope.porttariff.portCode = $scope.portTariffdetails[0].portCode;
                                    $scope.porttariff.port = $scope.portTariffdetails[0].portCode;
                                    $scope.porttariff.portseq = $scope.portTariffdetails[0].portseq;
                                    $scope.vessel = $scope.portTariffdetails[0].vesselCode;
                                    $scope.voyage = $scope.portTariffdetails[0].voyageCode;
                                    $scope.port = $scope.portTariffdetails[0].portseq + '-' + $scope.portTariffdetails[0].portCode;
                                    var obj = $filter('filter')($scope.vesselList, {
                                        vesselCode : $scope.portTariffdetails[0].vesselCode
                                    });
                                    
                                    var tag = $scope.porttariff.tugBerthNo;
                                    var berth = $scope.porttariff.tugHrsBerth;
                                    var tagsail = $scope.porttariff.tugUnberthNo;
                                    var unberth = $scope.porttariff.tugHrsUnberth;

                                    $scope.porttariff.noday = parseInt(Math.ceil($scope.porttariff.nohrs / 24));

                                    var arr = [];
                                    arr[0] = berth;
                                    if (berth != null) {

                                        if (berth.indexOf(":") != -1)
                                            arr = berth.split(":");
                                    }

                                    var BERTHHRS = parseFloat(arr[0] == null || arr[0] == '' ? "1" : arr[0]);
                                    $scope.porttariff.tugHrsBerth = BERTHHRS;
                                    var arr = [];
                                    arr[0] = unberth;
                                    if (unberth != null) {

                                        if (unberth.indexOf(":") != -1)
                                            arr = unberth.split(":");
                                    }

                                    var UNBERTH = parseFloat(arr[0] == null || arr[0] == '' ? "1" : arr[0]);
                                    $scope.porttariff.tugHrsUnberth = UNBERTH;
                                    $scope.porttariff.tughrs = (parseFloat(tag)) + (parseFloat(tagsail));
                                    $scope.porttariff.tughrs = Math.round($scope.porttariff.tughrs);
                                    if ($scope.porttariff.tughrs == 0)
                                        $scope.porttariff.tughrs = 4;

                                    $scope.porttariff.arrivalDate = $scope.portTariffdetails[0].arrivalDate;
                                    $scope.porttariff.berthedDate = $scope.portTariffdetails[0].berthedDate;
                                    $scope.porttariff.departureDate = $scope.portTariffdetails[0].departureDate;
                                    $scope.porttariff.tugBerthNo = $scope.portTariffdetails[0].tugBerthNo;
                                    $scope.porttariff.tugUnberthNo = $scope.portTariffdetails[0].tugUnberthNo;
                                    $scope.porttariff.tugHrsBerth = $scope.portTariffdetails[0].tugHrsBerth;
                                    $scope.porttariff.tugHrsUnberth = $scope.portTariffdetails[0].tugHrsUnberth;
                                    $scope.porttariff.currency = $scope.portTariffdetails[0].currency;
                                    $scope.porttariff.hatchcover = $scope.portTariffdetails[0].hatchcover;
                                    $scope.porttariff.gearbox = $scope.portTariffdetails[0].gearbox;
                                    $scope.porttariff.nohrs = $scope.portTariffdetails[0].nohrs;
                                    $scope.porttariff.nomoves = $scope.portTariffdetails[0].nomoves;
                                    $scope.porttariff.grt = $scope.portTariffdetails[0].grt;
                                    $scope.porttariff.nrt = $scope.portTariffdetails[0].nrt;
                                    $scope.porttariff.loa = $scope.portTariffdetails[0].loa;
                                    $scope.porttariff.loadtons = $scope.portTariffdetails[0].loadtons;
                                    $scope.porttariff.distons = $scope.portTariffdetails[0].distons;
                                    $scope.porttariff.exchangeRate = $scope.portTariffdetails[0].exchangeRate;

                                
                                }).error(function(data) {

                                });
                                
      /*  }).error(function(data) {

        });
*/
                                
                                $scope.CalculateTariff = function(porttariff) {
                                    
                                    if ( porttariff.port != '' &&  porttariff.port != undefined) {
                                        if(porttariff.grt==''){
                                            porttariff.grt=0;
                                        }
                                        if(porttariff.nohrs==''){
                                            porttariff.nohrs=0;
                                        }
                                        var tariffcode="M-"+ porttariff.port+"-"+porttariff.grt+"-"+porttariff.nohrs;
                                        $scope.flag="No";
                                        $scope.manaulCalcParam="M-"+ porttariff.port+"-"+porttariff.grt+"-"+porttariff.nohrs;
                                        $http.post('app/portTariffDetails/editDetails', tariffcode).success(function(datas) {
                                            $scope.portTariffdetails = datas.lPortTariffBean;
                                            $http.get('app/portTariffDetails/portTariffTest?acctHdCode='+$scope.portTariffdetails[0].acctHdCode+"&vessel="+$scope.portTariffdetails[0].vesselCode+"&voyage="
                                                    +$scope.portTariffdetails[0].voyageCode+"&port="+$scope.portTariffdetails[0].portCode+"&portseq="+$scope.portTariffdetails[0].portseq+"&flag="+$scope.flag+"&manaulCalcParam="+$scope.manaulCalcParam).success(function(handdatas) {
                                                        
                                                        handsontableforport(handdatas.listData);
                                            }).error(function(data) {

                                            });
                                          
                                            
                                            $scope.porttariff.portCode = $scope.portTariffdetails[0].portCode;
                                            $scope.porttariff.portseq = $scope.portTariffdetails[0].portseq;
                                            $scope.vessel = $scope.portTariffdetails[0].vesselCode;
                                            $scope.voyage = $scope.portTariffdetails[0].voyageCode;
                                            $scope.port = $scope.portTariffdetails[0].portseq + '-' + $scope.portTariffdetails[0].portCode;
                                            var obj = $filter('filter')($scope.vesselList, {
                                                vesselCode : $scope.portTariffdetails[0].vesselCode
                                            });
                                            
                                            var tag = $scope.porttariff.tugBerthNo;
                                            var berth = $scope.porttariff.tugHrsBerth;
                                            var tagsail = $scope.porttariff.tugUnberthNo;
                                            var unberth = $scope.porttariff.tugHrsUnberth;

                                            $scope.porttariff.noday = parseInt(Math.ceil($scope.porttariff.nohrs / 24));

                                            var arr = [];
                                            arr[0] = berth;
                                            if (berth != null) {

                                                if (berth.indexOf(":") != -1)
                                                    arr = berth.split(":");
                                            }

                                            var BERTHHRS = parseFloat(arr[0] == null || arr[0] == '' ? "1" : arr[0]);
                                            $scope.porttariff.tugHrsBerth = BERTHHRS;
                                            var arr = [];
                                            arr[0] = unberth;
                                            if (unberth != null) {

                                                if (unberth.indexOf(":") != -1)
                                                    arr = unberth.split(":");
                                            }

                                            var UNBERTH = parseFloat(arr[0] == null || arr[0] == '' ? "1" : arr[0]);
                                            $scope.porttariff.tugHrsUnberth = UNBERTH;
                                            $scope.porttariff.tughrs = (parseFloat(tag)) + (parseFloat(tagsail));
                                            $scope.porttariff.tughrs = Math.round($scope.porttariff.tughrs);
                                            if ($scope.porttariff.tughrs == 0)
                                                $scope.porttariff.tughrs = 4;

                                            $scope.porttariff.arrivalDate = $scope.portTariffdetails[0].arrivalDate;
                                            $scope.porttariff.berthedDate = $scope.portTariffdetails[0].berthedDate;
                                            $scope.porttariff.departureDate = $scope.portTariffdetails[0].departureDate;
                                            $scope.porttariff.tugBerthNo = $scope.portTariffdetails[0].tugBerthNo;
                                            $scope.porttariff.tugUnberthNo = $scope.portTariffdetails[0].tugUnberthNo;
                                            $scope.porttariff.tugHrsBerth = $scope.portTariffdetails[0].tugHrsBerth;
                                            $scope.porttariff.tugHrsUnberth = $scope.portTariffdetails[0].tugHrsUnberth;
                                            $scope.porttariff.currency = $scope.portTariffdetails[0].currency;
                                            $scope.porttariff.hatchcover = $scope.portTariffdetails[0].hatchcover;
                                            $scope.porttariff.gearbox = $scope.portTariffdetails[0].gearbox;
                                            $scope.porttariff.nohrs = $scope.portTariffdetails[0].nohrs;
                                            $scope.porttariff.nomoves = $scope.portTariffdetails[0].nomoves;
                                            $scope.porttariff.grt = $scope.portTariffdetails[0].grt;
                                            $scope.porttariff.nrt = $scope.portTariffdetails[0].nrt;
                                            $scope.porttariff.loa = $scope.portTariffdetails[0].loa;
                                            $scope.porttariff.loadtons = $scope.portTariffdetails[0].loadtons;
                                            $scope.porttariff.distons = $scope.portTariffdetails[0].distons;
                                            $scope.porttariff.exchangeRate = $scope.portTariffdetails[0].exchangeRate;

                                        
                                        }).error(function(data) {

                                        });
                                        
                                        
                                }
                                }  
    
    $('#arrivalDateTime').datetimepicker({
        format : 'DD/MM/YYYY HH:mm'
    })
    $('#berthedDateTime').datetimepicker({
        format : 'DD/MM/YYYY HH:mm'
    })
    $('#departureDateTime').datetimepicker({
        format : 'DD/MM/YYYY HH:mm'
    })
    $scope.getDropdownvalue();

    $scope.onSubmit = function(porttariff) {

        $scope.porttariff.vesselCode = $scope.porttariff.vesselCode;
        $scope.porttariff.voyageCode = $scope.porttariff.voyageCode; 

        $scope.porttariff.tariffCode = $stateParams.tariffcode; 
         console.log($scope.porttariff);

        $http.post('app/portTariffDetails/updatePortTariffCalc', $scope.porttariff).success(function(datas) {
            if (datas.success == true) {
                logger.logSuccess("Data Updated Successfully");
                $location.path('/portcostCalc/list');
                $scope.onSearch();
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.onSelectportseq = function($item) {
        if ($scope.porttariffs.port != '' && $scope.porttariffs.port != undefined) {

            $scope.obj = {
                    vesselCode : $scope.porttariffs.vessel,
                    voyageCode : $scope.porttariffs.voyage,
                    portCode : $scope.porttariffs.port.id,
                    portseq : $scope.porttariffs.port.portseq,
                    grt : $scope.porttariff.grt
            }
            $scope.portTariffdetails = [];
            $http.post('app/portTariffDetails/vesseldetailsNew', $scope.obj).success(function(datas) {
                $scope.portTariffdetails = datas.lPortTariffBean;

                $scope.porttariff.arrivalDate = new Date($scope.portTariffdetails[0].arrivalDate);
                $scope.porttariff.berthedDate = new Date($scope.portTariffdetails[0].berthedDate);
                $scope.porttariff.departureDate = new Date($scope.portTariffdetails[0].departureDate);
                $scope.porttariff.tugBerthNo = $scope.portTariffdetails[0].tugBerthNo;
                $scope.porttariff.tugUnberthNo = $scope.portTariffdetails[0].tugUnberthNo;
                $scope.porttariff.tugHrsBerth = $scope.portTariffdetails[0].tugHrsBerth;
                $scope.porttariff.tugHrsUnberth = $scope.portTariffdetails[0].tugHrsUnberth;
                $scope.porttariff.currency = $scope.portTariffdetails[0].currency;
                $scope.porttariff.hatchcover = $scope.portTariffdetails[0].hatchcover;
                $scope.porttariff.gearbox = $scope.portTariffdetails[0].gearbox;
                $scope.porttariff.nohrs = $scope.portTariffdetails[0].nohrs;
                $scope.porttariff.nomoves = $scope.portTariffdetails[0].nomoves;
                $scope.porttariff.grt = $scope.portTariffdetails[0].grt;
                $scope.porttariff.nrt = $scope.portTariffdetails[0].nrt;
                $scope.porttariff.loa = $scope.portTariffdetails[0].loa;
                $scope.porttariff.loadtons = $scope.portTariffdetails[0].loadtons;
                $scope.porttariff.distons = $scope.portTariffdetails[0].distons;
                $scope.porttariff.exchangeRate = $scope.portTariffdetails[0].exchangeRate;

                var tag = $scope.porttariff.tugBerthNo;
                var berth = $scope.porttariff.tugHrsBerth;
                var tagsail = $scope.porttariff.tugUnberthNo;
                var unberth = $scope.porttariff.tugHrsUnberth;

                $scope.porttariff.noday = parseInt(Math.ceil($scope.porttariff.nohrs / 24));

                var arr = [];
                arr[0] = berth;
                if (berth != null) {

                    if (berth.indexOf(":") != -1)
                        arr = berth.split(":");
                }

                var BERTHHRS = parseFloat(arr[0] == null || arr[0] == '' ? "1" : arr[0]);
                $scope.porttariff.tugHrsBerth = BERTHHRS;
                var arr = [];
                arr[0] = unberth;
                if (unberth != null) {

                    if (unberth.indexOf(":") != -1)
                        arr = unberth.split(":");
                }

                var UNBERTH = parseFloat(arr[0] == null || arr[0] == '' ? "1" : arr[0]);
                $scope.porttariff.tugHrsUnberth = UNBERTH;
                $scope.porttariff.tughrs = (parseFloat(tag) * BERTHHRS) + (parseFloat(tagsail) * UNBERTH);
                $scope.porttariff.tughrs = Math.round($scope.porttariff.tughrs);
                if ($scope.porttariff.tughrs == 0)
                    $scope.porttariff.tughrs = 4;

                $http.post('app/portTariffDetails/CalculationPortdetails', $scope.porttariff).success(function(datas) {

                    var data = [];

                    var date1 = new Date($scope.porttariff.departureDate);
                    var date2 = new Date($scope.porttariff.berthedDate);
                    var diff = date1.getTime() - date2.getTime();
                    var days = Math.abs(diff / (1000 * 60 * 60 * 24));

                    var diffDays = $scope.porttariff.othrs;

                    var dataa = [ [ "VESSEL", $scope.porttariffs.vessel.vesselCode, "Voyage ", $scope.porttariffs.voyage.voyageCode, "", "", "", "" ], [ "NO OF DAYS", parseFloat(Math.round($scope.porttariff.nohrs / 24)).toFixed(2), "NO OF TUG HOURS", parseFloat(parseInt($scope.porttariff.tugBerthNo) + parseInt($scope.porttariff.tugUnberthNo)).toFixed(2), "", "", "", "" ], [ "PORT", $scope.porttariff.portCode, "NO OF HOURS", $scope.porttariff.nohrs.toFixed(2), "", "", "", "" ], [ "GRT", $scope.porttariff.grt, "NRT", $scope.porttariff.nrt, "", "", "", "" ], [ "HATCH COVER MOVES", $scope.porttariff.hatchcover, "GEAR BOX", $scope.porttariff.gearbox, "", "", "", "" ], [ "BERTHED ON", $scope.porttariff.berthedDate, "SAILED ON", $scope.porttariff.departureDate, "ARRIVAL TIME", $scope.porttariff.arrivalDate, "", "" ], [ "UNITS (8HR SLAB)", parseFloat(days * 24).toFixed(2), "", "", "", "", "" ], [ " ", "", " ", "", "", "", "", "" ], [ " ", "", "RATE", "Currency", "Exchange Rate", "Calculation", "Local", "USD" ] ]

                    var portList = [];
                    angular.forEach(datas.listData, function(list, idx) {

                        angular.forEach(list, function(calcu, idx) {
                            var details = [];
                            if (idx != 0 && idx != list.length - 2 && idx != list.length - 1 && idx != list.length - 3 && idx != list.length - 4) {

                                details.push(calcu[0]);
                                details.push(calcu[2]);
                                details.push(calcu[1]);

                                if (calcu[3] != undefined && calcu[3] != '') {
                                    details.push(list[0]);
                                    details.push(list[list.length - 3]);
                                    details.push(calcu[3]);
                                    details.push(calcu[4].toFixed(2));
                                    var usdvalue = parseFloat(parseFloat(calcu[4]) / parseFloat(list[list.length - 3])).toFixed(2);
                                    var resusd = isNaN(usdvalue) ? "" : usdvalue;
                                    details.push(resusd);

                                } else {
                                    details.push("");
                                    details.push("");
                                    details.push("");
                                    details.push("");
                                    details.push("");
                                }
                                details.push(list[list.length - 2]);
                                //  details.push(list[list.length - 3]);
                                dataa.push(details)
                            }

                        });

                    });
                    console.log(dataa);
                    var total = 0.0;
                    var totalusd = 0.0;
                    angular.forEach(dataa, function(list, idx) {
                        if (list[6] != "" && list[7] != "") {

                            total = parseFloat(total) + parseFloat(isNaN(list[6]) ? 0 : list[6]);
                            totalusd = parseFloat(totalusd) + parseFloat(isNaN(list[7]) ? 0 : list[7]);
                            console.log(total + '---' + totalusd);
                        }
                    });
                    var servicecount = 0;
                    if (servicecount > 0) {
                        dataa.push([ "", "", "", "", "", "SERVICE TAX", parseFloat((total * 14) / 100).toFixed(2), parseFloat((totalusd * 14) / 100).toFixed(2) ]);
                        total = total + (total * 14) / 100;
                        totalusd = totalusd + (totalusd * 14) / 100

                    }
                    dataa.push([ "", "", "", "", "", "TOTAL", parseFloat(total).toFixed(2), parseFloat(totalusd).toFixed(2) ]);
                    handsontableforport(dataa);

                    $scope.tabdata = angular.copy(datas.lPortTariffBean);
                }).error(function(data) {

                });
            }).error(function(data) {

            });

        }

    };

    

    function handsontableforport(data) {
        
        hot = $("#detailsdata").handsontable({
          data: data,
          minSpareRows: 1,
          colHeaders: true,
          rowHeaders: true,
          contextMenu: true,
          manualColumnResize: true,
          colWidths : [ 50, 150, 150, 150, 150, 150, 150, 150, 150, 150 ],
          formulas: true,
          afterChange: function(changedCells, source) {
              console.log(source, 'changedCells: ', changedCells);
              if(source === 'alter' || source === 'edit' || source === 'autofill' || source === "loadData") {
                  changedCells = JSON.parse(JSON.stringify(changedCells));
                  
                var handsondata = $("#detailsdata").handsontable("getData");
             /* if(source === 'edit' ){
        
                    $scope.porttariff.valuechange='Y';
                 
                   $scope.handsonetable($scope.porttariff);  
              }*/
                console.log(handsondata);
         
                debugger;
                  
                  var rowi, coli, newVal, computedVal;
                  $scope.porttariff.total=0; 
                  $scope.porttariffs.total=0; 
                  $scope.porttariff.totalUsd=0;
                  $scope.porttariffs.totalUsd=0;
                  $scope.porttariff.finalusd=0;
                  $scope.porttariffs.finalusd=0;
                  $scope.tmphandsondata=[];
                  $scope.tmphandsondata=handsondata;
                  
                  for(var i=0; i<handsondata.length; i++) {
                      if(data[i].length>0 && data[i][1]!=null && data[i][1]=="TOTAL"){

                        var  localVal = this.plugin.matrix.getItem(
                                  this.plugin.utils.translateCellCoords({row: i, col: 6})
                          );
                        var  localUsdVal = this.plugin.matrix.getItem(
                                this.plugin.utils.translateCellCoords({row: i, col: 7})
                        );
                        var  finalusd = this.plugin.matrix.getItem(
                                this.plugin.utils.translateCellCoords({row: i, col: 9})
                        );
                        
                          if(localVal) {
                                  $scope.porttariff.total=localVal.value; 
                                  $scope.porttariffs.total=localVal.value; 
                          }  
                          if(localUsdVal) {
                              $scope.porttariff.totalUsd=localUsdVal.value;
                              $scope.porttariffs.totalUsd=localUsdVal.value; 
                           
                      }  
                          
                         
                          if(finalusd.value > 0){
                              $scope.porttariff.totalUsd=finalusd.value; 
                              $scope.porttariffs.finalusd=finalusd.value; 
                          }
                          
                   /*       alert($("#detailsdata").handsontable("getData")[i][6] );
                          alert($("#detailsdata").handsontable("getData")[i][7] );
                          alert($("#detailsdata").handsontable("getData")[i][8] );
                          alert($("#detailsdata").handsontable("getData")[i][9] );*/
                     
                       // alert(localVal.value +"-"+$scope.porttariff.totalUsd+"-"+$scope.porttariff.finalusd);
                      }
                  }
                  
              }
          }
        })
  }

 

  $scope.grtchange = function() {
      for ( var i=0;i< $("#detailsdata").handsontable("getData").length;i++){
        
          var tlist=$("#detailsdata").handsontable("getData")[i];
          for ( var j=0;j< tlist.length;j++){
        
          var val=$("#detailsdata").handsontable("getData")[i][j];
          if(val == 'GRT'){
              $('#detailsdata').handsontable('setDataAtCell', i, j+1, parseFloat($scope.porttariff.grt).toFixed(2));
              }
          }
      
      }
     // $('#detailsdata').handsontable('setDataAtCell', 3, 1, parseFloat($scope.porttariff.grt).toFixed(2));
     
  }
  $scope.nrtchange = function() {
      for ( var i=0;i< $("#detailsdata").handsontable("getData").length;i++){
        
          var tlist=$("#detailsdata").handsontable("getData")[i];
          for ( var j=0;j< tlist.length;j++){
        
          var val=$("#detailsdata").handsontable("getData")[i][j];
          if(val == 'NRT'){
              $('#detailsdata').handsontable('setDataAtCell', i, j+1, parseFloat($scope.porttariff.nrt).toFixed(2));
              }
          }
      }
   //   $('#detailsdata').handsontable('setDataAtCell', 3, 3, parseFloat($scope.porttariff.nrt).toFixed(2));
  }
  $scope.nohrschange = function() {
      var days = Math.round($scope.porttariff.nohrs / 24)
     // $('#detailsdata').handsontable('setDataAtCell', 1, 1, days.toFixed(2));
     // $('#detailsdata').handsontable('setDataAtCell', 2, 3, parseFloat($scope.porttariff.nohrs).toFixed(2));
      
      for ( var i=0;i< $("#detailsdata").handsontable("getData").length;i++){
        
          var tlist=$("#detailsdata").handsontable("getData")[i];
          for ( var j=0;j< tlist.length;j++){
        
          var val=$("#detailsdata").handsontable("getData")[i][j];
          if(val == 'NODAY'){
              $('#detailsdata').handsontable('setDataAtCell', i, j+1, days.toFixed(2));
              }
          if(val == 'NOHRS'){
              $('#detailsdata').handsontable('setDataAtCell', i, j+1, parseFloat($scope.porttariff.nohrs).toFixed(2));
              }
          }
      }
  }
  $scope.gearboxchange = function() {
      for ( var i=0;i< $("#detailsdata").handsontable("getData").length;i++){
        
          var tlist=$("#detailsdata").handsontable("getData")[i];
          for ( var j=0;j< tlist.length;j++){
        
          var val=$("#detailsdata").handsontable("getData")[i][j];
          if(val == 'GEARBOX'){
              $('#detailsdata').handsontable('setDataAtCell', i, j+1, parseFloat($scope.porttariff.gearbox).toFixed(2));
              }
          }
      }
    //  $('#detailsdata').handsontable('setDataAtCell', 4, 3, parseFloat($scope.porttariff.gearbox).toFixed(2));
  }
  $scope.hatchcoverchange = function() {
      for ( var i=0;i< $("#detailsdata").handsontable("getData").length;i++){
        
          var tlist=$("#detailsdata").handsontable("getData")[i];
          for ( var j=0;j< tlist.length;j++){
        
          var val=$("#detailsdata").handsontable("getData")[i][j];
          if(val == 'HATCHCOVER'){
              $('#detailsdata').handsontable('setDataAtCell', i, j+1, parseFloat($scope.porttariff.hatchcover).toFixed(2));
              }
          }
      }
     // $('#detailsdata').handsontable('setDataAtCell', 4, 1, parseFloat($scope.porttariff.hatchcover).toFixed(2));
  }

  $scope.tugBerthNochange = function() {
      var tughrs = parseInt($scope.porttariff.tugBerthNo) + parseInt($scope.porttariff.tugUnberthNo);
      
      for ( var i=0;i< $("#detailsdata").handsontable("getData").length;i++){
        
          var tlist=$("#detailsdata").handsontable("getData")[i];
          for ( var j=0;j< tlist.length;j++){
        
          var val=$("#detailsdata").handsontable("getData")[i][j];
          if(val == 'TUGHRS'){
              $('#detailsdata').handsontable('setDataAtCell', i, j+1, tughrs.toFixed(2));
              }
          }
      }
      
     // $('#detailsdata').handsontable('setDataAtCell', 1, 3, tughrs.toFixed(2));
  }
  $scope.tugUnberthNochange = function() {
      var tughrs = parseInt($scope.porttariff.tugBerthNo) + parseInt($scope.porttariff.tugUnberthNo);
      for ( var i=0;i< $("#detailsdata").handsontable("getData").length;i++){
        
          var tlist=$("#detailsdata").handsontable("getData")[i];
          for ( var j=0;j< tlist.length;j++){
        
          var val=$("#detailsdata").handsontable("getData")[i][j];
          if(val == 'TUGHRS'){
              $('#detailsdata').handsontable('setDataAtCell', i, j+1, tughrs.toFixed(2));
              }
          }
      }
     // $('#detailsdata').handsontable('setDataAtCell', 1, 3, tughrs.toFixed(2));
  }

  $("#departureDateTime").on("dp.change", function(e) {

  /*    var date1 = new Date($("#departureDate").val());
      var date2 = new Date($("#berthedDate").val());*/
      
      var depDate = $("#departureDate").val()+":00";
      depDate = depDate.split(' ');
      var datee = depDate[0].split(/\//);
      var timee = depDate[1];
      var newDate = datee[1] + '/' + datee[0] + '/' + datee[2] + ' ' + timee;
      var date1 = new Date(newDate);
      
      var berDate = $("#berthedDate").val()+":00";
      berDate = berDate.split(' ');
      var date = berDate[0].split(/\//);
      var time = berDate[1];
      var newDate1 = date[1] + '/' + date[0] + '/' + date[2] + ' ' + time;
      var date2 = new Date(newDate1);
    
      var diff = date1.getTime() - date2.getTime();
      var days = Math.abs(diff / (1000 * 60 * 60 * 24));

      var diffDays = days * 24;

    //  $("#detailsdata").handsontable("setDataAtCell", 2, 3, diffDays.toFixed(2));
    //  $('#detailsdata').handsontable('setDataAtCell', 6, 1, diffDays.toFixed(2));
    //  $('#detailsdata').handsontable('setDataAtCell', 5, 3, $("#departureDate").val());
      
      for ( var i=0;i< $("#detailsdata").handsontable("getData").length;i++){
        
          var tlist=$("#detailsdata").handsontable("getData")[i];
          for ( var j=0;j< tlist.length;j++){
        
          var val=$("#detailsdata").handsontable("getData")[i][j];
          if(val == 'SAILED ON'){
              $('#detailsdata').handsontable('setDataAtCell', i, j+1, $("#departureDate").val());
              }
          if(val == 'NODAY'){
              $('#detailsdata').handsontable('setDataAtCell', i, j+1, diffDays.toFixed(2));
              }
          if(val == 'NOHRS'){
              $('#detailsdata').handsontable('setDataAtCell', i, j+1, days.toFixed(2));
              $scope.porttariff.nohrs= days.toFixed(2)
              }
          }
      }

  });
  $("#arrivalDateTime").on("dp.change", function(e) {

      for ( var i=0;i< $("#detailsdata").handsontable("getData").length;i++){
           var tlist=$("#detailsdata").handsontable("getData")[i];
          for ( var j=0;j< tlist.length;j++){
           var val=$("#detailsdata").handsontable("getData")[i][j];
          if(val == 'ARRIVAL'){
              $('#detailsdata').handsontable('setDataAtCell', i, j+1, $("#arrivalDate").val());
              }
          }
      }
      
     // $('#detailsdata').handsontable('setDataAtCell', 5, 5, $("#arrivalDate").val());
  });

  $("#berthedDateTime").on("dp.change", function(e) {

    /*  var date1 = new Date($("#departureDate").val());
      var date2 = new Date($("#berthedDate").val());
      */
      
      var depDate = $("#departureDate").val()+":00";
      depDate = depDate.split(' ');
      var datee = depDate[0].split(/\//);
      var timee = depDate[1];
      var newDate = datee[1] + '/' + datee[0] + '/' + datee[2] + ' ' + timee;
      var date1 = new Date(newDate);
      
      var berDate = $("#berthedDate").val()+":00";
      berDate = berDate.split(' ');
      var date = berDate[0].split(/\//);
      var time = berDate[1];
      var newDate1 = date[1] + '/' + date[0] + '/' + date[2] + ' ' + time;
      var date2 = new Date(newDate1);
    
      var diff = date1.getTime() - date2.getTime();
      var days = Math.abs(diff / (1000 * 60 * 60 * 24));

      var diffDays = days * 24;
      
      var diff = date1.getTime() - date2.getTime();
      var days = Math.abs(diff / (1000 * 60 * 60 * 24));

      var diffDays = days * 24;

      $("#detailsdata").handsontable("setDataAtCell", 2, 3, diffDays.toFixed(2));
      $('#detailsdata').handsontable('setDataAtCell', 6, 1, diffDays.toFixed(2));
     // $('#detailsdata').handsontable('setDataAtCell', 5, 1, $("#berthedDate").val());
      
      
      for ( var i=0;i< $("#detailsdata").handsontable("getData").length;i++){
           var tlist=$("#detailsdata").handsontable("getData")[i];
          for ( var j=0;j< tlist.length;j++){
           var val=$("#detailsdata").handsontable("getData")[i][j];
          if(val == 'BERTHED ON'){
              $('#detailsdata').handsontable('setDataAtCell', i, j+1, $("#berthedDate").val());
              }
          if(val == 'NODAY'){
              $('#detailsdata').handsontable('setDataAtCell', i, j+1, diffDays.toFixed(2));
              }
          if(val == 'NOHRS'){
              $('#detailsdata').handsontable('setDataAtCell', i, j+1, days.toFixed(2));
              $scope.porttariff.nohrs= days.toFixed(2)
              }
          }
      }
  });

 
  function firstRowRenderer(instance, td, row, col, prop, value, cellProperties) {
      Handsontable.renderers.TextRenderer.apply(this, arguments);
      td.style.fontWeight = 'bold';
      td.style.color = '#ffffff';
      td.style.background = '#5F9EA0';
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

});

