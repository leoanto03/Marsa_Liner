'use strict';

app.controller('queryMasterListCtrl', function($scope, toaster, $state, $rootScope, $filter,
        $http, $location, logger, $log, ngDialog, utilsService, $injector, sharedProperties, validationService) {

    /* ── State ──────────────────────────────────────────────────────── */
    $scope.queryEditor      = { querycheck: '', runInTransaction: false };
    $scope.rowCount         = 0;
    $scope.execTime         = 0;
    $scope.statusVisible    = false;
    $scope.lastQuery        = '';
    $scope.lastQueryShort   = '';
    $scope.isFullscreen     = false;
    $scope.showHistory      = false;
    $scope.colNames         = [];
    $scope.colModels        = [];

    /* Per-statement execution report (multi-statement scripts) */
    $scope.statementResults = [];
    $scope.statusMessage    = '';
    $scope.statusIsError    = false;

    /* Schema browser */
    $scope.browser = {
        schema : 'public',
        type   : 'BASE TABLE',
        object : '',
        search : ''
    };
    $scope.schemaList  = [];
    $scope.typeList    = [];
    $scope.objectList  = [];
    $scope.searchHits  = [];

    /* Generated script panel (shared by DDL and INSERT generation) */
    $scope.script = { title: '', text: '', visible: false };

    /* INSERT generation */
    $scope.resultColumns = [];
    $scope.insertGen     = { table: '', showColumns: false };
    $scope.columnPicks   = {};

    var _currentData        = [];   // holds last result set for copy/export
    var _ctxRowId           = null; // row id for context menu
    var _ctxColName         = null; // col name for context menu

    var HISTORY_KEY = 'qe_history_v1';

    /* ── Query History ──────────────────────────────────────────────── */
    function loadHistoryFromStorage() {
        try {
            var raw = localStorage.getItem(HISTORY_KEY);
            return raw ? JSON.parse(raw) : [];
        } catch(e) { return []; }
    }

    function saveHistoryToStorage(list) {
        try { localStorage.setItem(HISTORY_KEY, JSON.stringify(list)); } catch(e) {}
    }

    $scope.queryHistory = loadHistoryFromStorage();

    function pushHistory(sql) {
        var trimmed = sql.trim();
        if (!trimmed) return;
        // Remove duplicate if already in list, then prepend
        $scope.queryHistory = $scope.queryHistory.filter(function(h){ return h !== trimmed; });
        $scope.queryHistory.unshift(trimmed);
        if ($scope.queryHistory.length > 20) $scope.queryHistory.length = 20;
        saveHistoryToStorage($scope.queryHistory);
    }

    $scope.loadHistory = function(sql) {
        $scope.queryEditor.querycheck = sql;
        $('#qeHistoryWrap').removeClass('open');
    };

    $scope.toggleHistory = function() {
        $('#qeHistoryWrap').toggleClass('open');
    };

    $scope.clearHistory = function() {
        $scope.queryHistory = [];
        saveHistoryToStorage([]);
        $('#qeHistoryWrap').removeClass('open');
    };

    /* ── SQL Formatter ──────────────────────────────────────────────── */
    $scope.formatSQL = function() {
        var sql = ($scope.queryEditor.querycheck || '').trim();
        if (!sql) return;

        var keywords = [
            'SELECT','FROM','WHERE','JOIN','LEFT JOIN','RIGHT JOIN','INNER JOIN',
            'OUTER JOIN','FULL JOIN','CROSS JOIN','ON','AND','OR','NOT',
            'GROUP BY','ORDER BY','HAVING','LIMIT','OFFSET','UNION','UNION ALL',
            'INSERT INTO','VALUES','UPDATE','SET','DELETE FROM','CREATE','ALTER',
            'DROP','WITH','AS','DISTINCT','CASE','WHEN','THEN','ELSE','END',
            'IN','EXISTS','BETWEEN','LIKE','IS NULL','IS NOT NULL','ASC','DESC'
        ];

        // Normalise whitespace
        sql = sql.replace(/\s+/g, ' ');

        // Add newline before major clauses
        var topLevel = ['SELECT','FROM','WHERE','GROUP BY','ORDER BY','HAVING',
                        'LIMIT','OFFSET','UNION ALL','UNION','JOIN',
                        'LEFT JOIN','RIGHT JOIN','INNER JOIN','OUTER JOIN',
                        'FULL JOIN','CROSS JOIN','INSERT INTO','VALUES',
                        'UPDATE','SET','DELETE FROM','WITH'];

        topLevel.forEach(function(kw) {
            var re = new RegExp('\\b(' + kw.replace(/ /g,'\\s+') + ')\\b', 'gi');
            sql = sql.replace(re, '\n$1');
        });

        // AND / OR on separate lines (indented)
        sql = sql.replace(/\b(AND|OR)\b/gi, '\n  $1');

        // Commas in SELECT — one column per line
        var lines = sql.split('\n');
        var out = [];
        var inSelect = false;
        lines.forEach(function(line) {
            line = line.trim();
            if (!line) return;
            if (/^SELECT\b/i.test(line)) { inSelect = true; }
            else if (/^FROM\b|^WHERE\b|^GROUP BY\b|^ORDER BY\b/i.test(line)) { inSelect = false; }

            if (inSelect && /,/.test(line) && !/^SELECT\b/i.test(line)) {
                line = line.split(',').map(function(p){ return '    ' + p.trim(); }).join(',\n');
            }
            out.push(line);
        });

        // Uppercase keywords
        var formatted = out.join('\n');
        keywords.forEach(function(kw) {
            var re = new RegExp('\\b(' + kw.replace(/ /g,'\\s+') + ')\\b', 'gi');
            formatted = formatted.replace(re, kw);
        });

        $scope.queryEditor.querycheck = formatted.trim();
    };

    /* ── Clear ──────────────────────────────────────────────────────── */
    $scope.clearQuery = function() {
        $scope.queryEditor.querycheck = '';
        $('#qeSqlTextarea').focus();
    };

    /* ── Run Query ──────────────────────────────────────────────────── */

    /**
     * Returns the text highlighted in the editor, or null when nothing is
     * selected. Lets the user run one statement out of a longer script,
     * the way SSMS / pgAdmin / DBeaver do.
     */
    function selectedText() {
        var el = document.getElementById('qeSqlTextarea');
        if (!el || el.selectionStart === el.selectionEnd) return null;
        var sel = el.value.substring(el.selectionStart, el.selectionEnd).trim();
        return sel ? sel : null;
    }

    $scope.hasSelection = function() {
        return selectedText() !== null;
    };

    /** Run only the highlighted statement(s). */
    $scope.runSelection = function() {
        var sel = selectedText();
        if (!sel) { logger.logError('Highlight the SQL you want to run first.'); return; }
        execute(sel);
    };

    /** Run the whole editor contents. */
    $scope.save = function() {
        execute(($scope.queryEditor.querycheck || '').trim());
    };

    /** Show the planner's estimate without touching any data. */
    $scope.explain = function(analyze) {
        var sql = selectedText() || ($scope.queryEditor.querycheck || '').trim();
        if (!sql) { logger.logError('Please enter a SQL query.'); return; }
        // EXPLAIN ANALYZE really runs the statement, so only offer it for reads.
        if (analyze && !/^\s*(?:--[^\n]*\n|\/\*[\s\S]*?\*\/|\s)*(select|with)\b/i.test(sql)) {
            logger.logError('EXPLAIN ANALYZE executes the statement — use it on SELECT only.');
            return;
        }
        execute((analyze ? 'EXPLAIN ANALYZE ' : 'EXPLAIN ') + sql.replace(/;\s*$/, ''));
    };

    function execute(sql) {
        if (!sql) { logger.logError('Please enter a SQL query.'); return; }

        var payload = {
            querycheck       : sql,
            runInTransaction : !!$scope.queryEditor.runInTransaction
        };

        var startTime = Date.now();
        $scope.running = true;

        $http({
            url:     'app/portMaster/queryAdd',
            data:    payload,
            method:  'post',
            headers: { 'Accept': 'application/json', 'Content-Type': 'application/json' }
        }).success(function(data) {
            $scope.running = false;
            _currentData          = data.lgllist || [];
            $scope.rowCount       = _currentData.length;
            $scope.execTime       = Date.now() - startTime;
            $scope.statusVisible  = true;
            $scope.lastQuery      = sql;
            $scope.lastQueryShort = sql.length > 80 ? sql.substring(0,77) + '…' : sql;
            $scope.statementResults = data.statementResults || [];
            $scope.rowsAffected   = data.rowsAffected || 0;
            $scope.resultColumns  = data.columnList || [];

            // Default every column to checked for INSERT generation.
            $scope.columnPicks = {};
            $scope.resultColumns.forEach(function(c){ $scope.columnPicks[c] = true; });

            if (data.success === true) {
                $scope.statusIsError = false;
                $scope.statusMessage = data.message || '';
                pushHistory(sql);
                $scope.populateQueryEditorGrid(data);
                logger.logSuccess(data.message || 'Query executed successfully.');
            } else {
                $scope.statusIsError = true;
                $scope.statusMessage = data.message || 'Query failed.';
                logger.logError($scope.statusMessage);
            }
        }).error(function(err) {
            $scope.running = false;
            $scope.statusVisible = true;
            $scope.statusIsError = true;
            $scope.statusMessage = 'Server error: ' + (err && err.message ? err.message : 'Unknown error');
            logger.logError($scope.statusMessage);
        });
    }

    /* ── Build jqGrid ───────────────────────────────────────────────── */
    $scope.generateResultBean = function(data) {
        $scope.colNames  = [];
        $scope.colModels = [];
        if (!data || data.length === 0) return;

        var keys = Object.keys(data[0]);

        // Row-number pseudo-column
        $scope.colNames.push('#');
        $scope.colModels.push({ name:'_rn', index:'_rn', width:45, align:'center',
                                sorttype:'integer', classes:'qe-rn-col', frozen:true });

        keys.forEach(function(k) {
            $scope.colNames.push(k);
            $scope.colModels.push({
                name: k, index: k, width: 120, align: 'left',
                title: true, search: true
            });
        });

        // Inject row numbers into data
        data.forEach(function(row, i) { row._rn = i + 1; });
    };

    $scope.populateQueryEditorGrid = function(sgListData) {
        $scope.generateResultBean(sgListData.lgllist);
        $('#queryEditorGrid').GridUnload();

        if (!sgListData.lgllist || sgListData.lgllist.length === 0) { return; }

        var containerWidth = $('#jqgrid').width() || $(window).width() - 40;

        $('#queryEditorGrid').jqGrid({
            data:        sgListData.lgllist,
            datatype:    'local',
            autowidth:   false,
            width:       containerWidth,
            height:      380,
            rowNum:      50,
            rowList:     [25, 50, 100, 200, 500],
            multiselect: true,
            loadonce:    true,
            gridview:    true,
            shrinkToFit: true,
            colNames:    $scope.colNames,
            colModel:    $scope.colModels,
            pager:       '#queryEditorPage',
            viewrecords: true,
            ignoreCase:  true,
            rownumbers:  false,
            footerrow:   false,
            toolbar:     [true, 'top'],
            caption:     'Results',
            gridComplete: function() {}
        }).jqGrid('filterToolbar', {
            stringResult:  true,
            searchOnEnter: false,
            defaultSearch: 'cn'
        });

        // Resize grid to fill container after Angular finishes rendering
        setTimeout(function() {
            var w = $('#jqgrid').width();
            if (w && w > 100) {
                $('#queryEditorGrid').jqGrid('setGridWidth', w, true);
            }
        }, 150);

        // Re-fit on window resize
        $(window).off('resize.qegrid').on('resize.qegrid', function() {
            var w = $('#jqgrid').width();
            if (w && w > 100) {
                $('#queryEditorGrid').jqGrid('setGridWidth', w, true);
            }
        });

        // Right-click context menu on grid cells
        attachContextMenu();
    };

    /* ── Schema Browser ─────────────────────────────────────────────── */

    /** Loads the schema / object-type pickers when the screen opens. */
    function loadBrowserOnload() {
        $http.get('app/portMaster/getOnloadVal').success(function(data) {
            if (data.success === true) {
                $scope.schemaList = data.schematypeList || [];
                $scope.typeList   = data.tabletypeList  || [];
                $scope.loadObjects();
            }
        });
    }

    /** Reloads the object list after the schema or type changes. */
    $scope.loadObjects = function() {
        $scope.browser.object = '';
        $scope.objectList = [];
        $http.get('app/portMaster/gettableList', {
            params: { schematype: $scope.browser.schema, tabletype: $scope.browser.type }
        }).success(function(data) {
            if (data.success === true) {
                $scope.objectList = data.tableList || [];
            } else {
                logger.logError(data.message || 'Could not load object list.');
            }
        });
    };

    /** Finds tables, views and functions by partial name across schemas. */
    $scope.searchObjects = function() {
        var term = ($scope.browser.search || '').trim();
        if (!term) { $scope.searchHits = []; return; }
        $http.get('app/portMaster/searchDbObject', { params: { searchText: term } })
            .success(function(data) {
                if (data.success === true) {
                    $scope.searchHits = data.lgllist || [];
                    if (!$scope.searchHits.length) {
                        logger.logError('No object matches "' + term + '".');
                    }
                } else {
                    logger.logError(data.message || 'Search failed.');
                }
            });
    };

    /** Jumps the pickers to a search hit and fetches its script. */
    $scope.pickSearchHit = function(hit) {
        $scope.browser.schema = hit.schema_name;
        $scope.browser.type   = hit.object_type;
        $scope.searchHits     = [];
        $scope.browser.search = '';

        // Load the object list first: the picker can only show a label for the
        // selected id once that id is present in the list it is bound to.
        $http.get('app/portMaster/gettableList', {
            params: { schematype: hit.schema_name, tabletype: hit.object_type }
        }).success(function(data) {
            $scope.objectList = (data.success === true) ? (data.tableList || []) : [];
            $scope.browser.object = hit.object_name;
            $scope.getScript();
        }).error(function() {
            logger.logError('Could not load the object list for ' + hit.schema_name + '.');
        });
    };

    /** Fetches the CREATE script for the selected table, view or function. */
    $scope.getScript = function() {
        if (!$scope.browser.object) {
            logger.logError('Choose an object first.');
            return;
        }
        $http({
            url:     'app/portMaster/getdbscript',
            method:  'post',
            data:    {
                schematype : $scope.browser.schema,
                tabletype  : $scope.browser.type,
                table      : $scope.browser.object
            },
            headers: { 'Accept': 'application/json', 'Content-Type': 'application/json' }
        }).success(function(data) {
            if (data.success === true) {
                $scope.script.title   = $scope.browser.schema + '.' + $scope.browser.object;
                $scope.script.text    = data.querycheck || '';
                $scope.script.visible = true;

                // Tables and views also return their column structure.
                if (data.lgllist && data.lgllist.length) {
                    $scope.populateQueryEditorGrid(data);
                    $scope.rowCount = data.lgllist.length;
                    _currentData = data.lgllist;
                }
                logger.logSuccess('Script generated for ' + $scope.script.title + '.');
            } else {
                logger.logError(data.message || 'Could not generate the script.');
            }
        }).error(function() {
            logger.logError('Could not generate the script.');
        });
    };

    /** Drops a ready-made statement for the selected object into the editor. */
    $scope.templateFor = function(kind) {
        var obj = $scope.browser.object;
        if (!obj) { logger.logError('Choose an object first.'); return; }
        var qualified = $scope.browser.schema + '.' + obj;
        var sql;
        if (kind === 'select')      { sql = 'SELECT * FROM ' + qualified + ' LIMIT 100;'; }
        else if (kind === 'count')  { sql = 'SELECT COUNT(*) FROM ' + qualified + ';'; }
        else if (kind === 'insert') { sql = 'INSERT INTO ' + qualified + ' () VALUES ();'; }
        else if (kind === 'update') { sql = 'UPDATE ' + qualified + ' SET  WHERE ;'; }
        else if (kind === 'delete') { sql = 'DELETE FROM ' + qualified + ' WHERE ;'; }
        appendToEditor(sql);
    };

    function appendToEditor(sql) {
        var current = $scope.queryEditor.querycheck || '';
        $scope.queryEditor.querycheck = current.trim() ? current.replace(/\s*$/, '\n\n') + sql : sql;
        setTimeout(function(){ $('#qeSqlTextarea').focus(); }, 0);
    }

    /* ── Generated-script panel actions ─────────────────────────────── */
    $scope.copyScript = function() {
        if (!$scope.script.text) return;
        copyToClipboard($scope.script.text);
    };

    $scope.scriptToEditor = function() {
        if (!$scope.script.text) return;
        appendToEditor($scope.script.text);
        logger.logSuccess('Script copied into the editor.');
    };

    $scope.downloadScript = function() {
        if (!$scope.script.text) return;
        downloadText($scope.script.text,
            ($scope.script.title || 'script').replace(/[^\w.-]/g, '_') + '.sql',
            'text/sql;charset=utf-8;');
    };

    $scope.closeScript = function() {
        $scope.script.visible = false;
    };

    /* ── INSERT script generation from the current result set ───────── */

    $scope.toggleColumnPicker = function() {
        $scope.insertGen.showColumns = !$scope.insertGen.showColumns;
    };

    $scope.allColumns = function(on) {
        $scope.resultColumns.forEach(function(c){ $scope.columnPicks[c] = on; });
    };

    /**
     * Asks the server to re-run the last SELECT and turn each row into an
     * INSERT statement. Done server-side so values are quoted from their real
     * database types rather than guessed from JSON.
     */
    $scope.generateInserts = function() {
        if (!$scope.lastQuery) {
            logger.logError('Run a SELECT query first.');
            return;
        }

        var chosen = $scope.resultColumns.filter(function(c){ return $scope.columnPicks[c]; });
        if ($scope.resultColumns.length && !chosen.length) {
            logger.logError('Select at least one column.');
            return;
        }

        $http({
            url:     'app/portMaster/generateInsertScript',
            method:  'post',
            data:    {
                querycheck : $scope.lastQuery,
                table      : ($scope.insertGen.table || '').trim(),
                columnList : chosen
            },
            headers: { 'Accept': 'application/json', 'Content-Type': 'application/json' }
        }).success(function(data) {
            if (data.success === true) {
                $scope.script.title   = 'INSERT script';
                $scope.script.text    = data.querycheck || '';
                $scope.script.visible = true;
                logger.logSuccess(data.message || 'INSERT script generated.');
            } else {
                logger.logError(data.message || 'Could not generate the INSERT script.');
            }
        }).error(function() {
            logger.logError('Could not generate the INSERT script.');
        });
    };

    /* ── Context Menu ───────────────────────────────────────────────── */
    function attachContextMenu() {
        $('#queryEditorGrid').off('contextmenu.qe').on('contextmenu.qe', 'td', function(e) {
            e.preventDefault();
            var $td  = $(this);
            var $tr  = $td.closest('tr');
            _ctxRowId  = $tr.attr('id');
            _ctxColName = $td.attr('aria-describedby');
            if (_ctxColName) _ctxColName = _ctxColName.replace('queryEditorGrid_', '');

            $('#qeCtxMenu').css({ top: e.clientY, left: e.clientX }).show();
        });
    }

    function getRowData(rowId) {
        try { return $('#queryEditorGrid').jqGrid('getRowData', rowId); } catch(e) { return {}; }
    }

    function rowToTSV(row) {
        return Object.keys(row).filter(function(k){ return k !== '_rn'; })
               .map(function(k){ return String(row[k] == null ? '' : row[k]); }).join('\t');
    }

    function rowToCSV(row) {
        return Object.keys(row).filter(function(k){ return k !== '_rn'; })
               .map(function(k){
                   var v = String(row[k] == null ? '' : row[k]);
                   v = v.replace(/"/g, '""');
                   return (v.search(/[,"\n\r]/) >= 0) ? '"' + v + '"' : v;
               }).join(',');
    }

    function dataHeaders(sep) {
        return $scope.colNames.filter(function(n){ return n !== '#'; }).join(sep);
    }

    /*
     * Context-menu items live outside the controller's element, so the handlers
     * are namespaced and cleared first — otherwise revisiting this screen would
     * stack a fresh handler on top of the previous one and fire it twice.
     */
    $(document).off('click.qectx').on('click.qectx', '#ctxCopyCell', function() {
        if (!_ctxRowId || !_ctxColName) return;
        var row = getRowData(_ctxRowId);
        copyToClipboard(String(row[_ctxColName] == null ? '' : row[_ctxColName]));
        $('#qeCtxMenu').hide();
    }).on('click.qectx', '#ctxCopyRow', function() {
        if (!_ctxRowId) return;
        var row = getRowData(_ctxRowId);
        copyToClipboard(dataHeaders('\t') + '\n' + rowToTSV(row));
        $('#qeCtxMenu').hide();
    }).on('click.qectx', '#ctxCopyRowCSV', function() {
        if (!_ctxRowId) return;
        var row = getRowData(_ctxRowId);
        copyToClipboard(dataHeaders(',') + '\n' + rowToCSV(row));
        $('#qeCtxMenu').hide();
    }).on('click.qectx', '#ctxCopyAll', function() {
        $scope.copyAllTSV();
        $('#qeCtxMenu').hide();
    }).on('click.qectx', '#ctxCopyAllCSV', function() {
        $scope.copyAllCSV();
        $('#qeCtxMenu').hide();
    }).on('click.qectx', '#ctxExportCSV', function() {
        $scope.exportCSV();
        $('#qeCtxMenu').hide();
    }).on('click.qectx', '#ctxInsertRow', function() {
        if (!_ctxRowId) return;
        $scope.$apply(function() {
            $scope.insertGen.showColumns = true;
            $scope.generateInserts();
        });
        $('#qeCtxMenu').hide();
    });

    /* ── Copy helpers ───────────────────────────────────────────────── */
    function copyToClipboard(text) {
        if (navigator.clipboard && window.isSecureContext) {
            navigator.clipboard.writeText(text).then(flashCopied);
        } else {
            var ta = document.createElement('textarea');
            ta.value = text;
            ta.style.position = 'fixed'; ta.style.opacity = '0';
            document.body.appendChild(ta);
            ta.select();
            try { document.execCommand('copy'); flashCopied(); } catch(e) {}
            document.body.removeChild(ta);
        }
    }

    function flashCopied() {
        var $b = $('#qeCopiedBadge');
        $b.fadeIn(150);
        setTimeout(function(){ $b.fadeOut(400); }, 1500);
    }

    /** Streams a string to the browser as a downloaded file. */
    function downloadText(text, filename, mime) {
        var blob = new Blob([text], { type: mime });
        var url  = URL.createObjectURL(blob);
        var a    = document.createElement('a');
        a.href   = url;
        a.download = filename;
        document.body.appendChild(a);
        a.click();
        setTimeout(function(){ document.body.removeChild(a); URL.revokeObjectURL(url); }, 500);
    }

    function getSelectedIds() {
        try { return $('#queryEditorGrid').jqGrid('getGridParam', 'selarrrow') || []; }
        catch(e) { return []; }
    }

    $scope.copyAllTSV = function() {
        if (!_currentData.length) return;
        var lines = [dataHeaders('\t')].concat(
            _currentData.map(function(r){ return rowToTSV(r); })
        );
        copyToClipboard(lines.join('\n'));
    };

    $scope.copySelectedTSV = function() {
        var ids = getSelectedIds();
        if (!ids.length) { logger.logError('No rows selected. Use the checkboxes.'); return; }
        var lines = [dataHeaders('\t')].concat(
            ids.map(function(id){ return rowToTSV(getRowData(id)); })
        );
        copyToClipboard(lines.join('\n'));
    };

    $scope.copyAllCSV = function() {
        if (!_currentData.length) return;
        var lines = [dataHeaders(',')].concat(
            _currentData.map(function(r){ return rowToCSV(r); })
        );
        copyToClipboard(lines.join('\n'));
    };

    /* ── Export CSV (download file) ─────────────────────────────────── */
    $scope.exportCSV = function() {
        if (!_currentData.length) { logger.logError('No data to export.'); return; }
        var lines = [dataHeaders(',')].concat(
            _currentData.map(function(r){ return rowToCSV(r); })
        );
        downloadText(lines.join('\n'),
            'QueryResult_' + new Date().toISOString().slice(0,19).replace(/[:T]/g,'-') + '.csv',
            'text/csv;charset=utf-8;');
        logger.logSuccess('CSV downloaded.');
    };

    /* ── Export Excel ───────────────────────────────────────────────── */
    $scope.exportExcel = function() {
        $http({
            url:     'app/portMaster/exportQuery',
            data:    $scope.queryEditor,
            method:  'post',
            headers: { 'Accept': 'application/json', 'Content-Type': 'application/json' }
        }).success(function(data) {
            if (data.success === true) {
                logger.logSuccess('Report exported successfully!');
                $.fn.simulateClick = function() {
                    return this.each(function() {
                        if ('createEvent' in document) {
                            var evt = document.createEvent('MouseEvents');
                            evt.initMouseEvent('click',true,true,document.defaultView,1,0,0,0,0,false,false,false,false,0,null);
                            this.dispatchEvent(evt);
                        } else { this.click(); }
                    });
                };
                $('#queryExport').simulateClick('click');
            } else {
                logger.logError('Failed to export.');
            }
        });
    };

    /* ── Fullscreen ─────────────────────────────────────────────────── */
    $scope.toggleFullscreen = function() {
        $scope.isFullscreen = !$scope.isFullscreen;
        var $sec = $('#qeResultsSection');
        if ($scope.isFullscreen) {
            $sec.addClass('qe-fullscreen');
            $('body').css('overflow', 'hidden');
        } else {
            $sec.removeClass('qe-fullscreen');
            $('body').css('overflow', '');
        }
        // Trigger grid resize
        setTimeout(function(){ $('#queryEditorGrid').trigger('resize'); }, 100);
    };

    // Exit fullscreen on Escape
    $(document).on('keydown.qefull', function(e) {
        if (e.key === 'Escape' && $scope.isFullscreen) {
            $scope.$apply(function(){ $scope.toggleFullscreen(); });
        }
    });

    $scope.$on('$destroy', function() {
        $(document).off('keydown.qefull');
        $(document).off('click.qectx');
        $(window).off('resize.qegrid');
        $('#queryEditorGrid').off('contextmenu.qe');
    });

    loadBrowserOnload();
});
