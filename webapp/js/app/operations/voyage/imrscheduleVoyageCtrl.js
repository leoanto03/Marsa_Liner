'use strict';
app.controller('imrscheduleVoyageCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog,
        $modal, utilsService, $state, $filter,$controller,$timeout) {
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
    $scope.serviceList = [{id: "IMR", text: "IMR"}];
    $scope.handsonData = [];
    $scope.saveFlag=false;
    $scope.vesselHeader = {
        vesselName : '',
        vesselCode : '',
        cycleCode:'',
        serviceCode : '',
        remarks : '',
        cycleCodeStr:'',
        vesselCodeStr:''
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
    $scope.vesselHeader = $scope.vesselHeader || {
        vesselCode: '',
        serviceCode: '',
        cycleCode: '',
        cycleCodeStr:''
    };
    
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
            //$scope.vesselList = datas.vesselList;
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
        //    handson();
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
    
    
    
   /////////////CycleDropdown/////////
    
    $scope.cycleList = [];

    $scope.getCycleList = function() {

        if ($scope.vesselHeader.serviceCode) {

        	var sId = String($scope.vesselHeader.serviceCode).replace(/['"]+/g, '');

          

            $http.get('voyage/scheduleVoyage/getCycleList', {
                params: {
                    serviceId: sId
                }
            }).success(function(datas) {

                if (datas && datas.length > 0) {
                    $scope.cycleList = datas;
                } else {
                    $scope.cycleList = [];
                }

                // 🔥 INIT MULTISELECT AFTER DATA LOAD
                $timeout(function () {

                    $("#cycleCode").multiselect('destroy').multiselect({
                        maxHeight: 200,
                        includeSelectAllOption: true,
                        selectAllText: 'Select All',
                        enableFiltering: true,
                        enableCaseInsensitiveFiltering: true,
                        filterPlaceholder: 'Search',

                        onChange: function () {

                            var ct = "";

                            angular.forEach($scope.vesselHeader.cycleCode, function (item) {
                                ct += ct === "" 
                                    ? "'" + item.id + "'" 
                                    : ",'" + item.id + "'";
                            });

                            $scope.vesselHeader.cycleCodeStr = ct;

                            if (!$scope.$$phase) {
                                $scope.$apply();
                            }
                        }
                    });

                    // 🔥 VERY IMPORTANT FOR EDIT MODE
                    $("#cycleCode").multiselect('refresh');

                }, 10);

            }).error(function(err) {
                console.error("Error fetching cycles:", err);
                $scope.cycleList = [];
            });

        } else {
            $scope.cycleList = [];

            // destroy UI if no service
            $("#cycleCode").multiselect('destroy');
        }
    };

    $scope.$watchGroup(['vesselHeader.serviceCode'], function(newValues, oldValues) {
        if (newValues) {
                $scope.getCycleList();
            
        } else {
            $scope.cycleList = [];
            $scope.vesselHeader.cycleCode = ''; 
        }
    });
    /////////////CycleDropdown/////////
    
 // Initialize dictionary maps to hold isolated data per cycle
    $scope.vesselListsByCycle = {}; 
    $scope.selectedVesselsByCycle = {}; 
    $scope.voyageDataByCycle = {}; 

    // Watch the array of selected cycles
    $scope.$watchCollection('vesselHeader.cycleCode', function(newCycles, oldCycles) {
        if (!newCycles || newCycles.length === 0) {
            $scope.vesselListsByCycle = {};
            $scope.voyageDataByCycle = {};
            return;
        }

        // Loop through currently selected cycles
        angular.forEach(newCycles, function(cycle) {
            var cycleId = cycle.id || cycle.cycleCode; 

            // Prevent duplicate API calls if we already have the data
            if (!$scope.vesselListsByCycle[cycleId]) {
                $scope.vesselListsByCycle[cycleId] = []; 
                $scope.voyageDataByCycle[cycleId] = []; 
                
                getVesselsForSpecificCycle(cycleId);
                
                // NOTE: You must also call your render logic here for this specific cycle
                // renderVslScheData(cycleId, 'A'); 
            }
        });

        // Cleanup: Remove data for cycles the user unchecked
        angular.forEach(Object.keys($scope.vesselListsByCycle), function(existingCycleId) {
            var stillSelected = newCycles.some(function(c) { return (c.id || c.cycleCode) == existingCycleId; });
            if (!stillSelected) {
                delete $scope.vesselListsByCycle[existingCycleId];
                delete $scope.selectedVesselsByCycle[existingCycleId];
                delete $scope.voyageDataByCycle[existingCycleId];
            }
        });
    });

    function getVesselsForSpecificCycle(cycleId) {
        var serviceCode = '';
        
        // Safely extract the service code whether it's an object or string
        if (typeof $scope.vesselHeader.serviceCode === 'object' && $scope.vesselHeader.serviceCode !== null) {
            serviceCode = $scope.vesselHeader.serviceCode.id || $scope.vesselHeader.serviceCode.text;
        } else {
            serviceCode = $scope.vesselHeader.serviceCode;
        }

        $http.get('voyage/scheduleVoyage/getVesselListforIMR', {
            params: { 
                cycleCode: cycleId,
                serviceCode: serviceCode
            }
        }).success(function(datas) {
            $scope.vesselListsByCycle[cycleId] = datas.vesselList || [];
            
            // Rebuild the multiselect directive for this specific dropdown
            $timeout(function() {
                var dropdownName = 'vesselCode_' + cycleId;

                var $el = $('select[name="' + dropdownName + '"]');

                $el.multiselect('destroy').multiselect({

                    maxHeight: 200,
                    includeSelectAllOption: true,
                    enableFiltering: true,

                    onChange: function(option, checked) {

                        if (!$scope.orderedVesselsByCycle[cycleId]) {
                            $scope.orderedVesselsByCycle[cycleId] = [];
                        }

                        var item = {
                            id: $(option).val(),
                            text: $(option).text()
                        };

//                        if (checked) {
//                            // ✅ ADD in click order
//                            $scope.orderedVesselsByCycle[cycleId].push(item);
//                        } else {
//                            // ✅ REMOVE
//                            $scope.orderedVesselsByCycle[cycleId] =
//                                $scope.orderedVesselsByCycle[cycleId]
//                                    .filter(v => v.id != item.id);
//                        }

                        if (!$scope.$$phase) {
                            $scope.$apply();
                        }

                        // 🔥 CALL API HERE ONLY
                        fetchVoyageDataForCycle(cycleId, $scope.orderedVesselsByCycle[cycleId]);
                    }
                });

            }, 100);
        }).error(function() {
            console.error("Error loading vessels for cycle:", cycleId);
            $scope.vesselListsByCycle[cycleId] = [];
        });
    }

    $scope.orderedVesselsByCycle = {};
    
 // Deep watch the selected vessels to trigger API calls when the user makes a selection
    $scope.$watch('selectedVesselsByCycle', function(newVesselsMap, oldVesselsMap) {
        if (!newVesselsMap) return;

        angular.forEach(newVesselsMap, function(selectedList, cycleId) {

            if (!$scope.orderedVesselsByCycle[cycleId]) {
                $scope.orderedVesselsByCycle[cycleId] = [];
            }

            var orderedList = $scope.orderedVesselsByCycle[cycleId];
            var changed = false; // 🔥 NEW

            // Add new selections
            angular.forEach(selectedList, function(item) {
                var exists = orderedList.find(v => (v.id || v.vesselCode) === (item.id || item.vesselCode));
                if (!exists) {
                    orderedList.push(item);
                    changed = true; // 🔥 mark change
                }
            });

            // Remove unselected
            var newOrdered = orderedList.filter(v =>
                selectedList.some(s => (s.id || s.vesselCode) === (v.id || v.vesselCode))
            );

            if (newOrdered.length !== orderedList.length) {
                changed = true; // 🔥 mark change
            }

            $scope.orderedVesselsByCycle[cycleId] = newOrdered;

            // ✅ CALL API ONLY IF CHANGED
            if (changed) {
                fetchVoyageDataForCycle(cycleId, newOrdered);
            }

        });

    }, true);  // 'true' enables deep object watching
    
    
    
 // 5. API CALL: Get Voyage Schedule
    function fetchVoyageDataForCycle(cycleId, selectedVesselsArray) {
        if (!selectedVesselsArray || selectedVesselsArray.length === 0) {
            $scope.voyageDataByCycle[cycleId] = [];
            return;
        }

        // 1. Map the selection order to a priority dictionary
        var vesselCodeStr = "";
        var vesselPriorityMap = {}; 
        
        var orderedList = selectedVesselsArray; // already ordered now

        angular.forEach(orderedList, function(v, index) {
            // Based on your earlier JSON, the vessel identifier is 'id'
            var id = v.id || v.vesselCode; 
            vesselCodeStr += vesselCodeStr === "" ? "'" + id + "'" : ",'" + id + "'";
            vesselPriorityMap[id] = index; // Assign priority based on dropdown selection array order
        });

        var serviceCode = typeof $scope.vesselHeader.serviceCode === 'object' && $scope.vesselHeader.serviceCode !== null 
            ? ($scope.vesselHeader.serviceCode.id || $scope.vesselHeader.serviceCode.text) 
            : $scope.vesselHeader.serviceCode;

        $http({
            method: 'post',
            url: 'voyage/scheduleVoyage/getIMRbasedSchedule',
            params: {
                vessel_code: vesselCodeStr,
                service_code: serviceCode,
                cycle_code: "'" + cycleId + "'", 
                speed: 14,
                flag: 'V'
            }
        }).success(function(data) {
            var voyageList = data.voyageScheduleDtlList || [];
            
            // Build POL Map
            var terminalToPolMap = {};
            if (data.portList) {
                angular.forEach(data.portList, function(value) {
                    if (value.startPort && value.pol) terminalToPolMap[value.startPort] = value.pol;
                });
            }

            // Format Rows
            angular.forEach(voyageList, function(row) {
                if ((!row.pol || row.pol === '') && row.startPort) {
                    var foundPol = terminalToPolMap[row.startPort];
                    if (foundPol) row.pol = foundPol;
                }
                row.isActualVoyage = (row.flag === 'actualVoyage');
                row.isPlanVoyage = (row.flag === 'planVoyage');
            });

//            angular.forEach(data.agentList, function(value, key) {
//                $scope.employeeList.push(value);
//            })
            $scope.voyageDataByCycle[cycleId] = calculateHierarchicalRowSpans(voyageList);

        }).error(function(err) {
            console.error("Error fetching schedule for cycle: ", cycleId);
            $scope.voyageDataByCycle[cycleId] = [];
        });
    }
    
    function calculateHierarchicalRowSpans(dataArray) {
        if (!dataArray || dataArray.length === 0) return dataArray;

        for (var i = dataArray.length - 1; i >= 0; i--) {
            var current = dataArray[i];
            current.rowspans = { cycle: 1, service: 1, vessel: 1, voyage: 1 };
            current.hidden = { cycle: false, service: false, vessel: false, voyage: false };

            if (i === dataArray.length - 1) continue; 

            var next = dataArray[i + 1];

            // Hierarchical checks: A child column only merges if its parent columns also match.
            var sameCycle = current.cycleCode === next.cycleCode;
            var sameService = sameCycle && current.serviceCode === next.serviceCode;
            var sameVessel = sameService && current.vesselCode === next.vesselCode;
            var sameVoyage = sameVessel && current.voyageId === next.voyageId;

            if (sameCycle) {
                current.rowspans.cycle += next.rowspans.cycle;
                next.hidden.cycle = true;
            }
            if (sameService) {
                current.rowspans.service += next.rowspans.service;
                next.hidden.service = true;
            }
            if (sameVessel) {
                current.rowspans.vessel += next.rowspans.vessel;
                next.hidden.vessel = true;
            }
            if (sameVoyage) {
                current.rowspans.voyage += next.rowspans.voyage;
                next.hidden.voyage = true;
            }
        }
        return dataArray;
    }
    
    $scope.exportData = function() {

        var combinedExportData = [];

        var sortedCycles = Object.keys($scope.voyageDataByCycle).sort();

        angular.forEach(sortedCycles, function(cycleKey) {
            var cycleRows = $scope.voyageDataByCycle[cycleKey];

            if (cycleRows && cycleRows.length > 0) {
                combinedExportData = combinedExportData.concat(cycleRows);
            }
        });

        if (combinedExportData.length === 0) {
            console.warn("No data available to export.");
            return;
        }
        
        
        var objWholeData = {
                /*'vesselScheduleList' : $scope.vesselHeader,*/
                'voyageScheduleDtlList' : combinedExportData
            };

        $http({
            method: 'post',
            url: 'voyage/scheduleVoyage/exportExcelIMR',
            data:objWholeData,
        }).success(function(response) {
        	
        	$("#tbPdfExport").bind('click', function() {
                // alert('clicked');
                isExported = true;
            });
            $('#tbPdfExport').simulateClick('click');
        	
            console.log("Export successful");
        }).error(function(err) {
            console.error("Export failed");
        });
    };
    
    
    
    
    
    
    
    $scope.getDropdownvalue();
    
    $scope.isChangeMode = false;

    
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
    
    var voyageIdentity = '';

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
    
    //Update
    
    $scope.updateScheduleData = function() {
        var allDataToUpdate = [];
        
        angular.forEach($scope.voyageDataByCycle, function(rows) {
            allDataToUpdate = allDataToUpdate.concat(rows);
        });

        if (allDataToUpdate.length === 0) {
            logger.logError("No data found to update.");
            return;
        }

        $http.post('voyage/scheduleVoyage/updateIMRSchedule', allDataToUpdate)
            .success(function(response) {
                if (response === true || response.success) {
                    logger.logSuccess("Schedule Updated Successfully!");
                } else {
                    logger.logError("Failed to update schedule.");
                }
            }).error(function() {
                logger.logError("Error occurred while updating.");
            });
    };
    
    //Send Mail
    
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
    
//    $scope.sendMail = function() {
//    	if (isExported) {
//
//        ngDialog.open({
//            template : 'myModalContent',
//            scope : $scope,
//            filter : $filter
//        });
//        
//    	} else {
//            logger.logError("Please Export Excel");
//        }
//    }
   	
   	$scope.sendMail = function() {
   	    if (isExported) {
   	        // Refresh the service list right before opening the popup
   	        $http.get('voyage/scheduleVoyage/getService').success(function(datas) {
   	            $scope.serviceList1 = datas[0] || [];
   	            
   	            ngDialog.open({
   	                template : 'myModalContent',
   	                scope : $scope,
   	                filter : $filter
   	            });
   	        });
   	    } else {
   	        logger.logError("Please Export Excel");
   	    }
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
            if (isValidEmail && $scope.checkedEmpList.length > 0) {
                
                var combinedExportData = [];
                angular.forEach($scope.voyageDataByCycle, function(rows) {
                    combinedExportData = combinedExportData.concat(rows);
                });

                var sCode = (typeof $scope.vesselHeader.serviceCode === 'object') 
                            ? $scope.vesselHeader.serviceCode.id 
                            : $scope.vesselHeader.serviceCode;

                var req = {
                    employeeList: $scope.checkedEmpList,
                    serviceCode: sCode, 
                  //  combinedData: combinedExportData
                };

                $http.post('voyage/scheduleVoyage/sendMailIMR', req).success(function(data) {
                    if (data == true) {
                        ngDialog.closeAll();
                        logger.logSuccess('IMR Service Mail Sent Successfully.');
                    } else {
                        logger.logError('Mail failed to send.');
                    }
                });
            } else {
                logger.logError("Please select recipients with valid email IDs");
            }
        } else {
            logger.logError("Please Export Excel first");
        }
    };
    

    $scope.recalculateSchedule = function(cycleId, index, fieldChanged) {

        var rows = $scope.voyageDataByCycle[cycleId];
        if (!rows || !rows[index]) return;

        var format = "DD/MM/YYYY HH:mm";
        var row = rows[index];

        var berthMins = (parseInt(row.berthingHour || 0) * 60) +
                        parseInt(row.berthingMin || 0);

        var stayMins = (parseInt(row.portHour || 0) * 60) +
                       parseInt(row.portMin || 0);

        if (fieldChanged === 'eta') {

            let mEta = moment(row.eta, format);
            if (!mEta.isValid()) return;

            row.etb = mEta.clone().add(berthMins, 'minutes').format(format);
            row.ets = moment(row.etb, format).add(stayMins, 'minutes').format(format);
        }

        else if (fieldChanged === 'etb') {

            let mEtb = moment(row.etb, format);
            if (!mEtb.isValid()) return;

            row.ets = mEtb.clone().add(stayMins, 'minutes').format(format);
        }

        else if (fieldChanged === 'ets') {
            // ETS is final override
        }

        else if (fieldChanged === 'berth' || fieldChanged === 'port') {

            // recalc based on ETA always
            let mEta = moment(row.eta, format);
            if (!mEta.isValid()) return;

            row.etb = mEta.clone().add(berthMins, 'minutes').format(format);
            row.ets = moment(row.etb, format).add(stayMins, 'minutes').format(format);
        }

        // =========================
        // 🔥 CASCADE FORWARD ONLY
        // =========================

        var vessel = row.vesselCode;
        var voyage = row.voyageId;

        for (var i = index; i < rows.length - 1; i++) {

            var curr = rows[i];
            var next = rows[i + 1];

            if (next.vesselCode !== vessel || next.voyageId !== voyage) break;

            let mCurrETS = moment(curr.ets, format);
            if (!mCurrETS.isValid()) continue;

            let steamMins =
                (parseInt(curr.steamingHour || 0) * 60) +
                parseInt(curr.steamingMin || 0);

            next.eta = mCurrETS.clone().add(steamMins, 'minutes').format(format);

            let nextBerth =
                (parseInt(next.berthingHour || 0) * 60) +
                parseInt(next.berthingMin || 0);

            let nextStay =
                (parseInt(next.portHour || 0) * 60) +
                parseInt(next.portMin || 0);

            let mNextEta = moment(next.eta, format);

            next.etb = mNextEta.clone().add(nextBerth, 'minutes').format(format);
            next.ets = moment(next.etb, format).add(nextStay, 'minutes').format(format);
        }
    };
    
    $scope.serviceList1=[];
    $http.get('voyage/scheduleVoyage/getService').success(function(datas) {
        $scope.serviceList1 = datas[0] || []; 
    }).error(function(data) {
        logger.logError("Error fetching service list");
    });
    
    
    $scope.onServiceChange = function () {

        if (!$scope.mailData.selectedService) {
            $scope.employeeList = [];
            return;
        }

        var serviceCode = $scope.mailData.selectedService;

        $http.get('voyage/scheduleVoyage/getEmailByService', {
            params: { service_code: serviceCode }
        }).success(function (data) {

        	angular.forEach(data.agentList, function(value, key) {
                $scope.employeeList.push(value);
            })

        }).error(function () {
            logger.logError("Error fetching employees for selected service");
        });
    };
    
});

