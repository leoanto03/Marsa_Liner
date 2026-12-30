/*'use strict';
app.controller('bookingEditCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $state) {

    console.log($state.params.bookingDetailId);

    $scope.getBookingRequest = function() {
        var url = '/booking/request/get/' + $state.params.bookingDetailId;
        $http.get(url).success(function(data) {
            console.log(data);
            // if (data.success == true &&
            // !utilsService.isUndefinedOrNull(data.lBookingRequest)) {
            // $scope.rowCollection =
            // $scope.rowCollection.concat(data.lBookingRequest);
            // }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.limitCount + $scope.offsetCount;
    };

    $scope.getBookingRequest();

    $scope.vesselList = [];
    $scope.slotList = [];
    $scope.serviceList = [];
    $scope.polList = [];
    $scope.mloList = [];
    $scope.exvoyageList = [];
    $scope.vesselList = [];
    $scope.fpodList = [];
    $scope.portList = [];
    $scope.potList1 = [];
    $scope.potList2 = [];
    $scope.potList3 = [];
    $scope.validated = false;
    $scope.handson;
    $scope.globalPOD = [];
    $scope.bookingRequest = {
        bookReqDt : '',
        vesselCapacity : '',
        vesselId : '',
        vesselName : '',
        slotId : '',
        slotAc : '',
        pol : '',
        pod : '',
        sectorId : '',
        sectorName : '',
        mode : '',
        transhipment : '',
        transhipmentFlag : 'F',
        voyageNo : '',
        fpod : '',
        exvoyage : '',
        pot1 : '',
        pot2 : '',
        pot3 : ''
    };

    $scope.bookingRequest.mode = "Auto";
    $scope.getDropdownvalue = function() {

        $http.get('booking/request/slot').success(function(datas) {
            $scope.slotList = datas;
        }).error(function(data) {
        });

        $http.get('booking/request/mlo').success(function(datas) {
            $scope.mloList = datas;
            handson();
        }).error(function(data) {
        });

        $http.get('booking/request/vesselcapacity').success(function(datas) {
            console.log("vesselcapacity");
            console.log(datas);
            $scope.vesselcapacity = datas;
        }).error(function(data) {
        });

        $http.get('booking/request/exvoyage').success(function(datas) {
            console.log("exvoyage");
            console.log(datas);
            $scope.exvoyageList = datas;
        }).error(function(data) {
        });

        $http.get('booking/request/port').success(function(datas) {
            $scope.podList = datas;
            $scope.polList = datas;
            $scope.potList1 = datas;
            $scope.potList2 = datas;
            $scope.potList3 = datas;
            $scope.fpodList = datas;

        }).error(function(data) {
        });

    };
    $scope.getDropdownvalue();

    var value = $scope.bookingRequest.transhipment;
    value > 0 ? $scope.bookingRequest.transhipmentFlag = 'T' : $scope.bookingRequest.transhipmentFlag = 'F'

    
     * $scope.bookingRequest.transhipmentFlag= 'T' ? $scope.bookingRequest.pod =
     * null : $scope.bookingRequest.fpod = null;
     
    function handson() {

        var myData = [ {
            mlo : '',
            m20 : 0,
            m40 : 0,
            m45 : 0,
            d20 : 0,
            d40 : 0,
            d45 : 0,
            r20 : 0,
            r40 : 0,
            oog20 : 0,
            oog40 : 0,
            ri20 : 0,
            ri40 : 0,
            mh40 : 0,
            dh40 : 0,
            rh40 : 0,
            di20 : 0,
            di40 : 0,
            mi20 : 0,
            mi40 : 0,
            flexi : 0,
            totTues : 0,
            weight : 0,
            oogsl : 0,
            remarks : '',
            wo : 0,
            im5 : 0,
        } ];
        var container = document.getElementById('bookingRequestHandson'), save = $('save'), bookingHandson;
        bookingHandson = new Handsontable(container, {
            data : myData,
            minSpareRows : 0,
            autoWrapRow : true,
            colWidths : [ 100, 40, 40, 40, 40, 40, 40, 40, 40, 50, 40, 40, 40, 40, 50, 40, 40, 40, 40, 40, 50, 90, 60, 60, 40, 40, 40 ],
            startRows : 7,
            startCols : 4,
            colHeaders : [ 'ML0', 'M20', 'M40', 'M45', 'D20', 'D40', 'D45', 'R20', 'R40', 'OOG2', '00G4', 'R120', 'R140', 'MH40', 'DH40', 'RH40', 'DI20', 'DI40', 'MI20', 'MI40', 'FLEXI', 'TOTAL_TUES', 'WEIGHT', 'OOGSL', 'REMARKS', 'WO', 'IM51' ],
            columns : [
            
             * data : 'selected', type : 'numeric'
             
            {
                data : 'mlo',
                type : 'autocomplete',
                source : $scope.mloList
            
             * var selec = bookingHandson.getSelected(); var lastRow =
             * bookingHandson.countRows() - 1; var lastCell =
             * bookingHandson.getCell(lastRow, 0); if(selec[1]==null){
             * alert("null"); }
             
            },

            {
                data : 'm20',
                type : 'numeric'
            }, {
                data : 'm40',
                type : 'numeric'
            }, {
                data : 'm45',
                type : 'numeric'
            }, {
                data : 'd20',
                type : 'numeric'
            }, {
                data : 'd40',
                type : 'numeric'
            }, {
                data : 'd45',
                type : 'numeric'
            }, {
                data : 'r20',
                type : 'numeric'
            }, {
                data : 'r40',
                type : 'numeric'
            }, {
                data : 'oog20',
                type : 'numeric'
            }, {
                data : 'oog40',
                type : 'numeric'
            }, {
                data : 'ri20',
                type : 'numeric'
            }, {
                data : 'ri40',
                type : 'numeric'
            }, {
                data : 'mh40',
                type : 'numeric'
            }, {
                data : 'dh40',
                type : 'numeric'
            }, {
                data : 'rh40',
                type : 'numeric'
            }, {
                data : 'di20',
                type : 'numeric'
            }, {
                data : 'di40',
                type : 'numeric'
            }, {
                data : 'mi20',
                type : 'numeric'
            }, {
                data : 'mi40',
                type : 'numeric'
            }, {
                data : 'flexi',
                type : 'numeric'
            }, {
                data : 'totTues',
                type : 'numeric'
            }, {
                data : 'weight',
                type : 'numeric'
            }, {
                data : 'oogsl',
                type : 'numeric'
            }, {
                data : 'remarks'
            }, {
                data : 'wo',
                type : 'numeric'
            }, {
                data : 'im5',
                type : 'numeric'
            },

            ],
            tabMoves : function(row, col, event) {
                var selec = bookingHandson.getSelected();
                var lastRow = bookingHandson.countRows() - 1;
                var lastCell = bookingHandson.getCell(lastRow, 0);
                if (selec[1] == 25) {
                    var gtdata = bookingHandson.getData();
                    bookingHandson.alter('insert_row', parseInt(gtdata.length), 1);
                    bookingHandson.render();
                }
                return {
                    row : parseInt(bookingHandson.getData().length),
                    col : 1
                }

            },

            cells : function(row, col, prop) {
                var cellProperties = {};
                if (prop == 'TOTAL_TUES') {
                    cellProperties.readOnly = true;
                } else {
                    cellProperties.readOnly = false;
                }

                return cellProperties;
            },
            contextMenu : true,
            formulas : true,
            afterChange : function(change, source) {
                if (source === 'loadData') {
                    return;
                } else {
                    var rownum = change[0][0];
                    var rlen = bookingHandson.countRows();
                    var a = 0, total = 0;
                    for (var i = 0; i < rlen; i++) {
                        a = 0;
                        var M20 = (bookingHandson.getDataAtRowProp(i, 'm20') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'm20');
                        var M40 = (bookingHandson.getDataAtRowProp(i, 'm40') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'm40');
                        var M45 = (bookingHandson.getDataAtRowProp(i, 'm45') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'm45');
                        var D20 = (bookingHandson.getDataAtRowProp(i, 'd20') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'd20');
                        var D40 = (bookingHandson.getDataAtRowProp(i, 'd40') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'd40');
                        var D45 = (bookingHandson.getDataAtRowProp(i, 'd45') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'd45');
                        var R20 = (bookingHandson.getDataAtRowProp(i, 'r20') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'r20');
                        var R40 = (bookingHandson.getDataAtRowProp(i, 'r40') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'R40');
                        var OOG20 = (bookingHandson.getDataAtRowProp(i, 'oog20') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'oog20');
                        var OOG40 = (bookingHandson.getDataAtRowProp(i, 'oog40') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'oog40');
                        var RI20 = (bookingHandson.getDataAtRowProp(i, 'ri20') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'ri20');
                        var RI40 = (bookingHandson.getDataAtRowProp(i, 'ri40') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'ri40');
                        if (rownum == i) {
                            a = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 2 * (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + 2 * (isNaN(parseInt(M45)) ? 0 : parseInt(M45)) + 1 * (isNaN(parseInt(D20)) ? 0 : parseInt(D20)) + 2 * (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) + 2 * (isNaN(parseInt(D45)) ? 0 : parseInt(D45)) + 1 * (isNaN(parseInt(R20)) ? 0 : parseInt(R20)) + 2 * (isNaN(parseInt(R40)) ? 0 : parseInt(R40)) + 1 * (isNaN(parseInt(OOG20)) ? 0 : parseInt(OOG20)) + 2 * (isNaN(parseInt(OOG40)) ? 0 : parseInt(OOG40)) + 1 * (isNaN(parseInt(RI20)) ? 0 : parseInt(RI20)) + 2 * (isNaN(parseInt(RI40)) ? 0 : parseInt(RI40));
                            bookingHandson.setDataAtCell(rownum, 21, a, 'convert');

                        }
                        a = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 2 * (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + 2 * (isNaN(parseInt(M45)) ? 0 : parseInt(M45)) + 1 * (isNaN(parseInt(D20)) ? 0 : parseInt(D20)) + 2 * (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) + 2 * (isNaN(parseInt(D45)) ? 0 : parseInt(D45)) + 1 * (isNaN(parseInt(R20)) ? 0 : parseInt(R20)) + 2 * (isNaN(parseInt(R40)) ? 0 : parseInt(R40)) + 1 * (isNaN(parseInt(OOG20)) ? 0 : parseInt(OOG20)) + 2 * (isNaN(parseInt(OOG40)) ? 0 : parseInt(OOG40)) + 1 * (isNaN(parseInt(RI20)) ? 0 : parseInt(RI20)) + 2 * (isNaN(parseInt(RI40)) ? 0 : parseInt(RI40));

                        total += a;
                    }
                    $scope.totals = total;
                    $scope.$digest();
                }
            }
        });

        
         * function selectLastCell(instance) {
         *
         * var lastRow = instance.countRows() - 1; var lastCell =
         * instance.getCell(lastRow, 0); alert(lastCell); }
         

        $("#addRow").click(function(e) {
            var gtdata = bookingHandson.getData();
            bookingHandson.alter('insert_row', parseInt(gtdata.length), 1);
            bookingHandson.render();
        });

        $("#deleteRow").click(function() {
            var $container = $("#bookingRequestHandson");
            // var bookingHandson = $container.data('bookingHandson');
            var data = bookingHandson.getData();
            console.log(data);
            console.log(bookingHandson.isEmptyRow(data.length - 1));
            console.log(parseInt(data.length - 1));
            if (data.length > 1) {

                bookingHandson.alter('remove_row', parseInt(data.length - 1));

            }
        });

        $scope.onChangetranshipment = function(bookingRequest) {

            if (bookingRequest.transhipment == 1) {
                bookingRequest.pol = "";
                bookingRequest.pod = "";
                bookingRequest.vesselId = "";
                bookingRequest.pot = "";
                bookingRequest.fpod = "";
                bookingRequest.voyageNo = "";
                bookingRequest.sectorId = "";
                bookingRequest.slotId = "";
            } else {

            }
        };

        $scope.onChangeService = function(vesselId) {
            $http.post('booking/request/voyage', vesselId).success(function(data) {
                $scope.voyageList = data;
            }).error(function(data) {
            });

        };
        $scope.onChangeVoyage = function(voyageNo) {
            $http.post('booking/request/service', voyageNo).success(function(data) {
                $scope.sectorList = data;
                $scope.bookingRequest.sectorId = data[0].sectorName;

            }).error(function(data) {
            });

        };

        $scope.onChangeport = function(pod, pol) {

            if (pod != null && pol != null && pod != "" && pol != "") {
                if (pod == pol) {
                    alert("POL nad POD names should be different");
                } else {
                    $http.get('/booking/request/vessel?pod=' + pod + '&pol=' + pol).success(function(data) {
                        console.log("data");
                        console.log(data);
                        $scope.vesselList = data;
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });

                }
            } else {
            }
        };
        
         * //vessel capacity $scope.onChangeport = function(pod, pol) {
         *
         * if (pod != null && pol != null && pod != "" && pol != "") { if (pod ==
         * pol) { alert("POL nad POD names should be different"); } else {
         * $http.get('/booking/request/vessel?pod=' + pod + '&pol=' +
         * pol).success(function(data) { console.log("data"); console.log(data);
         * }).error(function(data) { logger.logError("Error Please Try Again");
         * });
         *  } } else { } };
         

        $scope.saveBooking = function(bookingRequestForm, headerDetails) {

            var objWholeData = {
                'bookingRequestHeader' : $scope.bookingRequest,
                'bookingRequest' : bookingHandson.getData()

            };
            console.log("objWholeData");
            console.log(objWholeData);
            // objWholeData["bookingRequestHeader"]=headerDetails;
            // objWholeData["bookingRequest"]=bookingHandson.getData();
            // var tableEnteredData = JSON.stringify(objWholeData);
            if (bookingRequestForm.$valid) {
                var myURL = '/booking/request/add';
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
                    if (!data) {
                        logger.logError("Booking Request Not Added!");
                    } else {

                        window.location.href = "/#/booking/bookingrequest";
                    }
                }).error(function(data) {

                });
            }
            ;
        };

        // cancel Functionality

        $scope.cancel = function() {
            $location.path("vessel/master");
        };
    }
});
*/