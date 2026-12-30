'use strict';
app.service('sharedProperties', function() {

    var objectValue = {};

    var errorObjectValue = {};

    return {
        getObject : function() {
            return objectValue;
        },

        setObject : function(value) {
            objectValue = value;
        },

        getErrorObject : function() {
            return errorObjectValue;
        },

        setErrorObject : function(value) {
            errorObjectValue = value;
        },

        clearObject : function() {
            for ( var member in errorObjectValue) {
                delete errorObjectValue[member];
            }
        }
    };

});


app.service('VesselArrivalSearchService', function() {
    var objectValue = {};

    return {
        getObject : function() {
            return objectValue;
        },

        setObject : function(value) {
            objectValue = value;
        }
    };

});

app.service('VesselDepatureSearchService', function() {
    var objectValue = {};

    return {
        getObject : function() {
            return objectValue;
        },

        setObject : function(value) {
            objectValue = value;
        }
    };

});

app.service('AGFService', function() {
    var objectValue = {};

    return {
        getObject : function() {
            return objectValue;
        },

        setObject : function(value) {
            objectValue = value;
        }
    };

});

app.service('QuotationService', function() {
    var objectValue = {};

    return {
        getObject : function() {
            return objectValue;
        },

        setObject : function(value) {
            objectValue = value;
        }
    };

});
app.service('TransQuotService', function() {
    var objectValue = {};

    return {
        getObject : function() {
            return objectValue;
        },

        setObject : function(value) {
            objectValue = value;
        }
    };

});
app.service('disbursementService', function() {
    var objectValue = {};

    return {
        getObject : function() {
            return objectValue;
        },

        setObject : function(value) {
            objectValue = value;
        }
    };

});

app.service('getProperties', function() {
    var objectValue = {};

    return {
        getObject : function() {
            return objectValue;
        },

        setObject : function(value) {
            objectValue = value;
        }
    };

});

app.service('CustRateReqService', function() {
    var objectValue = {};

    return {
        getObject : function() {
            return objectValue;
        },

        setObject : function(value) {
            objectValue = value;
        }
    };

});


app.service('TransCustRateReqService', function() {
    var objectValue = {};

    return {
        getObject : function() {
            return objectValue;
        },

        setObject : function(value) {
            objectValue = value;
        }
    };

});
app.service('LoadingSummaryErrorService', function() {
    this.errorName = function(errorCode) {
        switch (errorCode) {
        case 'ETDdateexpired':
            return "It has been 2 days past of Sailing date for this port. Hence, please get assisted by Operations Manager";
            break;
        case 'voyageclose':
            return "This voyage is closed in closing Accounts.";
            break;
        case 'checkdeparturehdr':
            return "Departure report is not available for this voyage and port, Please check and update.";
            break;
        case 'portrights':
            return "You have no rights to view the record";
            break;
        case 'aprvedaft48hrs':
            return "Either loading approved OR Invoice generated for this pol, check with finance dept";
            break;
        case 'notModify':
            return "Record cannot be modified, it is already approved";
            break;
        case 'notDel':
            return "Record cannot be deleted, it is already approved";
            break;
        case 'listEmpty':
            return "No Booking Request Matches for the corresponding Details";
            break;
        case 'listEmpty1':
            return "Loading has been finalized for the corresponding Details ";
            break;
        case 'checkLoadingno':
            return "Please add the bookings to loadings for this POL and Voyage then try approving the same.";
            break;
        case 'SalingDateExpired':
            return "It has been more than 2 days from Sailing date for this port. Hence, please get assisted by Operations Manager.";
            break;
        case 'CheckApprove':
            return "Approve date should be after the Sailing date";
            break;
        case 'access.denied.message2':
            return "Access Denied. You are not authorized to view this page. Please contact your system administrator";
            break;
        case 'RecordsEmpty':
            return "No Records Found";
            break;
        case 'ErroronDelete':
            return "Data Not Deleted,Contact Administrator!";
            break;
        case 'data.arrivalrpt':
            return "There is no arrival report for this pol";
            break;
        case 'data.departurerpt':
            return "There is no departure report for this pol";
            break;
        case 'charterHire':
            return "There is no valid charter hire for the period mentioned as Sailing Date";
            break;
        case 'data.UnlockedDateAlert':
            return "It has been more than 24 hours from Unlocked date for this port. Hence, please get assisted by Operations Manager.";
            break;
        default:
            return errorCode;
            break;
        }
    };

    this.errorCodes = function(errorList) {
        var errorCode = "";
        angular.forEach(errorList, function(value, key) {
            errorCode = value;
        });
        return errorCode;
    }
});

app.factory('flsPolPodObject', function() {
    var polPodObjectValue = {};

    return {
        getPortObject : function() {
            return polPodObjectValue;
        },

        setPortObject : function(value) {
            polPodObjectValue = value;
        }
    };

});



app.service('FileSizeService', function(logger) {
    const MAX_SIZE_MB = 10;
    const MAX_SIZE_BYTES = MAX_SIZE_MB * 1024 * 1024;

    this.isWithinMaxFileSizeLimit = function(oldFiles, newFileToAdd) {
        var totalSizeBytes = oldFiles.reduce(
            (sum, file) => sum + (Number(file.size) || 0),
            0
        );

        var newFileTotalSize = Number(newFileToAdd.size) || 0;

        if ((totalSizeBytes + newFileTotalSize) > MAX_SIZE_BYTES) {
            logger.logError(
                "Adding " + newFileToAdd.name + " will exceed the maximum total upload size of " + MAX_SIZE_MB + " MB. Please compress to .zip and upload."
            );
            return false;
        }
        return true;
    };
});


    
    app.service('dfQuotService', function() {
    var objectValue = {};

    return {
        getObject : function() {
            return objectValue;
        },

        setObject : function(value) {
            objectValue = value;
        }
    };

});

    
    app.service('localCurrency', function() {
        var objectValue = {};

        return {
            getObject : function() {
                return objectValue;
            },

            setObject : function(value) {
                objectValue = value;
            }
        };

    });
    
    app.service('LocalCurrencyExRate', function($http) {

        this.getLoggedCompany = function(date) {
            return $http.get('app/commonUtility/getLocalCurrencyExRate', {
                params: {
                    date: date
                }
            });
        };

    });

    /*
     * SFS RATE (F3895) -- the customer-wise minimum rates filed on the SFS Rate
     * screen. Shared by every Customer Rate Request screen so the lookup and
     * the below-floor comparison stay identical across them.
     */
    app.factory('sfsRateService', function($http) {

        var COLUMNS = [ "M20", "M40", "M45", "D20", "D40", "D45" ];

        function rateOf(value) {
            if (value === undefined || value === null || value === '' || value === 'null') {
                return 0;
            }
            if (String(value).toUpperCase() === 'NIL') {
                return 0;
            }
            var parsed = parseFloat(value);
            return isNaN(parsed) ? 0 : parsed;
        }

        function isNil(row) {
            return row && String(row.nilvalues || '').toUpperCase() === 'NIL';
        }

        return {

            /**
             * The floor filed for one customer and lane, or null when there is
             * none. Resolves rather than rejects on any failure -- a lookup
             * problem must never stop a user working on a rate request.
             */
            fetchFloor : function(mloCode, pol, pod, validFrom, validTill, sector) {
                if (!mloCode || !pol || !pod || !validFrom || !validTill) {
                    return null;
                }
                return $http.post('app/sfsRate/getCrrRate', {
                    mloCode : mloCode,
                    pol : pol,
                    pod : pod,
                    // blank sector matches catch-all sheets only
                    sector : sector || '',
                    validFrom : validFrom,
                    validTill : validTill
                }).then(function(response) {
                    var data = response.data;
                    if (!data || !data.success || !data.lSfsRateBean || !data.lSfsRateBean.length) {
                        return null;
                    }
                    var sfsRate = data.lSfsRateBean[0];
                    var pair = (sfsRate.portPairs && sfsRate.portPairs[0]) || null;
                    if (!pair || !pair.handson || !pair.handson.length) {
                        return null;
                    }
                    return {
                        sfsNo : sfsRate.sfsNo,
                        pol : pol,
                        pod : pod,
                        sector : pair.sector || '',
                        handson : angular.copy(pair.handson)
                    };
                }, function() {
                    return null;
                });
            },

            /**
             * Compares entered rates against a floor returned by fetchFloor.
             * An empty array means the rates are acceptable.
             */
            compare : function(floor, enteredRows, rowLabel) {
                var messages = [];

                if (!floor || !floor.handson || !floor.handson.length) {
                    return messages;
                }

                angular.forEach(floor.handson, function(floorRow) {
                    if (!floorRow || !floorRow.Type || isNil(floorRow)) {
                        // A head filed as NIL carries no floor.
                        return;
                    }

                    var entered = null;
                    angular.forEach(enteredRows, function(candidate) {
                        if (candidate && candidate.Type
                                && String(candidate.Type).trim().toUpperCase()
                                        === String(floorRow.Type).trim().toUpperCase()) {
                            entered = candidate;
                        }
                    });

                    if (!entered) {
                        messages.push(rowLabel + "'" + floorRow.Type + "' is filed in SFS Rate "
                                + floor.sfsNo + " but is missing.");
                        return;
                    }

                    var enteredNil = isNil(entered);

                    angular.forEach(COLUMNS, function(column) {
                        var floorRate = rateOf(floorRow[column]);
                        if (floorRate <= 0) {
                            return;
                        }
                        var enteredRate = enteredNil ? 0 : rateOf(entered[column]);
                        if (enteredRate < floorRate) {
                            messages.push(rowLabel + floorRow.Type + " " + column + " is " + enteredRate
                                    + " against the SFS rate of " + floorRate + ".");
                        }
                    });
                });

                return messages;
            }
        };
    });
