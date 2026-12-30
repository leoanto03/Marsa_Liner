'use strict';
app.controller('crewsremittancectrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon = true;
    $scope.hideAddIcon = true;
    $scope.hideEditIcon = true;
    var path = $location.path();
    var splitPath = path.split("/");
    var vesselCode = splitPath[3];
    var dateCrew = splitPath[7];
    var period = splitPath[4];
    var yearCrew = splitPath[5];
    var vessel = splitPath[6];
    $scope.rowCrewCollection = {
        vesselCode : '',
        dateCrew : '',
        period : '',
        yearCrew : '',
        vessel : '',
        month : ''
    }
    $scope.monthobj = {};
    $scope.rowCrewCollection.vesselCode = vesselCode;
    $scope.rowCrewCollection.dateCrew = dateCrew;
    $scope.rowCrewCollection.period = period;
    $scope.rowCrewCollection.yearCrew = yearCrew;
    $scope.rowCrewCollection.vessel = vessel;

    $scope.periodList = [ {
        "id" : "1",
        "text" : "Jan"
    }, {
        "id" : "2",
        "text" : "Feb"
    }, {
        "id" : "3",
        "text" : "Mar"
    }, {
        "id" : "4",
        "text" : "Apr"
    }, {
        "id" : "5",
        "text" : "May"
    }, {
        "id" : "6",
        "text" : "June"
    }, {
        "id" : "7",
        "text" : "July"
    }, {
        "id" : "8",
        "text" : "Aug"
    }, {
        "id" : "9",
        "text" : "Sep"
    }, {
        "id" : "10",
        "text" : "Oct"
    }, {
        "id" : "11",
        "text" : "Nov"
    }, {
        "id" : "12",
        "text" : "Dec"
    } ];
    $scope.yearList = [

    {
        "id" : "2016",
        "text" : "2016"
    }, {
        "id" : "2017",
        "text" : "2017"
    }, {
        "id" : "2018",
        "text" : "2018"
    }, {
        "id" : "2019",
        "text" : "2019"
    }, {
        "id" : "2020",
        "text" : "2020"
    }

    ];

    $scope.getCrewsAllocation = function() {
        $http.get('app/danaoscrew/remittanceList').success(function(data) {
            if (data.success == true) {
               
                
                //forloop...time to ms
                for(var i =0;i<data.lCrewsAllocationBean.length;i++){
                    var dateSplitted = data.lCrewsAllocationBean[i].dateCrew.split("-").reverse().join("/");
                    var  ms = Date.parse(dateSplitted);
                    console.log(dateSplitted +" : " +ms)
                    data.lCrewsAllocationBean[i].dateCrew1=ms;
}
                
                
                
                
                
                $scope.rowCollection = data.lCrewsAllocationBean;
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.getCrewsAllocation();
    $scope.getVessel = function() {
        $http.get('app/budgetactuals/getVessel').success(function(datas) {
            console.log("vessel");
            console.log(datas);
            $scope.vesselList = datas;

        }).error(function(data) {
        });
    }
    $scope.getVessel();

    $scope.getRemitList = function() {
        $http.post('app/danaoscrew/search', $scope.rowCrewCollection).success(function(result) {
            if (result.message == "success") {
                $scope.rowCollection = result.searchList;
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    $scope.resetRemit = function() {

        $scope.rowCrewCollection.period = '';
        $scope.rowCrewCollection.yearCrew = '';
        $scope.rowCrewCollection.vessel = '';
    }
    $scope.crewRemitExport = function(rowCrewCollection) {
        // $scope.checkalert(rowCrewCollection);
        rowCrewCollection.month = $scope.monthobj.text;
        $('#RemittanceReportExportLink').remove();
        //$("#RemittanceReportExportLink").attr("href","");
        $http.post("app/danaoscrew/ExportExcel", rowCrewCollection).success(function(response) {
            console.log("response")
            console.log(response);
            rowCrewCollection.month = $scope.monthobj.text;
            // alert(rowCrewCollection.month);
            $scope.filename = "CrewRemittance_" + rowCrewCollection.vessel + "_" + rowCrewCollection.month + "_" + rowCrewCollection.yearCrew + ".xls";

            logger.logSuccess("Exported successfully.");

            var file = '<a id="RemittanceReportExportLink" stype="display:none" href="' + response.message + '" download="' + $scope.filename + '"></a>'

            $('#exportXl').append(file);
            $("#RemittanceReportExportLink").bind('click', function() {
            });
            $('#RemittanceReportExportLink').simulateClick('click');
        }).error(function(result) {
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

    $scope.checkalert = function(rowCrewCollection) {

        var mloemail1 = rowCrewCollection.period;
        var mloemail2 = rowCrewCollection.yearCrew;
        var mloemail3 = rowCrewCollection.vessel;
        if (mloemail1 == undefined || mloemail2 == undefined || mloemail3 == undefined) {
            logger.logError("Vessel and Period/Year is Mandatory");

        } else {
            $scope.crewRemitExport(rowCrewCollection);
        }

    }

});

// crewRemittanceExportCtrl
app.controller('crewRemittanceViewctrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
    var path = $location.path();
    var splitPath = path.split("/");
    var vesselCode = splitPath[3];
    var dateCrew = splitPath[7];
    var period = splitPath[4];
    var yearCrew = splitPath[5];
    var vessel = splitPath[6];
    $scope.rowCrewCollection = {
        vesselCode : '',
        dateCrew : '',
        period : '',
        yearCrew : '',
        vessel : ''
    }
    $scope.rowCrewCollection.vesselCode = vesselCode;
    $scope.rowCrewCollection.dateCrew = dateCrew;
    $scope.rowCrewCollection.period = period;
    $scope.rowCrewCollection.yearCrew = yearCrew;
    $scope.rowCrewCollection.vessel = vessel;
    console.log($scope.rowCrewCollection);
    $http.post('app/danaoscrew/listview', $scope.rowCrewCollection).success(function(result) {
        $scope.rowCrewCollection = result;
        $scope.rowCollection = result.lCrewRemittanceBean;
        console.log($scope.rowCollection);
    });
    $scope.cancel = function() {
        $location.path("/Danaos/crewsremittance");
    };

});

