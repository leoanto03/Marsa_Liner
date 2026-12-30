'use strict';
app.controller('PortTariffDetailTestCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $timeout, $location, $filter, utilsService) {

    $scope.porttariff = {
        voyage : '',
        vessel : ''

    }

    $scope.covertDate = function(date) {
        var changeformat = "";
        var str1 = date.split(" ");
        if (str1.length == 2) {
            var str2 = str1[0].split("/");
            if (str2.length == 3) {
                changeformat = str2[1] + "/" + str2[0] + "/" + str2[2];
            }
            changeformat = changeformat + " " + str1[1];
        }

        return changeformat;
    }
    if($('#form_code_id').val()==undefined || $('#form_code_id').val()=='' || $('#form_code_id').val() ==null){
        $('#form_code_id').val("F0150")
    }
    $http.get('app/portTariffDetails/vessel?formCode='+$('#form_code_id').val()).success(function(datas) {
        $scope.vesselList = datas.lPortTariffBean;
        $scope.defaultvesselList = datas.lPortTariffBean;
        $scope.tab = 0;
    }).error(function(data) {

    });
    $scope.$watch('porttariff.vessel', function(newValue, oldValue) {
        var tempvoyagelist = [];
        if (newValue != '' && newValue != undefined) {

            $http.get('app/commonUtility/voyageList?vesselCode='+newValue.id).success(function(datas) {
                $scope.voyageList = datas;
            }).error(function(data) {

            });

        } else {

            $scope.voyageList = [];
            $scope.voyage = '';
            $scope.porttariff.voyage = ''

        }
    });

 /*   $scope.$watch('vessel', function(newValue, oldValue) {
        var tempvoyagelist = [];
        if (newValue != '' && newValue != undefined) {

            $http.post('app/portTariffDetails/voyage', newValue).success(function(datas) {
                $scope.voyageList = datas.lPortTariffBean;
            }).error(function(data) {

            });

        } else {

            $scope.voyageList = [];
            $scope.voyage = '';
            $scope.porttariff.voyage = ''

        }
    });*/

    $scope.$watch('porttariff.voyage', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

            $scope.vessel = newValue.vessel;
            $scope.tab = 0;
            $scope.onSelectVoyage(newValue.id)

        } else {
           
        }
    });

    hideActivePapers([]);

    $scope.onSelectVessel = function($item) {
        $scope.voyageList = [];
        $http.get('app/commonUtility/voyageList?vesselCode='+$item.vesselCode).success(function(datas) {
            $scope.voyageList = datas;
        }).error(function(data) {

        });
    };
    $scope.tabclick = function(index) {

        $scope.tab = index + 1;

    }
    $scope.onSelectVoyage = function(voyage) {

        $scope.porttariffs = {
            vesselCode : '',
            voyageCode : '',

        }
        $scope.porttariffs.vesselCode = $scope.porttariff.vessel.vesselCode;
        $scope.porttariffs.voyageCode = voyage;
        console.log($scope.porttariff);
        $http.post('app/portTariffDetails/getPortDetails', $scope.porttariffs).success(function(datas) {
            console.log(datas.lPortTariffBean);

            hideActivePapers(datas.lPortTariffBean);
            var data = [];
            $timeout(function() {

                angular.forEach(datas.lPortTariffBean, function(list, idx) {

                    var data = $("#detailsdata").handsontable("getData");
                    var obj = $filter('filter')(data, {
                        portCode : list.portCode,
                        portseq : list.portseq
                    });
                    console.log(obj);
                    data.push(obj[0].portList);
                    var date1 = new Date($scope.covertDate(obj[0].departureDate));
                    var date2 = new Date($scope.covertDate(obj[0].berthedDate));
                    var diff = date1.getTime() - date2.getTime();

                    if (obj[0].portCode == 'PICT' || obj[0].portCode == 'KGTL') {
                        obj[0].nohrs = Math.round(Math.ceil(diff / (3600000)));
                    }

                    var date1 = new Date($scope.covertDate(obj[0].departureDate));
                    var date2 = new Date($scope.covertDate(obj[0].arrivalDate));
                    var diff1 = date1.getTime() - date2.getTime();
                    var hrs = Math.round(diff1 / (3600000));
                    var noHrsText="NO OF HOURS";
                    var hrs = Math.round(diff / (3600000));
                    var portduesText='LIGHT DUES(Y/N)';
                    var other = Math.round(diff / (3600000));
                    if (obj[0].portCode == 'VIZAG') {
                        hrs = Math.round(Math.ceil(diff / (3600000))) + 24;
                        noHrsText= "NO OF HOURS(HRS+24)";
                    }
                    
                    if (obj[0].portCode == 'INPAV' || obj[0].portCode == 'INCOK') {
                       
                        portduesText= "PORT DUES(Y/N)";
                    }
                    
                    
                
                    var tughrs;

                    if (obj[0].portCode == 'AEKHL') {
                        tughrs = parseFloat(parseFloat(obj[0].tugBerthNo) + parseInt(obj[0].tugUnberthNo))
                    } else {
                        tughrs = Math.round(parseFloat(parseFloat(obj[0].tugBerthNo) + parseInt(obj[0].tugUnberthNo)));
                    }
                    
                    
                    var dataa = [ [ "VESSEL", $scope.porttariff.vessel.vesselName, "Voyage ", $scope.porttariffs.voyageCode, "", "", "", "" ], [ "NO OF DAYS", Math.round(Math.ceil(hrs / 24)), "NO OF TUG HOURS", tughrs, portduesText, "Y", "", "" ], [ "PORT", obj[0].portCode, noHrsText, hrs, "", "", "", "" ], [ "GRT", obj[0].grt, "NRT", obj[0].nrt, "", "", "", "" ], [ "HATCH COVER MOVES", obj[0].hatchcover, "GEAR BOX", obj[0].gearbox, "", "", "", "" ], [ "ARRIVAL TIME", obj[0].arrivalDate, "BERTHED ON", obj[0].berthedDate, "SAILED ON", obj[0].departureDate, "", "" ], [ "UNITS (8HR SLAB)", Math.round(other), "", "", "", "", "" ], [ " ", "", " ", "", "", "", "", "" ], [ " ", "", "RATE", "Currency", "Exchange Rate", "Calculation", "Local", "USD" ] ]
                    console.log(obj);
                    var portList = [];
                    angular.forEach(obj[0].portList, function(list, idx) {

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
                                    if (obj[0].portCode == 'AEJE1' || obj[0].portCode == 'AEJE2' || obj[0].portCode == 'AEJE3') {
                                        console.log(obj[0].portCode);

                                        details.push(Math.round(calcu[4]));
                                        var usdvalue = parseFloat(parseFloat(calcu[4]) / 3.67).toFixed(2);
                                        console.log(calcu[4] + "---" + usdvalue);
                                        var resusd = isNaN(usdvalue) ? "" : usdvalue;
                                        details.push(Math.round(resusd));

                                    } else if ((obj[0].portCode == 'PICT' || obj[0].portCode == 'KGTL') && calcu[3].indexOf('NOHRS / 12') != -1) {
                                        var start = calcu[3].split(' ')
                                        var noHrs = obj[0].nohrs;
                                        var totalHr = Math.round(Math.ceil(noHrs / 12));
                                        var grt = obj[0].grt;
                                        var first = start[0] * totalHr * grt;

                                        details.push(parseFloat(first).toFixed(2));
                                        var usdvalue = parseFloat(parseFloat(first) / parseFloat(list[list.length - 3])).toFixed(2);
                                        console.log(calcu[4] + "---" + usdvalue);
                                        var resusd = isNaN(usdvalue) ? "" : usdvalue;
                                        details.push(parseFloat(resusd).toFixed(2));
                                    } else {
                                        details.push(parseFloat(calcu[4]).toFixed(2));
                                        var usdvalue = parseFloat(parseFloat(calcu[4]) / parseFloat(list[list.length - 3])).toFixed(2);
                                        var resusd = isNaN(usdvalue) ? "" : usdvalue;
                                        details.push(parseFloat(resusd).toFixed(2));
                                    }

                                } else {
                                    details.push("");
                                    details.push("");
                                    details.push("");
                                    details.push("");
                                    details.push("");
                                }
                                details.push(list[list.length - 2]);
                                details.push(calcu[5]);
                                dataa.push(details)
                            }

                        });

                    });
                    console.log('sector-->' + obj[0].sector);
                    var discountLocal = 0;
                    if (obj[0].portCode == 'AEKHL' && (obj[0].sector == "IGI" || obj[0].sector == "ASX")) {
                        var discount = [];
                        discount.push('COST');
                        discount.push('');
                        discount.push('11000');
                        discount.push('AED');
                        discount.push('3.67');

                        angular.forEach(dataa, function(list, idx) {

                            if (list[0] == 'HATCH COVER COST' || list[0] == 'GEAR BOX SHIFTING') {
                                discountLocal = parseFloat(discountLocal) + parseFloat(isNaN(list[6]) ? 0 : list[6]);

                            }

                        });
                        discount.push(discountLocal + "+ 11100");
                        discount.push(discountLocal + 11100);

                        discount.push((discountLocal + 11100) / 3.67);
                        discount.push("other");
                        discount.push("Y");

                        // dataa.push(discount);

                    }
                    console.log(dataa);
                    var total = 0.0;
                    var totalusd = 0.0;
                    var serviceTax = 0.0;
                    var serviceTaxUSD = 0.0;

                    angular.forEach(dataa, function(list, idx) {
                        if (list[6] != "" && list[7] != "") {
                            /*            if(obj[0].portCode == 'HAZ' ){
                                            if(list[0]!='PILOTAGE' && list[0]!='PORT DUES' && list[0]!='BERTH HIRE CHARGES'){

                                                total = parseFloat(total) + parseFloat(isNaN(list[6]) ? 0 : list[6]);
                                                totalusd = parseFloat(totalusd) + parseFloat(isNaN(list[7]) ? 0 : list[7]);
                                              
                                               
                                             if(list[list.length-1] == 'Y'){
                                                 console.log(obj[0].portCode +"--->"+list[0])
                                               serviceTax=parseFloat(serviceTax) + parseFloat(isNaN(list[6]) ? 0 : list[6]);
                                              serviceTaxUSD= parseFloat(serviceTaxUSD) + parseFloat(isNaN(list[7]) ? 0 : list[7]);
                                             
                                               }
                                            }
                                            
                                        }else{
                             */

                            total = parseFloat(total) + parseFloat(isNaN(list[6]) ? 0 : list[6]);
                            totalusd = parseFloat(totalusd) + parseFloat(isNaN(list[7]) ? 0 : list[7]);

                            if (list[list.length - 1] == 'Y') {
                                serviceTax = parseFloat(serviceTax) + parseFloat(isNaN(list[6]) ? 0 : list[6]);
                                serviceTaxUSD = parseFloat(serviceTaxUSD) + parseFloat(isNaN(list[7]) ? 0 : list[7]);

                            }

                            //}
                        }
                    });

                    var servicecount = list.servicecount;
                    var serviceTaxPER = list.serviceTax;

                    if (servicecount > 0) {
                        console.log(obj[0].portCode);
                        if (obj[0].portCode == 'AEJE1' || obj[0].portCode == 'AEJE2' || obj[0].portCode == 'AEJE3') {
                            dataa.push([ "", "", "", "", "", "SERVICE TAX", Math.round((serviceTax * parseFloat(serviceTaxPER)) / 100), Math.round((serviceTaxUSD * parseFloat(serviceTaxPER)) / 100) ]);
                            total = total + (serviceTax * parseFloat(serviceTaxPER)) / 100;

                            totalusd = totalusd + (serviceTaxUSD * parseFloat(serviceTaxPER)) / 100
                            console.log(totalusd + "---" + total);
                        } else {

                            dataa.push([ "", "", "", "", "", "SERVICE TAX", parseFloat((serviceTax * parseFloat(serviceTaxPER)) / 100).toFixed(2), parseFloat((serviceTaxUSD * parseFloat(serviceTaxPER)) / 100).toFixed(2) ]);
                            total = total + (serviceTax * parseFloat(serviceTaxPER)) / 100;
                            totalusd = totalusd + (serviceTaxUSD * parseFloat(serviceTaxPER)) / 100

                        }

                    }

                    if (obj[0].portCode == 'AEJE1' || obj[0].portCode == 'AEJE2' || obj[0].portCode == 'AEJE3') {
                        dataa.push([ "", "", "", "", "", "TOTAL", Math.round(total), Math.round(total / 3.67) ]);
                        $("#detailsdata").handsontable('setDataAtCell', idx, 7, Math.round(total / 3.67), 'convert');
                    } else if (obj[0].portCode == 'SADMM' || obj[0].portCode == 'SAJUB') {
                        dataa.push([ "", "", "", "", "", "TOTAL", parseFloat(total).toFixed(2), parseFloat(total / 3.75).toFixed(2) ]);
                        $("#detailsdata").handsontable('setDataAtCell', idx, 7, parseFloat(total / 3.75).toFixed(2), 'convert');
                    } else if (obj[0].portCode == 'BHBAH') {
                        dataa.push([ "", "", "", "", "", "TOTAL", parseFloat(total).toFixed(2), parseFloat(totalusd).toFixed(2) ]);
                        $("#detailsdata").handsontable('setDataAtCell', idx, 7, parseFloat(totalusd).toFixed(2), 'convert');
                    } else if (obj[0].portCode == 'AEKHL' && (obj[0].sector == "IGI" || obj[0].sector == "ASX")) {
                        dataa.push([ "", "", "", "", "", "TOTAL", parseFloat(discountLocal + 11100).toFixed(2), parseFloat((discountLocal + 11100) / 3.67).toFixed(2) ]);
                        $("#detailsdata").handsontable('setDataAtCell', idx, 7, totalusd, 'convert');
                    } else {
                        dataa.push([ "", "", "", "", "", "TOTAL", parseFloat(total).toFixed(2), parseFloat(totalusd).toFixed(2) ]);
                        $("#detailsdata").handsontable('setDataAtCell', idx, 7, totalusd, 'convert');
                    }

                    handsontableforport(list.portCode, dataa, idx, list.portseq);

                });

                var total = 0.0;
                var detailsdata = $('#detailsdata').handsontable('getData');
                angular.forEach(detailsdata, function(datalist, idx) {
                    console.log('----------');
                    var data = $("#detailsdata" + idx + datalist.portCode).handsontable('getData');
                    if (data != undefined) {
                        var len = data.length;

                        total = parseFloat(total) + parseFloat(isNaN($("#detailsdata" + idx + datalist.portCode).handsontable('getData', len - 1, 7, len - 1, 7)[0][0]) ? 0 : $("#detailsdata" + idx + datalist.portCode).handsontable('getData', len - 1, 7, len - 1, 7)[0][0]);

                    }
                });

                $("#detailsdata").handsontable('setDataAtCell', detailsdata.length - 1, 7, total, 'convert');

                $scope.$apply();
            }, 1000);

            $scope.tabdata = angular.copy(datas.lPortTariffBean);
        }).error(function(data) {

        });

    };
    $scope.onSelectVoyage111 = function($item) {
        $scope.portList = [];
        $http.post('app/portTariffDetails/port', $item.voyageCode).success(function(datas) {
            $scope.portList = datas.lPortTariffBean;
        }).error(function(data) {

        });
    };
    function hiddenRowRender(instance, td, row, col, prop, value, cellProperties) {
        td.style.display = "none";
    }
    function showRowRender(instance, td, row, col, prop, value, cellProperties) {
        td.style.display = "block";
    }
    function handsontableforport(portCode, data, idx, portseq) {

        var hot = $("#detailsdata" + idx + portCode).handsontable({
            data : data,
            stretchH : 'all',
            contextMenu : true,
            nativeScrollbars : true,
            formulas : true,
            autoWrapRow : true,
            minSpareRows : 0,
            colWidths : [ 200, 200, 150, 150, 200, 150, 150, 150 ],
            cells : function(row, col, prop) {
                
                var cellProperties = {};

                if (row === 0 || row === 1 || row === 2 || row === 3 || row === 4 || row === 5 || row === 6 || row === 8) {
                    cellProperties.renderer = firstRowRenderer;

                }
                
           /*     var port= $("#detailsdata" + idx + portCode).handsontable("getData", 2, 2, 2, 2)[0][0];
              var lightdues=  $("#detailsdata" + idx + portCode).handsontable("getData", 1, 5, 1, 5)[0][0];
              
              if(lightdues.toUpperCase() == 'N'){
                  
                 var type=$("#detailsdata" + idx + portCode).handsontable("getData", row, 0, row, 0)[0][0];
                 if(type.toUpperCase() == 'LIGHT DUES'){   
                     if(port == portCode)
                    cellProperties.renderer = hiddenRowRender;
                 }
                  
                 
              }else if(lightdues.toUpperCase() == 'Y'){
                  var type=$("#detailsdata" + idx + portCode).handsontable("getData", row, 0, row, 0)[0][0];
                
                  if(type.toUpperCase() == 'LIGHT DUES'){   
                      if(port == portCode)
                      cellProperties.renderer = showRowRender;
                  }
              }*/
              
                return cellProperties;
            },
            afterChange : function(changes, source) {

                if (source === 'convert')
                    return;

                var r, g, b, hex, i = 0, len, value;
                if (changes != null) {
                    var detailsdata = $("#detailsdata").handsontable("getData");
                    var data = $filter('filter')(detailsdata, {
                        portCode : portCode,
                        portseq : portseq
                    });
                
                    var date1 = new Date($scope.covertDate($("#detailsdata" + idx + portCode).handsontable("getData", 5, 5, 5, 5)[0][0]));
                    var date2 = new Date($scope.covertDate($("#detailsdata" + idx + portCode).handsontable("getData", 5, 3, 5, 3)[0][0]));
                    var diff = date1.getTime() - date2.getTime();
                    var days = Math.round(diff / (1000 * 60 * 60 * 24));

                    var diffDays = days * 24;

                    var date3 = new Date($scope.covertDate($("#detailsdata" + idx + portCode).handsontable("getData", 5, 5, 5, 5)[0][0]));
                    ;
                    var date4 = new Date($scope.covertDate($("#detailsdata" + idx + portCode).handsontable("getData", 5, 3, 5, 3)[0][0]));
                    ;
                    var diff1 = date3.getTime() - date4.getTime();

                    var hrs = Math.round(diff1 / (3600000));
                    if (portCode == 'PICT' || portCode == 'KGTL') {
                        hrs = Math.round(Math.ceil(diff1 / (3600000)));
                    }
                    if (portCode == 'VIZAG') {
                        hrs = Math.round(Math.ceil(diff1 / (3600000))) + 24;

                    }

                    $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', 6, 1, Math.round(hrs), 'convert');
                    $("#detailsdata" + idx + portCode).handsontable("setDataAtCell", 2, 3, Math.round(hrs), 'convert');

                    $("#detailsdata" + idx + portCode).handsontable("setDataAtCell", 1, 1, Math.round(Math.ceil(hrs / 24)), 'convert');

                    $scope.porttariff = {
                        "arrivalDate" : $("#detailsdata" + idx + portCode).handsontable("getData", 5, 5, 5, 5)[0][0],
                        "berthedDate" : $("#detailsdata" + idx + portCode).handsontable("getData", 5, 1, 5, 1)[0][0],
                        "departureDate" : $("#detailsdata" + idx + portCode).handsontable("getData", 5, 3, 5, 3)[0][0],
                        "tugBerthNo" : data[0].tugBerthNo,
                        "tugUnberthNo" : data[0].tugUnberthNo,
                        "tugHrsBerth" : data[0].tugHrsBerth,
                        "tugHrsUnberth" : data[0].tugHrsUnberth,
                        "currency" : "",
                        "exchangeRate" : '',
                        "othrs" : Math.round(hrs),
                        "granehrs" : '',
                        "distons" : data[0].distons,
                        "loadtons" : data[0].loadtons,
                        "pilotage" : '',
                        "unberth" : '',
                        "hatchcover" : $("#detailsdata" + idx + portCode).handsontable("getData", 4, 1, 4, 1)[0][0],
                        "gearbox" : $("#detailsdata" + idx + portCode).handsontable("getData", 4, 3, 4, 3)[0][0],
                        "units" : '1',
                        "nohrs" : Math.round(hrs),
                        "nomoves" : data[0].nomoves,
                        "noday" : Math.round(Math.ceil(hrs / 24)),
                        "na" : '1',
                        "grt" : $("#detailsdata" + idx + portCode).handsontable("getData", 3, 1, 3, 1)[0][0],
                        "nrt" : $("#detailsdata" + idx + portCode).handsontable("getData", 3, 3, 3, 3)[0][0],
                        "assist" : '1',
                        "nocall" : '1',
                        "tughrs" : $("#detailsdata" + idx + portCode).handsontable("getData", 1, 3, 1, 3)[0][0],
                        "berthhrs" : '',
                        "anchhrs" : '',
                        "tcall" : '1',
                        "regtonnage":data[0].regtonnage,
                        "loa" : data[0].loa,
                        "tuginhrs":data[0].tuginhrs,
                        "tugouthrs":data[0].tugouthrs,
                    };
                    var datas = $("#detailsdata" + idx + portCode).handsontable("getData");

                    angular.forEach(datas, function(datalist, dataidx) {
                        var calculation = datalist[5];
                        if (calculation != "" && calculation != undefined) {
                            if (dataidx > 8 && dataidx != datas.length - 1) {

                                if (datalist[8] == 'flat') {
                                    first = datalist[2];

                                    var calcu = 0.0;
                                    var calcu1 = 0.0;
                                    if (datalist[5] == '-') {
                                        first = 0;
                                    }

                                    if (datalist[5].indexOf("(") != -1) {
                                        var start = datalist[5].split("(");
                                        if (start.length > 1) {
                                            calcu = start[0].split(' ');

                                            start[1] = start[1].replace(')', '');

                                            calcu1 = start[1].split(' ');
                                        }

                                        var second = 0.0;

                                        if (calcu1.length == 1) {
                                            second = isNaN(parseFloat($scope.porttariff[calcu1[0].toLowerCase()])) ? calcu1[0] : parseFloat($scope.porttariff[calcu1[0].toLowerCase()]);
                                        }
                                        if (calcu1.length == 3) {
                                            var slabval = isNaN(parseFloat($scope.porttariff[calcu1[0].toLowerCase()])) ? calcu1[0] : parseFloat($scope.porttariff[calcu1[0].toLowerCase()]);

                                            second = parseFloat(slabval);
                                            var slabval1 = isNaN(parseFloat($scope.porttariff[calcu1[2].toLowerCase()])) ? calcu1[2] : parseFloat($scope.porttariff[calcu1[2].toLowerCase()]);

                                            if (calcu1[1] == '+')
                                                second = second + parseFloat(slabval1);
                                            if (calcu1[1] == '-')
                                                second = second - parseFloat(slabval1);
                                            if (calcu1[1] == '*')
                                                second = second * parseFloat(slabval1);
                                            if (calcu1[1] == '/')
                                                second = second / parseFloat(slabval1);
                                            if (calcu1[1] == '%')
                                                second = second % parseFloat(slabval1);

                                        }
                                        if (calcu.length >= 2) {
                                            first = datalist[2];
                                            if (calcu[1] == '+')
                                                first = first + second;
                                            if (calcu[1] == '-')
                                                first = first - second;
                                            if (calcu[1] == '*')
                                                first = first * second;
                                            if (calcu[1] == '/')
                                                first = first / second;
                                            if (calcu[1] == '%')
                                                first = first % second;

                                        }
                                    }

                                    if (portCode == 'AEJE1' || portCode == 'AEJE2' || portCode == 'AEJE3') {
                                        var localdata = parseFloat(first).toFixed(2);
                                        $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', dataidx, 6, Math.round(localdata), 'convert');
                                        var usddata = parseFloat(first / datalist[4]).toFixed(2);
                                        $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', dataidx, 7, Math.round(usddata), 'convert');
                                    } else {
                                        var localdata = parseFloat(first).toFixed(2);
                                        $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', dataidx, 6, localdata, 'convert');
                                        var usddata = parseFloat(first / datalist[4]).toFixed(2);
                                        $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', dataidx, 7, usddata, 'convert');
                                    }

                                } else if (datalist[8] == 'slab') {
                                    var start = datalist[5].split(" ");
                                    var first = datalist[2];
                                    if (start == '-') {
                                        first = 0;
                                    }

                                    if (start.length == 2) {
                                        first = datalist[2];
                                        var slabval = isNaN(parseFloat($scope.porttariff[start[1].toLowerCase()])) ? start[1] : parseFloat($scope.porttariff[start[1].toLowerCase()]);
                                        //    var slabval=  $scope.porttariff[start[1].toLowerCase()]!=undefined?$scope.porttariff[start[1].toLowerCase()]:start[1];
                                        first = first * parseFloat(slabval);

                                    }
                                    if (start.length == 3) {

                                        start[2] = isNaN(parseFloat($scope.porttariff[start[2].toLowerCase()])) ? start[2] : parseFloat($scope.porttariff[start[2].toLowerCase()]);
                                        if (start[1] == '+')
                                            first = first + start[2];
                                        if (start[1] == '-')
                                            first = first - start[2];
                                        if (start[1] == '*')
                                            first = first * start[2];
                                        if (start[1] == '/')
                                            first = first / start[2];
                                        if (start[1] == '%')
                                            first = first % start[2];

                                    }
                                    if (start.length == 5) {

                                        start[2] = isNaN(parseFloat($scope.porttariff[start[2].toLowerCase()])) ? start[2] : parseFloat($scope.porttariff[start[2].toLowerCase()]);
                                        if (start[1] == '+')
                                            first = first + start[2];
                                        if (start[1] == '-')
                                            first = first - start[2];
                                        if (start[1] == '*')
                                            first = first * start[2];
                                        if (start[1] == '/')
                                            first = first / start[2];
                                        if (start[1] == '%')
                                            first = first % start[2];

                                        start[4] = isNaN(parseFloat($scope.porttariff[start[4].toLowerCase()])) ? start[4] : parseFloat($scope.porttariff[start[4].toLowerCase()]);

                                        if (start[3] == '+')
                                            first = first + start[4];
                                        if (start[3] == '-')
                                            first = first - start[4];
                                        if (start[3] == '*')
                                            first = first * start[4];
                                        if (start[3] == '/')
                                            first = first / start[4];
                                        if (start[3] == '%')
                                            first = first % start[4];

                                    }

                                    if (start.length == 7) {

                                        if ((portCode == 'PICT' || portCode == 'KGTL') && datalist[5].indexOf('NOHRS / 12') != -1) {
                                            var noHrs = isNaN(parseFloat($scope.porttariff['NOHRS'.toLowerCase()])) ? 0 : parseFloat($scope.porttariff['NOHRS'.toLowerCase()]);
                                            var totalHr = Math.round(Math.ceil(noHrs / 12));
                                            var grt = isNaN(parseFloat($scope.porttariff['GRT'.toLowerCase()])) ? 0 : parseFloat($scope.porttariff[start[2].toLowerCase()]);
                                            first = start[0] * totalHr * grt;
                                        }

                                        else {
                                            start[2] = isNaN(parseFloat($scope.porttariff[start[2].toLowerCase()])) ? start[2] : parseFloat($scope.porttariff[start[2].toLowerCase()]);
                                            if (start[1] == '+')
                                                first = first + start[2];
                                            if (start[1] == '-')
                                                first = first - start[2];
                                            if (start[1] == '*')
                                                first = first * start[2];
                                            if (start[1] == '/')
                                                first = first / start[2];
                                            if (start[1] == '%')
                                                first = first % start[2];

                                            start[4] = isNaN(parseFloat($scope.porttariff[start[4].toLowerCase()])) ? start[4] : parseFloat($scope.porttariff[start[4].toLowerCase()]);

                                            if (start[3] == '+')
                                                first = first + start[4];
                                            if (start[3] == '-')
                                                first = first - start[4];
                                            if (start[3] == '*')
                                                first = first * start[4];
                                            if (start[3] == '/')
                                                first = first / start[4];
                                            if (start[3] == '%')
                                                first = first % start[4];

                                            start[6] = isNaN(parseFloat($scope.porttariff[start[6].toLowerCase()])) ? start[6] : parseFloat($scope.porttariff[start[6].toLowerCase()]);

                                            if (start[5] == '+')
                                                first = first + start[6];
                                            if (start[5] == '-')
                                                first = first - start[6];
                                            if (start[5] == '*')
                                                first = first * start[6];
                                            if (start[5] == '/')
                                                first = first / start[6];
                                            if (start[5] == '%')
                                                first = first % start[6];
                                        }

                                    }

                                    if (portCode == 'AEJE1' || portCode == 'AEJE2' || portCode == 'AEJE3') {
                                        var localdata = parseFloat(first).toFixed(2);
                                        $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', dataidx, 6, Math.round(localdata), 'convert');
                                        var usddata = parseFloat(first / datalist[4]).toFixed(2);
                                        $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', dataidx, 7, Math.round(localdata / 3.67), 'convert');
                                    } else if (portCode == 'SADMM' || portCode == 'SAJUB') {
                                        var localdata = parseFloat(first).toFixed(2);
                                        $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', dataidx, 6, parseFloat(localdata).toFixed(2), 'convert');
                                        var usddata = parseFloat(first / datalist[4]).toFixed(2);
                                        $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', dataidx, 7, parseFloat(localdata / 3.75).toFixed(2), 'convert');
                                    } else if (portCode == 'BHBAH') {
                                        var localdata = parseFloat(first).toFixed(2);
                                        $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', dataidx, 6, parseFloat(localdata).toFixed(2), 'convert');
                                        var usddata = parseFloat(first / datalist[4]).toFixed(2);
                                        $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', dataidx, 7, parseFloat(usddata).toFixed(2), 'convert');
                                    } else {
                                        var localdata = parseFloat(first).toFixed(2);
                                        $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', dataidx, 6, localdata, 'convert');
                                        var usddata = parseFloat(first / datalist[4]).toFixed(2);
                                        $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', dataidx, 7, usddata, 'convert');
                                    }
                                } else if (datalist[8] == 'increamental') {
                                    var first = datalist[2];
                                    if (datalist[5].indexOf('+') == -1) {
                                        var grt = isNaN(parseFloat($scope.porttariff.grt)) ? 1 : parseFloat($scope.porttariff.grt);
                                        var second = datalist[5].split(" ");   
                                        if(second.length>=5){
                                            second[4] = isNaN(parseFloat($scope.porttariff[second[4].toLowerCase()])) ? second[4] : parseFloat($scope.porttariff[second[4].toLowerCase()]);

                                            if (second[3] == '+')
                                                first = first + second[4];
                                            if (second[3] == '-')
                                                first = first - second[4];
                                            if (second[3] == '*')
                                                first = first * second[4];
                                            if (second[3] == '/')
                                                first = first / second[4];
                                            if (second[3] == '%')
                                                first = first % second[4];
                                            
                                            
                                           
                                        }
                                        first = parseFloat(grt) * first;
                                    } else {

                                        var start = datalist[5].split("+");
                                        var first = datalist[2];
                                        var fihf = start[0].split('*');    
                                        var second = start[1].split(" ");     
                                        var grt = isNaN(parseFloat($scope.porttariff.grt)) ? 1 : parseFloat($scope.porttariff.grt);
                                        var diff = parseFloat(grt) - parseFloat(fihf[0]);                                       
                                        first = diff * first;
                                        var previousincre = parseFloat(fihf[0]) * parseFloat(fihf[1]);
                                     
                                        if(second.length>=5){
                                            second[4] = isNaN(parseFloat($scope.porttariff[second[4].toLowerCase()])) ? second[4] : parseFloat($scope.porttariff[second[4].toLowerCase()]);

                                            if (second[3] == '+')
                                                first = first + second[4];
                                            if (second[3] == '-')
                                                first = first - second[4];
                                            if (second[3] == '*')
                                                first = first * second[4];
                                            if (second[3] == '/')
                                                first = first / second[4];
                                            if (second[3] == '%')
                                                first = first % second[4];
                                            
                                            
                                           
                                        }
                                        first = previousincre + first;

                                    }
                                    var localdata = parseFloat(first).toFixed(2);
                                    $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', dataidx, 6, localdata, 'convert');
                                    var usddata = parseFloat(first / datalist[4]).toFixed(2);
                                    $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', dataidx, 7, usddata, 'convert');

                                }
                                var lightdues=  $("#detailsdata" + idx + portCode).handsontable("getData", 1, 5, 1, 5)[0][0];
                                if (portCode == 'INPAV' || portCode == 'INCOK') {
                                    if(lightdues.toUpperCase() == 'N'){
                                        var amount=0.0;
                                        if(datalist[0] == 'PORT DUES'){   
                                            $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', dataidx, 6, parseFloat(amount).toFixed(2), 'convert');
                                            var usddata = parseFloat(first / datalist[4]).toFixed(2);
                                            $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', dataidx, 7,  parseFloat(amount).toFixed(2), 'convert');
                                        }
                                    }
                                    }else{
                                if(lightdues.toUpperCase() == 'N'){
                                    var amount=0.0;
                                    if(datalist[0] == 'LIGHT DUES'){   
                                        $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', dataidx, 6, parseFloat(amount).toFixed(2), 'convert');
                                        var usddata = parseFloat(first / datalist[4]).toFixed(2);
                                        $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', dataidx, 7,  parseFloat(amount).toFixed(2), 'convert');
                                    }
                                }
                                }
                                if (idx == changes[i][0]) {
                                    var datalistcal = datalist[5].replace(changes[i][2], changes[i][3]);

                                    $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', dataidx, 5, datalistcal, 'convert');

                                }
                            }
                        }
                    })
                  
                    var totalusd = 0.0;
                    var total = 0.0;
                    var serviceTax = 0.0;
                    var serviceTaxUSD = 0.0;
                  
                    
                    angular.forEach(datas, function(list, dataidx) {

                        if (data[0].servicecount > 0) {

                            if (list[6] != "" && list[7] != "" && dataidx != datas.length - 1 && dataidx != datas.length - 2) {

                                total = parseFloat(total) + parseFloat(isNaN(list[6]) ? 0 : list[6]);
                                totalusd = parseFloat(totalusd) + parseFloat(isNaN(list[7]) ? 0 : list[7]);

                                if (list[list.length - 1] == 'Y') {
                                    console.log(list[0] + '---' + list[6]);
                                    serviceTax = parseFloat(serviceTax) + parseFloat(isNaN(list[6]) ? 0 : list[6]);
                                    serviceTaxUSD = parseFloat(serviceTaxUSD) + parseFloat(isNaN(list[7]) ? 0 : list[7]);

                                }
                            

                            }
                        } else {
                            if (list[6] != "" && list[7] != "" && dataidx != datas.length - 1) {
                             
                                console.log(list[4] + '---' + list[5]);
                                total = parseFloat(total) + parseFloat(isNaN(list[6]) ? 0 : list[6]);
                                totalusd = parseFloat(totalusd) + parseFloat(isNaN(list[7]) ? 0 : list[7]);

                                if (list[list.length - 1] == 'Y') {
                                    serviceTax = parseFloat(serviceTax) + parseFloat(isNaN(list[6]) ? 0 : list[6]);
                                    serviceTaxUSD = parseFloat(serviceTaxUSD) + parseFloat(isNaN(list[7]) ? 0 : list[7]);

                                }
                               
                            }
                        }

                    });
                    if (data[0].servicecount > 0) {
                        var serviceTaxPer = data[0].serviceTax;
                        if (portCode == 'AEJE1' || portCode == 'AEJE2' || portCode == 'AEJE3') {
                            $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', datas.length - 2, 6, Math.round((serviceTax * parseFloat(serviceTaxPer))).toFixed(2), 'convert');
                            $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', datas.length - 2, 7, Math.round((serviceTaxUSD * parseFloat(serviceTaxPer))).toFixed(2), 'convert');
                            total = total + (serviceTax * parseFloat(serviceTaxPer)) / 100;
                            totalusd = totalusd + (serviceTaxUSD * parseFloat(serviceTaxPer)) / 100

                        } else {
                            $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', datas.length - 2, 6, parseFloat((serviceTax * parseFloat(serviceTaxPer)) / 100).toFixed(2), 'convert');
                            $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', datas.length - 2, 7, parseFloat((serviceTaxUSD * parseFloat(serviceTaxPer)) / 100).toFixed(2), 'convert');
                            total = total + (serviceTax * parseFloat(serviceTaxPer)) / 100;
                            totalusd = totalusd + (serviceTaxUSD * parseFloat(serviceTaxPer)) / 100
                        }

                    }
                    total= isNaN(total) ? 0 : total;
                    totalusd= isNaN(totalusd) ? 0 : totalusd
                    if (portCode == 'AEJE1' || portCode == 'AEJE2' || portCode == 'AEJE3') {
                        $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', datas.length - 1, 6, Math.round(total), 'convert');
                        $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', datas.length - 1, 7, Math.round(total / 3.67), 'convert');
                    } else {
                        $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', datas.length - 1, 6, parseFloat(total).toFixed(2), 'convert');
                        $("#detailsdata" + idx + portCode).handsontable('setDataAtCell', datas.length - 1, 7, parseFloat(totalusd).toFixed(2), 'convert');
                    }

                    angular.forEach(detailsdata, function(datalist, idx) {
                        if (datalist.portCode == portCode) {
                            if (portCode == 'AEJE1' || portCode == 'AEJE2' || portCode == 'AEJE3') {
                                $("#detailsdata").handsontable('setDataAtCell', idx, 7, Math.round(totalusd), 'convert');
                            } else {
                                $("#detailsdata").handsontable('setDataAtCell', idx, 7, totalusd, 'convert');
                            }
                        }

                    });

                    var total = 0.0;
                    var detailsdata = $('#detailsdata').handsontable('getData');
                    angular.forEach(detailsdata, function(datalist, dataidx) {
                        console.log('----------');
                        var data = $("#detailsdata" + datalist.portCode).handsontable('getData');
                        if (data != undefined) {
                            var len = data.length;

                            total = parseFloat(total) + parseFloat(isNaN($("#detailsdata" + dataidx + datalist.portCode).handsontable('getData', len - 1, 7, len - 1, 7)[0][0]) ? 0 : $("#detailsdata" + datalist.portCode).handsontable('getData', len - 1, 7, len - 1, 7)[0][0]);

                        }
                    });
                    $("#detailsdata").handsontable('setDataAtCell', detailsdata.length - 1, 7, total, 'convert');
                }
            }
        });

    }

    function hideActivePapers(data) {

        var hot = $("#detailsdata").handsontable({
            data : data,
            stretchH : 'all',
            contextMenu : true,
            nativeScrollbars : true,
            formulas : true,
            autoWrapRow : true,
            minSpareRows : 0,
            colHeaders : [ "Port", "Arrival Time", "Berthing Time", "Departure Time", "GRT", "NRT", "TOTAL HRS", "PORT COST", "HATCH COVER MOVES", "NUMBER OF MOVES", "TOTAL TUG BERTHING", "TOTAL TUG UNBERTHING", "DISCHARGE TONS", "Exchange Rate", "LOA", "TUG BERTHING HRS", "GEAR BOX", "TUG UNBERTHING HRS", "LOAD TONS" ,"REGISTER TONNAGE","TUG IN HRS","TUG OUT HRS"],
            colWidths : [ 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100, 100,100, 100,100 ],
            columns : [ {
                "data" : "portCode",
                "format" : 'text'

            }, {
                "data" : "arrivalDate",
                "format" : 'text'

            }, {
                "data" : "berthedDate",
                "format" : "0.0",
                "type" : "text"
            }, {
                "data" : "departureDate",
                "type" : "text"
            }, {
                "data" : "grt",
                "format" : "0.0",
                "type" : "numeric"
            }, {
                "data" : "nrt",
                "format" : "0.0",
                "type" : "numeric"
            }, {
                "data" : "nohrs",
                "format" : "0.0",
                "type" : "numeric"

            }, {
                "data" : "portCost",
                "format" : "0.0",
                "type" : "numeric"

            }, {
                "data" : "hatchcover",
                "format" : "0.0",
                "type" : "numeric"
            }, {
                "data" : "nomoves",
                "format" : "0.0",
                "type" : "numeric"
            }, {
                "data" : "tugBerthNo",
                "format" : "0.0",
                "type" : "numeric"
            }, {
                "data" : "tugUnberthNo",
                "format" : "0.0",
                "type" : "numeric"
            }, {
                "data" : "discTons",
                "format" : "0.0",
                "type" : "numeric"
            }, {
                "data" : "exchangeRate",
                "format" : "0.0",
                "type" : "numeric"
            }, {
                "data" : "loa",
                "format" : "0.0",
                "type" : "text"
            }, {
                "data" : "tugHrsBerth",
                "type" : "text"
            }, {
                "data" : "gearbox",
                "format" : "0.0",
                "type" : "numeric"
            }, {
                "data" : "tugHrsUnberth",
                "type" : "text"
            }, {
                "data" : "loadtons",
                "format" : "0.0",
                "type" : "numeric"
            }, {
                "data" : "regtonnage",
                "format" : "0.0",
                "type" : "numeric"
            }, {
                "data" : "tuginhrs",
                "format" : "0.0",
                "type" : "numeric"
            }, {
                "data" : "tugouthrs",
                "format" : "0.0",
                "type" : "numeric"
            }

            ],
            afterChange : function(changes, source) {

                if (source === 'convert')
                    return;

                var r, g, b, hex, i = 0, len, value;
                if (changes != null) {
                    var portCode = $('#detailsdata').handsontable('getDataAtCell', changes[i][0], "portCode", changes[i][0], "portCode");
                    console.log(changes);
                    value = changes[i][1];
                    if (value == 'grt') {
                        $('#detailsdata' + changes[i][0] + portCode).handsontable('setDataAtCell', 3, 1, changes[i][3].toFixed(2));
                    }
                    if (value == 'nrt') {
                        $('#detailsdata' + changes[i][0] + portCode).handsontable('setDataAtCell', 3, 3, changes[i][3].toFixed(2));
                    }
                    /*  if (value == 'exchangeRate') {
                          $('#detailsdata'+portCode).handsontable('setDataAtCell', 0, 3, changes[i][3].toFixed(2));
                      }*/
                    if (value == 'nohrs') {
                        var days = Math.round(changes[i][3] / 24)
                        $('#detailsdata' + changes[i][0] + portCode).handsontable('setDataAtCell', 1, 1, days.toFixed(2));
                        $('#detailsdata' + changes[i][0] + portCode).handsontable('setDataAtCell', 2, 3, changes[i][3].toFixed(2));
                    }

                    if (value == 'gearbox') {
                        $('#detailsdata' + changes[i][0] + portCode).handsontable('setDataAtCell', 4, 3, changes[i][3].toFixed(2));
                    }
                    if (value == 'hatchcover') {

                        $('#detailsdata' + changes[i][0] + portCode).handsontable('setDataAtCell', 4, 1, changes[i][3].toFixed(2));
                    }
                    if (value == 'berthedDate') {
                        var date1 = new Date($scope.covertDate($("#detailsdata").handsontable("getData", changes[i][0], 3, changes[i][0], 3)[0][0]));
                        var date2 = new Date($scope.covertDate(changes[i][3]));
                        var diff = date1.getTime() - date2.getTime();
                        var days = Math.round(diff / (3600000));

                        var diffDays = days * 24;
                        $("#detailsdata").handsontable("setDataAtCell", changes[i][0], 6, diffDays.toFixed(2), 'convert');
                        $('#detailsdata' + changes[i][0] + portCode).handsontable('setDataAtCell', 5, 3, changes[i][3]);
                        $('#detailsdata' + changes[i][0] + portCode).handsontable('setDataAtCell', 6, 3, Math.round(diffDays));
                        $("#detailsdata" + changes[i][0] + portCode).handsontable("setDataAtCell", 2, 3, Math.round(diffDays), 'convert');

                    }
                    if (value == 'arrivalDate') {
                        $('#detailsdata' + changes[i][0] + portCode).handsontable('setDataAtCell', 5, 1, changes[i][3]);

                        var date1 = new Date($scope.covertDate($("#detailsdata").handsontable("getData", changes[i][0], 3, changes[i][0], 3)[0][0]));
                        var date2 = new Date($scope.covertDate(changes[i][3]));

                        var diff1 = date1.getTime() - date2.getTime();

                        var hrs = Math.round(diff1 / (3600000));

                        $("#detailsdata" + changes[i][0] + portCode).handsontable("setDataAtCell", 1, 1, Math.round(Math.ceil(hrs / 24)), 'convert');

                    }
                    if (value == 'departureDate') {
                        var date1 = new Date($scope.covertDate(changes[i][3]));
                        var date2 = new Date($scope.covertDate($("#detailsdata").handsontable("getData", changes[i][0], 2, changes[i][0], 2)[0][0]));
                        var diff = date1.getTime() - date2.getTime();
                        var days = Math.abs(diff / (1000 * 60 * 60 * 24));

                        var diffDays = days * 24;
                        $("#detailsdata").handsontable("setDataAtCell", changes[i][0], 6, diffDays.toFixed(2), 'convert');

                        $('#detailsdata' + changes[i][0] + portCode).handsontable('setDataAtCell', 6, 1, diffDays.toFixed(2));
                        $('#detailsdata' + changes[i][0] + portCode).handsontable('setDataAtCell', 5, 5, changes[i][3]);

                        var date2 = new Date($scope.covertDate($("#detailsdata").handsontable("getData", 0, 1, 0, 1)[0][0]));
                        var date1 = new Date($scope.covertDate(changes[i][3]));

                        var diff1 = date1.getTime() - date2.getTime();

                        var hrs = Math.round(diff1 / (3600000));
                        var tohrs = Math.round(diff / (3600000));

                        $("#detailsdata" + changes[i][0] + portCode).handsontable('setDataAtCell', 6, 1, Math.round(diffDays), 'convert');
                        $("#detailsdata" + changes[i][0] + portCode).handsontable("setDataAtCell", 2, 3, Math.round(tohrs), 'convert');

                        $("#detailsdata" + changes[i][0] + portCode).handsontable("setDataAtCell", 1, 1, Math.round(Math.ceil(hrs / 24)), 'convert');

                    }
                    if (value == 'tugBerthNo') {

                        var tughrs = parseInt(changes[i][3]) + parseInt($("#detailsdata").handsontable("getData", 0, 11, 0, 11)[0][0])

                        $('#detailsdata' + changes[i][0] + portCode).handsontable('setDataAtCell', 1, 3, tughrs.toFixed(2));

                    }
                    if (value == 'tugUnberthNo') {

                        var tughrs = parseInt(changes[i][3]) + parseInt($("#detailsdata").handsontable("getData", 0, 10, 0, 10)[0][0])

                        $('#detailsdata' + changes[i][0] + portCode).handsontable('setDataAtCell', 1, 3, tughrs.toFixed(2));

                    }
                    if (value == 'tuginhrs') {
                        var tughrs = parseInt(changes[i][3]);

                        $('#detailsdata' + changes[i][0] + portCode).handsontable('setDataAtCell', 1, 3, tughrs.toFixed(2));

                    }
                    
                    if (value == 'tugouthrs') {
                        var tughrs = parseInt(changes[i][3]);

                        $('#detailsdata' + changes[i][0] + portCode).handsontable('setDataAtCell', 1, 3, tughrs.toFixed(2));

                    }
                }

                var total = 0.0;
                var detailsdata = $('#detailsdata').handsontable('getData');
                angular.forEach(detailsdata, function(datalist, idx) {
                    console.log('----------');
                    var data = $("#detailsdata" + datalist.portCode).handsontable('getData');
                    if (data != undefined) {
                        var len = data.length;

                        console.log($("#detailsdata" + datalist.portCode).handsontable('getData', len - 1, 4, len - 1, 4));
                        ;
                        total = parseFloat(total) + parseFloat(isNaN($("#detailsdata" + idx + datalist.portCode).handsontable('getData', len - 1, 7, len - 1, 7)[0][0]) ? 0 : $("#detailsdata" + idx + datalist.portCode).handsontable('getData', len - 1, 7, len - 1, 7)[0][0]);

                    }
                });
                $("#detailsdata").handsontable('setDataAtCell', detailsdata.length - 1, 7, total, 'convert');

            }

        });

    }

    function firstRowRenderer(instance, td, row, col, prop, value, cellProperties) {
        Handsontable.renderers.TextRenderer.apply(this, arguments);
        td.style.fontWeight = 'bold';
        td.style.color = '#ffffff';
        td.style.background = '#5F9EA0';
    }

});

app.controller('PortTariffDetailListCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,$controller) {
    $scope.porttariff = {
        vessel : null,
        voyage : null,
        port : null,
        portseq : null,
        jvCreatedDate : ''
    };
    
    $scope.refershdata=function(){
	logger.clearNew();
        if($scope.porttariff.voyage.id ==undefined){
            logger.logErrorNew("Please select voyage");
                return false;
        }
        if($scope.porttariff.vessel.id ==undefined){
            logger.logErrorNew("Please select vessel");
            return false;
        }
        
        var url = 'app/portTariffDetails/refresh?voyage=' + $scope.porttariff.voyage.id +'&vessel=' + $scope.porttariff.vessel.id ;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.onSearch();
                logger.logSuccess("Refreshed successfully");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
    
	$scope.exportportTariffData = function() {
		logger.clearNew();
		if ($scope.porttariff.voyage.id == undefined) {
			logger.logErrorNew("Please select voyage");
			return false;
		}
		if ($scope.porttariff.vessel.id == undefined) {
			logger.logErrorNew("Please select vessel");
			return false;
		}
		$scope.manaulCalcParam = "-";

		$scope.porttariff.filePath = "filePath/PortTariffDetails-" + $scope.porttariff.voyage.id + ".xls";
		$scope.porttariff.fileName = "PortTariffDetails-" + $scope.porttariff.voyage.id + ".xls";
		var url = 'app/portTariffDetails/portTariffExcelExport?voyage=' + $scope.porttariff.voyage.id + '&vessel=' + $scope.porttariff.vessel.id + '&manaulCalcParam=' + $scope.manaulCalcParam;
		$http.get(url).success(function(data) {
			console.log(data);
			console.log(data.fileName);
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
    $scope.onSearch = function($item) {
        $scope.rowCollection = [];

        $scope.obj = {
            vesselCode : $scope.porttariff.vessel == undefined || $scope.porttariff.vessel == null || $scope.porttariff.voyage == ""? '' : $scope.porttariff.vessel.vesselCode,
            voyageCode : $scope.porttariff.voyage == undefined || $scope.porttariff.voyage == null || $scope.porttariff.voyage == ""? '' : $scope.porttariff.voyage.id,
            portCode : $scope.porttariff.port == undefined || $scope.porttariff.port == null || $scope.porttariff.port == "" ? '' : $scope.porttariff.port.portCode,
            portseq : $scope.porttariff.port == undefined || $scope.porttariff.port == null || $scope.porttariff.port == "" ? '' : $scope.porttariff.port.portseq

        }
        console.log($scope.obj);
        $http.post('app/portTariffDetails/search', $scope.obj).success(function(datas) {

            if (datas.success == true) {
                $scope.pushTranslationListUtil(datas);
            } else {

                $scope.showEmptyLabel = true;

                logger.logError("Error Please Try Again");
            }

        }).error(function(data) {

        });
    };

    $scope.getDropdownvalue = function() {
        $scope.defaultvoyageList = [];
        $http.get('app/portTariffDetails/vessel?formCode='+$('#form_code_id').val()).success(function(datas) {
            $scope.vesselList = datas.lPortTariffBean;
            $scope.defaultvesselList = datas.lPortTariffBean;
        }).error(function(data) {

        });
        $scope.$watch('porttariff.vessel', function(newValue, oldValue) {
            var tempvoyagelist = [];
            if (newValue != '' && newValue != undefined) {

                $http.get('app/commonUtility/voyageList?vesselCode='+newValue.id).success(function(datas) {
                    $scope.voyageList = datas;
                }).error(function(data) {

                });

                $scope.voyage = '';
            } else {

                $scope.voyageList = [];
                $scope.voyage = '';
                $scope.porttariff.voyage = ''
                $scope.porttariff.port = '';
                $scope.port = '';
                $scope.portList = [];
            }
        });
  
        $scope.$watch('porttariff.voyage', function(newValue, oldValue) {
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
        });

        $scope.$watch('porttariff.port', function(newValue, oldValue) {
            if (newValue != '' && newValue != undefined) {

            } else {

            }
        });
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
    
    $scope.openDatePopup = function(objPorttariffItem){
        $scope.poplist=objPorttariffItem; 
         $('#approvebutton').attr('disabled', true);
              ngDialog.open({
                scope : $scope,
                template : 'estimateacctposting',
                controller : $controller('estimatesDateCtrl', {
                    $scope : $scope
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : false,
                preCloseCallback : $scope.getList
            });
         }
    
    $scope.approveRow=function(poplists){
	logger.clearNew();
        $http.post('app/portTariffDetails/checkShiftBooking', $scope.poplists).success(function(datas) {
        if(datas.success){
            $http.post('app/portTariffDetails/saveEstimate', $scope.poplists).success(function(datas) {
                if(datas.success){                
                    logger.logSuccess(datas.message);
                }else{
                    logger.logErrorNew(datas.message);
                }         
            }).error(function(data) {

            });   
        }else{
            logger.logErrorNew("Can't Approve, Port sequence mismatch between Plan Voyage and loading summary..");
        }
       
    }).error(function(data) {

    }); 
    }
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
        $location.path('/portTariffDetails/add');

    }
    $scope.testCal = function() {
        $location.path('/portTariffDetails/test');

    }
    $scope.testCalold = function() {
        $location.path('/portTariffDetails/testold');

    }
    $scope.editRowBtn = function(tariffcode) {
        $location.path('/portTariffDetails/edit/' + tariffcode);

    }
    $scope.deleteRow = function(tariffcode, index) {

        ngDialog.openConfirm().then(function() {
            var myURL = 'app/portTariffDetails/deletePortTariff';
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
        if (utilsService.isUndefinedOrNull(data.lCalcTariffBean)) {

            $scope.showEmptyLabel = true;

        } else {

            $scope.rowCollection = $scope.rowCollection.concat(data.lCalcTariffBean);

        }
    };

});


app.controller('estimatesDateCtrl', function($scope, $rootScope,sharedProperties, 
        logger,$http,$filter, $location,$stateParams, validationService, toaster, $window,ngDialog, $timeout) {
    $timeout(function() {
        $('#estimate_approve_Date').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });
        }, 500);
    
   $scope.confirm = function(){
	logger.clearNew();
        $scope.porttariff.jvCreatedDate=$('#approvedDt').val();
        if( $scope.porttariff.jvCreatedDate=='' ||  $scope.porttariff.jvCreatedDate==null){
            logger.logErrorNew("Please select date.");
//          $('#approvebutton').attr('disabled', false);
        } else if ($scope.poplist.calcUsd >= 500 && $scope.poplist.pendingWPRClosed) {
			logger.logErrorNew("Pending WPR Closed for the voyage. Amount greater than 500 USD is not allowed");
		}
        else{
            var res=$scope.porttariff.jvCreatedDate.split("/");
            $http.get('app/cashbankreceipt/getloggedcompany2?closingDate='+$scope.porttariff.jvCreatedDate+ '&voyage=' +$scope.poplist.voyage).success(function(datas) {
                  if(datas){
                       logger.logErrorNew("Account closed for year"+'\n'+res[2]);
//                     $scope.agencyTariff.jvCreatedDate= today;
                  }else{
                        $scope.poplists = {
                                tariffCode : $scope.poplist.tariffCode,
                                port : $scope.poplist.port,
                                portSequence : $scope.poplist.portSequence,
                                vesselName : $scope.poplist.vesselName,
                                voyage : $scope.poplist.voyage,
                                calctariff : $scope.poplist.calctariff,
                                calcUsd : $scope.poplist.calcUsd,
                                jvCreatedDate : $scope.porttariff.jvCreatedDate
                         }
                        $scope.approveRow($scope.poplists);
                        ngDialog.close();
                 }
           });
            
        }
    }
    $scope.closePopup = function(){
        ngDialog.close();
        $('#approvebutton').attr('disabled', false);
    }
});

app.controller('PortTariffDetailEditCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $stateParams) {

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
        $location.path('/portTariffDetails/List');
    }
    $scope.getDropdownvalue = function() {
        

        

        $http.get('app/portTariffDetails/vessel?formCode='+$('#form_code_id').val()).success(function(datas) {
            $scope.vesselList = datas.lPortTariffBean;
            $scope.flag="No";
            $scope.manaulCalcParam='';
            $http.post('app/portTariffDetails/editDetails', $stateParams.tariffcode).success(function(datas) {
                $scope.portTariffdetails = datas.lPortTariffBean;
                $http.get('app/portTariffDetails/portTariffTest?acctHdCode='+$scope.portTariffdetails[0].acctHdCode+"&vessel="+$scope.portTariffdetails[0].vesselCode+"&voyage="
                        +$scope.portTariffdetails[0].voyageCode+"&port="+$scope.portTariffdetails[0].portCode+"&portseq="+$scope.portTariffdetails[0].portseq+"&flag="+$scope.flag+"&manaulCalcParam="+$scope.manaulCalcParam).success(function(handdatas) {
                            
                            handsontableforport(handdatas.listData);
                }).error(function(data) {

                });
              
                $scope.porttariff.vesselCode = $scope.portTariffdetails[0].vesselCode;
                $scope.porttariff.voyageCode = $scope.portTariffdetails[0].voyageCode;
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
        }).error(function(data) {

        });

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
        $scope.porttariff.portCode = $scope.porttariff.portCode;
        $scope.porttariff.portseq = $scope.porttariff.portseq;
        $scope.porttariff.portCode = $scope.porttariff.portCode;
        $scope.porttariff.vessel = $scope.porttariffs.vesselCode;
        $scope.porttariff.voyage = $scope.porttariffs.voyageCode;
        $scope.porttariff.port = $scope.porttariff.portCode;

        $scope.porttariff.tariffCode = $stateParams.tariffcode;

        $scope.porttariff.arrivalDate = $filter('date')($('#arrivalDate').val(), 'MM/dd/yyyy HH:mm');
        $scope.porttariff.departureDate = $filter('date')($('#departureDate').val(), 'MM/dd/yyyy HH:mm');
        $scope.porttariff.berthedDate = $filter('date')($('#berthedDate').val(), 'MM/dd/yyyy HH:mm');
         console.log($scope.porttariff);

        $http.post('app/portTariffDetails/update', $scope.porttariff).success(function(datas) {
            if (datas.success == true) {
                logger.logSuccess("Data Updated Successfully");
                $location.path('/portTariffDetails/List');
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.onSelectportseq = function($item) {
        if ($scope.porttariffs.port != '' && $scope.porttariffs.port != undefined) {

            $scope.obj = {
                vesselCode : $scope.porttariffs.vessel.vesselCode,
                voyageCode : $scope.porttariffs.voyage.voyageCode,
                portCode : $scope.porttariffs.port.portCode,
                portseq : $scope.porttariffs.port.portseq,
                grt : $scope.porttariff.grt
            }
            $scope.portTariffdetails = [];
            $http.post('app/portTariffDetails/vesseldetails', $scope.obj).success(function(datas) {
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
     
      
      
        var hot = $("#detailsdata").handsontable({
            data: data,
            minSpareRows: 1,
            colHeaders: true,
            rowHeaders: true,
            contextMenu: true,
            manualColumnResize: true,
            colWidths : [ 100, 150, 150, 150, 150, 150, 150, 150 ],
            formulas: true,
            afterChange: function(changedCells, source) {
                console.log(source, 'changedCells: ', changedCells);
                if(source === 'alter' || source === 'edit' || source === 'autofill' || source === "loadData") {
                    changedCells = JSON.parse(JSON.stringify(changedCells));
                    
                  var handsondata = $("#detailsdata").handsontable("getData");
                  
                  console.log(handsondata);
                    
                    
                    var rowi, coli, newVal, computedVal;
                  
                    for(var i=0; i<handsondata.length; i++) {
                        if(data[i].length>0 && data[i][1]!=null && data[i][1]=="TOTAL"){

                          var  localVal = this.plugin.matrix.getItem(
                                    this.plugin.utils.translateCellCoords({row: i, col: 6})
                            );
                          var  localUsdVal = this.plugin.matrix.getItem(
                                  this.plugin.utils.translateCellCoords({row: i, col: 7})
                          );
                            if(localVal) {
                                    $scope.porttariff.total=localVal.value; 
                            }  
                            if(localUsdVal) {
                                $scope.porttariff.totalUsd=localUsdVal.value;
                             
                        }  
                    
                        }
                    }
                    
                }
            }
          })
    }

    $scope.grtchange = function() {
        $('#detailsdata').handsontable('setDataAtCell', 3, 1, parseFloat($scope.porttariff.grt).toFixed(2));
    }
    $scope.nrtchange = function() {
        $('#detailsdata').handsontable('setDataAtCell', 3, 3, parseFloat($scope.porttariff.nrt).toFixed(2));
    }
    $scope.nohrschange = function() {
        var days = Math.round($scope.porttariff.nohrs / 24)
        $('#detailsdata').handsontable('setDataAtCell', 1, 1, days.toFixed(2));
        $('#detailsdata').handsontable('setDataAtCell', 2, 3, parseFloat($scope.porttariff.nohrs).toFixed(2));
    }
    $scope.gearboxchange = function() {
        $('#detailsdata').handsontable('setDataAtCell', 4, 3, parseFloat($scope.porttariff.gearbox).toFixed(2));
    }
    $scope.hatchcoverchange = function() {
        $('#detailsdata').handsontable('setDataAtCell', 4, 1, parseFloat($scope.porttariff.hatchcover).toFixed(2));
    }

    $scope.tugBerthNochange = function() {
        var tughrs = parseInt($scope.porttariff.tugBerthNo) + parseInt($scope.porttariff.tugUnberthNo);
        $('#detailsdata').handsontable('setDataAtCell', 1, 3, tughrs.toFixed(2));
    }
    $scope.tugUnberthNochange = function() {
        var tughrs = parseInt($scope.porttariff.tugBerthNo) + parseInt($scope.porttariff.tugUnberthNo);
        $('#detailsdata').handsontable('setDataAtCell', 1, 3, tughrs.toFixed(2));
    }

    $("#departureDateTime").on("dp.change", function(e) {

        var date1 = new Date($("#departureDate").val());
        var date2 = new Date($("#berthedDate").val());
        var diff = date1.getTime() - date2.getTime();
        var days = Math.abs(diff / (1000 * 60 * 60 * 24));

        var diffDays = days * 24;

        $("#detailsdata").handsontable("setDataAtCell", 2, 3, diffDays.toFixed(2));
        $('#detailsdata').handsontable('setDataAtCell', 6, 1, diffDays.toFixed(2));
        $('#detailsdata').handsontable('setDataAtCell', 5, 3, $("#departureDate").val());

    });
    $("#arrivalDateTime").on("dp.change", function(e) {

        $('#detailsdata').handsontable('setDataAtCell', 5, 5, $("#arrivalDate").val());
    });

    $("#berthedDateTime").on("dp.change", function(e) {

        var date1 = new Date($("#departureDate").val());
        var date2 = new Date($("#berthedDate").val());
        var diff = date1.getTime() - date2.getTime();
        var days = Math.abs(diff / (1000 * 60 * 60 * 24));

        var diffDays = days * 24;

        $("#detailsdata").handsontable("setDataAtCell", 2, 3, diffDays.toFixed(2));
        $('#detailsdata').handsontable('setDataAtCell', 6, 1, diffDays.toFixed(2));
        $('#detailsdata').handsontable('setDataAtCell', 5, 1, $("#berthedDate").val());
    });

    function firstRowRenderer(instance, td, row, col, prop, value, cellProperties) {
        Handsontable.renderers.TextRenderer.apply(this, arguments);
        td.style.fontWeight = 'bold';
        td.style.color = '#ffffff';
        td.style.background = '#5F9EA0';
    }

});

app.controller('PortTariffDetailAddCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService) {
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
        "loa" : ''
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
        $location.path('/portTariffDetails/List');
    }
    $scope.getDropdownvalue = function() {
        $http.get('app/portTariffDetails/vessel?formCode='+$('#form_code_id').val()).success(function(datas) {
            $scope.vesselList = datas.lPortTariffBean;
            $scope.defaultvesselList = datas.lPortTariffBean;

        }).error(function(data) {

        });
        $scope.$watch('porttariffs.vessel', function(newValue, oldValue) {
            var tempvoyagelist = [];
            if (newValue != '' && newValue != undefined) {

                $http.get('app/commonUtility/voyageList?vesselCode='+newValue.id).success(function(datas) {
                    $scope.voyageList = datas;
                }).error(function(data) {

                });
                $scope.tab = 0;
                $scope.voyage = '';
            } else {

                $scope.voyageList = [];
                $scope.voyage = '';
                $scope.porttariff.voyage = ''
                $scope.porttariff.port = '';
                $scope.port = '';
                $scope.portList = [];
            }
        });
        $scope.$watch('vessel', function(newValue, oldValue) {
            if (newValue != '' && newValue != undefined) {

            } else {
                $scope.voyage = '';
                $scope.voyageList = [];
                $scope.porttariff.voyage = ''
                $scope.porttariff.port = '';
                $scope.port = '';
                $scope.portList = [];
            }
        });
        $scope.$watch('porttariffs.voyage', function(newValue, oldValue) {
            if (newValue != '' && newValue != undefined) {
                $http.post('app/portTariffDetails/port', newValue.id).success(function(datas) {
                    $scope.portList = datas.lPortTariffBean;
                }).error(function(data) {

                });
                $scope.tab = 0;
                $scope.vessel = newValue.vessel;
                $scope.porttariff.port = '';

            } else {

                $scope.porttariff.vessel = '';
                $scope.voyageList = [];
                $scope.porttariff.port = '';
                $scope.port = '';
                $scope.portList = [];
            }
        });

        $scope.$watch('porttariffs.port', function(newValue, oldValue) {
            if (newValue != '' && newValue != undefined) {
                $scope.onSelectportseq();
            } else {

            }
        });
    }

    $scope.getDropdownvalue();

    $scope.onSubmit = function(porttariff) {
	logger.clearNew();
        $scope.porttariff.vesselCode = $scope.porttariffs.vessel.vesselCode;
        $scope.porttariff.voyageCode = $scope.porttariffs.voyage.voyageCode;
        $scope.porttariff.portCode = $scope.porttariffs.port.portCode;
        $scope.porttariff.portseq = $scope.porttariffs.port.portseq;

        $scope.porttariff.vessel = $scope.porttariffs.vessel.vesselCode;
        $scope.porttariff.voyage = $scope.porttariffs.voyage.voyageCode;
        $scope.porttariff.port = $scope.porttariffs.port.portCode;

        console.log(porttariff.departureDate);
        $scope.porttariff.arrivalDate = $filter('date')($('#arrivalDate').val(), 'MM/dd/yyyy HH:mm');
        $scope.porttariff.departureDate = $filter('date')($('#departureDate').val(), 'MM/dd/yyyy HH:mm');
        $scope.porttariff.berthedDate = $filter('date')($('#berthedDate').val(), 'MM/dd/yyyy HH:mm');

        $http.post('app/portTariffDetails/insert', $scope.porttariff).success(function(datas) {
            if (datas.success == true) {

                logger.logSuccess("Data Save Successfully");
                $location.path('/portTariffDetails/List');
            } else {

                logger.logErrorNew("Already exists");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    $scope.onSelectportseq = function($item) {
        $scope.obj = {
            vesselCode : $scope.porttariffs.vessel.vesselCode,
            voyageCode : $scope.porttariffs.voyage.voyageCode,
            portCode : $scope.porttariffs.port.portCode,
            portseq : $scope.porttariffs.port.portseq,
            grt : $scope.porttariff.grt
        }
        console.log($scope.obj)
        $scope.portTariffdetails = [];
        $http.post('app/portTariffDetails/vesseldetails', $scope.obj).success(function(datas) {
            if (datas.success) {
                $scope.portTariffdetails = datas.lPortTariffBean;
                $scope.porttariff.vesselCode = $scope.porttariffs.vessel.vesselCode, $scope.porttariff.voyageCode = $scope.porttariffs.voyage.voyageCode, $scope.porttariff.portCode = $scope.porttariffs.port.portCode, $scope.porttariff.portseq = $scope.porttariffs.port.portseq, $scope.porttariff.arrivalDate = $scope.portTariffdetails[0].arrivalDate;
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

            }
        }).error(function(data) {

        });

    };

    function handsontableforport(data) {

        var hot = $("#detailsdata").handsontable({
            data : data,
            stretchH : 'all',
            contextMenu : true,
            nativeScrollbars : true,
            formulas : true,
            autoWrapRow : true,
            minSpareRows : 0,
            colWidths : [ 200, 200, 150, 150, 200, 150, 150, 150 ],
            cells : function(row, col, prop) {
                var cellProperties = {};

                if (row === 0 || row === 1 || row === 2 || row === 3 || row === 4 || row === 5 || row === 6 || row === 8) {
                    cellProperties.renderer = firstRowRenderer;

                }

                return cellProperties;
            },
            afterChange : function(changes, source) {

                if (source === 'convert')
                    return;

                var r, g, b, hex, i = 0, len, value;
                if (changes != null) {

                    var date1 = new Date($("#detailsdata").handsontable("getData", 5, 3, 5, 3)[0][0]);
                    var date2 = new Date($("#detailsdata").handsontable("getData", 5, 1, 5, 1)[0][0]);
                    var diff = date1.getTime() - date2.getTime();
                    var days = Math.abs(diff / (1000 * 60 * 60 * 24));

                    var diffDays = days * 24;

                    $("#detailsdata").handsontable('setDataAtCell', 6, 1, diffDays.toFixed(2), 'convert');
                    $("#detailsdata").handsontable("setDataAtCell", 2, 3, diffDays.toFixed(2), 'convert');
                    var nohrs = diffDays.toFixed(2);
                    $("#detailsdata").handsontable("setDataAtCell", 1, 1, parseFloat(Math.round(nohrs / 24)).toFixed(2), 'convert');

                    $scope.porttariffdetailsdata = {
                        "arrivalDate" : $("#detailsdata").handsontable("getData", 5, 5, 5, 5)[0][0],
                        "berthedDate" : $("#detailsdata").handsontable("getData", 5, 1, 5, 1)[0][0],
                        "departureDate" : $("#detailsdata").handsontable("getData", 5, 3, 5, 3)[0][0],
                        "tugBerthNo" : $scope.porttariff.tugBerthNo,
                        "tugUnberthNo" : $scope.porttariff.tugUnberthNo,
                        "tugHrsBerth" : $scope.porttariff.tugHrsBerth,
                        "tugHrsUnberth" : $scope.porttariff.tugHrsUnberth,
                        "currency" : "",
                        "exchangeRate" : '',
                        "othrs" : diffDays.toFixed(2),
                        "granehrs" : '',
                        "distons" : $scope.porttariff.distons,
                        "loadtons" : $scope.porttariff.loadtons,
                        "pilotage" : '',
                        "unberth" : '',
                        "hatchcover" : $("#detailsdata").handsontable("getData", 4, 1, 4, 1)[0][0],
                        "gearbox" : $("#detailsdata").handsontable("getData", 4, 3, 4, 3)[0][0],
                        "units" : '1',
                        "nohrs" : diffDays,
                        "nomoves" : $scope.porttariff.nomoves,
                        "noday" : $("#detailsdata").handsontable("getData", 1, 1, 1, 1)[0][0],
                        "na" : '1',
                        "grt" : $("#detailsdata").handsontable("getData", 3, 1, 3, 1)[0][0],
                        "nrt" : $("#detailsdata").handsontable("getData", 3, 3, 3, 3)[0][0],
                        "assist" : '1',
                        "nocall" : '1',
                        "tughrs" : $("#detailsdata").handsontable("getData", 1, 3, 1, 3)[0][0],
                        "berthhrs" : '',
                        "anchhrs" : '',
                        "tcall" : '1',
                        "loa" : $scope.porttariff.loa
                    };
                    var datas = $("#detailsdata").handsontable("getData");

                    angular.forEach(datas, function(datalist, idx) {
                        var calculation = datalist[5];
                        if (calculation != "" && calculation != undefined) {
                            if (idx > 8 && idx != datas.length - 1) {

                                if (datalist[8] == 'flat') {
                                    first = datalist[2];
                                    var calcu = 0.0;
                                    var calcu1 = 0.0;
                                    var start = datalist[5].split("(");
                                    if (start.length > 1) {
                                        calcu = start[0].split(' ');

                                        start[1] = start[1].replace(')', '');

                                        calcu1 = start[1].split(' ');
                                    }

                                    var second = 0.0;

                                    if (calcu1.length == 1) {
                                        second = isNaN(parseFloat($scope.porttariffdetailsdata[calcu1[0].toLowerCase()])) ? calcu1[0] : parseFloat($scope.porttariffdetailsdata[calcu1[0].toLowerCase()]);
                                    }
                                    if (calcu1.length == 3) {
                                        var slabval = isNaN(parseFloat($scope.porttariffdetailsdata[calcu1[0].toLowerCase()])) ? calcu1[0] : parseFloat($scope.porttariffdetailsdata[calcu1[0].toLowerCase()]);

                                        second = parseFloat(slabval);
                                        var slabval1 = isNaN(parseFloat($scope.porttariffdetailsdata[calcu1[2].toLowerCase()])) ? calcu1[2] : parseFloat($scope.porttariffdetailsdata[calcu1[2].toLowerCase()]);

                                        if (calcu1[1] == '+')
                                            second = second + parseFloat(slabval1);
                                        if (calcu1[1] == '-')
                                            second = second - parseFloat(slabval1);
                                        if (calcu1[1] == '*')
                                            second = second * parseFloat(slabval1);
                                        if (calcu1[1] == '/')
                                            second = second / parseFloat(slabval1);
                                        if (calcu1[1] == '%')
                                            second = second % parseFloat(slabval1);

                                    }
                                    if (calcu.length >= 2) {
                                        first = datalist[2];
                                        if (calcu[1] == '+')
                                            first = first + second;
                                        if (calcu[1] == '-')
                                            first = first - second;
                                        if (calcu[1] == '*')
                                            first = first * second;
                                        if (calcu[1] == '/')
                                            first = first / second;
                                        if (calcu[1] == '%')
                                            first = first % second;

                                    }
                                    var localdata = parseFloat(first).toFixed(2);
                                    $("#detailsdata").handsontable('setDataAtCell', idx, 6, localdata, 'convert');
                                    var usddata = parseFloat(first / datalist[4]).toFixed(2);
                                    $("#detailsdata").handsontable('setDataAtCell', idx, 7, usddata, 'convert');

                                } else if (datalist[8] == 'slab') {
                                    var start = datalist[5].split(" ");
                                    var first = datalist[2];
                                    if (start.length == 2) {
                                        first = datalist[2];
                                        var slabval = isNaN(parseFloat($scope.porttariffdetailsdata[start[1].toLowerCase()])) ? start[1] : parseFloat($scope.porttariffdetailsdata[start[1].toLowerCase()]);
                                        //    var slabval=  $scope.porttariff[start[1].toLowerCase()]!=undefined?$scope.porttariff[start[1].toLowerCase()]:start[1];
                                        first = first * parseFloat(slabval);
                                        ;

                                    }
                                    if (start.length == 3) {

                                        start[2] = isNaN(parseFloat($scope.porttariffdetailsdata[start[2].toLowerCase()])) ? start[2] : parseFloat($scope.porttariffdetailsdata[start[2].toLowerCase()]);
                                        if (start[1] == '+')
                                            first = first + start[2];
                                        if (start[1] == '-')
                                            first = first - start[2];
                                        if (start[1] == '*')
                                            first = first * start[2];
                                        if (start[1] == '/')
                                            first = first / start[2];
                                        if (start[1] == '%')
                                            first = first % start[2];

                                    }
                                    if (start.length == 5) {

                                        start[2] = isNaN(parseFloat($scope.porttariffdetailsdata[start[2].toLowerCase()])) ? start[2] : parseFloat($scope.porttariffdetailsdata[start[2].toLowerCase()]);
                                        if (start[1] == '+')
                                            first = first + start[2];
                                        if (start[1] == '-')
                                            first = first - start[2];
                                        if (start[1] == '*')
                                            first = first * start[2];
                                        if (start[1] == '/')
                                            first = first / start[2];
                                        if (start[1] == '%')
                                            first = first % start[2];

                                        start[4] = isNaN(parseFloat($scope.porttariffdetailsdata[start[4].toLowerCase()])) ? start[4] : parseFloat($scope.porttariffdetailsdata[start[4].toLowerCase()]);

                                        if (start[3] == '+')
                                            first = first + start[4];
                                        if (start[3] == '-')
                                            first = first - start[4];
                                        if (start[3] == '*')
                                            first = first * start[4];
                                        if (start[3] == '/')
                                            first = first / start[4];
                                        if (start[3] == '%')
                                            first = first % start[4];

                                    }

                                    if (start.length == 7) {

                                        start[2] = isNaN(parseFloat($scope.porttariffdetailsdata[start[2].toLowerCase()])) ? start[2] : parseFloat($scope.porttariffdetailsdata[start[2].toLowerCase()]);
                                        if (start[1] == '+')
                                            first = first + start[2];
                                        if (start[1] == '-')
                                            first = first - start[2];
                                        if (start[1] == '*')
                                            first = first * start[2];
                                        if (start[1] == '/')
                                            first = first / start[2];
                                        if (start[1] == '%')
                                            first = first % start[2];

                                        start[4] = isNaN(parseFloat($scope.porttariffdetailsdata[start[4].toLowerCase()])) ? start[4] : parseFloat($scope.porttariffdetailsdata[start[4].toLowerCase()]);

                                        if (start[3] == '+')
                                            first = first + start[4];
                                        if (start[3] == '-')
                                            first = first - start[4];
                                        if (start[3] == '*')
                                            first = first * start[4];
                                        if (start[3] == '/')
                                            first = first / start[4];
                                        if (start[3] == '%')
                                            first = first % start[4];

                                        start[6] = isNaN(parseFloat($scope.porttariffdetailsdata[start[6].toLowerCase()])) ? start[6] : parseFloat($scope.porttariffdetailsdata[start[6].toLowerCase()]);

                                        if (start[5] == '+')
                                            first = first + start[6];
                                        if (start[5] == '-')
                                            first = first - start[6];
                                        if (start[5] == '*')
                                            first = first * start[6];
                                        if (start[5] == '/')
                                            first = first / start[6];
                                        if (start[5] == '%')
                                            first = first % start[6];

                                    }
                                    var localdata = parseFloat(first).toFixed(2);
                                    $("#detailsdata").handsontable('setDataAtCell', idx, 6, localdata, 'convert');
                                    var usddata = parseFloat(first / datalist[4]).toFixed(2);
                                    $("#detailsdata").handsontable('setDataAtCell', idx, 7, usddata, 'convert');
                                } else if (datalist[8] == 'increamental') {
                                    var start = datalist[5].split("+");
                                    var first = datalist[2];
                                    var fihf = start[0].split('*');
                                    var grt = isNaN(parseFloat($scope.porttariffdetailsdata['grt'])) ? 1 : parseFloat($scope.porttariffdetailsdata['grt']);
                                    var diff = parseFloat(grt) - parseFloat(fihf[0]);
                                    first = diff * first;
                                    var previousincre = parseFloat(fihf[0]) * parseFloat(fihf[1]);
                                    first = previousincre + first;

                                    var localdata = parseFloat(first).toFixed(2);
                                    $("#detailsdata").handsontable('setDataAtCell', idx, 6, localdata, 'convert');
                                    var usddata = parseFloat(first / datalist[4]).toFixed(2);
                                    $("#detailsdata").handsontable('setDataAtCell', idx, 7, usddata, 'convert');
                                }
                                if (idx == changes[i][0]) {
                                    var datalistcal = datalist[5].replace(changes[i][2], changes[i][3]);
                                    $("#detailsdata").handsontable('setDataAtCell', idx, 5, datalistcal, 'convert');
                                }
                            }
                        }
                    })

                    var totalusd = 0.0;
                    var total = 0.0;
                    angular.forEach(datas, function(list, idx) {
                        if (data[0].servicecount > 0) {
                            if (list[6] != "" && list[7] != "" && idx != datas.length - 1 && idx != datas.length - 2) {
                                console.log(list[4] + '---' + list[5]);
                                total = parseFloat(total) + parseFloat(isNaN(list[6]) ? 0 : list[6]);
                                totalusd = parseFloat(totalusd) + parseFloat(isNaN(list[7]) ? 0 : list[7]);
                                console.log(total + '---' + totalusd);
                            }
                        } else {
                            if (list[6] != "" && list[7] != "" && idx != datas.length - 1) {
                                console.log(list[4] + '---' + list[5]);
                                total = parseFloat(total) + parseFloat(isNaN(list[6]) ? 0 : list[6]);
                                totalusd = parseFloat(totalusd) + parseFloat(isNaN(list[7]) ? 0 : list[7]);
                                console.log(total + '---' + totalusd);
                            }
                        }

                    });
                    if (data[0].servicecount > 0) {
                        console.log(parseFloat((total * 12.36) / 100).toFixed(2));
                        $("#detailsdata").handsontable('setDataAtCell', datas.length - 2, 6, parseFloat((total * 12.36) / 100).toFixed(2), 'convert');
                        $("#detailsdata").handsontable('setDataAtCell', datas.length - 2, 7, parseFloat((totalusd * 12.36) / 100).toFixed(2), 'convert');
                        total = total + (total * 12.36) / 100;
                        totalusd = totalusd + (totalusd * 12.36) / 100
                    }
                    $("#detailsdata").handsontable('setDataAtCell', datas.length - 1, 6, parseFloat(total).toFixed(2), 'convert');
                    $("#detailsdata").handsontable('setDataAtCell', datas.length - 1, 7, parseFloat(totalusd).toFixed(2), 'convert');

                }
            }

        });

    }

    $scope.grtchange = function() {
        $('#detailsdata').handsontable('setDataAtCell', 3, 1, parseFloat($scope.porttariff.grt).toFixed(2));
    }
    $scope.nrtchange = function() {
        $('#detailsdata').handsontable('setDataAtCell', 3, 3, parseFloat($scope.porttariff.nrt).toFixed(2));
    }
    $scope.nohrschange = function() {
        var days = Math.round($scope.porttariff.nohrs / 24)
        $('#detailsdata').handsontable('setDataAtCell', 1, 1, days.toFixed(2));
        $('#detailsdata').handsontable('setDataAtCell', 2, 3, parseFloat($scope.porttariff.nohrs).toFixed(2));
    }
    $scope.gearboxchange = function() {
        $('#detailsdata').handsontable('setDataAtCell', 4, 3, parseFloat($scope.porttariff.gearbox).toFixed(2));
    }
    $scope.hatchcoverchange = function() {
        $('#detailsdata').handsontable('setDataAtCell', 4, 1, parseFloat($scope.porttariff.hatchcover).toFixed(2));
    }

    $scope.tugBerthNochange = function() {
        var tughrs = parseInt($scope.porttariff.tugBerthNo) + parseInt($scope.porttariff.tugUnberthNo);
        $('#detailsdata').handsontable('setDataAtCell', 1, 3, tughrs.toFixed(2));
    }
    $scope.tugUnberthNochange = function() {
        var tughrs = parseInt($scope.porttariff.tugBerthNo) + parseInt($scope.porttariff.tugUnberthNo);
        $('#detailsdata').handsontable('setDataAtCell', 1, 3, tughrs.toFixed(2));
    }

    $("#departureDateTime").on("dp.change", function(e) {

        var date1 = new Date($("#departureDate").val());
        var date2 = new Date($("#berthedDate").val());
        var diff = date1.getTime() - date2.getTime();
        var days = Math.abs(diff / (1000 * 60 * 60 * 24));

        var diffDays = days * 24;

        $("#detailsdata").handsontable("setDataAtCell", 2, 3, diffDays.toFixed(2));
        $('#detailsdata').handsontable('setDataAtCell', 6, 1, diffDays.toFixed(2));
        $('#detailsdata').handsontable('setDataAtCell', 5, 3, $("#departureDate").val());

    });
    $("#arrivalDateTime").on("dp.change", function(e) {

        $('#detailsdata').handsontable('setDataAtCell', 5, 5, $("#arrivalDate").val());
    });

    $("#berthedDateTime").on("dp.change", function(e) {

        var date1 = new Date($("#departureDate").val());
        var date2 = new Date($("#berthedDate").val());
        var diff = date1.getTime() - date2.getTime();
        var days = Math.abs(diff / (1000 * 60 * 60 * 24));

        var diffDays = days * 24;

        $("#detailsdata").handsontable("setDataAtCell", 2, 3, diffDays.toFixed(2));
        $('#detailsdata').handsontable('setDataAtCell', 6, 1, diffDays.toFixed(2));
        $('#detailsdata').handsontable('setDataAtCell', 5, 1, $("#berthedDate").val());
    });

    function firstRowRenderer(instance, td, row, col, prop, value, cellProperties) {
        Handsontable.renderers.TextRenderer.apply(this, arguments);
        td.style.fontWeight = 'bold';
        td.style.color = '#ffffff';
        td.style.background = '#5F9EA0';
    }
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

