
'use strict';
app.controller('TransQuotEditCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService,$stateParams) {
    $scope.transQuot = {
            currencyCode : '',
            exchangeRate : '',
            paymentMode : '',
            dataOfIssue : '',
            remarks : '',
            paymentTerms : '',
            mlo : '',
            mloCode : '',
            payerCode : '',
            charges : [],
            quotationType : '',
            vessel : '',
            voyage : ''
        }
        $scope.foos = [ 1, 2, 3, 4, 5, 6 ];
        $scope.edit = true;
        $scope.tables = [];
        $scope.container = [];
        $scope.surcharge = [];
        $scope.mloMaster = [];
        $scope.defaultdata = [];
        $scope.transQuot.currencyCode = "USD";
        $scope.transQuot.exchangeRate = "1";
        $scope.transQuot.paymentMode = "Day";

        $scope.sectorList = [];
        $scope.columnType = [];
        $scope.surchargesData = [];
        $scope.surchargesData1 = [];
        $scope.surchargesData2 = [];
        $scope.surchargesData3 = [];

        $('#dataOfIssuesDate').datetimepicker({
            format : 'DD/MM/YYYY'
        })
        var today = new Date();
        var dd = today.getDate();
        var mm = today.getMonth() + 1;

        var yyyy = today.getFullYear();
        if (dd < 10) {
            dd = '0' + dd
        }
        if (mm < 10) {
            mm = '0' + mm
        }
        var today = dd + '/' + mm + '/' + yyyy;
        $scope.transQuot.dataOfIssues = today;

        $scope.doubleshowTable = function(index, row) {
            var error = [];
            var pol = $('#pol' + index).selectivity('val');
            var fpod = $('#fpod' + index).selectivity('val');
            angular.forEach($scope.transQuot.charges[0].chargesDetails[0].potList, function(potList, idx) {
                var pot = $('#pot' + idx + index).selectivity('val');
                if (pot == "" || pot == null) {
                    error.push("pot");
                }
            })
            var n = $("#handsondiv" + index).css("display");
            if (n == 'none') {
                if (error.length < 1 && pol != "" && pol != null && fpod != "" && fpod != null) {
                    $scope.handsontableChanges(row, index);
                    $("#handsondiv" + index).css("display", "block");
                    $scope.addindex = index;
                } else {
                    logger.logError("Please Select POL ,POT and FPOD");
                }

            } else if (n == 'block') {

                $("#handsondiv" + index).css("display", "none");
            }

        }
        $scope.removeHandsonchange = function(data, port) {
            var list = [];
            angular.forEach(data, function(row, index) {
                if (row.Type != null) {
                    if (row.Type.indexOf("THC AT") == -1) {
                        list.push(row);
                    }
                } else {
                    list.push(row);
                }

            });
            return list;
        }
        $scope.id = $stateParams.quotationId;
        $scope.addHandsonchange = function(data, port) {

            var filtereslab = $filter('filter')($scope.portList, {
                portCode : port
            });
            console.log()
            var value = "THC AT " + filtereslab[0].portDesc;
            var exist = false;
            var list = [];
            angular.forEach(data, function(row, index) {
                if (row.Type != null) {
                    if (row.Type.indexOf("THC AT") == -1) {
                        list.push(row);
                    }
                } else {
                    list.push(row);
                }

            });

            if ($scope.getSurchargeNOTDefault.indexOf(value) != -1) {
                var newdate = {
                    "Type" : value,
                    "M20" : 0.0,
                    "M40" : 0.0,
                    "M45" : 0.0,
                    "D20" : 0.0,
                    "D40" : 0.0,
                    "D45" : 0.0,
                    "OOG20" : 0.0,
                    "OOG40" : 0.0,
                    "RI20" : 0.0,
                    "RI40" : 0.0
                }
                list[list.length - 1] = newdate;
            }

            return list;
        }
        $scope.handsontableChanges = function(row, index) {
            var pol = $('#pol' + index).selectivity('val');
            var fpod = $('#fpod' + index).selectivity('val');
            var pot0 = $('#pot0' + index).selectivity('val');
            var potlast = $('#pot' + row.potList.length - 1 + index).selectivity('val');
            if (pol != "" && pol != null && pot0 != "" && pot0 != null) {
                var data = $scope.container;
                var colHeaderList = $("#handson" + 0 + "" + index).handsontable("getColHeader");
                colHeaderList[0] = "TYPE OF CHARGES (" + pol + '-' + pot0 + ")";
                $("#handson0" + index).handsontable("updateSettings", {
                    colHeaders : colHeaderList
                });

                if (row.termsofshipment == 'CY/FO') {
                    $("#handson0" + index).handsontable("loadData", $scope.addHandsonchange($("#handson0" + index).handsontable("getData"), pol));
                } else if (row.termsofshipment == 'FI/CY') {
                    $("#handson0" + index).handsontable("loadData", $scope.addHandsonchange($("#handson0" + index).handsontable("getData"), pot0));
                } else {
                    $("#handson0" + index).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + index).handsontable("getData"), pot0));
                }

            }

            if (fpod != "" && fpod != null && potlast != "" && potlast != null) {
                var len = row.potList.length - 1;
                var potlast = $('#pot' + len + index).selectivity('val');

                var data = $scope.container;
                var colHeaderList = $("#handson" + row.potList.length + "" + index).handsontable("getColHeader");
                colHeaderList[0] = "TYPE OF CHARGES (" + potlast + '-' + fpod + ")";
                $("#handson" + row.potList.length + "" + index).handsontable("updateSettings", {
                    colHeaders : colHeaderList
                });

                if (row.termsofshipment == 'CY/FO') {
                    $("#handson" + row.potList.length + "" + index).handsontable("loadData", $scope.addHandsonchange($("#handson" + row.potList.length + "" + index).handsontable("getData"), potlast));
                } else if (row.termsofshipment == 'FI/CY') {
                    $("#handson" + row.potList.length + "" + index).handsontable("loadData", $scope.addHandsonchange($("#handson" + row.potList.length + "" + index).handsontable("getData"), fpod));
                } else {
                    $("#handson" + row.potList.length + "" + index).handsontable("loadData", $scope.removeHandsonchange($("#handson" + row.potList.length + "" + index).handsontable("getData"), fpod));
                }

            }
            angular.forEach(row.potList, function(potList, idx) {
                var surchargesData = 'surchargesData' + idx + "" + index;
                if (idx != row.potList.length - 1) {
                    var len = idx + 1;
                    var pot = $('#pot' + idx + index).selectivity('val');
                    var potlen = $('#pot' + len + index).selectivity('val');

                    if (pot != "" && pot != null && potlen != "" && potlen != null) {
                        idx = idx + 1;
                        var data = $scope.container;
                        var colHeaderList = $("#handson" + idx + "" + index).handsontable("getColHeader");
                        colHeaderList[0] = "TYPE OF CHARGES (" + pot + '-' + potlen + ")";
                        $("#handson" + idx + "" + index).handsontable("updateSettings", {
                            colHeaders : colHeaderList
                        });
                    }

                    if (row.termsofshipment == 'CY/FO') {
                        $("#handson" + idx + "" + index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + "" + index).handsontable("getData"), pot));
                    } else if (row.termsofshipment == 'FI/CY') {
                        $("#handson" + idx + "" + index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + "" + index).handsontable("getData"), potlen));
                    } else {
                        $("#handson" + idx + "" + index).handsontable("loadData", $scope.removeHandsonchange($("#handson" + idx + "" + index).handsontable("getData"), potlen));
                    }
                }

            });

        };
        $scope.loadTable = function() {
            var table = {
                potsize : 1
            };
           
            $http.get('app/TransQuot/getMloMaster').success(function(datas) {
                $scope.mloMaster = datas;
            }).error(function(data) {

            });

            $http.get('app/TransQuot/getVessel').success(function(datas) {
                $scope.vesselList = datas;
                $scope.defaultvesselList = angular.copy($scope.vesselList);

                $http.get('app/TransQuot/getVoyage').success(function(datas) {
                    $scope.voyageList = datas;
                    $scope.defaultvoyageList = angular.copy($scope.voyageList);

                    $http.get('app/commonUtility/getSector').success(function(datas) {
                        $scope.sectorList = datas.commonUtilityBean;

                        $http.get('app/TransQuot/handsonData').success(function(datas) {
                            if (datas.success == true) {
                                var data = datas.ldata;
                                $scope.surcharge = data[0].surchargeDefault;
                                $scope.surchargesData = data[0].surchargeDefault;
                                $scope.defaultdata = angular.copy($scope.surchargesData);
                                $scope.container = data[0].container;
                                $scope.getSurchargeNOTDefault = data[0].surcharge;    
                                $http.post('app/TransQuot/editQuotationDetails',$scope.id).success(function(datas) {
                                    $scope.transQuots=datas.lTransQuotBean[0];
                                    var obj=$filter('filter')($scope.mloMaster,{mloName:  $scope.transQuots.mloCode,payername : $scope.transQuots.payerCode});                                   
                                    $scope.mloname = obj[0].id;
                                    $scope.transQuot.mlo=obj[0];
                                    $scope.transQuot.dataOfIssues = $scope.transQuots.dataOfIssue;                                    
                                    $scope.transQuot.payerName= $scope.transQuots.payerCode;                                   
                                    $scope.transQuot.paymentMode= $scope.transQuots.paymentMode;
                                    $scope.transQuot.paymentTerms= $scope.transQuots.paymentTerms;  
                                    $scope.transQuot.remarks= $scope.transQuots.remarks;
                                    $scope.transQuot.quotationType= $scope.transQuots.quotationType;
                                    var obj=$filter('filter')($scope.vesselList,{id:  $scope.transQuots.vessel});
                                    $scope.vessel=obj[0].id;
                                     $scope.transQuot.vessel=obj[0];
                                    
                                   
                                    $scope.transQuot.charges=[{chargesDetails:[]}]
                                    angular.forEach($scope.transQuots.charges[0].chargesDetails, function(chargesDetail, index) {
                                        
                                        $('#subValidToDate'+index).datetimepicker({
                                            format : 'DD/MM/YYYY'
                                        })
                                        $("#subValidToDate"+index).on("dp.change", function(e) {
                                            var from = $("#subValidfrom0").val();
                                            var date = from.split("/");
                                            from = new Date(date[2], date[1] - 1, date[0]);
                                            var to = e.date._d;
                                            if (to < from) {
                                                logger.logError("Please Select Valid To greater then  Valid From");
                                                $("#subValidTo"+index).val('')
                                            }

                                        });
                                        $('#subValidfromDate'+index).datetimepicker({
                                            format : 'DD/MM/YYYY'
                                        })
                                        $("#subValidfromDate"+index).on("dp.change", function(e) {
                                            var to = $("#subValidTo"+index).val();
                                            var date = to.split("/");
                                            to = new Date(date[2], date[1] - 1, date[0]);

                                            var from = e.date._d;
                                            if (to < from) {
                                                logger.logError("Please Select Valid From less then  Valid To");
                                                $("#subValidfrom"+index).val('')
                                            }

                                        });
                                        var table =  {
                                                select : '',
                                                termsofshipment:chargesDetail.termsofshipment,
                                                service : chargesDetail.sectorCode,
                                                pol : chargesDetail.pol,
                                                potList:chargesDetail.potList,
                                                fpod : chargesDetail.pod,
                                                subValidfrom : new Date(),
                                                subValidTo : new Date(),
                                                subValidfroms :chargesDetail.validFrom,
                                                subValidTos : chargesDetail.validTill,
                                                dateFrom : 'subValidfrom' + index,
                                                dateTo : 'subValidTo' + index,               
                                                rowheader : [],
                                                handson:chargesDetail.handson
                                            }
                                            var size=[];
                                            $scope.transQuot.charges[0].chargesDetails.push(table);
                                            $http.get('app/TransQuot/getPort').success(function(datas) {
                                                $scope.portList = datas;
                                                if(index==0){
                                                    var obj=$filter('filter')($scope.voyageList,{id:  $scope.transQuots.voyage});
                                                    $scope.voyage=obj[0].id;
                                                    $scope.transQuot.voyage=obj[0];
                                                }
                                            $('#pol'+index).selectivity({
                                                allowClear : true,
                                                items : $scope.portList,
                                                placeholder : '',
                                                showSearchInputInDropdown : false
                                            }).on('selectivity-selected', function(obj) {
                                                var pol = obj.id;
                                                var error = [];
                                                var result = false;
                                                var fpod = $('#fpod'+index).selectivity('val');
                                                if (pol != "" && pol != null) {
                                                    angular.forEach($scope.transQuot.charges[0].chargesDetails[index].potList, function(potList, idx) {
                                                        var pot = $('#pot' + idx + index).selectivity('val');
                                                        if (pot != "" && pot != null) {
                                                            if (pol == pot) {
                                                                error.push('error');
                                                            }

                                                        }
                                                    })

                                                    if (fpod != "" && fpod != null) {
                                                        if (fpod == pol) {
                                                            pol = "";
                                                            error.push('error');
                                                        }
                                                    }
                                                }

                                                if (error.length > 0) {
                                                    logger.logError("Please select different POL ,POT and FPOD");
                                                    $('#pol'+index).selectivity('val', '');
                                                    result = false;

                                                } else {
                                                    result = true;
                                                }

                                                return result;

                                            });
                                            
                                            $('#fpod'+index).selectivity({
                                                allowClear : true,
                                                items : $scope.portList,
                                                placeholder : '',
                                                showSearchInputInDropdown : false
                                            }).on('selectivity-selected', function(obj) {
                                                var fpod = obj.id;
                                                var error = [];
                                                var result = false;
                                                var pol = $('#pol'+index).selectivity('val');
                                                if (fpod != "" && fpod != null) {
                                                    angular.forEach($scope.transQuot.charges[0].chargesDetails[index].potList, function(potList, idx) {
                                                        var pot = $('#pot' + idx + index).selectivity('val');
                                                        if (pot != "" && pot != null) {
                                                            if (fpod == pot) {
                                                                error.push('error');
                                                            }

                                                        }
                                                    })

                                                    if (pol != "" && pol != null) {
                                                        if (fpod == pol) {
                                                            error.push('error');
                                                        }
                                                    }

                                                }
                                                if (error.length > 0) {
                                                    logger.logError("Please select different POL ,POT and FPOD");
                                                    $('#fpod'+index).selectivity('val', '');
                                                    result = false;

                                                } else {
                                                    result = true;
                                                }

                                                return result;

                                            });
                                       var   serviceList=chargesDetail.serviceList;
                                            hideActivePapers('0'+index, 'handson', chargesDetail.handson[0]['handson0'+index],
                                                    $scope.container,chargesDetail.potList);
                                            $('#handson0'+index).css("z-index", 999999);
                                            var total= angular.copy($scope.container);
                                            total[0]="TYPE OF CHARGES (TOTAL)";
                                            $('#service0'+index).selectivity({
                                                allowClear : true,
                                                items : $scope.sectorList,
                                                placeholder : '',
                                                showSearchInputInDropdown : false
                                            })
                                            if(serviceList.length>=1){                                            
                                              
                                                $('#service0'+index).selectivity('val',serviceList[0]);
                                            }
                                         
                                            
                                            hideActivePapers(index, 'handsonresult', [], total, chargesDetail.potList);
                                            angular.forEach(chargesDetail.potList, function(potList, idx) {
                                             
                                              var idxs=idx+1;
                                                $('#service'+idxs+""+index).selectivity({
                                                  allowClear : true,
                                                  items : $scope.sectorList,
                                                  placeholder : '',
                                                  showSearchInputInDropdown : false
                                              })
                                              
                                              if(serviceList.length>=idxs){                                            
                                                  
                                                  $('#service'+idxs+index).selectivity('val',serviceList[idxs]);
                                              }
                                           
                                              
                                                $('#handson'+idxs+""+index).css("z-index", $('#handson'+idxs+""+index).css("z-index")-1000);
                                                hideActivePapers(idxs+""+index, 'handson', chargesDetail.handson[0]['handson'+idxs+""+index], 
                                                        $scope.container,chargesDetail.potList);
                                                
                                                $('#pot'+idx+index).selectivity({
                                                    allowClear : true,
                                                    items : $scope.portList,
                                                    placeholder : '',
                                                    showSearchInputInDropdown : false
                                                }).on('selectivity-selected', function(obj) {
                                                    var pot00 = obj.id;
                                                    var error = [];
                                                    var result = false;
                                                    var pol = $('#pol'+index).selectivity('val');
                                                    var fpod = $('#fpod'+index).selectivity('val');
                                                    if (pot00 != "" && pot00 != null) {
                                                        angular.forEach($scope.transQuot.charges[0].chargesDetails[index].potList, function(potList, idx) {
                                                            var pot = $('#pot' + idx + index).selectivity('val');
                                                            if (idx != 0) {
                                                                if (pot != "" && pot != null) {
                                                                    if (pot00 == pot) {
                                                                        error.push('error');
                                                                    }

                                                                }
                                                            }

                                                        })

                                                        if (pol != "" && pol != null) {
                                                            if (pot00 == pol) {
                                                                error.push('error');
                                                            }
                                                        }
                                                        if (fpod != "" && fpod != null) {
                                                            if (pot00 == fpod) {
                                                                error.push('error');
                                                            }
                                                        }

                                                    }
                                                    if (error.length > 0) {
                                                        logger.logError("Please select different POL ,POT and FPOD");
                                                        $('#pot'+idx+index).selectivity('val', '');
                                                        result = false;

                                                    } else {
                                                        result = true;
                                                    }

                                                    return result;

                                                });
                                                var pot = $filter('filter')($scope.portList, {
                                                    portCode : potList.pot
                                                });
                                                $('#pot'+idx+index).selectivity('val',pot[0].id);
                                               
                                            });
                                            var pol = $filter('filter')($scope.portList, {
                                                portCode : chargesDetail.pol
                                            });
                                            var fpod = $filter('filter')($scope.portList, {
                                                portCode : chargesDetail.fpod
                                            });
                                          
                                            $('#pol'+index).selectivity('val',pol[0].id);
                                            $('#fpod'+index).selectivity('val',fpod[0].id);
                                            }).error(function(data) {

                                            });

                                    });
                                    
                                    
                                }).error(function(data) {

                                });
                          /*     

                                var total = angular.copy($scope.container);
                                total[0] = "TYPE OF CHARGES (TOTAL)";
                                hideActivePapers("0", 'handsonresult', [], total, $scope.transQuot.charges[0].chargesDetails[0].potList);
                                $('#handson00').css("z-index", 999999);
                                angular.forEach($scope.transQuot.charges[0].chargesDetails[0].potList, function(potList, index) {
                                    var idx = index + 1;

                                    $('#handson' + idx + "0").css("z-index", $('#handson' + index + "0").css("z-index") - 1000);
                                    $scope["surchargesData" + index] = [];
                                    $scope["surchargesData" + index] = angular.copy($scope.surchargesData);
                                    ;
                                    hideActivePapers(idx + "0", 'handson', $scope["surchargesData" + index], angular.copy($scope.container), $scope.transQuot.charges[0].chargesDetails[0].potList);
                                });*/

                            }
                        }).error(function(data) {

                        });

                    }).error(function(data) {

                    });

                }).error(function(data) {

                });

            }).error(function(data) {

            });

            $scope.$watch('transQuot.mlo', function(newValue, oldValue) {
                if (newValue != '' && newValue != undefined) {
                    var list = angular.copy(newValue);
                    $scope.transQuot.payerName = list.payername;

                } else {
                    $scope.transQuot.payerName = '';
                }
            });

            $scope.$watch('transQuot.vessel', function(newValue, oldValue) {
                var tempvoyagelist = [];
                if (newValue != '' && newValue != undefined) {
                    $http.get('app/commonUtility/voyageList?vesselCode='+newValue.id).success(function(datas) {
                        $scope.voyageList = datas;
                    }).error(function(data) {

                    });

                    $scope.voyage = '';
                } else {
                    $scope.voyageList = $scope.defaultvoyageList;
                    $scope.voyage = '';
                    $scope.transQuot.voyage = ''
                }
            });
            $scope.$watch('vessel', function(newValue, oldValue) {
                if (newValue != '' && newValue != undefined) {

                } else {
                    $scope.voyage = '';
                    $scope.transQuot.voyage = ''
                }
            });
            $scope.$watch('transQuot.voyage', function(newValue, oldValue) {
                if (newValue != '' && newValue != undefined) {
                    var list = angular.copy($scope.defaultvesselList);

                    var obj = $filter('filter')($scope.defaultvesselList, {
                        id : newValue.vessel
                    });

                    $scope.vessel = newValue.vessel;

                } else {

                    $scope.vessel = '';
                    $scope.transQuot.vessel = '';
                    $scope.voyageList = $scope.defaultvoyageList;
                }
            });
            $http.get('app/commonUtility/getSector').success(function(datas) {
                $scope.sectorList = datas.commonUtilityBean;
                $('#service00').selectivity({
                    allowClear : true,
                    items : $scope.sectorList,
                    placeholder : ''
                })
                  $('#service10').selectivity({
                    allowClear : true,
                    items : $scope.sectorList,
                    placeholder : ''
                })
            }).error(function(data) {

            });

            
        }
        
        
        $scope.onSelectVessel = function($item) {
            $scope.voyageList = [];
            $http.post('app/portTariffDetails/voyage', $item).success(function(datas) {
                $scope.voyageList = datas.lPortTariffBean;
            }).error(function(data) {

            });
        };
        $scope.addRow = function(tables) {

            var len = tables.chargesDetails.length;
            var table = {
                select : '',
                service : '',
                pol : '',
                potList : [ {
                    pot : ''
                } ],
                fpod : '',
                subValidfrom : new Date(),
                subValidTo : new Date(),
                subValidfroms : '',
                subValidTos : '',
                dateFrom : 'subValidfrom' + len,
                dateTo : 'subValidTo' + len,
                rowheader : []
            };
            tables.chargesDetails.push(table);
            $http.get('app/TransQuot/handsonData').success(function(datas) {
                if (datas.success == true) {
                    var data = datas.ldata;
                    $scope.surcharge = data[0].surchargeDefault;
                    $scope.surchargesData = data[0].surchargeDefault;
                    $scope.defaultdata = angular.copy($scope.surchargesData);
                    $scope.container = data[0].container;
                    $scope.getSurchargeNOTDefault = data[0].surcharge;

                    
                    $('#service0'+len).selectivity({
                        allowClear : true,
                        items : $scope.sectorList,
                        placeholder : '',
                        showSearchInputInDropdown : false
                    })
                      $('#service1'+len).selectivity({
                        allowClear : true,
                        items : $scope.sectorList,
                        placeholder : '',
                        showSearchInputInDropdown : false
                    })
                    
                    $('#subValidToDate' + len).datetimepicker({
                        format : 'DD/MM/YYYY'
                    })
                    $("#subValidToDate" + len).on("dp.change", function(e) {
                        var from = $("#subValidfrom"+len).val();
                        var date = from.split("/");
                        from = new Date(date[2], date[1] - 1, date[0]);
                        var to = e.date._d;
                        if (to < from) {
                            logger.logError("Please Select Valid To greater then  Valid From");
                            $("#subValidTo" + len).val('')
                        }

                    });
                    $('#subValidfromDate' + len).datetimepicker({
                        format : 'DD/MM/YYYY'
                    })
                    $("#subValidfromDate" + len).on("dp.change", function(e) {
                        var to = $("#subValidTo"+len).val();
                        var date = to.split("/");
                        to = new Date(date[2], date[1] - 1, date[0]);

                        var from = e.date._d;
                        if (to < from) {
                            logger.logError("Please Select Valid From less then  Valid To");
                            $("#subValidfrom" + len).val('')
                        }

                    });

                    $('#pol' + len).selectivity({
                        allowClear : true,
                        items : $scope.portList,
                        placeholder : '',
                        showSearchInputInDropdown : false
                    }).on('selectivity-selected', function(obj) {
                        var pol = obj.id;
                        var error = [];
                        var result = false;
                        var fpod = $('#fpod' + len).selectivity('val');
                        if (pol != "" && pol != null) {
                            angular.forEach($scope.transQuot.charges[0].chargesDetails[0].potList, function(potList, idx) {
                                var pot = $('#pot' + idx + ln).selectivity('val');
                                if (pot != "" && pot != null) {
                                    if (pol == pot) {
                                        error.push('error');
                                    }

                                }
                            })

                            if (fpod != "" && fpod != null) {
                                if (fpod == pol) {
                                    pol = "";
                                    error.push('error');
                                }
                            }
                        }

                        if (error.length > 0) {
                            logger.logError("Please select different POL ,POT and FPOD");
                            $('#pol' + len).selectivity('val', '');
                            result = false;

                        } else {
                            result = true;
                        }

                        return result;

                    });

                    $('#fpod' + len).selectivity({
                        allowClear : true,
                        items : $scope.portList,
                        placeholder : '',
                        showSearchInputInDropdown : false
                    }).on('selectivity-selected', function(obj) {
                        var fpod = obj.id;
                        var error = [];
                        var result = false;
                        var pol = $('#pol' + len).selectivity('val');
                        if (fpod != "" && fpod != null) {
                            angular.forEach($scope.transQuot.charges[0].chargesDetails[0].potList, function(potList, idx) {
                                var pot = $('#pot' + idx + ln).selectivity('val');
                                if (pot != "" && pot != null) {
                                    if (fpod == pot) {
                                        error.push('error');
                                    }

                                }
                            })

                            if (pol != "" && pol != null) {
                                if (fpod == pol) {
                                    error.push('error');
                                }
                            }

                        }
                        if (error.length > 0) {
                            logger.logError("Please select different POL ,POT and FPOD");
                            $('#fpod' + len).selectivity('val', '');
                            result = false;

                        } else {
                            result = true;
                        }

                        return result;

                    });

                    $('#pot0' + len).selectivity({
                        allowClear : true,
                        items : $scope.portList,
                        placeholder : '',
                        showSearchInputInDropdown : false
                    }).on('selectivity-selected', function(obj) {
                        var pot00 = obj.id;
                        var error = [];
                        var result = false;
                        var pol = $('#pol' + len).selectivity('val');
                        var fpod = $('#fpod' + len).selectivity('val');
                        if (pot00 != "" && pot00 != null) {
                            angular.forEach($scope.transQuot.charges[0].chargesDetails[0].potList, function(potList, idx) {
                                var pot = $('#pot' + idx + len).selectivity('val');
                                if (idx != 0) {
                                    if (pot != "" && pot != null) {
                                        if (pot00 == pot) {
                                            error.push('error');
                                        }

                                    }
                                }

                            })

                            if (pol != "" && pol != null) {
                                if (pot00 == pol) {
                                    error.push('error');
                                }
                            }
                            if (fpod != "" && fpod != null) {
                                if (pot00 == fpod) {
                                    error.push('error');
                                }
                            }

                        }
                        if (error.length > 0) {
                            logger.logError("Please select different POL ,POT and FPOD");
                            $('#pot0' + len).selectivity('val', '');
                            result = false;

                        } else {
                            result = true;
                        }

                        return result;

                    });

                    var ln = len - 1;
                    var total = angular.copy($scope.container);
                    total[0] = "TYPE OF CHARGES (TOTAL)";
                    hideActivePapers(0 + "" + len, 'handson', $scope.surchargesData, $scope.container, $scope.transQuot.charges[0].chargesDetails[len - 1].potList);
                    hideActivePapers(len, 'handsonresult', [], total, $scope.transQuot.charges[0].chargesDetails[len - 1].potList);

                    $('#handson0' + len).css("z-index", 999999);
                    angular.forEach($scope.transQuot.charges[0].chargesDetails[len - 1].potList, function(potList, index) {
                        var idx = index + 1;

                        var surchargesData = 'surchargesData' + index;
                        $('#handson' + idx + "" + len).css("z-index", $('#handson' + index + "" + len).css("z-index") - 1000);

                        $scope["surchargesData" + index] = [];
                        $scope["surchargesData" + index] = angular.copy($scope.surchargesData);

                        hideActivePapers(idx + "" + len, 'handson', $scope["surchargesData" + index], $scope.container, $scope.transQuot.charges[0].chargesDetails[len - 1].potList);

                    })

                    $scope.$apply();

                }
            }).error(function(data) {

            });
       
            var size = [];
            angular.forEach($scope.transQuot.charges[0].chargesDetails, function(rows, index) {
                var data = $scope.transQuot.charges[0].chargesDetails;
                size.push(data[index].potList.length);

            });

            tables.potsize = Math.max.apply(Math, size);
            

        };

        $scope.loadTable();

        $scope.addPort = function(portList, indx, table) {

            var lenth = portList.length;
            var len = lenth - 1;
            var pot = $('#pot' + len + indx).selectivity('data');

            if (pot != null && pot.portCode != "" && pot.portCode != undefined) {
                portList.push({
                    pot : ''
                });

                // $timeout(function() {

                var idx = portList.length;
                var surchargesData = 'surchargesData' + portList.length;

                $http.get('app/TransQuot/getSurchargeDefault').success(function(datas) {
                    $scope["surchargesData" + portList.length] = [];
                    $scope["surchargesData" + portList.length] = datas;
                   var service=lenth+1;
                    $('#service'+service+indx).selectivity({
                        allowClear : true,
                        items : $scope.sectorList,
                        placeholder : '',
                        showSearchInputInDropdown : false
                    })
                   
                    $('#pot' + lenth + indx).selectivity({
                        allowClear : true,
                        items : $scope.portList,
                        placeholder : '',
                        showSearchInputInDropdown : false
                    }).on('selectivity-selected', function(obj) {
                        var pot00 = obj.id;
                        var error = [];
                        var result = false;
                        var pol = $('#pol' + indx).selectivity('val');
                        var fpod = $('#fpod' + indx).selectivity('val');
                        if (pot00 != "" && pot00 != null) {
                            angular.forEach($scope.transQuot.charges[0].chargesDetails[0].potList, function(potList, idx) {
                                var pot = $('#pot' + idx + indx).selectivity('val');
                                if (idx != lenth) {
                                    if (pot != "" && pot != null) {
                                        if (pot00 == pot) {
                                            error.push('error');
                                        }

                                    }
                                }

                            })

                            if (pol != "" && pol != null) {
                                if (pot00 == pol) {
                                    error.push('error');
                                }
                            }
                            if (fpod != "" && fpod != null) {
                                if (pot00 == fpod) {
                                    error.push('error');
                                }
                            }

                        }
                        if (error.length > 0) {
                            logger.logError("Please select different POL ,POT and FPOD");
                            $('#pot' + lenth + indx).selectivity('val', '');
                            result = false;

                        } else {
                            result = true;
                        }

                        return result;

                    });
                    hideActivePapers(idx + "" + indx, 'handson', $scope["surchargesData" + portList.length], $scope.container, portList);

                }).error(function(data) {

                });

                // $scope.$apply();
                // }, 1000);

                var size = [];
                angular.forEach($scope.transQuot.charges[0].chargesDetails, function(rows, index) {
                    var data = $scope.transQuot.charges[0].chargesDetails;
                    size.push(data[index].potList.length);

                });
                console.log(Math.max.apply(Math, size));
                table.potsize = Math.max.apply(Math, size);
                ;

            } else {
                logger.logError("Please select last  POT");
            }
        };

        $scope.onSelectPart = function($item, $model, $label) {
            $scope.transQuot.payerName = $item.payername;

        };

        $scope.onSelectPartwithDrop = function(item) {
            $scope.transQuot.payerName = item.payername;

        };
        $scope.getNumber = function(size, len) {

            var l = size - len, a = [];
            for (var i = 0; i < l; i++) {
                a.push(i);
            }
            return a;
        }

        $scope.onSubmit = function(transQuotForm, trandQuot) {
            
            var s1 = "";
            $scope.validated = true;
            s1 += "<h6>Enter The Following Invalid Fields</h6>";
            "<ul>"
            var error = [];
            trandQuot.dataOfIssues = $('#dataOfIssues').val();
            

            if(trandQuot.dataOfIssues =='' || trandQuot.dataOfIssues ==undefined || trandQuot.dataOfIssues ==null){
                s1 += "<li>Date of Issue!</li>";
                error.push('Date of Issue');
            
        }if(trandQuot.mlo =='' || trandQuot.mlo ==undefined || trandQuot.mlo ==null){
                s1 += "<li>MLO!</li>";
                error.push('MLO');
            }
            if (transQuotForm.paymentTerms.$invalid) {
                s1 += "<li>Payment Terms!</li>";
                error.push('Payment Terms');
            }
            if (transQuotForm.quotationType.$invalid) {
                s1 += "<li>Quotation Type!</li>";
                error.push('Quotation Type');
            }
            if (trandQuot.quotationType != 'oneOff' && trandQuot.quotationType != '' && trandQuot.quotationType != undefined) {

                if (trandQuot.vessel == '' || trandQuot.vessel == undefined) {            
                    s1 += "<li>Vessel!</li>";
                    error.push('Vessel');
                }
                if (trandQuot.voyage == '' || trandQuot.voyage == undefined) {               
                    s1 += "<li>Voyage!</li>";
                    error.push('Voyage');
                }
            }

            if (error.length>0) {
                "</ul>"
                logger.logError("\n" + s1);
                s1 = "";

            } else if (error.length==0) {
                var service=[];
                angular.forEach(trandQuot.charges[0].chargesDetails, function(row, index) {
                    var gtdata = JSON.stringify($("#handson0" + index).handsontable("getData"));
                    var gtJSON = JSON.parse(gtdata);
                    row['handson0' + index] = gtJSON;
                    service.push($('#service0'+index).selectivity('val'))
                  
                    row.pol=$('#pol'+index).selectivity('val');
                    row.fpod=$('#fpod'+index).selectivity('val');
                    angular.forEach(trandQuot.charges[0].chargesDetails[index].potList, function(potList, portindex) {
                        potList.pot=$('#pot'+portindex+index).selectivity('val')
                        portindex = portindex + 1;
                        var gtdata = JSON.stringify($("#handson" + portindex + index).handsontable("getData"));
                        var gtJSON = JSON.parse(gtdata);
                        row['handson' + portindex + index] = gtJSON;
                        service.push($('#service'+portindex+index).selectivity('val'));
                    });


                    row.subValidfroms = $('#subValidfrom' + index).val();
                    row.subValidTos = $('#subValidTo' + index).val();
                    row.subValidTo = $filter('date')(row.subValidTos, 'dd/MM/yyyy');
                    row.subValidfrom = $filter('date')(row.subValidfroms, 'dd/MM/yyyy');
                    row['service']=service;


                });
               
                trandQuot.mloCode = trandQuot.mlo.mloCode;
                trandQuot.payerCode = trandQuot.mlo.payerCode;
                trandQuot.mlo='';
                trandQuot.vessel=trandQuot.vessel.id;
                trandQuot.voyage=trandQuot.voyage.id;
                console.log($('#dataOfIssues').val());
                console.log($scope.dataOfIssues);
                trandQuot.dataOfIssue = $filter('date')(trandQuot.dataOfIssues, 'dd-MM-yyyy');

                console.log(trandQuot);
                trandQuot.quotationNo=$stateParams.quotationId;
                $http.post('app/TransQuot/updateQuotation', trandQuot).success(function(data) {
                    logger.logSuccess("Data Updated Successfully");
                    $location.path('/transhQuotList/view/' + data.lTransQuotBean[0].quotationNo);
                    console.log(data)

                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            }

        }
        $scope.onChangeService = function(service, index, row) {
            row.pol = "";
            row.fpod = "";
            $scope['polList' + index] = [];
            $scope['potList' + index] = [];
            $scope['fpodList' + index] = [];

            angular.forEach(row.potList, function(potList, idx) {
                potList.pot = "";
            });

            console.log(service);
            console.log(index);
            $http.post('app/TransQuot/getServicePort', service).success(function(data) {
                console.log(data);
                $scope['polList' + index] = data;
                $scope['potList' + index] = data;
                $scope['fpodList' + index] = data;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });

        }

        function hideActivePapers(index, handsontable, data, container, potList) {

            var hot = $("#" + handsontable + "" + index).handsontable({
                data : data,
                fillHandle : false,

                minSpareRows : 1,
                colHeaders : [ "TYPE OF CHARGES", "M20", "M40", "M45", "D20", "D40", "D45", "OOG20", "OOG40", "RI20", "RI40" ],
                colWidths : [ 300, 90, 90, 90, 90, 90, 90, 90, 80, 80, 80, 80 ],
                columns : [ {
                    /* "readOnly" : true, */
                    "data" : "Type",
                    "type" : 'autocomplete',
                    "source" : $scope.getSurchargeNOTDefault,
                    "strict" : false
                }, {
                    "data" : "M20",
                    "format" : "0.0",
                    "type" : "numeric",
                    "default" : 0.0
                }, {
                    "data" : "M40",
                    "format" : "0.0",
                    "type" : "numeric"
                }, {
                    "data" : "M45",
                    "format" : "0.0",
                    "type" : "numeric"
                }, {
                    "data" : "D20",
                    "format" : "0.0",
                    "type" : "numeric"
                }, {
                    "data" : "D40",
                    "format" : "0.0",
                    "type" : "numeric"
                }, {
                    "data" : "D45",
                    "format" : "0.0",
                    "type" : "numeric"
                }/*
                     * , { "data" : "R20", "format" : "0.0", "type" : "numeric" }, {
                     * "data" : "R40", "format" : "0.0", "type" : "numeric" }
                     */, {
                    "data" : "OOG20",
                    "format" : "0.0",
                    "type" : "numeric"
                }, {
                    "data" : "OOG40",
                    "format" : "0.0",
                    "type" : "numeric"
                }, {
                    "data" : "RI20",
                    "format" : "0.0",
                    "type" : "numeric"
                }, {
                    "data" : "RI40",
                    "format" : "0.0",
                    "type" : "numeric"
                } ],
                autoWrapRow : true,
                contextMenu : true,
                onChange : function(changes, source) {
                    console.log(index.length);
                    /*
                     * if (source === 'convert') return;
                     */

                    if (index.length > 1) {
                        $scope.sumofhandson(potList, index.substr(1, 2));
                        source = 'convert';
                    }

                },

                afterChange : function(changes, source) {

                    if (source === 'convert')
                        return;

                    var r, g, b, hex, i = 0, len, value;
                    if (changes != null) {

                        value = changes[i][3];
                        console.log(i);
                        var columnHeader = changes[i][1];
                        var rownum = changes[i][0];

                        var columnnum = $("#" + handsontable + "" + index).handsontable("colToProp", changes[i][1])
                        var rowHeader = $("#" + handsontable + "" + index).handsontable("getDataAtCell", rownum, 0);
                        var newval = changes[i][3];
                        if (columnHeader == "M20") {
                            $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 2 * value, 'convert');
                            $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');

                        }

                        if (columnHeader == "D20") {
                            $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 2 * value, 'convert');
                            $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');

                        }

                        /*
                         * if (columnHeader == "R20") { $('#' + handsontable + '' +
                         * index).handsontable("setDataAtCell", rownum, 8, 2 *
                         * value, 'convert'); }
                         */

                        if (columnHeader == "OOG20") {
                            $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 8, 2 * value, 'convert');
                        }
                        if (columnHeader == "RI20") {
                            $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 10, 2 * value, 'convert');
                        }

                    }

                },
                cells : function(r, c, prop) {
                    var cellProperties = {};
                    // var row= 2;

                    var len = $scope.defaultdata.length;

                    for (var i = 0; i < len; i++) {
                        if (r === i && c === 0)
                            cellProperties.readOnly = true;
                    }

                    return cellProperties;
                }

            });

           

        }

        
        $scope.sumofhandson = function(potList, index) {
            var griddata = [];
            var resultdata = [];
            var first = [];
            griddata = $('#handson0' + '' + index).handsontable('getData');
            resultdata = angular.copy(griddata);
            for ( var key in resultdata) {

                if (resultdata[key] != undefined) {
                    first[resultdata[key].Type] = resultdata[key];

                }
                if (resultdata[key].Type == null) {
                    resultdata.splice(key, 1); 
                }

            }

            angular.forEach(potList, function(potList, indx) {
                var secdata = [];
                var temp = [];
                indx = indx + 1;

                secdata = $('#handson' + indx + '' + index).handsontable('getData');
                for ( var key in secdata) {
                    if (secdata[key] != undefined || secdata[key].Type != null)
                        temp[secdata[key].Type] = secdata[key];

                }

                for ( var key in resultdata) {
                    if (resultdata[key] != undefined)
                        var value = temp[resultdata[key].Type];

                    if (value != undefined) {
                        resultdata[key].M20 = (isNaN(temp[resultdata[key].Type].M20) ? 0 : temp[resultdata[key].Type].M20) + (isNaN(resultdata[key].M20) ? 0 : resultdata[key].M20);
                        resultdata[key].M40 = (isNaN(temp[resultdata[key].Type].M40) ? 0 : temp[resultdata[key].Type].M40) + (isNaN(resultdata[key].M40) ? 0 : resultdata[key].M40);
                        resultdata[key].M45 = (isNaN(temp[resultdata[key].Type].M45) ? 0 : temp[resultdata[key].Type].M45) + (isNaN(resultdata[key].M45) ? 0 : resultdata[key].M45);
                        resultdata[key].D20 = (isNaN(temp[resultdata[key].Type].D20) ? 0 : temp[resultdata[key].Type].D20) + (isNaN(resultdata[key].D20) ? 0 : resultdata[key].D20);
                        resultdata[key].D40 = (isNaN(temp[resultdata[key].Type].D40) ? 0 : temp[resultdata[key].Type].D40) + (isNaN(resultdata[key].D40) ? 0 : resultdata[key].D40);
                        resultdata[key].D45 = (isNaN(temp[resultdata[key].Type].D45) ? 0 : temp[resultdata[key].Type].D45) + (isNaN(resultdata[key].D45) ? 0 : resultdata[key].D45);
                        resultdata[key].R20 = (isNaN(temp[resultdata[key].Type].R20) ? 0 : temp[resultdata[key].Type].R20) + (isNaN(resultdata[key].R20) ? 0 : resultdata[key].R20);
                        resultdata[key].R40 = (isNaN(temp[resultdata[key].Type].R40) ? 0 : temp[resultdata[key].Type].R40) + (isNaN(resultdata[key].R40) ? 0 : resultdata[key].R40);
                        resultdata[key].OOG20 = (isNaN(temp[resultdata[key].Type].OOG20) ? 0 : temp[resultdata[key].Type].OOG20) + (isNaN(resultdata[key].OOG20) ? 0 : resultdata[key].OOG20);
                        resultdata[key].OOG40 = (isNaN(temp[resultdata[key].Type].OOG40) ? 0 : temp[resultdata[key].Type].OOG40) + (isNaN(resultdata[key].OOG40) ? 0 : resultdata[key].OOG40);
                        resultdata[key].RI20 = (isNaN(temp[resultdata[key].Type].RI20) ? 0 : temp[resultdata[key].Type].RI20) + (isNaN(resultdata[key].RI20) ? 0 : resultdata[key].RI20);
                        resultdata[key].RI40 = (isNaN(temp[resultdata[key].Type].RI40) ? 0 : temp[resultdata[key].Type].RI40) + (isNaN(resultdata[key].RI40) ? 0 : resultdata[key].RI40);

                    }

                }
                for ( var key in secdata) {
                    if (secdata[key] != undefined || secdata[key].Type != null) {
                        temp[secdata[key].Type] = secdata[key];
                        var value = first[secdata[key].Type];
                        if (value == undefined)
                            resultdata.push(secdata[key]);

                    }

                }

            });
            var M20 = 0.0, M40 = 0.0, M45 = 0.0, D20 = 0.0, D40 = 0.0, D45 = 0.0, R20 = 0.0, R40 = 0.0, OOG20 = 0.0, OOG40 = 0.0, RI20 = 0.0, RI40 = 0.0;
            var RM20 = 0.0, RM40 = 0.0, RM45 = 0.0, RD20 = 0.0, RD40 = 0.0, RD45 = 0.0, RR20 = 0.0, RR40 = 0.0, ROOG20 = 0.0, ROOG40 = 0.0, RRI20 = 0.0, RRI40 = 0.0;
            var IMCM20 = 0.0, IMCM40 = 0.0, IMCM45 = 0.0, IMCD20 = 0.0, IMCD40 = 0.0, IMCD45 = 0.0, IMCR20 = 0.0, IMCR40 = 0.0, IMCOOG20 = 0.0, IMCOOG40 = 0.0, IMCRI20 = 0.0, IMCRI40 = 0.0;
            angular.forEach(resultdata, function(list, indx) {

                M20 = M20 + (isNaN(list.M20) ? 0 : list.M20);
                M40 = M40 + (isNaN(list.M40) ? 0 : list.M40);
                M45 = M45 + (isNaN(list.M45) ? 0 : list.M45);
                D20 = D20 + (isNaN(list.D20) ? 0 : list.D20);
                D40 = D40 + (isNaN(list.D40) ? 0 : list.D40);
                D45 = D45 + (isNaN(list.D45) ? 0 : list.D45);
                R20 = R20 + (isNaN(list.R20) ? 0 : list.R20);
                R40 = R40 + (isNaN(list.R40) ? 0 : list.R40);
                OOG20 = OOG20 + (isNaN(list.OOG20) ? 0 : list.OOG20);
                OOG40 = OOG40 + (isNaN(list.OOG40) ? 0 : list.OOG40);
                RI20 = RI20 + (isNaN(list.RI20) ? 0 : list.RI20);
                RI40 = RI40 + (isNaN(list.RI40) ? 0 : list.RI40);

                if (list.Type.indexOf('FLEXI') == -1 && list.Type.indexOf('IMCO') == -1 && list.Type.indexOf('OOG') == -1) {

                    RM20 = RM20 + (isNaN(list.M20) ? 0 : list.M20);
                    RM40 = RM40 + (isNaN(list.M40) ? 0 : list.M40);
                    RM45 = RM45 + (isNaN(list.M45) ? 0 : list.M45);
                    RD20 = RD20 + (isNaN(list.D20) ? 0 : list.D20);
                    RD40 = RD40 + (isNaN(list.D40) ? 0 : list.D40);
                    RD45 = RD45 + (isNaN(list.D45) ? 0 : list.D45);
                    RR20 = RR20 + (isNaN(list.R20) ? 0 : list.R20);
                    RR40 = RR40 + (isNaN(list.R40) ? 0 : list.R40);
                    ROOG20 = ROOG20 + (isNaN(list.OOG20) ? 0 : list.OOG20);
                    ROOG40 = ROOG40 + (isNaN(list.OOG40) ? 0 : list.OOG40);
                    RRI20 = RRI20 + (isNaN(list.RI20) ? 0 : list.RI20);
                    RRI40 = RRI40 + (isNaN(list.RI40) ? 0 : list.RI40);
                }
                if (list.Type.indexOf('FLEXI') == -1 && list.Type.indexOf('REEFER') == -1) {

                    IMCM20 = IMCM20 + (isNaN(list.M20) ? 0 : list.M20);
                    IMCM40 = IMCM40 + (isNaN(list.M40) ? 0 : list.M40);
                    IMCM45 = IMCM45 + (isNaN(list.M45) ? 0 : list.M45);
                    IMCD20 = IMCD20 + (isNaN(list.D20) ? 0 : list.D20);
                    IMCD40 = IMCD40 + (isNaN(list.D40) ? 0 : list.D40);
                    IMCD45 = IMCD45 + (isNaN(list.D45) ? 0 : list.D45);
                    IMCR20 = IMCR20 + (isNaN(list.R20) ? 0 : list.R20);
                    IMCR40 = IMCR40 + (isNaN(list.R40) ? 0 : list.R40);
                    IMCOOG20 = IMCOOG20 + (isNaN(list.OOG20) ? 0 : list.OOG20);
                    IMCOOG40 = IMCOOG40 + (isNaN(list.OOG40) ? 0 : list.OOG40);
                    IMCRI20 = IMCRI20 + (isNaN(list.RI20) ? 0 : list.RI20);
                    IMCRI40 = IMCRI40 + (isNaN(list.RI40) ? 0 : list.RI40);
                }

            });
            resultdata.push({
                "Type" : 'TOTAL REEFER CHARGES',
                "M20" : RM20,
                "M40" : RM40,
                "M45" : RM45,
                "D20" : RD20,
                "D40" : RD40,
                "D45" : RD45,
                "OOG20" : ROOG20,
                "OOG40" : ROOG40,
                "RI20" : RRI20,
                "RI40" : RRI40
            })
            resultdata.push({
                "Type" : 'TOTAL IMCO CHARGES',
                "M20" : IMCM20,
                "M40" : IMCM40,
                "M45" : IMCM45,
                "D20" : IMCD20,
                "D40" : IMCD40,
                "D45" : IMCD45,
                "OOG20" : IMCOOG20,
                "OOG40" : IMCOOG40,
                "RI20" : IMCRI20,
                "RI40" : IMCRI40
            })
            resultdata.push({
                "Type" : 'TOTAL CHARGES',
                "M20" : M20,
                "M40" : M40,
                "M45" : M45,
                "D20" : D20,
                "D40" : D40,
                "D45" : D45,
                "OOG20" : OOG20,
                "OOG40" : OOG40,
                "RI20" : RI20,
                "RI40" : RI40
            })
            $("#handsonresult" + index).handsontable("loadData", resultdata);
            // hideActivePapers(index, 'handsonresult',resultdata,
            // $scope.container,potList );
            console.log(resultdata);
        }
        $scope.removeRow = function(table) {
            $scope.tablerow = [];
            angular.forEach(table.chargesDetails, function(row, index) {
                var check = row.select;// $('#section' + index + ':checked').val();
                console.log(index);
                if (check == undefined || check == "") {
                    $scope.tablerow.push(row);
                } else {

                }
            });
            table.chargesDetails = $scope.tablerow;
        };

        $scope.cancel = function() {
            $location.path("/transhQuotList/list");

        };

});

app.controller('TransQuotEditCtrlOld', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService,$stateParams) {
        $scope.transQuot = {
            currencyCode : '',
            exchangeRate : '',
            paymentMode : '',
            dataOfIssue : '',
            remarks : '',
            paymentTerms : '',
            mlo : '',
            mloCode : '',
            payerCode : '',
            charges : [],
            oneOff : '',
            termsofshipment:''
        }
        $scope.tables = [];
        $scope.container = [];
        $scope.surcharge = [];
        $scope.mloMaster = [];
        $scope.transQuot.currencyCode = "USD";
        $scope.transQuot.exchangeRate = "1";
        $scope.transQuot.paymentMode = "Day";

        $scope.sectorList = [];
        $scope.columnType = [];
        $scope.surchargesData = [];
    
        $scope.edit=true;

      
        $scope.doubleshowTable = function(index, row) {
            var error = [];

            angular.forEach(row.potList, function(potList, idx) {
                if (potList.pot == "" || potList.pot == null) {
                    error.push("pot");
                }
            })

            if (error.length < 1 && row.pol != "" && row.pol != null && row.fpod != "" && row.fpod != null) {
                var n = $("#handsondiv" + index).css("display");
                if (n == 'none')
                    $("#handsondiv" + index).css("display", "block");
                else if (n == 'block')
                    $("#handsondiv" + index).css("display", "none");
            } else {
                logger.logError("Please Select POL ,POT and FPOD");
            }

        }

        $scope.loadTable = function() {
            
            var size=[];
            $http.get('app/commonUtility/getSector').success(function(datas) {
                $scope.sectorList = datas.commonUtilityBean;
                $scope.id = $stateParams.quotationId;
                $http.get('app/TransQuot/getMloMaster').success(function(datas) {
                    $scope.mloMaster = datas;
                    $http.get('app/TransQuot/getSurchargeNOTDefault').success(function(datas) {
                        $scope.getSurchargeNOTDefault = datas;
                    }).error(function(data) {

                    });
                
                $http.post('app/TransQuot/editQuotationDetails',$scope.id).success(function(datas) {
                    
                    $scope.transQuots=datas.lTransQuotBean[0];
                    console.log(datas.lTransQuotBean[0]);
                    var obj=$filter('filter')($scope.mloMaster,{mloName:  $scope.transQuots.mloCode});
                    $scope.transQuot.mloObj=obj[0];
                    $scope.transQuot.dataOfIssues= new Date($scope.transQuots.dataOfIssue);
                    
                    $scope.transQuot.payerName= $scope.transQuots.payerCode;
                   
                    $scope.transQuot.paymentMode= $scope.transQuots.paymentMode;
                    $scope.transQuot.paymentTerms= $scope.transQuots.paymentTerms;          
                    
                    $scope.transQuot.remarks= $scope.transQuots.remarks;
                    
                    $scope.transQuot.charges=[{chargesDetails:[],potsize:'5'}];
                    var size=[];
                    angular.forEach($scope.transQuots.charges[0].chargesDetails, function(rows, index) {
                      var data=  $scope.transQuots.charges[0].chargesDetails;
                      size.push(data[index].potList.length);       
                    });
                   
                    $scope.transQuot.charges[0].potsize=Math.max.apply(Math, size);;
                    console.log( $scope.transQuot.charges[0].potsize);
                    $timeout(function() {
                    angular.forEach($scope.transQuots.charges[0].chargesDetails, function(chargesDetail, index) {

                        
                        hideActivePapers('0'+index, 'handson', chargesDetail.handson[0]['handson0'+index],
                                $scope.container,chargesDetail.potList);
                        $('#handson0'+index).css("z-index", 999999);
                        var total= angular.copy($scope.container);
                        total[0]="TYPE OF CHARGES (TOTAL)";
                        hideActivePapers(index, 'handsonresult', [], total, chargesDetail.potList);
                        angular.forEach(chargesDetail.potList, function(potList, potindex) {
                          
                        var idx=potindex+1;
                            $('#handson'+idx+""+index).css("z-index", $('#handson'+idx+""+index).css("z-index")-1000);
                            hideActivePapers(idx+""+index, 'handson', chargesDetail.handson[0]['handson'+idx+""+index], 
                                    $scope.container,chargesDetail.potList);
                           
                        });
                       
                        
                        if (chargesDetail.pol != "" && chargesDetail.pol != null && chargesDetail.potList[0].pot != "" && chargesDetail.potList[0].pot != null) {
                            var data = $scope.container;               
                            var colHeaderList = $("#handson" + 0+""+index).handsontable("getColHeader");
                            colHeaderList[0] = "TYPE OF CHARGES (" + chargesDetail.pol + '-' + chargesDetail.potList[0].pot + ")";
                            $("#handson0"+index).handsontable("updateSettings",{colHeaders:colHeaderList});
                           
                        }

                        if (chargesDetail.pod != "" && chargesDetail.pod != null && chargesDetail.potList[chargesDetail.potList.length - 1].pot != "" && chargesDetail.potList[chargesDetail.potList.length - 1].pot != null) {

                            var container = 'container' + chargesDetail.potList.length;                
                            var data = $scope.container;
                            var colHeaderList = $("#handson" + chargesDetail.potList.length+""+index).handsontable("getColHeader");
                            colHeaderList[0] = "TYPE OF CHARGES (" + chargesDetail.potList[chargesDetail.potList.length - 1].pot + '-' + chargesDetail.pod + ")";              
                            $("#handson" + chargesDetail.potList.length+""+index).handsontable("updateSettings",{colHeaders:colHeaderList});

                        }
                        angular.forEach(chargesDetail.potList, function(potList, idx) {
                            var surchargesData = 'surchargesData' + idx+""+index;
                            if (idx != chargesDetail.potList.length-1) {
                                if (chargesDetail.potList[idx].pot != "" && chargesDetail.potList[idx].pot != null && chargesDetail.potList[idx + 1].pot != "" && chargesDetail.potList[idx + 1].pot != null) {
                                    idx=idx+1;
                                    var data = $scope.container;
                                    var colHeaderList = $("#handson" + idx+""+index).handsontable("getColHeader");                       
                                    colHeaderList[0] =  "TYPE OF CHARGES (" + chargesDetail.potList[idx - 1].pot + '-' + chargesDetail.potList[idx].pot + ")";  
                                    $("#handson" + idx+""+index).handsontable("updateSettings",{colHeaders:colHeaderList});
                                }
                            }

                        });
                    });
                    }, 1000);
                    $http.post('app/TransQuot/getPort').success(function(data) {
                        
                        $scope.portList = data;
                    angular.forEach($scope.transQuots.charges[0].chargesDetails, function(chargesDetail, index) {
                     
                       
                            
                            var table =  {
                                select : '',
                                service : chargesDetail.sectorCode,
                                pol : chargesDetail.pol,
                                potList:chargesDetail.potList,
                                fpod : chargesDetail.pod,
                                subValidfrom : new Date(),
                                subValidTo : new Date(),
                                subValidfroms :new Date(chargesDetail.validFrom),
                                subValidTos : new Date(chargesDetail.validTill),
                                dateFrom : 'subValidfrom' + index,
                                dateTo : 'subValidTo' + index,               
                                rowheader : [],
                                handson:chargesDetail.handson
                            }
                            var size=[];
                            $scope.transQuot.charges[0].chargesDetails.push(table);
                           
                          
                            $http.get('app/TransQuot/getSurchargeDefault').success(function(datas) {
                                $scope.surcharge = datas;
                                $scope.surchargesData = datas;
                                $http.get('app/TransQuot/getContainer').success(function(datas) {
                                    $scope.container = datas;
                                    console.log($scope.container);
                                }).error(function(data) {

                                });
                               
                                
                               
                            }).error(function(data) {

                            });
                           
                           
                        
                    });
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });

                    
                    
                }).error(function(data) {

                });
                }).error(function(data) {

                });
            }).error(function(data) {

            });
            
        }
        
        $scope.addRow = function(tables) {

            var len = tables.chargesDetails.length;
            var table = {
                select : '',
                service : '',
                pol : '',
                potList:[{pot : ''}],
                fpod : '',
                subValidfrom : new Date(),
                subValidTo : new Date(),
                subValidfroms : new Date(),
                subValidTos : new Date(),
                dateFrom : 'subValidfrom' + len,
                dateTo : 'subValidTo' + len,               
                rowheader : []
            };
            tables.chargesDetails.push(table);
          
           
            $http.get('app/TransQuot/getSurchargeDefault').success(function(datas) {
                $scope.surcharge = datas;
                $scope.surchargesData = datas;

                $http.get('app/TransQuot/getContainer').success(function(datas) {
                    $scope.container = datas;
                    console.log($scope.container);
                }).error(function(data) {

                });
              

                $http.get('app/TransQuot/getSurchargeNOTDefault').success(function(datas) {
                    $scope.getSurchargeNOTDefault = datas;

                    $timeout(function() {
                        var ln = len - 1;
                        var total= angular.copy($scope.container);
                        total[0]="TYPE OF CHARGES (TOTAL)";
                        hideActivePapers(0+""+len, 'handson', $scope.surchargesData, $scope.container,$scope.transQuot.charges[0].chargesDetails[len-1].potList);
                        hideActivePapers(len, 'handsonresult',[], total,$scope.transQuot.charges[0].chargesDetails[len-1].potList);
                       
                        $('#handson0'+len).css("z-index", 999999);
                        angular.forEach($scope.transQuot.charges[0].chargesDetails[len-1].potList, function(potList, index) {
                            var idx = index + 1;
                           
                            var surchargesData = 'surchargesData' + index;
                            $('#handson'+idx+""+len).css("z-index", $('#handson'+index+""+len).css("z-index")-1000);
                            $http.get('app/TransQuot/getSurchargeDefault').success(function(datas) {
                                $scope["surchargesData" + index] = [];
                                $scope["surchargesData" + index] = datas;

                                hideActivePapers(idx+""+len, 'handson', $scope["surchargesData" + index], $scope.container,$scope.transQuot.charges[0].chargesDetails[len-1].potList);

                            }).error(function(data) {

                            });

                        })

                        $scope.$apply();
                    }, 1000);

                }).error(function(data) {

                });
            }).error(function(data) {

            });
            var size=[];
            angular.forEach($scope.transQuot.charges[0].chargesDetails, function(rows, index) {
              var data=  $scope.transQuot.charges[0].chargesDetails;
              size.push(data[index].potList.length);            
              
                
            });
           
            tables.potsize=Math.max.apply(Math, size);;
            
        };


        $scope.loadTable();

        $scope.addPort = function(portList,indx,table) {
            var len = portList.length;
            if (portList[len - 1].pot != "") {
                portList.push({
                    pot : ''
                });
            } else {
                logger.logError("Please select last  POT");
            }

            $timeout(function() {

                var idx = portList.length;
                var surchargesData = 'surchargesData' + portList.length;

                $http.get('app/TransQuot/getSurchargeDefault').success(function(datas) {
                    $scope["surchargesData" + portList.length] = [];
                    $scope["surchargesData" + portList.length] = datas;

                    hideActivePapers(idx+""+indx, 'handson', $scope["surchargesData" + portList.length], $scope.container,portList);

                }).error(function(data) {

                });

                $scope.$apply();
            }, 1000);
            var size=[];
            angular.forEach($scope.transQuot.charges[0].chargesDetails, function(rows, index) {
              var data=  $scope.transQuot.charges[0].chargesDetails;
              size.push(data[index].potList.length);            
              
                
            });
            console.log(Math.max.apply(Math, size));
            table.potsize=Math.max.apply(Math, size);;
            
        };

        $scope.onSelectPart = function($item, $model, $label) {
            $scope.transQuot.payerName = $item.payername;

        };
        
        $scope.onSelectPartwithDrop = function(item) {
            $scope.transQuot.payerName = item.payername;

        };
        $scope.getNumber = function(size,len) {
            
            var l=size-len,a=[];
            for(var i=0;i<l;i++){
                a.push(i);
            }
            return a;   
        }
        $scope.validateport=function(row,index,type){
            row.polcol='';
            row.potcol='';
            row.podcol='';
            var result=true;
            var error=[]
            if(type == 'pol'){
               
                if(row.pol!="" && row.pol!=null){
                    angular.forEach(row.potList, function(potList, idx) {
                        if (potList.pot != "" && potList.pot != null) {
                            if(row.pol == potList.pot){
                                error.push('error');                                    
                            }
                            
                        }
                    })
                    if(error.length<1){
                        if(row.fpod!="" && row.fpod!=null){
                            if(row.pol == row.fpod){
                                row.pol="";
                                row.polcol='error';
                                logger.logError("Please select different POL ,POT and FPOD");
                            }
                        }
                    }else{
                        row.pol="";
                        row.polcol='error';
                        logger.logError("Please select different POL ,POT and FPOD");
                    }
                    
                   
                }
            }else if(type == 'pod'){

                
                if(row.fpod!="" && row.fpod!=null){
                    angular.forEach(row.potList, function(potList, idx) {
                        if (potList.pot != "" && potList.pot != null) {
                            if(row.fpod == potList.pot){
                                error.push('error');                                    
                            }
                            
                        }
                    })
                    if(error.length<1){
                        if(row.pol!="" && row.pol!=null){
                            if(row.pol == row.fpod){
                                row.fpod="";
                                row.podcol='error';
                                logger.logError("Please select different POL ,POT and FPOD");
                            }
                        }
                    }else{
                        row.fpod="";
                        row.podcol='error';
                        logger.logError("Please select different POL ,POT and FPOD");
                    }
                    
                   
                }
            
            }else{
                var arr=type.split(',')
                if(arr.length>1){
                    var potidx=arr[1];
                    if(row.potList[potidx].pot  != "" && row.potList[potidx].pot != null){
                    angular.forEach(row.potList, function(potList, idx) {
                        if(idx!=potidx){
                        if (potList.pot != "" && potList.pot != null) {
                            if(row.potList[potidx].pot == potList.pot){
                                error.push('test');                                    
                            }
                            
                        }
                        }
                    })
                    
                    if(error.length<1){
                        if(row.pol!="" && row.pol!=null){
                            if(row.pol == row.potList[potidx].pot){
                                error.push('test');     
                              
                            }
                        }
                        if(row.fpod!="" && row.fpod!=null){
                            if(row.fpod == row.potList[potidx].pot){
                                error.push('test');     
                            }
                        }
                    }
                    if(error.length<1){
                    }
                    else{
                        row.potList[potidx].pot="";
                        row.potcol='error'+potidx;
                        logger.logError("Please select different POL ,POT and FPOD");
                    }
                    
                }
                }
            }
            if(error.length<1)  {
                result=true;
            }else{
                result=false;
            }
            
          return result;
        }

        $scope.handsontableChanges = function(row, index,type) {
            var result=$scope.validateport(row, index,type);       
           
            if(result){

            if (row.pol != "" && row.pol != null && row.potList[0].pot != "" && row.potList[0].pot != null) {
                var data = $scope.container;               
                var colHeaderList = $("#handson" + 0+""+index).handsontable("getColHeader");
                colHeaderList[0] = "TYPE OF CHARGES (" + row.pol + '-' + row.potList[0].pot + ")";
                $("#handson0"+index).handsontable("updateSettings",{colHeaders:colHeaderList});
                if(row.termsofshipment == 'CY/FO'){
                    $("#handson0"+index).handsontable("loadData", $scope.addHandsonchange($("#handson0"+index).handsontable("getData"),row.pol)); 
                }else if(row.termsofshipment == 'FI/CY'){
                    $("#handson0"+index).handsontable("loadData", $scope.addHandsonchange($("#handson0"+index).handsontable("getData"),row.potList[0].pot)); 
                }
            }

            if (row.fpod != "" && row.fpod != null && row.potList[row.potList.length - 1].pot != "" && row.potList[row.potList.length - 1].pot != null) {

                var container = 'container' + row.potList.length;                
                var data = $scope.container;
                var colHeaderList = $("#handson" + row.potList.length+""+index).handsontable("getColHeader");
                colHeaderList[0] = "TYPE OF CHARGES (" + row.potList[row.potList.length - 1].pot + '-' + row.fpod + ")";              
                $("#handson" + row.potList.length+""+index).handsontable("updateSettings",{colHeaders:colHeaderList});
                
                if(row.termsofshipment == 'CY/FO'){
                    $("#handson" + row.potList.length+""+index).handsontable("loadData", $scope.addHandsonchange($("#handson" + row.potList.length+""+index).handsontable("getData"), row.potList[row.potList.length - 1].potl)); 
                }else if(row.termsofshipment == 'FI/CY'){
                    $("#handson" + row.potList.length+""+index).handsontable("loadData", $scope.addHandsonchange($("#handson" + row.potList.length+""+index).handsontable("getData"),row.fpod)); 
                }
            }
            angular.forEach(row.potList, function(potList, idx) {
                var surchargesData = 'surchargesData' + idx+""+index;
                if (idx != row.potList.length-1) {
                    if (row.potList[idx].pot != "" && row.potList[idx].pot != null && row.potList[idx + 1].pot != "" && row.potList[idx + 1].pot != null) {
                        idx=idx+1;
                        var data = $scope.container;
                        var colHeaderList = $("#handson" + idx+""+index).handsontable("getColHeader");                       
                        colHeaderList[0] =  "TYPE OF CHARGES (" + row.potList[idx - 1].pot + '-' + row.potList[idx].pot + ")";  
                        $("#handson" + idx+""+index).handsontable("updateSettings",{colHeaders:colHeaderList});
                        if(row.termsofshipment == 'CY/FO'){
                            $("#handson" + idx+""+index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx+""+index).handsontable("getData"),row.potList[idx].pot)); 
                        }else if(row.termsofshipment == 'FI/CY'){
                            $("#handson" + idx+""+index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx+""+index).handsontable("getData"),row.potList[idx + 1].pot)); 
                        }
                    }
                    
                }

            });
            }
        };

        $scope.onSubmit = function(transQuotForm, trandQuot) {
            console.log(trandQuot);
            var s1 = "";
            $scope.validated = true;
            s1 += "<h6>Enter The Following Invalid Fields</h6>";
            "<ul>"

            if (transQuotForm.dataOfIssues.$invalid) {
                s1 += "<li>Date of Issue!</li>";
            }
            if (transQuotForm.mloObj.$invalid) {
                s1 += "<li>MLO!</li>";
            }
            if (transQuotForm.paymentTerms.$invalid) {
                s1 += "<li>Payment Terms!</li>";
            }
            if (transQuotForm.$invalid) {
                "</ul>"
                logger.logError("\n" + s1);
                s1 = "";

            } else if (transQuotForm.$valid) {
                angular.forEach(trandQuot.charges[0].chargesDetails, function(row, index) {
                    var gtdata = JSON.stringify($("#handson0"+index).handsontable("getData"));
                    var gtJSON = JSON.parse(gtdata);
                    row['handson0'+index] = gtJSON;
                    angular.forEach(trandQuot.charges[0].chargesDetails[index].potList, function(potList, portindex) {
                        portindex=portindex+1;
                        var gtdata = JSON.stringify($("#handson"+portindex+index).handsontable("getData"));
                        var gtJSON = JSON.parse(gtdata);
                        row['handson'+portindex+index] = gtJSON;
                    });

                  

                    var rowHeaderList = $("#handson0" + index).handsontable("getRowHeader"); 
                    var colHeaderList = $("#handson0" + index).handsontable("getColHeader"); 

                    row.subValidTo = $filter('date')(row.subValidTos, 'dd-MM-yyyy');
                    row.subValidfrom = $filter('date')(row.subValidfroms, 'dd-MM-yyyy');

                    row.rowheader = colHeaderList;

                });
                trandQuot.mloCode = trandQuot.mloObj.mloCode;
                trandQuot.payerCode = trandQuot.mloObj.payerCode;
                console.log($('#dataOfIssues').val());
                console.log($scope.dataOfIssues);
               // $scope.id = $stateParams.quotationId;
                trandQuot.quotationNo=$stateParams.quotationId;
                trandQuot.dataOfIssue = $filter('date')(trandQuot.dataOfIssues, 'dd-MM-yyyy');

                console.log(trandQuot);

                $http.post('app/TransQuot/updateQuotation', trandQuot).success(function(data) {
                    logger.logSuccess("Data Save Successfully");
                    $location.path('/transhQuotList/view/' + data.lTransQuotBean[0].quotationNo);
                    console.log(data)

                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            }

        }
        $scope.onChangeService = function(service, index, row) {
            row.pol = "";            
            row.fpod = "";
            $scope['polList' + index] = [];
            $scope['potList' + index] = [];
            $scope['fpodList' + index] = [];
            
            angular.forEach(row.potList, function(potList, idx) {
                potList.pot="";
            });
            
           
            
            

            console.log(service);
            console.log(index);
            $http.post('app/TransQuot/getServicePort', service).success(function(data) {
                console.log(data);
                $scope['polList' + index] = data;
                $scope['potList' + index] = data;
                $scope['fpodList' + index] = data;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });

        }
        $scope.addHandsonrow = function(handson, index) {
            var gtdata = $('#' + handson + '' + index).handsontable("getData");
            $('#' + handson + '' + index).handsontable('alter', 'insert_row', parseInt(gtdata.length), 1);
            $('#' + handson + '' + index).handsontable('render');
        }

        $scope.copy = function(index, row, transhipPort) {
            
        }
        
        $scope.addHandsonchange=function(data,port){
            
            var filtereslab = $filter('filter')($scope.portList, {
                portCode : port
            });
            console.log()
            var value="THC AT "+filtereslab[0].portDesc;
            var exist=false;
            angular.forEach(data, function(row, index) {
              if(row.Type == value)
                  exist=true;
            });
            if($scope.getSurchargeNOTDefault.indexOf(value) !=-1 && !exist){
                var newdate=  {"Type":value,"M20":0.0,"M40":0.0,"M45":0.0,"D20":0.0,"D40":0.0,"D45":0.0,"OOG20":0.0,"OOG40":0.0,"RI20":0.0,"RI40":0.0}
                data[data.length-1]=newdate;
            }
         
            
             return data;
         }
        function hideActivePapers(index, handsontable, data, container,potList) {

            var hot = $("#" + handsontable + "" + index).handsontable({
                data : data,
                fillHandle : false,

                minSpareRows : 1,
                colHeaders : ["TYPE OF CHARGES","M20","M40","M45","D20","D40","D45",/*"R20","R40",*/"OOG20","OOG40","RI20","RI40"],
                colWidths : [ 300, 80, 80, 70, 70, 70, 70, 70, 80, 80, 80, 80, 70, 70 ],
                columns : [ {
                    /* "readOnly" : true, */
                    "data" : "Type",
                    "type" : 'autocomplete',
                    "source" : $scope.getSurchargeNOTDefault,
                    "strict" : false
                }, {
                    "data" : "M20",
                    "format" : "0.0",
                    "type" : "numeric",
                    "default" : 0.0
                }, {
                    "data" : "M40",
                    "format" : "0.0",
                    "type" : "numeric"
                }, {
                    "data" : "M45",
                    "format" : "0.0",
                    "type" : "numeric"
                }, {
                    "data" : "D20",
                    "format" : "0.0",
                    "type" : "numeric"
                }, {
                    "data" : "D40",
                    "format" : "0.0",
                    "type" : "numeric"
                }, {
                    "data" : "D45",
                    "format" : "0.0",
                    "type" : "numeric"
                }, {
                    "data" : "R20",
                    "format" : "0.0",
                    "type" : "numeric"
                }/*, {
                    "data" : "R40",
                    "format" : "0.0",
                    "type" : "numeric"
                }, {
                    "data" : "OOG20",
                    "format" : "0.0",
                    "type" : "numeric"
                }*/, {
                    "data" : "OOG40",
                    "format" : "0.0",
                    "type" : "numeric"
                }, {
                    "data" : "RI20",
                    "format" : "0.0",
                    "type" : "numeric"
                }, {
                    "data" : "RI40",
                    "format" : "0.0",
                    "type" : "numeric"
                } ],
                autoWrapRow : true,
                contextMenu: true,
               onChange: function(changes, source){
                   console.log(index.length);
                /*   if (source === 'convert')
                       return;*/
                   
                   if(index.length>1){
                       $scope.sumofhandson(potList,index.substr(1,2));
                       source='convert';
                   }
                   
                },

                afterChange : function(changes, source) {
                    
                    if (source === 'convert')
                       return;
                      

                    var r, g, b, hex, i = 0, len, value;
                    if (changes != null) {

                        value = changes[i][3];
                        console.log(i);
                        var columnHeader = changes[i][1];
                        var rownum = changes[i][0];

                        var columnnum = $("#" + handsontable + "" + index).handsontable("colToProp", changes[i][1])
                        var rowHeader = $("#" + handsontable + "" + index).handsontable("getDataAtCell", rownum, 0);
                        var newval = changes[i][3];
                        if (columnHeader == "M20") {
                            $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 2 * value, 'convert');
                            $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');

                        }

                        if (columnHeader == "D20") {
                            $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 2 * value, 'convert');
                            $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');

                        }

                        if (columnHeader == "R20") {
                            $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 8, 2 * value, 'convert');
                        }

                        if (columnHeader == "OOG20") {
                            $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 10, 2 * value, 'convert');
                        }
                        if (columnHeader == "RI20") {
                            $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 12, 2 * value, 'convert');
                        }

                    }
                    
                   
                 

                    
                },
                cells : function(r, c, prop) {
                    var cellProperties = {};
                    // var row= 2;

                   /* var len =    $scope.surchargesData.length;

                    for (var i = 0; i < len - 1; i++) {
                        if (r === i && c === 0)
                            cellProperties.readOnly = true;
                    }
*/
                    return cellProperties;
                }

            });

            // var hot = $("#handsontable"+index).handsontable('getInstance');

        }

        $scope.sumofhandson=function(potList,index){
            var  griddata=[];
            var resultdata=[];
            var first=[];
            griddata= $('#handson0'+'' + index).handsontable('getData');
            resultdata=  angular.copy(griddata);
            for (var key in resultdata) {                
                   
                    if(resultdata[key]!=undefined){
                        first[resultdata[key].Type]=resultdata[key];
                        
                    }
                    if(resultdata[key].Type == null){
                        resultdata.splice(key, 1);  //resultdata.remove(resultdata[key]);       
                    }
                   
                    
                  
                        
            }
            
            angular.forEach(potList, function(potList, indx) {
                var  secdata=[];
                var temp=[];
                indx=indx+1;
                
                secdata=  $('#handson'+ indx+'' + index).handsontable('getData');
                for (var key in secdata) {
                    if(secdata[key]!=undefined || secdata[key].Type!=null)
                        temp[secdata[key].Type]=secdata[key];
                  
                }
                
                for (var key in resultdata) {
                    if(resultdata[key]!=undefined)
                   var value= temp[resultdata[key].Type];
                    
                    if(value!=undefined){
                        resultdata[key].M20= (isNaN(temp[resultdata[key].Type].M20)?0:temp[resultdata[key].Type].M20)+(isNaN(resultdata[key].M20)?0:resultdata[key].M20);
                        resultdata[key].M40= (isNaN(temp[resultdata[key].Type].M40)?0:temp[resultdata[key].Type].M40)+(isNaN(resultdata[key].M40)?0:resultdata[key].M40);
                        resultdata[key].M45= (isNaN(temp[resultdata[key].Type].M45)?0:temp[resultdata[key].Type].M45)+(isNaN(resultdata[key].M45)?0:resultdata[key].M45);
                        resultdata[key].D20= (isNaN(temp[resultdata[key].Type].D20)?0:temp[resultdata[key].Type].D20)+(isNaN(resultdata[key].D20)?0:resultdata[key].D20);
                        resultdata[key].D40= (isNaN(temp[resultdata[key].Type].D40)?0:temp[resultdata[key].Type].D40)+(isNaN(resultdata[key].D40)?0:resultdata[key].D40);
                        resultdata[key].D45= (isNaN(temp[resultdata[key].Type].D45)?0:temp[resultdata[key].Type].D45)+(isNaN(resultdata[key].D45)?0:resultdata[key].D45);
                        resultdata[key].R20= (isNaN(temp[resultdata[key].Type].R20)?0:temp[resultdata[key].Type].R20)+(isNaN(resultdata[key].R20)?0:resultdata[key].R20);
                        resultdata[key].R40= (isNaN(temp[resultdata[key].Type].R40)?0:temp[resultdata[key].Type].R40)+(isNaN(resultdata[key].R40)?0:resultdata[key].R40);
                        resultdata[key].OOG20=(isNaN(temp[resultdata[key].Type].OOG20)?0:temp[resultdata[key].Type].OOG20)+(isNaN(resultdata[key].OOG20)?0:resultdata[key].OOG20);
                        resultdata[key].OOG40= (isNaN(temp[resultdata[key].Type].OOG40)?0:temp[resultdata[key].Type].OOG40)+(isNaN(resultdata[key].OOG40)?0:resultdata[key].OOG40);
                        resultdata[key].RI20= (isNaN(temp[resultdata[key].Type].RI20)?0:temp[resultdata[key].Type].RI20)+(isNaN(resultdata[key].RI20)?0:resultdata[key].RI20);
                        resultdata[key].RI40= (isNaN(temp[resultdata[key].Type].RI40)?0:temp[resultdata[key].Type].RI40)+(isNaN(resultdata[key].RI40)?0:resultdata[key].RI40);
                        
                    }
                
                }
                for (var key in secdata) {
                    if(secdata[key]!=undefined || secdata[key].Type!=null){
                        temp[secdata[key].Type]=secdata[key];
                        var value= first[secdata[key].Type];
                        if(value==undefined)
                            resultdata.push(secdata[key]);

                    }
                   
                    
                }
            
                
                
            });
            $("#handsonresult" + index).handsontable("loadData", resultdata);
         //   hideActivePapers(index, 'handsonresult',resultdata,  $scope.container,potList );
            console.log(resultdata);
        }
        $scope.removeRow = function(table) {
            $scope.tablerow = [];
            angular.forEach(table.chargesDetails, function(row, index) {
                var check = row.select;// $('#section' + index + ':checked').val();
                console.log(index);
                if (check == undefined || check == "") {
                    $scope.tablerow.push(row);
                } else {

                }
            });
            table.chargesDetails = $scope.tablerow;
        };

        $scope.cancel = function() {
            $location.path("/transhQuotList/list");

        };

    });
    
   