'use strict';
app.controller('scheduleVoyageCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog,
        $modal, utilsService, $state, $filter,$controller) {
    $scope.pageCounters = [ 3, 5, 10, 20, 30, 40, 100 ];
    $scope.itemsByPage = 150;
    $scope.vesselList = [];
    $scope.vesselCode = '';
    $scope.polIsoList = [];
    $scope.speed = '';
    $scope.startportList = [];
    $scope.endPortList = [];
    $scope.portList=[];
    $scope.distanceList = [];
    $scope.hourList = [];
    $scope.minuteList = [];
    $scope.serviceList = [];
    $scope.handsonData = [];
    $scope.saveFlag=false;
    $scope.vesselHeader = {
        vesselName : '',
        vesselCode : '',
        serviceCode : '',
        remarks : ''
    };
    $scope.vesselObj = new Object();
    $scope.serviceObj = new Object();
    $scope.mergeCells = [];
    $scope.voyageMergeCells = [];
    $scope.vesselMergeCells = [];
    $scope.addRowIndex = [];
    $scope.addNewRowIndex = '';
    $scope.actualVoyageLength = 0;
    $scope.employeeList = [];
    $scope.terminalList = [];
    $scope.userCompany='';
    var handsonCol = [];
    var isRender = true;
    $scope.approveFlag=false;
    var isExported = false;
    var renderIndex = 0;
    $scope.actionFlag='';
    var checkboxIndex=1;
    $scope.legList = ['WB','EB', 'NB','SB'];
    
    
    var hiddenColumnRenderer = function(instance, td, row, col, prop, value, cellProperties) {
          if (col == 22) {
              console.log(col)
              $(td).css({'border-right': 'green'});
           // td.hidden = true;
          } 
        }

    var delete_row_renderer = function(instance, td, row, col, prop, value, cellProperties) {
        var div;
        var div1;
        $(td).children('.del_voyage').remove();
        div = document.createElement('div');
        div.className = 'del_voyage fa fa-trash-o text-danger-dker text';
        div.title = 'click to delete port';
        td.appendChild(div);

        $(td).children('.add_voyage').remove();
        div1 = document.createElement('div');
        div1.className = 'add_voyage fa fa-plus';
        div1.style.visibility = "hidden";
        div1.title = 'click to add port';
        td.appendChild(div1);
        $(div1).on('click', function() {
            
        	var targetPort = instance.getDataAtCell(row, 11); 
            
            if (targetPort != null && targetPort != '') {
                instance.alter('insert_row', row + 1);
                
                instance.setDataAtCell(row + 1, 3, targetPort); 

                var mappedPol = $scope.terminalToPolMap[targetPort];
                if (mappedPol) {
                    instance.setDataAtCell(row + 1, 2, mappedPol); 
                }
                
//                var vslCode = instance.getDataAtCell(row, 0); 
//                instance.setDataAtCell(row + 1, 0, vslCode);
                instance.setDataAtCell(row + 1, 13,14);
                instance.setDataAtCell(row + 1, 5, 2);
                instance.setDataAtCell(row + 1, 6, 0);
                instance.setDataAtCell(row + 1, 8, 2);
                instance.setDataAtCell(row + 1, 9, 0);
                instance.setDataAtCell(row + 1, 20, 'Pending');
                $scope.addRowSpan(row, this);
                $scope.renderMergeCell();
            } else {
                logger.logError('please select end port')
            }

        });
        if (isRender) {
            vesselsumRowSpan(instance, row);
            voyagesumRowSpan(instance, row)
        }

        $(div).on('click', function() {
            ngDialog.openConfirm().then(function() {

                var myURL = 'voyage/scheduleVoyage/delete';
                var vsl_voyage_dt_bean = instance.getSourceDataAtRow(row);
                if (vsl_voyage_dt_bean.vesselVoyageScheduleDtlId != '' && vsl_voyage_dt_bean.vesselVoyageScheduleDtlId != null && vsl_voyage_dt_bean.vesselVoyageScheduleId != '' && vsl_voyage_dt_bean.vesselVoyageScheduleId != null) {
                    $http({
                        method : 'post',
                        url : myURL,
                        data : vsl_voyage_dt_bean,
                    }).success(function(data) {
                        if (data == true) {
                            logger.logSuccess("Voyage Deleted Successfully");
                        } else {
                            logger.logError("Error in Delete Voyage!");
                        }
                    }).error(function(data) {
                        logger.logSuccess("Error in Delete Voyagee!");
                    });
                }
                var index = $('.del_voyage:eq(' + row + ')').closest('tr').find('td[rowspan]:last').closest('tr').index()
                if (index == -1) {
                    index = $('.del_voyage:eq(' + row + ')').closest('tr').prevAll().find('td[rowspan]:last').last().closest('tr').index();
                }
                instance.alter('remove_row', row);
                $('.plan_voyage').each(function(){
                    var i = $(this).index();
                    if($scope.handsonData[i].flag!='planVoyage'){
                        $('#scheduleVoyage').find('table tbody tr:eq('+i+')').removeClass('plan_voyage');
                    }
                });
/*                for (var i = 0; i < $scope.handsonData.length; i++) {
                    if($scope.handsonData[i].flag!='planVoyage'){
                        $('#scheduleVoyage').find('table tbody tr:eq('+i+')').removeClass('plan_voyage');
                    }
                }
*/                $scope.deleteRowSpan(row, this, vsl_voyage_dt_bean, index);
                isRender = false;
                $scope.renderMergeCell();
            }, function(reason) {
                console.log('Modal promise rejected. Reason: ', reason);
            });

        });

        return td;
    }
    // $scope.hourExp=/^([01]?[0-9]|2[0-3])$/;
    $scope.hourExp = /^[0-9]{1,10}$/;
    // $scope.minExp=/^[0-9]{1,10}$/;
    $scope.minExp = /^([0-5][0-9])$/;
    $scope.speedExp =/^[0-9]+(\.([0-9]{1,2})?)?$/;
    handsonCol = [

    {
        data : 'vesselCode',
        readOnly : true,
        renderer : customRenderer
    }, {
        data : 'voyageId',
        type : 'text'
    },

    { data: 'pol',
    	type: 'text',
    	readOnly: true
        },
    {
        data : 'startPort',
        type : 'autocomplete',
        source : $scope.startportList,
        strict: true
    }, {
        data : 'eta',
        type : 'date'
    }, {
        data : 'berthingHour',
        type : 'text',
        validator : $scope.hourExp,
        allowInvalid : false
    }, {
        data : 'berthingMin',
        type : 'text',
        validator : $scope.minExp,
        allowInvalid : false
    }, {
        data : 'etb',
        type : 'text',
        readOnly : true
    }, {
        data : 'portHour',
        type : 'text',
        validator : $scope.hourExp,
        allowInvalid : false
    }, {
        data : 'portMin',
        type : 'text',
        validator : $scope.minExp,
        allowInvalid : false
    }, {
        data : 'ets',
        type : 'text',
        readOnly : true
    }, {
        data : 'endPort',
        type : 'autocomplete',
        source : $scope.startportList,
    }, {
        data : 'distance',
        readOnly : true
    }, {
        data : 'speed',
        validator : $scope.speedExp,
        allowInvalid : false
    }, {
        data : 'steamingHour',
        readOnly : true
    }, {
        data : 'steamingMin',
        readOnly : true
    }
    , {
        data : 'outValue',
        type : 'text',
        validator : $scope.hourExp,
        allowInvalid : false
    }
    ,
   
    {
        data : 'leg',
        type : 'autocomplete',
        source : $scope.legList,
        readOnly : true,
    }
    , 
    {
        data : 'rotationNo'
    }, {
        data : 'remark'
    }, {
        data : 'voyageStatus',
        readOnly : true
    },
    
    {
        data : 'hidePort',
        type : 'checkbox',
    },
    
 
    {
        data : 'sendmail',
        type : 'checkbox',
    },
   
    {
        data : 'button',
        renderer : delete_row_renderer,
        readOnly : true
    },
    {
        data : 'tempEtaCalc', // Unique property for temporary calculation
        readOnly : true
    }


    ];

    $scope.getDropdownvalue = function() {

        $http.get('voyage/scheduleVoyage/getVesselList?formCode='+$('#form_code_id').val()).success(function(datas) {
            $scope.vesselList = datas.vesselList;
            $scope.userCompany=datas.userCompany;
            /*
             * angular.forEach(datas.vesselList,function(value,key){
             * $scope.vesselList.push(value); });
             */
            angular.forEach(datas.hourList, function(value) {

                $scope.hourList.push(value);
            });
            angular.forEach(datas.minuteList, function(value) {
                $scope.minuteList.push(value);
            });

            // Change 2
            var json = {
                vesselCode : $scope.vesselCode,
                voyageId : '',
                pol : $scope.pol,
                startPort : '',
                eta : '',
                berthingHour : 2,
                berthingMin : 0,
                etb : '',
                portHour : 2,
                portMin : 0,
                ets : '',
                endPort : '',
                distance : '',
                speed : 14,
                steamingHour : '',
                steamingMin : '',
                flag : 'S',
                vesselScheduleId : 0,
                outValue:'',
                rotationNo : '',
                remark : '',
                voyageStatus : '',
                voyageIdentity : '',
                voyageFlag:'',
                hidePort:false,
                sendmail:false

            };
            // $scope.handsonData.push(json);
            handson();
            if($location.search().vesselCode != undefined){
                $scope.vesselHeader.vesselCode=$location.search().vesselCode;
            }
            
            if($location.search().flag !=undefined)
                $scope.actionFlag=$location.search().flag;
            if($location.search().vesselName != undefined)
                $scope.vesselHeader.vesselName=$location.search().vesselName;
        }).error(function(data) {
        });

    };
    $scope.getDropdownvalue();
    
    $scope.isChangeMode = false;
    function handson() {
        var container = document.getElementById('scheduleVoyage'), save = $('save'), voyageHandson;
        voyageHandson = new Handsontable(container, {
            data : $scope.handsonData,
            minSpareRows : 0,
            fixedColumnsLeft : 0,
            manualColumnFreeze : true,
            stretchH : 'all',
            columns : handsonCol,
            contextMenu : false,
            nativeScrollbars : true,
            formulas : true,
            autoWrapRow : true,
            colWidths : [ 40, 50, 60,60,60, 40, 40, 60, 30, 30, 60, 50, 50, 50, 30, 30, 40,40,70, 60, 60,25,30,0 ],
            onSelection : function(r, c, r2, c2) {

            },
            afterInit : function() {
                $scope.buildHandsonHeader();

            },
            afterRender : function() {
                /*
                 * var row=$scope.addNewRowIndex; if(row%2 == 0){
                 * $('.add_voyage:eq('+(row-1)+')').closest('tr').find('td[rowspan]:first').css('background','rgb(68,
                 * 234, 45)')
                 * $('.add_voyage:eq('+(row-1)+')').closest('tr').find('td[rowspan]:last').css('background','rgb(68,
                 * 234, 45)') } else{
                 * $('.add_voyage:eq('+(row-1)+')').closest('tr').find('td[rowspan]:first').css('background','rgb(229,
                 * 247, 7)')
                 * $('.add_voyage:eq('+(row-1)+')').closest('tr').find('td[rowspan]:last').css('background','rgb(229,
                 * 247, 7)') }
                 */
                var addFlag = true;
                angular.forEach($scope.addRowIndex, function(value, key) {
                    if (!$('#scheduleVoyage').find('table tbody tr:eq(' + value + ')').hasClass('actual_voyage'))
                        $('#scheduleVoyage').find('table tbody tr:eq(' + value + ')').find('.add_voyage').css('visibility', '');
                    if (value == 0) {
                        $('.del_voyage:eq(' + value + ')').closest('tr').find('td[rowspan]:first').css('background', '')
                        $('.del_voyage:eq(' + value + ')').closest('tr').find('td[rowspan]:last').css('background', '')
                    } else {
                        if (addFlag) {
                            $('.del_voyage:eq(' + value + ')').closest('tr').prevAll().find('td[rowspan]:first').last().css('background', '');
                            $('.del_voyage:eq(' + value + ')').closest('tr').prevAll().find('td[rowspan]:last').last().css('background', '');
                            addFlag = false;
                        } else {
                            $('.del_voyage:eq(' + value + ')').closest('tr').prevAll().find('td[rowspan]:first').last().css('background', '');
                            $('.del_voyage:eq(' + value + ')').closest('tr').prevAll().find('td[rowspan]:last').last().css('background', '');
                            addFlag = true;
                        }
                    }
                });
                $('#scheduleVoyage').find('table tbody tr').each(function() {
                    if ($(this).hasClass('actual_voyage')) {
                        $(this).find('.del_voyage').css('visibility', 'hidden');
                    }
                    if ($(this).hasClass('plan_voyage')) {
                        $(this).find('.add_voyage').css('visibility', 'visible');
                    }
                })
                if($location.search().flag == 'V'){
                    $('.del_voyage,.add_voyage').css('visibility','hidden');
                    $('td[rowspan]').css('background','white');
                } 
                
            },

            afterChange : function(change, source) {
              //  $scope.buildHandsonHeader();
                $scope.eta = '';
                $scope.pol = '';
                $scope.berthingTime = '';
                $scope.berthingHour = '';
                $scope.berthingMin = '';
                $scope.fromPort = '';
                $scope.toPort = '';
                if (source === 'loadData') {
                    return;
                } else {
//                    console.time("initial");
                    var selectedColumn = change[0];
                    var selectedRowNum = selectedColumn[0];
                    var colIndex = selectedRowNum + 1;
                    if (selectedColumn[1] == 'eta' ) {
//                        console.time("eta");
//                        console.time("etaFlag");
                    	
//                    	var currentEta = selectedColumn[3];   // new value
//                    	var oldEta     = selectedColumn[2];   // old value
//                    	var prevRow    = selectedRowNum - 1;
//
//                    	if (prevRow >= 0) {
//                    	    var prevEta = voyageHandson.getDataAtRowProp(prevRow, 'eta');
//
//                    	    if (prevEta && currentEta) {
//                    	        var currDate = new Date(currentEta);
//                    	        var prevDate = new Date(prevEta);
//
//                    	        if (currDate < prevDate) {
//                                    logger.logError("Please Enter Greater ETA Date then Previous ETA Date");
//
//                    	            // rollback
//                    	            voyageHandson.setDataAtRowProp(selectedRowNum,'eta',oldEta,'loadData');
//                    	            return;
//                    	        }
//                    	    }
//                    	}

                    	
                        var flag = voyageHandson.getDataAtRowProp(selectedRowNum, 'flag');
//                        console.timeEnd("etaFlag");
                        if(flag!='actualVoyage' && $scope.isChangeMode == true){
                            $('.LoadingIndicator').show();
//                            console.time("etb");
                            var etb = voyageHandson.getDataAtRowProp(selectedRowNum, 'etb');
//                            console.timeEnd("etb");
//                            console.time("etbfrmla");
                          etbFormula(voyageHandson, selectedRowNum, colIndex);
//                          console.timeEnd("etbfrmla");
                            /*if(etb == null || etb == ''){
                                etbFormula(voyageHandson, selectedRowNum, colIndex);
                            }else{
                            etaFormula(voyageHandson, selectedRowNum, colIndex);
                            }*/
                        }
//                        console.timeEnd("eta");
                    }else if (selectedColumn[1] == 'berthingHour' || selectedColumn[1] == 'berthingMin' ||
                            selectedColumn[1] == 'portHour' || selectedColumn[1] == 'portMin' || selectedColumn[1] == 'outValue'
                              ||  selectedColumn[1] == 'zoneValue') {
//                        console.time("brtport");
                        var ets = voyageHandson.getDataAtRowProp(selectedRowNum, 'ets');
                        if(flag!='actualVoyage' && $scope.isChangeMode == true){
                            if(selectedColumn[1] == 'berthingHour' || selectedColumn[1] == 'berthingMin' ||
                                    selectedColumn[1] == 'portHour' || selectedColumn[1] == 'portMin'){
                                       etbFormula(voyageHandson, selectedRowNum, colIndex);
                                   }else{
                                       if(ets != null && ets != ''&& selectedColumn[2] != selectedColumn[3])
                                           etaFormula(voyageHandson, selectedRowNum, colIndex)
                                   }
                        }
//                        console.timeEnd("brtport");
                    }
                    
                    else if (selectedColumn[1] == 'startPort') {
                        var row = selectedRowNum;
                        var terminalSelected = selectedColumn[3]; // The value the user just picked

                        if (terminalSelected) {
                            // Look up the ISO Code (POL) from our Map created in the success block
                            var mappedPol = $scope.terminalToPolMap[terminalSelected];
                            
                            if (mappedPol) {
                                // This line automatically fills the POL cell in the same row
                                // 'auto_fill' is a flag to let the code know this wasn't a manual change
                                this.setDataAtRowProp(row, 'pol', mappedPol, 'auto_fill');
                            }
                        } else {
                            // If they delete the Start Port, clear the POL too
                            this.setDataAtRowProp(row, 'pol', '', 'auto_fill');
                        }

                        // Keep your existing distance logic below
                        if(selectedColumn[2] != selectedColumn[3]){
                            distanceCalculation(this, row, colIndex, 'startPort');
                        }
                    }
                     else if (selectedColumn[1] == 'endPort' || selectedColumn[1] == 'startPort') {
//                         console.time("stendport");
                        var validPort=$filter('filter')($scope.startportList,selectedColumn[3],true);
                        if(validPort ==0 && selectedColumn[3] != ''){
                            logger.logError('Please select valid port');
                            voyageHandson.setDataAtRowProp(selectedRowNum,selectedColumn[1],selectedColumn[2],'loadData');
                        }else{
                        if(selectedColumn[2] != selectedColumn[3]){
                            distanceCalculation(voyageHandson, selectedRowNum, colIndex,selectedColumn[1]);
                        }
                        }
//                        console.timeEnd("stendport");
                    } else if (selectedColumn[1] == 'speed') {
//                        console.time("speed");
                        if(selectedColumn[2] != selectedColumn[3]){
                            steamingFormula(voyageHandson, selectedRowNum, colIndex);
                            var ets = voyageHandson.getDataAtRowProp(selectedRowNum, 'ets');
                            if(ets != null && ets != '')
                               etaFormula(voyageHandson, selectedRowNum, colIndex)
                        }
//                        console.timeEnd("speed");
                    } else if (selectedColumn[1] == 'rotationNo') {
                        //setRotationNo(voyageHandson, selectedRowNum, colIndex);
                    }
                    
                    if(colIndex == voyageHandson.getData().length && selectedColumn[1]=='eta'){
                        if($scope.vesselHeader.serviceCode == 'CCG SERVICE'){
                            $scope.isChangeMode = false;
                        }
                    }
//                    console.log(colIndex+'-'+voyageHandson.getData().length+'-'+selectedColumn[1]);
//                    console.timeEnd("initial");
                }
            }

        });

        $scope.renderMergeCell = function() {
            $scope.mergeCells = [];
            $scope.mergeCells = $scope.mergeCells.concat($scope.vesselMergeCells);
            $scope.mergeCells = $scope.mergeCells.concat($scope.voyageMergeCells);
            isRender = false;
            voyageHandson.mergeCells = new Handsontable.MergeCells($scope.mergeCells);
            $scope.addRowIndex = [];
            angular.forEach($scope.vesselMergeCells, function(value) {
                var addRowIndex = value.row + value.rowspan - 1;
                $scope.addRowIndex.push(addRowIndex);
            });
            voyageHandson.render();
        }
        $scope.renderMergeCell();

        function setRotationNo(voyageHandson, selectedRowNum, colIndex) {
            var rotationNo = voyageHandson.getDataAtRowProp(selectedRowNum, 'rotationNo');
            var fromPort = voyageHandson.getDataAtRowProp(selectedRowNum, 'startPort');
            var gtdata = voyageHandson.getData();
            if (fromPort == 'JAL') {
                angular.forEach($scope.terminalList, function(value, key) {
                    for (var index = 0; index < gtdata.length; index++) {
                        var currentvoyageId = gtdata[selectedRowNum].voyageId;
                        var terminalPort = voyageHandson.getDataAtRowProp(index, 'startPort');
                        if (value.terminalCode == terminalPort && gtdata[index].voyageId == currentvoyageId) {
                            voyageHandson.setDataAtCell(index, 15, rotationNo, 'loadData');
                        }
                    }
                });
            }
        }

        function etbFormula(voyageHandson, selectedRowNum, colIndex) {
            var eta = voyageHandson.getDataAtRowProp(selectedRowNum, 'eta');
           // var berthingHour = voyageHandson.getDataAtRowProp(selectedRowNum, 'berthingHour');
           // var berthingMin = voyageHandson.getDataAtRowProp(selectedRowNum, 'berthingMin');
            if (eta != '' && eta != null) {
//                console.time("etacalc");
                voyageHandson.setDataAtCell(selectedRowNum, 7, '=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(E' + colIndex + ',"MINUTES",G' + colIndex + '),"HOURS",F' + colIndex + '))','loadData');
                /* distanceCalculation(voyageHandson, selectedRowNum, colIndex); */
                etsFormula(voyageHandson, selectedRowNum, colIndex);
  //              console.timeEnd("etacalc");
            }
        }
        function etsFormula(voyageHandson, selectedRowNum, colIndex) {
            var etb = voyageHandson.getDataAtRowProp(selectedRowNum, 'etb');
            //var portStayHour = voyageHandson.getDataAtRowProp(selectedRowNum, 'portHour');
            //var portStaYMin = voyageHandson.getDataAtRowProp(selectedRowNum, 'portMin');
            if (etb != '' && etb != null) {
    //            console.time("etsfrml");
                voyageHandson.setDataAtCell(selectedRowNum, 10, '=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(H' + colIndex + ',"MINUTES",J' + colIndex + '),"HOURS",I' + colIndex + '))','loadData');
      //          console.timeEnd("etsfrml");
                etaFormula(voyageHandson, selectedRowNum, colIndex);
            }
        }
        function etaFormula(voyageHandson, selectedRowNum, colIndex) {
            var nextRowSpanIndex = $('.add_voyage:eq(' + selectedRowNum + ')').closest('tr').next().index();
            if (nextRowSpanIndex != -1) {
        //        console.time("etafrml");
                    var nextRowIndex = selectedRowNum + 1;
                    var index = $('.add_voyage:eq(' + selectedRowNum + ')').closest('tr').nextAll().find('td[rowspan]:first').first().closest('tr').index();
                    var exsitingValue = voyageHandson.getCell(nextRowIndex, 1).innerHTML;
                    /*if($scope.userCompany =='C0003'){
                        voyageHandson.setDataAtCell(nextRowIndex, 23, '=TIMEROUND(FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(MOMENTADD(MOMENTADD(J' + colIndex + ',"MINUTES",O' + colIndex + '),"HOURS",N' + colIndex + '),"HOURS",P' + colIndex + '),"HOURS",Q'+colIndex+')))','loadData')
                    }else{
                        voyageHandson.setDataAtCell(nextRowIndex, 23, '=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(MOMENTADD(MOMENTADD(J' + colIndex + ',"MINUTES",O' + colIndex + '),"HOURS",N' + colIndex + '),"HOURS",P' + colIndex + '),"HOURS",Q'+colIndex+'))','loadData')
                    }*/
//                    voyageHandson.setDataAtCell(nextRowIndex, 23, '=TIMEROUND(FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(MOMENTADD(MOMENTADD(J' + colIndex + ',"MINUTES",O' + colIndex + '),"HOURS",N' + colIndex + '),"HOURS",P' + colIndex + '),"HOURS",Q'+colIndex+')))','loadData');

//                    voyageHandson.setDataAtCell(nextRowIndex, 24, '=TIMEROUND(FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(MOMENTADD(MOMENTADD(K' + colIndex + ',"MINUTES",P' + colIndex + '),"HOURS",O' + colIndex + '),"HOURS",Q' + colIndex + '),"HOURS",R'+colIndex+')))','loadData');
                    voyageHandson.setDataAtCell(nextRowIndex, 24, '=TIMEROUND(FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(MOMENTADD(K' + colIndex + ',"MINUTES",P' + colIndex + '),"HOURS",O' + colIndex + '),"HOURS",Q' + colIndex + ')))','loadData');

                    var nextEta = voyageHandson.getCell(nextRowIndex, 24).innerHTML;
                    voyageHandson.setDataAtCell(nextRowIndex, 24, '','loadData');
                    voyageHandson.setDataAtCell(nextRowIndex, 4, nextEta);
          //          console.timeEnd("etafrml");
                }else{
                    $('.LoadingIndicator').hide();
                    /*if($scope.saveFlag)
                        $scope.saveVoyage();*/
                }
        }
        function distanceCalculation(voyageHandson, selectedRowNum, colIndex,columnName) {
            $scope.fromPort = voyageHandson.getDataAtRowProp(selectedRowNum, "startPort");
            $scope.toPort = voyageHandson.getDataAtRowProp(selectedRowNum, "endPort");
            var gtdata = voyageHandson.getData();
            var len = parseInt(gtdata.length);
            // $http.get("voyage/scheduleVoyage/getDistance").success(function(data){
            if ($scope.fromPort == $scope.toPort) {
                logger.logError("Consequtive ports are same, Please verify");
                // voyageHandson.setDataAtCell(selectedRowNum, 10, '',
                // 'loadData');
            } else if (len > selectedRowNum + 1 && columnName == 'endPort') {
                voyageHandson.setDataAtCell(selectedRowNum + 1, 3, $scope.toPort);
            }
            if ($scope.fromPort != null && $scope.fromPort != '' && $scope.toPort != null && $scope.toPort != '') {
                var portUrl = "voyage/scheduleVoyage/getDistance";
                $http({
                    method : 'post',
                    url : portUrl,
                    params : {
                        fromPort : $scope.fromPort,
                        toPort : $scope.toPort,
                        serviceCode:$scope.vesselHeader.serviceCode
                    }
                }).success(function(data) {
                    if (data.distance == '' || data.distance == null) {
                        voyageHandson.setDataAtCell(selectedRowNum, 14, 0,'loadData');
                        voyageHandson.setDataAtCell(selectedRowNum, 15, 0,'loadData');
                        voyageHandson.setDataAtCell(selectedRowNum, 12, 0,'loadData');
                       // etsFormula(voyageHandson, selectedRowNum, colIndex);
                    } else {
                        voyageHandson.setDataAtCell(selectedRowNum, 16, data.outValue,'loadData');
                       // voyageHandson.setDataAtCell(selectedRowNum, 17, data.zoneValue,'loadData');
                        voyageHandson.setDataAtCell(selectedRowNum, 17, data.leg,'loadData');
                        voyageHandson.setDataAtCell(selectedRowNum, 12, data.distance,'loadData');
                    }
                    steamingFormula(voyageHandson, selectedRowNum, colIndex);
                })
            }
        }
        function steamingFormula(voyageHandson, selectedRowNum, colIndex) {
            if (voyageHandson.getDataAtRowProp(selectedRowNum, 'distance') != '' && voyageHandson.getDataAtRowProp(selectedRowNum, 'speed') != '' && voyageHandson.getDataAtRowProp(selectedRowNum, 'distance') != 0 && voyageHandson.getDataAtRowProp(selectedRowNum, 'speed') != '0' && voyageHandson.getDataAtRowProp(selectedRowNum, 'speed') != '0.0' && voyageHandson.getDataAtRowProp(selectedRowNum, 'speed') != '0.00') {
                voyageHandson.setDataAtCell(selectedRowNum, 14, '=STEAMHOUR(M' + colIndex + ',N' + colIndex + ')');
                voyageHandson.setDataAtCell(selectedRowNum, 15, '=STEAMMIN(M' + colIndex + ',N' + colIndex + ')');
            } else {
                voyageHandson.setDataAtCell(selectedRowNum, 14, '=QUOTIENT(0,1)');
                voyageHandson.setDataAtCell(selectedRowNum, 15, '=MOD(0,1)');
            }
            var ets = voyageHandson.getDataAtRowProp(selectedRowNum, 'ets');
            if(ets != null && ets != '')
               etaFormula(voyageHandson, selectedRowNum, colIndex)
        }
        $http.post('app/dashboard/getUserObj').success(function(datas) {                    
            
            if(datas.companyCode=='C0001'){
                $scope.rajdata={
                        checked:true,
                        emailId:"appsupport@marsaocean.com",
                        empId:null,
                        empName:null,
                        port:null,
                        serviceCode:null,
                        vesselScheduleId:560
                        
                }
                $scope.rajdataList.push($scope.rajdata);
                
                $scope.rajdata={
                        checked:true,
                        emailId:datas.email,
                        empId:null,
                        empName:null,
                        port:null,
                        serviceCode:null,
                        vesselScheduleId:560
                        
                }
                $scope.rajdataList.push($scope.rajdata);
            }
        }).error(function(datas) {
        });
        
        $scope.$watch('vesselObj', function (obj) {
            if (!obj) return;

            if (obj.text) {
                $scope.vesselHeader.vesselName = obj.text;
            }
        });

        $scope.$watch('vesselHeader.vesselCode', function(newValue, oldValue) {
            if (newValue != '') {
            	 var selected = $scope.vesselList.find(function (item) {
            	        return item.id === newValue || item.code === newValue;
            	    });

            	    if (selected) {
            	        $scope.vesselHeader.vesselName = selected.text;  
            	    }
                
                $scope.vesselHeader.serviceCode='';
                var portUrl = "voyage/scheduleVoyage/getSector";
                $http({
                    method : 'post',
                    url : portUrl,
                    params : {
                        vessel_code : newValue
                    }
                }).success(function(data) { 
                    
                    $scope.serviceList = data[0];
                    $scope.voyageLength = data[1];
                    $scope.vesselCode = '';
                    $scope.vesselCode = newValue + " -";
                    $scope.speed = 14;
                    $scope.handsonData.splice(0, $scope.handsonData.length);
                    voyageHandson.updateSettings({
                        columns : handsonCol
                    });
                    var gtdata = voyageHandson.getData();
                    for (var index = 0; index < gtdata.length; index++) {
                        voyageHandson.setDataAtCell(index, 0, $scope.vesselCode);
                        voyageHandson.setDataAtCell(index, 13, $scope.speed);
                    }
                    if($location.search().serviceCode != undefined ){
                        $scope.vesselHeader.serviceCode=$location.search().serviceCode;
                    }
                })
            }
        });
        $scope.renderVslScheData = function(actionFlag){
            if($scope.vesselHeader.serviceCode == 'CCG SERVICE'){
                $scope.isChangeMode = false;
            }else{
                $scope.isChangeMode = true;
            }
            
           
            $scope.speed=14;
            var portUrl = "voyage/scheduleVoyage/getPort";
            $http({
                method : 'post',
                url : portUrl,
                params : {
                    service_code : $scope.vesselHeader.serviceCode,
                    vessel_code :$scope.vesselHeader.vesselCode.replace('-', ''),
                    speed : $scope.speed,
                    flag:actionFlag
                }
            }).success(function(data) {
                
                isRender = true;
                isExported = false;
                $scope.handsonData.splice(0, $scope.handsonData.length);
                console.log(data.actualVoyageScheduleDtlList)
                console.log(data.voyageScheduleDtlList)
                angular.forEach(data.actualVoyageScheduleDtlList, function(value, key) {
                    $scope.handsonData.push(value);
                });
                angular.forEach(data.voyageScheduleDtlList, function(value, key) {
                    $scope.handsonData.push(value);
                });
                angular.forEach(data.agentList, function(value, key) {
                    $scope.employeeList.push(value);
                })
                angular.forEach(data.terminalList, function(value, key) {
                    $scope.terminalList.push(value);
                })
                $scope.startportList.splice(0, $scope.startportList.length);
                $scope.polIsoList.splice(0, $scope.polIsoList.length);
                $scope.endPortList.splice(0, $scope.endPortList.length);
                $scope.distanceList.splice(0, $scope.distanceList.length);
                $scope.portList.splice(0,  $scope.portList.length);
                $scope.portList=angular.copy(data.portList);
                $scope.planPortList = angular.copy(data.planPortList);
                console.log(data.portList)
                angular.forEach(data.portList, function(value, key) {
                    // voyageHandson.setDataAtCell(key,2,value.port);
                    $scope.startportList.push(value.startPort);
                    //$scope.polIsoList.push(value.pol);
                    $scope.endPortList.push(value.endPort);
                    $scope.distanceList.push(value.distance);
                })
                
               $scope.terminalToPolMap = {};
    var uniqueStartPorts = new Set();
    angular.forEach(data.portList, function(value) {
        if (value.startPort) {
            uniqueStartPorts.add(value.startPort);
            if (value.pol) {
                $scope.terminalToPolMap[value.startPort] = value.pol;
            }
        }
    });


    angular.forEach($scope.handsonData, function(row) {
        if ((!row.pol || row.pol === '') && row.startPort) {
            var foundPol = $scope.terminalToPolMap[row.startPort];
            if (foundPol) {
                row.pol = foundPol;
            }
        }
    });

   
    $scope.startportList = Array.from(uniqueStartPorts);
    $scope.portList = angular.copy(data.portList);
				
				voyageHandson.updateSettings({
				    columns: handsonCol
				});
				
				
				for (var i = 0; i < $scope.handsonData.length; i++) {
		            var colIndex = i + 1; // Formula indices are 1-based
		            var rowData = $scope.handsonData[i];

		            // Only apply to rows that aren't finalized (Actual Voyages)
		            if (rowData.flag !== 'actualVoyage') {
		                // Overwrite the static DB value with the dynamic formula
		                // M = Distance, N = Speed
		                voyageHandson.setDataAtCell(i, 14, '=STEAMHOUR(M' + colIndex + ',N' + colIndex + ')', 'loadData');
		                voyageHandson.setDataAtCell(i, 15, '=STEAMMIN(M' + colIndex + ',N' + colIndex + ')', 'loadData');
		            }
		        }

                /*$('#scheduleVoyage').find('table tbody tr').each(function() {
                    if ($(this).hasClass('actual_voyage')) {
                        $(this).removeClass('actual_voyage')
                    }
                })
*/                    if (data.voyageScheduleDtlList == undefined || data.voyageScheduleDtlList.length == 0) {
                    $scope.handsonData.splice(0, $scope.handsonData.length);
                    voyageHandson.updateSettings({
                        columns : handsonCol
                    });
                    $('#add_row,#excel_export').hide();
                    $('#send_mail').hide();
                } else {
                    voyageHandson.updateSettings({
                        data : $scope.handsonData
                    });
                    var len = 0;
                    for (var index = 0; index < $scope.handsonData.length; index++) {
                        vesselsumRowSpan(voyageHandson, index);
                        voyagesumRowSpan(voyageHandson, index);
                        if($scope.handsonData[index].flag=='actualVoyage'){
                            $('#scheduleVoyage').find('table tbody tr:eq('+index+')').addClass('actual_voyage');
                            len = len+1;
                        }
                        if($scope.handsonData[index].flag=='planVoyage'){
                            $('#scheduleVoyage').find('table tbody tr:eq('+index+')').addClass('plan_voyage');
                        }
                        $scope.actualVoyageLength = len;
                        if ($scope.handsonData[index].voyageStatus == null || $scope.handsonData[index].voyageStatus == '' || $scope.handsonData[index].voyageStatus == 'Pending') {
                            $('#send_mail').hide();
                        } else {
                            $('#send_mail').show();
                        }
                        if ($scope.handsonData[index].voyageStatus == 'Pending') {
                            $('.approve-btn').show();
                        }
                        $scope.renderMergeCell();
                    }
                    
                    //For disable voyage which is Approved
                  /*  
                    voyageHandson.updateSettings({
                        cells : function(row, col, prop) {
                            var cellProperties = {};
                            var voyageStatus=voyageHandson.getDataAtRowProp(row, 'voyageStatus');
                            var actualFlag=voyageHandson.getDataAtRowProp(row, 'flag');
                            if(actualFlag == 'actualVoyage'){
                                cellProperties.readOnly = true;
                                $('.del_voyage:eq(' + row + ')').closest('tr').find('td').css('color', 'blue');
                                $('.del_voyage:eq(' + row + ')').closest('tr').addClass('actual_voyage');
                            }
                            else if ((voyageStatus == 'Approved' || voyageStatus == 'Published') && col ==1) {
                                cellProperties.readOnly = true;
                            }
                            return cellProperties;
                        }
                    }) */
                    $('#add_row,#excel_export').show();
                    
                    if($location.search().flag =='V'){
                        voyageHandson.updateSettings({
                            cells : function(row, col, prop) {
                                var cellProperties = {};
                                    cellProperties.readOnly = true;
                                return cellProperties;
                            }
                        })
                        $('#add_row,#save').hide();
                        }
                }

                $scope.clearSelectivity();
            })
        }
        

        
        $scope.MAIL = function () {
            $http.post("voyage/scheduleVoyage/schedulemail", {})
                .then(function (response) {
                    console.log("Mail triggered", response.data);
                })
                .catch(function (error) {
                    console.error("Mail failed", error);
                });
        };
        
        
        $scope.rajdataList=[];
        $scope.planPortList = [];
        $scope.$watch('vesselHeader.serviceCode', function(newValue, oldValue) {
            var actionFlag='';
            if($location.search().flag != undefined)
                actionFlag=$location.search().flag;
            if ($scope.vesselHeader.serviceCode != null && $scope.vesselHeader.serviceCode != '') {
                $scope.renderVslScheData(actionFlag);
            }
        });
        var lastVoyageId = 122;
        var portLength = 4;
        var lastVoyageNo = 0;
        var lastVoyagePrefix = '';

        $scope.numberFormat = function(number, width) {
            return new Array(width + 1 - (number + '').length).join('0') + number;
        }
        $scope.addRow = function(addType) {
            var id = $('.del_voyage').closest('tr').find('td[rowspan]:last').closest('tr').last().find('td:eq(1)').html();
            $('.approve-btn').show();
            $('#send_mail').hide();
            if (id != '') {
                lastVoyageNo = id.match(/\d/g).join("");
                lastVoyageNo = parseInt(lastVoyageNo) + 1;
                lastVoyageNo = $scope.numberFormat(lastVoyageNo, id.length - (id.indexOf(id.match(/\d/g).join(""))));
                lastVoyagePrefix = id.substring(0, id.indexOf(id.match(/\d/g).join("")));
                lastVoyageId = lastVoyagePrefix.concat(lastVoyageNo + "");
                var gtdata = voyageHandson.getData();
                var len = parseInt(gtdata.length);
                var lastEndPort = voyageHandson.getDataAtRowProp(len - 1, 'endPort');
                if ($scope.startportList.length > 0) {
                    portLength = $scope.startportList.length;
                }
                if(addType == 'S'){
                    for (var index in $scope.portList) {
                        var rowIndex = len + 1;
                        var fromPort = $scope.portList[index].startPort;
                        var pol = $scope.terminalToPolMap[fromPort] || '';
                        var toPort = $scope.portList[index].endPort;
                        if (lastEndPort != null && lastEndPort != '' && index == 0) {
                            fromPort = lastEndPort;
                        }

                        var steamingHour = '';
                        var steamingMin = '';
                        if($scope.portList[index].steamingHour != null && $scope.portList[index].steamingHour != '' 
                            && $scope.portList[index].steamingMin != null && $scope.portList[index].steamingMin != ''){
                            steamingHour = $scope.portList[index].steamingHour;
                            steamingMin = $scope.portList[index].steamingMin;
                        }else{
                            steamingHour = "=STEAMHOUR(M" + rowIndex + ",N" + rowIndex + ")";
                            steamingMin = "=STEAMMIN(M" + rowIndex + ",N" + rowIndex + ")";
                        }
                       
                        // Change 1
                        var json = {
                            vesselCode : $scope.vesselCode,
                            voyageId : lastVoyageId,
                            startPort : fromPort,
                            pol : pol,
                            eta : '',
                            berthingHour : $scope.portList[index].berthingHour,
                            berthingMin : $scope.portList[index].berthingMin,
                            etb : '',
                            portHour : $scope.portList[index].portHour,
                            portMin : $scope.portList[index].portMin,
                            ets : '',
                            endPort : toPort,
                            distance : $scope.portList[index].distance,
                            speed : $scope.portList[index].speed,
                            steamingHour : steamingHour,
                            steamingMin : steamingMin,
                            flag : 'S',
                            vesselScheduleId : 0,
                            outValue:$scope.portList[index].outValue,
                            zoneValue:$scope.portList[index].zoneValue,
                            leg:$scope.portList[index].leg,
                            rotationNo : '',
                            remark : '',
                            voyageStatus : 'Pending',
                            voyageIdentity : '',
                            voyageFlag:'',
                            hidePort:false,
                            sendmail:false

                        };
                        $scope.handsonData.push(json);
                        voyageHandson.updateSettings({
                            data : $scope.handsonData
                        });
                        vesselsumRowSpan(voyageHandson, len);
                        voyagesumRowSpan(voyageHandson, len)
                        $scope.renderMergeCell();
                        len++;
                    }
                }else{
                    for (var index in $scope.planPortList) {
                        var rowIndex = len + 1;
                        var fromPort = $scope.planPortList[index].startPort;
                        var pol = $scope.terminalToPolMap[fromPort] || '';
                        var toPort = $scope.planPortList[index].endPort;
                        if (lastEndPort != null && lastEndPort != '' && index == 0) {
                            fromPort = lastEndPort;
                        }

                        var steamingHour = '';
                        var steamingMin = '';
                        if($scope.planPortList[index].steamingHour != null && $scope.planPortList[index].steamingHour != '' 
                            && $scope.planPortList[index].steamingMin != null && $scope.planPortList[index].steamingMin != ''){
                            steamingHour = $scope.planPortList[index].steamingHour;
                            steamingMin = $scope.planPortList[index].steamingMin;
                        }else{
                            steamingHour = "=STEAMHOUR(M" + rowIndex + ",N" + rowIndex + ")";
                            steamingMin = "=STEAMMIN(M" + rowIndex + ",N" + rowIndex + ")";
                        }
                       
                        /////for leg pick for plan breakup///
                        var tmpLeg='';
                        for (var indexp in $scope.portList) {
                            if ($scope.planPortList[index].leg!=null && $scope.planPortList[index].leg!=undefined && $scope.planPortList[index].leg!=''){
                                tmpLeg = $scope.planPortList[index].leg;
                                break;
                            }else if(indexp>=index && $scope.planPortList[index].startPort==$scope.portList[indexp].startPort){
                                tmpLeg = $scope.portList[index].leg;
                                break;
                            }
                        }
                        
                        if(tmpLeg==''){
                            tmpLeg = $scope.portList.find(({ startPort }) => startPort === $scope.planPortList[index].startPort );
                            tmpLeg = tmpLeg.leg;
                        }
                        // Change 1
                        var json = {
                            vesselCode : $scope.vesselCode,
                            voyageId : lastVoyageId,
                            startPort : fromPort,
                            pol : $scope.pol,
                            eta : '',
                            berthingHour : $scope.planPortList[index].berthingHour,
                            berthingMin : $scope.planPortList[index].berthingMin,
                            etb : '',
                            portHour : $scope.planPortList[index].portHour,
                            portMin : $scope.planPortList[index].portMin,
                            ets : '',
                            endPort : toPort,
                            distance : $scope.planPortList[index].distance,
                            speed : $scope.planPortList[index].speed,
                            steamingHour : steamingHour,
                            steamingMin : steamingMin,
                            flag : 'S',
                            vesselScheduleId : 0,
                            outValue:$scope.planPortList[index].outValue,
                            zoneValue:$scope.planPortList[index].zoneValue,
                            leg: tmpLeg ,
                            rotationNo : '',
                            remark : '',
                            voyageStatus : 'Pending',
                            voyageIdentity : '',
                            voyageFlag:'',
                            hidePort:false,
                            sendmail:false
                            
                        };
                        $scope.handsonData.push(json);
                        voyageHandson.updateSettings({
                            data : $scope.handsonData
                        });
                        vesselsumRowSpan(voyageHandson, len);
                        voyagesumRowSpan(voyageHandson, len)
                        $scope.renderMergeCell();
                        len++;
                    }
                }
                
                lastVoyageId++;

                $scope.buildHandsonHeader();
            } else {
                logger.logError("\n" + "Please Enter voyage Id");
            }
        }

        $scope.deleteRow = function() {
            var $container = $("#scheduleVoyage");
            var data = voyageHandson.getData();
            if (data.length > 1) {
                voyageHandson.alter('remove_row', parseInt(data.length - 1));
            }
            $scope.buildHandsonHeader();
        }
        $scope.deleteRowSpan = function(row, obj, vsl_voyage_dt_bean, index) {
            /*
             * var index =
             * $('.del_voyage:eq('+row+')').closest('tr').find('td[rowspan]:last').closest('tr').index()
             * if(index == -1){ index =
             * $('.del_voyage:eq('+row+')').closest('tr').prevAll().find('td[rowspan]:last').last().closest('tr').index(); }
             */
            var removeIndex = -1;
            var tempIndex = 0;
            var isContinue = true;
            angular.forEach($scope.vesselMergeCells, function(value) {
                if (isContinue) {
                    /* alert('index '+index); */
                    if (parseInt(value.row) == index) {
                        if (value.rowspan > 1) {
                            value.rowspan = value.rowspan - 1;

                            /* alert('rowspan '+value.rowspan); */
                            if (vsl_voyage_dt_bean.vesselCode != '' && vsl_voyage_dt_bean.vesselCode != null) {
                                voyageHandson.setDataAtCell(value.row, 0, vsl_voyage_dt_bean.vesselCode);
                                voyageHandson.setDataAtCell(value.row, 1, vsl_voyage_dt_bean.voyageId);
                            }
                        } else {
                            removeIndex = tempIndex;
                        }
                        angular.forEach($scope.vesselMergeCells, function(value1) {
                            if (parseInt(value1.row) > index) {
                                value1.row = value1.row - 1;
                            }
                        });
                        isContinue = false;

                    }
                }
                tempIndex++;
            });
            isContinue = true;
            angular.forEach($scope.voyageMergeCells, function(value) {
                if (isContinue) {
                    if (value.row == index) {
                        if (value.rowspan > 1) {
                            value.rowspan = value.rowspan - 1;
                        }
                        angular.forEach($scope.voyageMergeCells, function(value1) {
                            if (parseInt(value1.row) > index) {
                                value1.row = value1.row - 1;
                            }
                        });
                        isContinue = false;
                    }
                }
            });
            if (removeIndex != -1) {
                $scope.vesselMergeCells.splice(removeIndex, 1);
                $scope.voyageMergeCells.splice(removeIndex, 1);
            }
            if (voyageHandson.countRows() != row + 1) {
                voyageHandson.setDataAtCell(row - 1, 11, vsl_voyage_dt_bean.endPort);
                for (var index = row + 1; index < voyageHandson.countRows(); index++) {
                    var colIndex = index + 1;
                    voyageHandson.setDataAtCell(index, 14, '=STEAMHOUR(M' + colIndex + ',N' + colIndex + ')','loadData');
                    voyageHandson.setDataAtCell(index, 15, '=STEAMMIN(M' + colIndex + ',N' + colIndex + ')','loadData');
                   /* voyageHandson.setDataAtCell(index, 6, '=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(D' + colIndex + ',"MINUTES",F' + colIndex + '),"HOURS",E' + colIndex + '))','loadData');
                    voyageHandson.setDataAtCell(index, 9, '=FEEDERFORMATTEDMOMENT(MOMENTADD(MOMENTADD(G' + colIndex + ',"MINUTES",I' + colIndex + '),"HOURS",H' + colIndex + '))','loadData');*/
                }
            }

        }
        $scope.addRowSpan = function(row, obj) {
            // alert("current"+(row+1))
            
            var index = $('.add_voyage:eq(' + row + ')').closest('tr').find('td[rowspan]:last').closest('tr').index();
            if (index == -1) {
                index = $('.add_voyage:eq(' + row + ')').closest('tr').prevAll().find('td[rowspan]:last').last().closest('tr').index();
            }
            var endPort = voyageHandson.getDataAtRowProp(row, 'endPort');
            voyageHandson.setDataAtCell(row + 1, 3, endPort);
            // Change 3
            voyageHandson.setDataAtCell(row + 1, 13, 15);
            if (endPort != null && endPort != ''){
                etaFormula(voyageHandson, row, row + 1);
            }
            if($scope.handsonData[row].flag == 'planVoyage'){
                var i=0;
                $('.plan_voyage').each(function(){
                    i = $(this).index();
                    $scope.handsonData[i].flag='planVoyage';
                    $scope.handsonData[i].voyageStatus='';
                });
                i = i+1;
                $('#scheduleVoyage').find('table tbody tr:eq('+i+')').addClass('plan_voyage');
                $scope.handsonData[i].voyageStatus='';
            }else if($scope.handsonData[row].flag != 'actualVoyage'){
                $scope.handsonData[row+1].flag='S';
            }
            // instance.setDataAtRowProp(row+1,'voyageId',instance.getSourceDataAtRow(index).voyageId);
            var isContinue = true;
            angular.forEach($scope.vesselMergeCells, function(value) {
                if (isContinue == true) {
                    if (parseInt(value.row) == index) {
                        value.rowspan = value.rowspan + 1;
                        angular.forEach($scope.vesselMergeCells, function(value1) {
                            if (parseInt(value1.row) > index) {
                                value1.row = value1.row + 1;
                            }
                        });
                        isContinue = false;
                    }
                }

            });
            isContinue = true;
            angular.forEach($scope.voyageMergeCells, function(value) {
                if (isContinue == true) {
                    if (value.row == index) {
                        value.rowspan = value.rowspan + 1;
                        angular.forEach($scope.voyageMergeCells, function(value1) {
                            if (parseInt(value1.row) > index) {
                                value1.row = value1.row + 1;
                            }
                        });
                        isContinue = false;
                    }
                }

            });
        };
        $scope.calculation=function(isSave){
            $scope.isChangeMode = true;
            var currentVoyageStartIndex = $scope.actualVoyageLength;
            $scope.saveFlag=isSave;
            // For Calculation throughtout Handson 
            etbFormula(voyageHandson, currentVoyageStartIndex, currentVoyageStartIndex+1);
        }
        // save functionality
        $scope.saveVoyage = function() {
            var isValid = true;
            var warningMsg = "";
            var distanceWarningMsg="";
            var voyageDtlListNew=[];
            var tempVoyageDtlList=angular.copy(voyageHandson.getData());
            var voyageDtlList =angular.copy(voyageHandson.getData());
           // var currentVoyageStartIndex = $scope.actualVoyageLength;
            var currentVoyageStartIndex = 0;
            var rowCount = voyageHandson.countRows();
            var distanceFlag=true;

            var i = 0;
            var voyageEndIndex = $scope.addRowIndex[i];
         //   var voyageCode = '';

           /* if ($scope.actualVoyageLength > 0)
                voyageDtlList.splice(0, $scope.actualVoyageLength);*/

            if ($scope.vesselHeader.vesselCode == '') {
                warningMsg = "<li>Please Select Vessel Name !.</li>";
                isValid = false;
            }
            if ($scope.vesselHeader.serviceCode == '') {
                warningMsg += "<li>Please Select Service Code !.</li>";
                isValid = false;
            }
            if (isValid) {

                var voyageCode="";
                for ( var objVoyage in voyageDtlList) {
                    var flag = true;
                    for(var index in $scope.addRowIndex){
                        if(flag == true && objVoyage <= $scope.addRowIndex[index]){
                            if(objVoyage == 0){
                                voyageCode = voyageDtlList[objVoyage].voyageId;
                            }else{
                                if(index > 0){
                                    voyageCode = voyageDtlList[$scope.addRowIndex[index-1]+1].voyageId;
                                }
                            }
                            
                            flag = false;
                        }
                    }
                    //if(voyageDtlList[objVoyage].voyageFlag=='actualVoyage' || voyageDtlList[objVoyage].voyageFlag=='planVoyage'){
                   /* if(voyageDtlList[objVoyage].voyageFlag=='actualVoyage'){
                        
                    }else{*/
                    var eta = voyageDtlList[objVoyage].eta;
                    var startPort = voyageDtlList[objVoyage].startPort;
                    var pol = voyageDtlList[objVoyage].pol;
                    var endPort=voyageDtlList[objVoyage].endPort;
                    var rotationNo = voyageDtlList[objVoyage].rotationNo;
                    var voyageStatus=voyageDtlList[objVoyage].voyageStatus;
                    var distance = voyageDtlList[objVoyage].distance;
                    var voyageFlag = voyageDtlList[objVoyage].voyageFlag;
                    var nextVoyageIndex = $('.add_voyage:eq(' + currentVoyageStartIndex + ')').closest('tr').find('td[rowspan]:last').closest('tr').index()
                    if (voyageDtlList[objVoyage].voyageId != "" && voyageDtlList[objVoyage].voyageId != null) {
                        var vesselCode = voyageDtlList[objVoyage].vesselCode;
                        var voyageId = voyageDtlList[objVoyage].voyageId;
                    } else if (nextVoyageIndex != -1 && (voyageDtlList[objVoyage].voyageId == '' || voyageDtlList[objVoyage].voyageId == null)) {
                        voyageId = '';
                    }

                    if (voyageId == '' || voyageId == null) {
                        warningMsg = "<li>Please Enter Voyage Id</li>"
                        isValid = false;
                    }
                    
                    if (/^[A-Za-z]+$/.test(voyageId)) { 
					    warningMsg += "<li>Voyage ID must be number or alphanumeric values.</li>";
					    isValid = false;
					}
					
					if (/\s/.test(voyageId)) { 
					    warningMsg += "<li>Voyage ID should not contain spaces.</li>";
					    isValid = false;
					}
                    
                    if ((eta == '' || eta == null) && isValid) {
                        warningMsg += "<li>Please Select Eta</li>"
                        isValid = false;
                    }
                    if ((startPort == '' || startPort == null) && isValid) {
                        warningMsg += "<li>Please Select Start Port</li>"
                        isValid = false;
                    }
                    if ((voyageFlag == 'planVoyage' || voyageFlag == null) && (rotationNo == '' || rotationNo == null)) {
                        angular.forEach($scope.terminalList, function(value, key) {
                            
                            if (value.terminalCode == startPort) {
                                warningMsg += "<li>Please Enter Rotation Number for " + value.terminalCode + " Port</li>"
                                isValid = false;
                            }
                        })
                    }
                    if((voyageStatus =='Pending' && startPort !=null && startPort != '' && 
                            endPort != null && endPort != '') && 
                            (distance == null || distance == '' || distance =='0')){
                        distanceWarningMsg += "<li>"+startPort+"-"+endPort +" distance is empty.</li>";
                        isValid = false;
                        distanceFlag=false;
                    }

                   
                    voyageDtlList[objVoyage].voyageId = voyageCode;

                    /* Check duplicate voyage Id */

                    var lastVoyageIndex = $scope.addRowIndex;
                    var voyage = "";

                    var actualEndIndex = $scope.actualVoyageLength;
                    if (actualEndIndex == 0) {
                        for ( var index in lastVoyageIndex) {
                            if (voyage == voyageHandson.getDataAtRowProp(lastVoyageIndex[index] + 1, 'voyageId')) {
                                warningMsg = "<li>Voyage Id shouldn't be same</li>"
                                isValid = false;
                            }
                            voyage = voyageHandson.getDataAtRowProp(lastVoyageIndex[index] + 1, 'voyageId')
                        }
                    }
                    if (isValid) {
                        /*
                         * if(voyageDtlList[objVoyage].voyageId !="" &&
                         * voyageDtlList[objVoyage].voyageId !=null){
                         * if(voyageDtlList[objVoyage].voyageId.indexOf("-") ==
                         * -1)
                         * voyageDtlList[objVoyage].voyageId=vesselCode.trim().concat(voyageId.trim()); }
                         */
                        voyageDtlList[objVoyage].steamingHour = voyageHandson.getCell(currentVoyageStartIndex, 13).innerHTML;
                        voyageDtlList[objVoyage].steamingMin = voyageHandson.getCell(currentVoyageStartIndex, 14).innerHTML;
                        currentVoyageStartIndex++;
                    }
                    voyageDtlListNew.push(voyageDtlList[objVoyage]) ; 
               /* }*/
                }

            }
            var objWholeData = {
                'vesselScheduleList' : $scope.vesselHeader,
                'voyageScheduleDtlList' : voyageDtlListNew
            };
            if (isValid) {
console.log(objWholeData)
                var myURL = 'voyage/scheduleVoyage/save';
                $http({
                    url : myURL,
                    data : objWholeData,
                    method : 'post',
                    dataType : 'json',
                    headers : {
                        'Accept' : 'application/json',
                        'Content-Type' : 'application/json'
                    }
                }).success(function(data) {
                    if (data.success == true) {
                        if (data.message != null && data.message != undefined && data.message != '') { 
                            logger.logError(data.message);
                        }
                        logger.logSuccess("Voyage Schedule Saved Successfully..");
                        voyageHandson.updateSettings({
                            cells : function(row, col, prop) {
                                var cellProperties = {};
                                    cellProperties.readOnly = true;
                                return cellProperties;
                            }
                        })
                       /* $http.post('voyage/scheduleVoyage/getVesselName',$scope.vesselHeader.vesselCode).success(function(data){
                            $scope.vesselHeader.vesselName=data.vesselName;
                        })*/
                        voyageHandson.updateSettings({
                            data : tempVoyageDtlList
                        });
                        $scope.actionFlag='V';
                        $('#add_row,#save').hide();
                        $('.del_voyage,.add_voyage').css('visibility','hidden');
                        $('td[rowspan]').css('background','white');
                      //  $scope.vesselHeader.vesselCode=$location.search().vesselCode;
                        if($scope.approveFlag){
                            $scope.approveVessel();
                        }
                        
                    } else {
                        $scope.renderVslScheData($scope.actionFlag);
                        if(data.message == null || data.message == undefined){
                            data.message = '';
                        }
                        logger.logError("Voyage Schedule Not Saved <br>"+data.message);
                    }
                    // $state.reload();
                }).error(function(data) {

                });
            } else {
                if(!distanceFlag){
                    distanceWarningMsg+=" <li>Please update the distance in distance master.</li>";
                    logger.logError("\n" + distanceWarningMsg);
                }
                if(warningMsg!='')
                    logger.logError("\n" + warningMsg);
                isValid = true;
            }
        }
        $scope.cancel = function() {
            $location.path("operations/voyage/scheduleVoyage");
            // $state.reload();
        };
        

        $scope.approve = function() {
            if($scope.actionFlag !='V'){
                $scope.approveFlag=true;
                $scope.saveVoyage(); 
            }else{
                $scope.approveVessel();
            }
        }
            $scope.approveVessel = function() {
            if ($scope.vesselCode == '' || $scope.vesselCode == null) {
                logger.logError('Please Select Vessel')
            } else {
                var myURL = 'voyage/scheduleVoyage/approve';
                $http({
                    method : 'post',
                    url : myURL,
                    params : {
                        vessel_code : $scope.vesselHeader.vesselCode.replace('-', ''),
                        service_code : $scope.vesselHeader.serviceCode
                    }
                }).success(function(data) {
                    var gtdata = voyageHandson.getData();
                    if (data.success == true) {
                        for (var index = 0; index < gtdata.length; index++) {
                            var status = gtdata[index].voyageStatus;
                            if (status == 'Pending') {
                                voyageHandson.setDataAtCell(index, 19, 'Approved', 'loadData');
                            }
                        }
                        logger.logSuccess("Vessel Approved Successfully");
                        $('.approve-btn').hide();
                        $('#send_mail').show();
                    } else {
                        logger.logError("Vessel Not Approved - "+data.message);
                    }
                }).error(function(data) {
                    logger.logError("Error in Vessel Approve!");
                });

            }
        }

        $scope.clearSelectivity = function() {
            $('.fa-remove').on('click', function() {
                var gtdata = voyageHandson.getData();
                var element = $(this).closest('.selectivity-slot');

                if ($(element).hasClass('vessel_sel')) {
                    $scope.vesselCode = '';
                    $scope.speed = '';
                    $('.selectivity-slot:not(.vessel_sel)').selectivity('destroy');
                    $('.selectivity-slot:not(.vessel_sel)').selectivity({
                        'items' : []
                    });

                }
                $scope.handsonData.splice(0, $scope.handsonData.length);
                voyageHandson.updateSettings({
                    columns : handsonCol
                });
            })
        }

        $scope.exportData = function() {
            var voyageDtlList = angular.copy(voyageHandson.getData());
            var isRemoved=false;
            for ( var objVoyage in voyageDtlList) {
                voyageDtlList[objVoyage].etb = voyageHandson.getCell(objVoyage, 7).innerHTML;
                voyageDtlList[objVoyage].ets = voyageHandson.getCell(objVoyage, 10).innerHTML;
            }
            var checkedList=$filter('filter')(voyageDtlList, { hidePort: true },{ sendmail: true }, true);
            for(var index in checkedList){
              var indexObj =  voyageDtlList.indexOf(checkedList[index]);
              if(indexObj > -1){
                  /*var currentRow=voyageDtlList[indexObj];
                  var prevRow=voyageDtlList[indexObj-1];
                  //Change port
                  voyageDtlList[indexObj-1].endPort=voyageDtlList[indexObj].endPort;
                  //Add Distance with Prev row
                  voyageDtlList[indexObj-1].distance=(voyageDtlList[indexObj-1].distance * 1)+(voyageDtlList[indexObj].distance *1);
                  //Calculate Steaming time
                  voyageDtlList[indexObj-1].steamingHour=(voyageDtlList[indexObj-1].distance*1)/(voyageDtlList[indexObj-1].speed*1);
                  voyageDtlList[indexObj-1].steamingMin=(voyageDtlList[indexObj-1].distance*1)%(voyageDtlList[indexObj-1].speed*1);*/
                  voyageDtlList.splice(indexObj,1);
              }
            }
            var objWholeData = {
                'vesselScheduleList' : $scope.vesselHeader,
                'voyageScheduleDtlList' : voyageDtlList
            };
            var myURL = 'voyage/scheduleVoyage/exportExcel';
            $http({
                url : myURL,
                data : objWholeData,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {

                $("#tbPdfExport").bind('click', function() {
                    // alert('clicked');
                    isExported = true;
                });
                $('#tbPdfExport').simulateClick('click');
            }).error(function(data) {

            });

        }

        $scope.countryList = [];

     $http.get('app/commonUtility/getCountryList').success(function(datas) {
         $scope.countryList = datas; 
     }).error(function(data) {
         console.log("Error fetching country list for translation");
     });
        
     $scope.getCountryName = function(code) {
    	    if ($scope.countryList && $scope.countryList.length > 0 && code) {
    	        var country = $scope.countryList.find(function(item) {
    	            return item.id == code.toString().trim();
    	        });
    	        
    	        return country ? country.text : code; 
    	    }
    	    return code;
    	};
     
        $scope.sendMail = function() {
        	if (isExported) {

            ngDialog.open({
                template : 'myModalContent',
                scope : $scope,
                filter : $filter
            });
            
        	} else {
                logger.logError("Please Export Excel");
            }
        }
        $scope.deletePendingVoyage = function() {
            var penVoyages = [];
            $scope.pendingVoyages = [];
            var penVoyObj = {};
            for (var index = 0; index < $scope.handsonData.length; index++) {
                if ($scope.handsonData[index].voyageStatus == 'Pending' && $scope.handsonData[index].voyageId != '') {
                    if(penVoyObj['voyageId'] == undefined){
                        penVoyObj['voyageId'] = $scope.handsonData[index].voyageId;
                        penVoyObj['startIndex'] = index;
                        penVoyObj['endIndex'] = index;
                        penVoyObj['select'] = false;
                    }else{
                        penVoyObj['endIndex'] = index;
                    }
                    if($scope.handsonData[index+1] == undefined || $scope.handsonData[index+1].voyageId != $scope.handsonData[index].voyageId){
                        penVoyages.push(penVoyObj);
                        penVoyObj = {};
                    }
                }
            }
            $scope.pendingVoyages = penVoyages;
            if(penVoyages.length > 0){
                ngDialog.close();
                ngDialog.open({
                    template : 'deletePendVoy',
                    scope : $scope,
                    controller : $controller('deletePendVoyCtrl', {
                        $scope : $scope,
                        voyageHandson : voyageHandson
                    })
                });
            }else{
                logger.logError("There is no pending voyages to delete.");
            }
        }
    }
    
    $scope.selectAll = false;

    $scope.toggleSelectAll = function (isChecked) {
        angular.forEach($scope.employeeList, function (emp) {
            emp.checked = isChecked;
        });
    };
    /* Sync header checkbox */
    $scope.onRowSelectionChange = function () {

        $scope.$evalAsync(function () {

            var allSelected = true;

            angular.forEach($scope.employeeList, function (emp) {
                if (!emp.checked) {
                    allSelected = false;
                }
            });

            $scope.selectAll = allSelected;
        });
    };


    
    $scope.mailConform = function() {
        debugger;
        var isValidEmail=true;$scope.checkedEmpList=[];
        var empList=angular.copy($scope.employeeList);
        angular.forEach(empList, function(value, key) {
            if (value.checked == true) {
               
                if (value.checked == true) {
                   
                    if($scope.checkMail(value.emailId)){
//                        if(value.emailId.indexOf(',') != -1){
//                            var mailIds=value.emailId.split(',');
//                            for(var index in mailIds){
//                                value.emailId=mailIds[index];
//                                 $scope.checkedEmpList.push(angular.copy(value));
//                            }
//                        }else{
//                             $scope.checkedEmpList.push(value);
//                        }
                    	if (value.emailId.indexOf(',') !== -1) {
                    	    var mailIds = value.emailId.split(',');
                    	    angular.forEach(mailIds, function(email) {
                    	        var copy = angular.copy(value);
                    	        copy.emailId = email.trim();
                    	        $scope.checkedEmpList.push(copy);
                    	    });
                    	} else {
                    	    $scope.checkedEmpList.push(angular.copy(value));
                    	}

                    }else{
                        isValidEmail=false;
                    }
                    
                }
            }
        })
       
             
        if (isExported) {
            if(isValidEmail){
                if ($scope.checkedEmpList.length > 0) {
                    if($scope.rajdataList.length>0){
                        angular.forEach($scope.rajdataList, function(chargesDetail, index) {
                            $scope.checkedEmpList.push(chargesDetail);
                        });
                       
                    }
                    
                    var req = {
                    	    employeeList: $scope.checkedEmpList,
                    	    vesselHeader: $scope.vesselHeader
                    	};
                    
                $http.post('voyage/scheduleVoyage/sendMail', req).success(function(data) {
                    if (data == true) {
                        ngDialog.closeAll();
                        logger.logSuccess('Mail Sending Successfully.');

                    } else {
                        logger.logSuccess('Mail Not Sending.')
                    }
                })
                }else{
                    logger.logError("Please enter valid mail id");
                }
            } else {
                logger.logError("Please Select the Customer");
            }
        } else {
            logger.logError("Please Export Excel");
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

    /*
     * $scope.closePopup =function(){ ngDialog.close();
     * angular.forEach($scope.employeeList,function(value,key){ if(value.checked ==
     * true){ value.checked=false; } }) }
     */

    function customRenderer(instance, td) {
        $('#scheduleVoyage thead:last th:eq(0)').css({
            'border-right' : '0px'
        })
        Handsontable.renderers.TextRenderer.apply(this, arguments);
        td.style.borderRight = '0px';
        return td;
    }
    $('#scheduleVoyage thead:last th:eq(0)').css({
        'border-right' : '0px'
    })

    $scope.buildHandsonHeader = function() {
        $('table.htCore thead').html('');
        $('table.htCore thead').append('<tr></tr>')
        $('table.htCore thead').append('<tr>' + '<th colspan=2> VOYAGE *</th>' + '<th>POL *</th>' + 
                '<th>TERMINAL *</th>' + '<th> ETA *</th>' + '<th colspan="2"> BERTHING <br> TIME</th>' + '<th>ETB</th>' + '<th colspan=2> PORT STAY</th>' + '<th>ETD</th>' + '<th>END PORT *</th>' + '<th> DISTANCE</th>' + '<th> SPEED *</th>' + '<th colspan=2> STEAMING <br> TIME</th>'+'<th>Out</th>'  +'<th>Leg</th>' + '<th>ROT NO </th>' + '<th>REMARKS</th>' + '<th>Voyage<br>Status</th>'+  '<th>Hide</th>' +'<th>Send<br>Mail</th>' + '<th colspan=2>Action</th>'  +  '</tr>');
        $('table.htCore thead').append('<tr>' + '<th><th></th></th>' + '<th></th>' + '<th></th>' + '<th></th>' + '<th>Hr</th><th>Min</th>' + '<th></th>' + '<th>Hr</th><th>Min</th>' + '<th></th>' + '<th></th>' + '<th></th>' + '<th></th>' + '<th>Hr</th><th>Min</th>' + '<th></th>' + '<th></th>' + '<th></th>' + '<th></th>' + '<th></th>' + '<th></th>'+'<th></th>'+  '<th colspan="2"></th>'+'<th></th>'+'</tr>');
    }
    $scope.changeDateFormat = function(dateStr) {
        var separators = [ ' ', '-', ':' ];
        var extractedOriginalValue = dateStr.split(new RegExp(separators.join('|'), 'g'));
        dateStr = extractedOriginalValue[2] + "-" + extractedOriginalValue[1] + "-" + extractedOriginalValue[0] + " " + extractedOriginalValue[3] + ":" + extractedOriginalValue[4] + ":" + extractedOriginalValue[5];
        return dateStr;
    }
    
//    $scope.checkMail =function(emailIds){
//        var ids=[];
//        var regex = /^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,5}$/;
//        var isValid=true;
//        if(emailIds.indexOf(',') != -1){
//            ids=emailIds.split(',');
//            for(var index in ids){
//                if(!regex.test(ids[index]))
//                    {
//                    isValid=false;
//                    break;
//                    }
//            }
//        }else{
//            isValid=regex.test(emailIds)
//        }
//        return isValid;
//    }
    
    $scope.checkMail = function(emailIds) {
        var ids = [];
        var regex = /^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,5}$/;
        var isValid = true;

        // CLEAN INPUT WITHOUT CHANGING YOUR LOGIC
        emailIds = emailIds.trim().replace(/^"+|"+$/g, '');

        if (emailIds.indexOf(',') != -1) {
            ids = emailIds.split(',');
            for (var index in ids) {

                // CLEAN EACH ITEM (THIS FIXES YOUR ISSUE)
                var email = ids[index].trim().replace(/^"+|"+$/g, '');

                if (!regex.test(email)) {
                    isValid = false;
                    break;
                }
            }
        } else {

            // CLEAN SINGLE EMAIL
            emailIds = emailIds.trim().replace(/^"+|"+$/g, '');

            isValid = regex.test(emailIds);
        }

        return isValid;
    };

    
    
    //$('table.htCore thead').closest('.wtHolder').css('overflow', 'hidden');

    var vslRowObject = {
        row : 0,
        col : 0,
        rowspan : 1,
        colspan : 1
    };
    var vogRowObject = {
        row : 0,
        col : 1,
        rowspan : 1,
        colspan : 1
    };
    var vslVoyageIdentity = '';
    
    $scope.vslsumRowSpan = function(instance, row){
        vesselsumRowSpan(instance, row);
    };
    $scope.voysumRowSpan = function(instance, row){
        voyagesumRowSpan(instance, row);
    };
    
    function vesselsumRowSpan(instance, row) {
        var rowNum = row;
        var currentRowSpan = $scope.vesselMergeCells.length;
        var totalLength = $scope.handsonData.length;
        var handsonLength = instance.countRows();

        if (totalLength == 1) {
            $scope.addRowIndex.push(row)
        }
        if (rowNum == 0) {
            $scope.currentRow = {};
            angular.copy(vslRowObject, $scope.currentRow);
            $scope.vesselMergeCells = [];
            $scope.vesselMergeCells.push($scope.currentRow);
            vslVoyageIdentity = instance.getDataAtRowProp(row, 'voyageIdentity');
        } else {
            if ((instance.getDataAtCell(row, 1)) === instance.getDataAtCell(row - 1, 1) && vslVoyageIdentity == instance.getDataAtRowProp(row, 'voyageIdentity')) {
                var rowSpan = $scope.vesselMergeCells[currentRowSpan - 1].rowspan;
                rowSpan++;
                if (rowSpan <= $scope.handsonData.length)
                    $scope.vesselMergeCells[currentRowSpan - 1].rowspan = rowSpan;

                if (totalLength == row + 1) {
                    $scope.addRowIndex.push(row);
                }
            } else {
                $scope.addRowIndex.push(row - 1);
                $scope.currentRowSel = {};
                angular.copy(vslRowObject, $scope.currentRowSel);
                $scope.vesselMergeCells.push($scope.currentRowSel);
                $scope.vesselMergeCells[currentRowSpan].row = rowNum;
                vslVoyageIdentity = instance.getDataAtRowProp(row, 'voyageIdentity')
            }
        }
    }
    var voyageIdentity = '';
    function voyagesumRowSpan(instance, row) {
        var rowNum = row;
        var currentRowSpan = $scope.voyageMergeCells.length;
        if (rowNum == 0) {
            $scope.currentRow = {};
            angular.copy(vogRowObject, $scope.currentRow);
            $scope.voyageMergeCells = [];
            $scope.voyageMergeCells.push($scope.currentRow);
            voyageIdentity = instance.getDataAtRowProp(row, 'voyageIdentity');
        } else {
            if ((instance.getDataAtCell(row, 1)) === instance.getDataAtCell(row - 1, 1) && voyageIdentity == instance.getDataAtRowProp(row, 'voyageIdentity')) {
                var rowSpan = $scope.voyageMergeCells[currentRowSpan - 1].rowspan;
                rowSpan++;
                if (rowSpan <= $scope.handsonData.length)
                    $scope.voyageMergeCells[currentRowSpan - 1].rowspan = rowSpan;
            } else {
                $scope.currentRowSel = {};
                angular.copy(vogRowObject, $scope.currentRowSel);
                $scope.voyageMergeCells.push($scope.currentRowSel);
                $scope.voyageMergeCells[currentRowSpan].row = rowNum;
                voyageIdentity = instance.getDataAtRowProp(row, 'voyageIdentity');

            }
        }
    }
    $scope.algorithmView = function(){
        ngDialog.close();
        ngDialog.open({
            template : 'algorithmModal',
            scope : $scope,
            controller : $controller('algorithmModalCtrl', {
                $scope : $scope
            })
        });
    }
    
    $scope.sendEDI = function(){
        $http.get('voyage/scheduleVoyage/vesselScheduleEDI?vessel_code='+$scope.vesselHeader.vesselCode+'&service_code='+$scope.vesselHeader.serviceCode).success(function(departureReportResultBean) {
            if (departureReportResultBean.success == true) {
                $("#ediExport").bind('click', function() {
                });
                $('#ediExport').simulateClick('click');
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    
    $scope.sendYMLEDI = function(){
        $("#ediYMLExport").attr('href',"");
        $http.get('voyage/scheduleVoyage/vesselScheduleYMLEDI?vessel_code='+$scope.vesselHeader.vesselCode+'&service_code='+$scope.vesselHeader.serviceCode).success(function(resultbean) {
            if (resultbean.success == true) {
              $("#ediYMLExport").attr('href',"edi/"+resultbean.fileName);
               $("#ediYMLExport").bind('click', function() {
                });
                $('#ediYMLExport').simulateClick('click');
            } else {
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            //logger.logError("Error Please Try Again");
        });
    }
    
    $scope.mailData = {
    	    selectedCountry: ''
    	};
    
    $scope.mailData.selectedCountry = '';
    $scope.countryFilter = function(item){

        if(!$scope.mailData.selectedCountry){
            return true;
        }

        return item.countryCode === $scope.mailData.selectedCountry;
    };
    
});
app.controller('algorithmModalCtrl', function($scope, $http, ngDialog, logger, $location) {

    $scope.closeHelpDialog = function() {
        ngDialog.close();
    };
});
app.controller('deletePendVoyCtrl', function($scope, voyageHandson, ngDialog, $http) {
    $scope.closeHelpDialog = function() {
        ngDialog.close();
    };
    console.log($scope.pendingVoyages)
    var voyageId = "";
    $scope.delPendingVoyages = function(){
        for(var voyIndex=$scope.pendingVoyages.length-1; 0<=voyIndex; voyIndex--){
            if($scope.pendingVoyages[voyIndex].select){
                if(voyageId==""){
                    voyageId = $scope.vesselCode.trim()+$scope.pendingVoyages[voyIndex].voyageId;
                }else{
                    voyageId = voyageId + ","+$scope.vesselCode.trim()+$scope.pendingVoyages[voyIndex].voyageId;
                }
            }
        }
        $http.post('voyage/scheduleVoyage/deleteVoyage?voyageId='+voyageId+"&service="+$scope.vesselHeader.serviceCode).success(function(datas) {
          if(datas.success){
               for(var voyIndex=$scope.pendingVoyages.length-1; 0<=voyIndex; voyIndex--){
                   if($scope.pendingVoyages[voyIndex].select){
                       for(var portIndex = $scope.pendingVoyages[voyIndex].endIndex; $scope.pendingVoyages[voyIndex].startIndex <= portIndex; portIndex--){
                           var index = $('.del_voyage:last').closest('tr').find('td[rowspan]:last').closest('tr').index()
                           if (index == -1) {
                               index = $('.del_voyage:last').closest('tr').prevAll().find('td[rowspan]:last').last().closest('tr').index();
                           }
                           var vsl_voyage_dt_bean = voyageHandson.getSourceDataAtRow(portIndex);
                           $scope.deleteRowSpan(portIndex, this, vsl_voyage_dt_bean, index);
                           $scope.renderMergeCell();
                           $scope.handsonData.splice(portIndex, 1);
                           voyageHandson.updateSettings({
                               data : $scope.handsonData
                           });
                       }
                   }
               }
               ngDialog.close();
          }else{
               logger.logError("Can't delete pending voyages");
           }
        });
    }
    $scope.checkUncheck =function(index, checked){
        if(checked){
            for(var pIndex in $scope.pendingVoyages){
                if(pIndex > index){
                    $scope.pendingVoyages[pIndex].select = checked;
                }
            }
        }else{
            for(var pIndex in $scope.pendingVoyages){
                if(pIndex < index){
                    $scope.pendingVoyages[pIndex].select = checked;
                }
            }
        }
        
    };
});
