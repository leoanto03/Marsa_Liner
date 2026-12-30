<%-- Finance Control Tower (financeControlTowerCtrl.js, css/finance-control-tower.css). Summary tiles pick the list
     below them; the ledger lines of a voucher open in a drawer. --%>
<div class="ct-root">

	<header class="ct-head">
		<div class="ct-heading">
			<span class="ct-logo" aria-hidden="true"><i class="fa fa-shield"></i></span>
			<div>
				<h1 class="ct-title">Finance Control Tower</h1>
				<p class="ct-sub">
					<span ng-if="busy"><i class="fa fa-spinner fa-spin"></i> Checking...</span>
					<span ng-if="!busy && checkedAt">Checked {{checkedAt | date:'dd/MM/yyyy HH:mm'}}</span>
					<span ng-if="!busy && !checkedAt">Wrong finance entries, and the fixes for them</span>
				</p>
			</div>
		</div>
		<div class="ct-period">
			<label class="ct-field"><span>From</span><input type="date" class="ct-input" ng-model="filter.from"></label>
			<label class="ct-field"><span>To</span><input type="date" class="ct-input" ng-model="filter.to"></label>
			<button type="button" class="ct-btn ct-btn--primary" ng-click="scan(true)" ng-disabled="busy">
				<i class="fa fa-refresh"></i>Check entries
			</button>
		</div>
	</header>

	<!-- the Trial Balance comes before everything else -->
	<section class="ct-tb" ng-if="checked" ng-class="tb.out ? 'is-out' : 'is-ok'">
		<i class="fa" ng-class="tb.out ? 'fa-exclamation-triangle' : 'fa-check-circle'" aria-hidden="true"></i>
		<div class="ct-tb-text" ng-if="tb.out">
			<span class="ct-tb-main" ng-if="tb.over">Trial Balance is out by USD {{(tb.difference < 0 ? -tb.difference : tb.difference) | number:2}}</span>
			<span class="ct-tb-main" ng-if="!tb.over">Some vouchers are out by more than USD 1, though the totals agree</span>
			<span class="ct-tb-meta">
				<span ng-if="tb.over">{{tb.difference > 0 ? 'Debit is more than credit' : 'Credit is more than debit'}} &middot; </span>
				<span ng-if="tb.large">{{tb.large | number}} voucher(s) out by more than 1</span>
				<span ng-if="!tb.large">no single voucher is out by more than 1, small differences add up to it</span>
				&middot; every entry up to {{tb.asAt | date:'dd/MM/yyyy'}}
			</span>
		</div>
		<div class="ct-tb-text" ng-if="!tb.out">
			<span class="ct-tb-main">No Trial Balance difference over USD 1</span>
			<span class="ct-tb-meta">Every entry up to {{tb.asAt | date:'dd/MM/yyyy'}}</span>
		</div>
		<button type="button" class="ct-btn" ng-if="tb.out && tab !== 'tb'" ng-click="select('tb')">
			<i class="fa fa-list"></i>Show vouchers
		</button>
	</section>

	<!-- one tile per kind of problem -->
	<nav class="ct-tiles">
		<button type="button" class="ct-tile" ng-repeat="check in checks" ng-class="{ 'is-on': tab === check.key }"
			ng-click="select(check.key)" title="{{check.help}}">
			<span class="ct-tile-label"><i class="fa {{check.icon}}"></i> {{check.title}}</span>
			<span class="ct-tile-value"><small ng-if="check.key === 'tb' && checked && tb.over && !search.text && !search.screen && !search.currency">USD</small>{{tileValue(check.key)}}</span>
			<span class="ct-state ct-state--{{state(check.key).tone}}"><i class="fa {{state(check.key).icon}}"></i>{{state(check.key).word}}</span>
		</button>
	</nav>

	<section class="ct-card">
		<div class="ct-card-head">
			<div class="ct-card-title">
				<h2>{{current().title}} <span class="ct-count" ng-if="visible().length">{{visible().length | number}}</span></h2>
				<p>{{current().help}}
					<span ng-if="canFix && (tab === 'aed' || tab === 'tc' || tab === 'unbalancedAed')">A fix updates the ledger and the voucher together.</span></p>
			</div>
			<div class="ct-tools">
				<div class="ct-search">
					<i class="fa fa-search" aria-hidden="true"></i>
					<input type="text" class="ct-input" ng-model="search.text" ng-change="filtersChanged()"
						placeholder="Voucher no, account, amount, narration" aria-label="Search">
					<button type="button" ng-if="search.text" ng-click="clearSearch()" title="Clear the search"><i class="fa fa-times"></i></button>
				</div>
				<button type="button" class="ct-btn ct-btn--fix" ng-if="tab === 'tc' && canFix && visible().length" ng-click="saveTicked()"
					ng-disabled="busy || !ticked().length">
					<i class="fa fa-floppy-o"></i>Save selected ({{ticked().length}})
				</button>
				<span class="ct-bulk" ng-if="tab === 'party' && canFix && visible().length">
					<input type="text" class="ct-input" list="ct-suppliers" ng-model="bulk.supplier" placeholder="Supplier for ticked rows" aria-label="Supplier for ticked rows">
					<button type="button" class="ct-btn" ng-click="applySupplier()">Apply</button>
					<button type="button" class="ct-btn" ng-click="chooseSupplierFile()" title="Read the Supplier Code column of the exported file"><i class="fa fa-upload"></i>Load file</button>
					<button type="button" class="ct-btn ct-btn--fix" ng-click="saveParty(partyTicked())" ng-disabled="busy || !partyTicked().length">
						<i class="fa fa-floppy-o"></i>Save selected ({{partyTicked().length}})
					</button>
				</span>
				<span class="ct-bulk" ng-if="tab === 'differences' && canFix && visible().length">
					<span class="ct-chips-label">All rows take</span>
					<span class="ct-flip">
						<button type="button" ng-click="takeAll('voucher')">Voucher</button>
						<button type="button" ng-click="takeAll('ledger')">Ledger</button>
						<button type="button" ng-click="takeAll('generic')">Generic</button>
						<button type="button" ng-click="takeAll('')">Clear</button>
					</span>
					<button type="button" class="ct-btn ct-btn--fix" ng-click="saveDifferences(chosen())" ng-disabled="busy || !chosen().length">
						<i class="fa fa-floppy-o"></i>Save chosen ({{chosen().length}})
					</button>
				</span>
				<button type="button" class="ct-btn" ng-click="exportRows()" ng-disabled="!visible().length" title="Download the rows shown as CSV">
					<i class="fa fa-download"></i>Export
				</button>
			</div>
		</div>

		<!-- which screen the voucher was entered on -->
		<div class="ct-chips" ng-if="screens.length">
			<span class="ct-chips-label">Screen</span>
			<button type="button" class="ct-chip" ng-class="{ 'is-on': search.screen === '' }" ng-click="pickScreen('')">All screens<b>{{screenTotal}}</b></button>
			<button type="button" class="ct-chip" ng-repeat="screen in screens" ng-class="{ 'is-on': search.screen === screen.name }"
				ng-click="pickScreen(screen.name)">{{screen.name}}<b>{{screen.count}}</b></button>
		</div>

		<!-- which currency -->
		<div class="ct-chips" ng-if="currencies.length">
			<span class="ct-chips-label">Currency</span>
			<button type="button" class="ct-chip" ng-class="{ 'is-on': search.currency === '' }" ng-click="pickCurrency('')">All currencies<b>{{currencyTotal}}</b></button>
			<button type="button" class="ct-chip" ng-repeat="currency in currencies" ng-class="{ 'is-on': search.currency === currency.name }"
				ng-click="pickCurrency(currency.name)">{{currency.name}}<b>{{currency.count}}</b></button>
		</div>

		<!-- which kind of difference -->
		<div class="ct-chips" ng-if="tab === 'differences' && allCount">
			<span class="ct-chips-label">Difference</span>
			<button type="button" class="ct-chip" ng-class="{ 'is-on': only.field === '' }" ng-click="pick('')">All<b>{{allCount}}</b></button>
			<button type="button" class="ct-chip" ng-repeat="field in fields" ng-class="{ 'is-on': only.field === field.name }"
				ng-click="pick(field.name)">{{field.name}}<b>{{field.count}}</b></button>
		</div>

		<!-- what is wrong with the TC -->
		<div class="ct-chips" ng-if="(tab === 'tc' || tab === 'party') && problemTotal">
			<span class="ct-chips-label">Problem</span>
			<button type="button" class="ct-chip" ng-class="{ 'is-on': only.problem === '' }" ng-click="pickProblem('')">All<b>{{problemTotal}}</b></button>
			<button type="button" class="ct-chip" ng-repeat="problem in problems" ng-class="{ 'is-on': only.problem === problem.name }"
				ng-click="pickProblem(problem.name)">{{problem.name}}<b>{{problem.count}}</b></button>
		</div>

		<datalist id="ct-suppliers">
			<option ng-repeat="supplier in suppliers" value="{{supplier.code}} - {{supplier.name}}"></option>
		</datalist>

		<!-- nothing to list -->
		<div class="ct-empty" ng-if="checked && !visible().length">
			<div ng-if="!search.text && !search.screen && !search.currency">
				<i class="fa fa-check-circle" aria-hidden="true"></i>
				<p>{{tab === 'history' ? 'No fixes have been made from this screen.' : 'Nothing to fix.'}}</p>
			</div>
			<div ng-if="search.text || search.screen || search.currency">
				<p>Nothing in this list matches. The tiles above show where it does appear.</p>
				<button type="button" class="ct-btn" ng-if="searchedVoucher()" ng-click="showLines(searchedVoucher())">
					<i class="fa fa-list"></i>Show ledger lines of {{searchedVoucher()}}
				</button>
			</div>
		</div>

		<!-- what puts the Trial Balance out -->
		<div class="ct-scroll" ng-if="tab === 'tb' && visible().length">
			<table class="ct-table">
				<thead>
					<tr>
						<th>Voucher No.<small>date and screen</small></th>
						<th class="ct-num">No. of Lines<small>in the ledger</small></th>
						<th class="ct-num">BC (USD) Debit<small>total of the voucher</small></th>
						<th class="ct-num">BC (USD) Credit<small>total of the voucher</small></th>
						<th class="ct-num">Difference (USD)<small>debit minus credit</small></th>
						<th>Reason<small>why it differs</small></th>
						<th class="ct-actions">Action</th>
					</tr>
				</thead>
				<tbody>
					<tr ng-repeat="row in visible() | limitTo: limit" ng-class="{ 'is-flag': row.big }">
						<td>
							<a class="ct-link" ng-click="openVoucher(row.voucher_no)">{{row.voucher_no}}</a>
							<span class="ct-meta">{{row.ledger_date}} &middot; {{row.kind}}{{row.currencies ? ' \u00b7 ' + row.currencies : ''}}</span>
						</td>
						<td class="ct-num">{{row.lines}}</td>
						<td class="ct-num">{{row.bc_debit | number:3}}</td>
						<td class="ct-num">{{row.bc_credit | number:3}}</td>
						<td class="ct-num ct-bad-text">{{row.bc_difference | number:3}}</td>
						<td>
							<span class="ct-state" ng-class="row.big ? 'ct-state--warn' : 'ct-state--idle'" ng-if="!row.differs && !row.other_company">{{row.cause}}</span>
							<span class="ct-note" ng-if="row.differs || row.other_company">{{row.cause}}</span>
						</td>
						<td class="ct-actions">
							<button type="button" class="ct-btn ct-btn--sm" ng-click="showLines(row.voucher_no)"><i class="fa fa-list"></i>View lines</button>
							<button type="button" class="ct-btn ct-btn--sm ct-btn--fix" ng-if="row.differs" ng-click="compare(row.voucher_no)"><i class="fa fa-exchange"></i>Compare</button>
						</td>
					</tr>
				</tbody>
			</table>
		</div>

		<!-- voucher against ledger -->
		<div class="ct-scroll" ng-if="tab === 'differences' && visible().length">
			<table class="ct-table ct-table--tc ct-table--diff">
				<thead>
					<tr>
						<th>Voucher No.<small>date and screen</small></th>
						<th>Voucher Line<small>header or line no.</small></th>
						<th>Field that Differs<small>what does not match</small></th>
						<th>Value in Voucher<small>as entered in the transaction</small></th>
						<th>Value in Ledger<small>as posted to general ledger</small></th>
						<th ng-if="canFix">Which is Right<small>the other side takes its value</small></th>
						<th class="ct-actions">Action</th>
					</tr>
				</thead>
				<tbody>
					<tr ng-repeat="row in visible() | limitTo: limit" ng-class="{ 'is-flag': row.field === 'USD amount', 'is-picked': row.choice }">
						<td>
							<a class="ct-link" ng-click="openVoucher(row.voucher_no)">{{row.voucher_no}}</a>
							<span class="ct-meta">{{row.ledger_date}} &middot; {{row.kind}}{{row.currencies ? ' \u00b7 ' + row.currencies : ''}}</span>
						</td>
						<td class="ct-nowrap">{{row.sl === 0 ? 'Header' : row.sl}}</td>
						<td>
							<span ng-class="row.field === 'USD amount' ? 'ct-bad-text' : ''">{{row.field}}</span>
							<span class="ct-meta" ng-if="row.fixed_here">changed here, voucher not updated</span>
						</td>
						<td ng-class="{ 'ct-num': row.isAmount }"><span class="ct-clip" title="{{row.docText}}">{{row.docText}}</span></td>
						<td ng-class="{ 'ct-num': row.isAmount }">
							<span class="ct-clip" ng-class="{ 'ct-bad-text': row.isAmount }" title="{{row.glText}}">{{row.glText}}</span>
							<span class="ct-gap" ng-if="row.gap">out by {{row.gap | number:2}}</span>
						</td>
						<td ng-if="canFix">
							<span class="ct-flip" ng-if="row.can_use || row.can_ledger || row.generic">
								<button type="button" ng-class="{ 'is-on': row.choice === 'voucher' }" ng-click="take(row, 'voucher')" ng-disabled="!row.can_use">Voucher</button>
								<button type="button" ng-class="{ 'is-on': row.choice === 'ledger' }" ng-click="take(row, 'ledger')" ng-disabled="!row.can_ledger">Ledger</button>
								<button type="button" ng-class="{ 'is-on': row.choice === 'generic' }" ng-click="take(row, 'generic')" ng-disabled="!row.generic"
									title="{{row.generic ? 'Standard value: ' + row.genericText : 'There is no standard value for this'}}">Generic</button>
							</span>
							<span class="ct-meta" ng-if="row.choice === 'generic'">both become {{row.genericText}}</span>
							<input type="number" step="any" min="0" class="ct-input ct-num ct-typed" ng-if="row.choice === 'generic' && row.generic_amount !== undefined"
								ng-model="row.typed" title="Change it if the right figure is different" aria-label="{{row.field}} for {{row.voucher_no}}">
							<span class="ct-meta" ng-if="!row.can_use && !row.can_ledger && !row.generic">correct in the voucher</span>
						</td>
						<td class="ct-actions">
							<button type="button" class="ct-btn ct-btn--sm" ng-click="showLines(row.voucher_no)" title="Show the ledger lines" aria-label="View lines of {{row.voucher_no}}"><i class="fa fa-list"></i></button>
							<button type="button" class="ct-btn ct-btn--sm ct-btn--fix" ng-if="canFix && row.choice" ng-click="saveDifferences([row])" ng-disabled="busy">
								<i class="fa fa-save"></i>Save
							</button>
						</td>
					</tr>
				</tbody>
			</table>
		</div>

		<!-- allocated invoices against the voucher lines -->
		<div class="ct-scroll" ng-if="tab === 'allocation' && visible().length">
			<table class="ct-table">
				<thead>
					<tr>
						<th>Voucher No.<small>date and screen</small></th>
						<th>Party<small>code, account and line no.</small></th>
						<th class="ct-num">BC (USD) of Lines<small>as entered on the voucher</small></th>
						<th class="ct-num">Allocated USD<small>total of the invoices</small></th>
						<th class="ct-num">Difference (USD)<small>lines minus allocated</small></th>
						<th>Invoices<small>allocated to this party</small></th>
						<th class="ct-actions">Action</th>
					</tr>
				</thead>
				<tbody>
					<tr ng-repeat="row in visible() | limitTo: limit">
						<td>
							<a class="ct-link" ng-click="openVoucher(row.voucher_no)">{{row.voucher_no}}</a>
							<span class="ct-meta">{{row.ledger_date}} &middot; {{row.kind}}{{row.currencies ? ' \u00b7 ' + row.currencies : ''}}</span>
						</td>
						<td>{{row.party}}<span class="ct-meta" ng-if="row.line_nos">{{row.account_head}} &middot; line {{row.line_nos}}</span>
							<span class="ct-meta" ng-if="!row.line_nos">no line for this party</span></td>
						<td class="ct-num">{{row.line_bc | number:2}}</td>
						<td class="ct-num">{{row.allocated | number:2}}</td>
						<td class="ct-num ct-bad-text">{{row.difference | number:2}}</td>
						<td><span class="ct-clip" title="{{row.invoice_list}}">{{row.invoice_list}}</span><span class="ct-meta">{{row.invoices}} invoice(s)</span></td>
						<td class="ct-actions">
							<button type="button" class="ct-btn ct-btn--sm" ng-click="showLines(row.voucher_no)"><i class="fa fa-list"></i>View lines</button>
						</td>
					</tr>
				</tbody>
			</table>
		</div>

		<!-- wrong AED amounts -->
		<div class="ct-scroll" ng-if="tab === 'aed' && visible().length">
			<table class="ct-table">
				<thead>
					<tr>
						<th>Voucher No.<small>date and screen</small></th>
						<th>Account<small>name, code and currency</small></th>
						<th class="ct-num">TC Amount<small>transaction currency, Dr / Cr</small></th>
						<th class="ct-num">BC (USD) Amount<small>base currency, Dr / Cr</small></th>
						<th class="ct-num">Local Amount (AED) Now<small>as posted in ledger</small></th>
						<th class="ct-num">Correct Local Amount (AED)<small>what it should be</small></th>
						<th class="ct-actions">Action</th>
					</tr>
				</thead>
				<tbody>
					<tr ng-repeat="line in visible() | limitTo: limit">
						<td>
							<a class="ct-link" ng-click="openVoucher(line.voucher_no)">{{line.voucher_no}}</a>
							<span class="ct-meta">{{line.ledger_date}} &middot; {{line.kind}}</span>
						</td>
						<td>{{line.account_name}}<span class="ct-meta">{{line.account_head}} &middot; {{line.currency}}</span></td>
						<td class="ct-num">{{line.tcText}}</td>
						<td class="ct-num">{{line.bcText}}</td>
						<td class="ct-num ct-bad-text">{{line.aedText}}</td>
						<td class="ct-num ct-good-text">{{line.expText}}</td>
						<td class="ct-actions">
							<button type="button" class="ct-btn ct-btn--sm" ng-click="showLines(line.voucher_no)"><i class="fa fa-list"></i>View lines</button>
							<button type="button" class="ct-btn ct-btn--sm ct-btn--fix" ng-if="canFix" ng-click="fixLineAed(line)" ng-disabled="busy"><i class="fa fa-wrench"></i>Fix</button>
						</td>
					</tr>
				</tbody>
			</table>
		</div>

		<!-- TC amounts that do not fit their currency -->
		<div class="ct-scroll" ng-if="tab === 'tc' && visible().length">
			<table class="ct-table ct-table--tc">
				<thead>
					<tr>
						<th ng-if="canFix" class="ct-tick"><input type="checkbox" ng-checked="allTicked()" ng-click="tickAll()" title="Tick all rows shown" aria-label="Tick all rows shown"></th>
						<th>Voucher No.<small>date and screen</small></th>
						<th>Account<small>name, code and currency</small></th>
						<th class="ct-num">BC (USD) Amount<small>base currency, Dr / Cr</small></th>
						<th class="ct-num">Posted Ex-Rate<small>as on the ledger line</small></th>
						<th class="ct-num">TC Amount Now<small>transaction currency, Dr / Cr</small></th>
						<th ng-if="canFix">Correct TC Amount<small>BC (USD) x ex-rate</small></th>
						<th ng-if="canFix">Source of Amount<small>where the figure is from</small></th>
						<th class="ct-actions">Action</th>
					</tr>
				</thead>
				<tbody>
					<tr ng-repeat="line in visible() | limitTo: limit"
						ng-class="{ 'is-norate': line.tc_issue === 'norate', 'is-oddrate': line.tc_issue === 'oddrate', 'is-picked': line.selected }">
						<td ng-if="canFix" class="ct-tick"><input type="checkbox" ng-model="line.selected" ng-change="tick(line)" aria-label="Tick {{line.voucher_no}}"></td>
						<td>
							<a class="ct-link" ng-click="openVoucher(line.voucher_no)">{{line.voucher_no}}</a>
							<span class="ct-meta">{{line.ledger_date}} &middot; {{line.kind}}</span>
						</td>
						<td>{{line.account_name}}<span class="ct-meta">{{line.account_head}} &middot; {{line.currency}}</span></td>
						<td class="ct-num">{{line.bcText}}</td>
						<td class="ct-num">
							<span ng-if="line.tc_issue !== 'norate'">{{line.conversion_rate | number:4}}</span>
							<span class="ct-flag ct-flag--bad" ng-if="line.tc_issue === 'norate'"><i class="fa fa-exclamation-triangle"></i>Not posted</span>
							<span class="ct-flag" ng-if="line.tc_issue === 'oddrate'">Wrong for {{line.currency}}</span>
							<input ng-if="canFix && line.tc_issue !== 'tc'" type="number" step="0.000001" min="0" class="ct-input ct-num ct-rate"
								ng-model="line.newRate" ng-change="amountChanged(line)" placeholder="ex-rate" aria-label="Ex-rate for {{line.voucher_no}}">
						</td>
						<td class="ct-num" ng-class="{ 'ct-bad-text': line.tc_issue === 'tc' }">{{line.tcText}}
							<span class="ct-meta" ng-if="line.sameAsUsd">same as USD: check currency</span></td>
						<td ng-if="canFix"><input type="number" step="0.001" min="0" class="ct-input ct-num" ng-model="line.correctAmount" ng-change="amountChanged(line)"
							placeholder="{{line.tc_issue === 'tc' ? '' : 'if wrong'}}"></td>
						<td ng-if="canFix"><input type="text" class="ct-input" maxlength="200" placeholder="bank statement" ng-model="line.reason"></td>
						<td class="ct-actions">
							<button type="button" class="ct-btn ct-btn--sm" ng-click="showLines(line.voucher_no)" title="View lines" aria-label="View lines of {{line.voucher_no}}"><i class="fa fa-list"></i></button>
							<button type="button" class="ct-btn ct-btn--sm ct-btn--fix" ng-if="canFix" ng-click="saveRow(line)" ng-disabled="busy"><i class="fa fa-save"></i>Save</button>
						</td>
					</tr>
				</tbody>
			</table>
		</div>

		<!-- vouchers out in AED only -->
		<div class="ct-scroll" ng-if="tab === 'unbalancedAed' && visible().length">
			<table class="ct-table">
				<thead>
					<tr>
						<th>Voucher No.<small>date and screen</small></th>
						<th class="ct-num">No. of Lines<small>in the ledger</small></th>
						<th class="ct-num">Local Amount (AED) Difference<small>debit minus credit</small></th>
						<th class="ct-actions">Action</th>
					</tr>
				</thead>
				<tbody>
					<tr ng-repeat="voucher in visible() | limitTo: limit">
						<td>
							<a class="ct-link" ng-click="openVoucher(voucher.voucher_no)">{{voucher.voucher_no}}</a>
							<span class="ct-meta">{{voucher.ledger_date}} &middot; {{voucher.kind}}{{voucher.currencies ? ' \u00b7 ' + voucher.currencies : ''}}</span>
						</td>
						<td class="ct-num">{{voucher.lines}}</td>
						<td class="ct-num ct-bad-text">{{voucher.aed_difference | number:2}}</td>
						<td class="ct-actions">
							<span class="ct-note" ng-if="!voucher.fixable">correct in the voucher</span>
							<button type="button" class="ct-btn ct-btn--sm" ng-click="showLines(voucher.voucher_no)"><i class="fa fa-list"></i>View lines</button>
							<button type="button" class="ct-btn ct-btn--sm ct-btn--fix" ng-if="canFix && voucher.fixable" ng-click="fixVoucherAed(voucher)" ng-disabled="busy">
								<i class="fa fa-wrench"></i>Recalculate AED
							</button>
						</td>
					</tr>
				</tbody>
			</table>
		</div>

		<!-- what has been changed from this screen -->
		<div class="ct-scroll" ng-if="tab === 'history' && visible().length">
			<table class="ct-table">
				<thead>
					<tr>
						<th>Voucher No.<small>account code and screen</small></th>
						<th>What was Changed<small>field and where</small></th>
						<th>Old Value<small>before the fix</small></th>
						<th>New Value<small>after the fix</small></th>
						<th>Source / Reason<small>of the new value</small></th>
						<th>Changed By<small>date and time</small></th>
						<th class="ct-actions">Action</th>
					</tr>
				</thead>
				<tbody>
					<tr ng-repeat="entry in visible() | limitTo: limit">
						<td>
							<a class="ct-link" ng-click="openVoucher(entry.voucher_no)">{{entry.voucher_no}}</a>
							<span class="ct-meta">{{entry.account_head}} &middot; {{entry.kind}}{{entry.currencies ? ' \u00b7 ' + entry.currencies : ''}}</span>
						</td>
						<td>{{entry.changed}}</td>
						<td><span class="ct-clip">{{entry.before}}</span></td>
						<td><span class="ct-clip ct-good-text">{{entry.after}}</span></td>
						<td><span class="ct-clip">{{entry.reason}}</span></td>
						<td>{{entry.fixed_by}}<span class="ct-meta">{{entry.fixed_at}}</span></td>
						<td class="ct-actions">
							<button type="button" class="ct-btn ct-btn--sm" ng-if="canFix && !entry.undone_at" ng-click="undo(entry)" ng-disabled="busy"><i class="fa fa-undo"></i>Undo</button>
							<span class="ct-meta" ng-if="entry.undone_at">undone by {{entry.undone_by}}<br>{{entry.undone_at}}</span>
						</td>
					</tr>
				</tbody>
			</table>
		</div>

		<!-- no supplier, or a bank line in another currency -->
		<div class="ct-scroll" ng-if="tab === 'party' && visible().length">
			<table class="ct-table ct-table--tc">
				<thead>
					<tr>
						<th ng-if="canFix" class="ct-tick"><input type="checkbox" ng-checked="partyAllTicked()" ng-click="partyTickAll()" title="Tick all rows in this list" aria-label="Tick all rows in this list"></th>
						<th>Voucher No.<small>date and screen</small></th>
						<th>Account<small>name and code</small></th>
						<th class="ct-num">BC (USD) Amount<small>base currency, Dr / Cr</small></th>
						<th>Posted Now<small>what is wrong</small></th>
						<th>Narration<small>the old reference</small></th>
						<th ng-if="canFix">Correct Value<small>supplier, or amount</small></th>
						<th class="ct-actions">Action</th>
					</tr>
				</thead>
				<tbody>
					<tr ng-repeat="line in visible() | limitTo: limit" ng-class="{ 'is-picked': line.selected }">
						<td ng-if="canFix" class="ct-tick"><input type="checkbox" ng-model="line.selected" aria-label="Tick {{line.voucher_no}} line {{line.sl}}"></td>
						<td>
							<a class="ct-link" ng-click="openVoucher(line.voucher_no)">{{line.voucher_no}}</a>
							<span class="ct-meta">{{line.ledger_date}} &middot; line {{line.sl}}</span>
						</td>
						<td>{{line.account_name}}<span class="ct-meta">{{line.account_head}}</span></td>
						<td class="ct-num">{{line.bcText}}</td>
						<td>
							<span class="ct-bad-text" ng-if="line.party_issue === 'supplier'">No supplier</span>
							<span class="ct-bad-text" ng-if="line.party_issue === 'bank'">{{line.currency}} {{line.tcText}}</span>
							<span class="ct-meta" ng-if="line.party_issue === 'bank'">account is {{line.account_currency}}</span>
						</td>
						<td class="ct-narration" title="{{line.narration}}">{{line.narration}}</td>
						<td ng-if="canFix">
							<span ng-if="line.party_issue === 'supplier'">
								<input type="text" class="ct-input" list="ct-suppliers" ng-model="line.supplierText" ng-change="supplierTyped(line)"
									placeholder="code or name" aria-label="Supplier for {{line.voucher_no}} line {{line.sl}}">
								<span class="ct-flag" ng-if="line.supplierText && !line.supplierKnown">Not in supplier list</span>
							</span>
							<span ng-if="line.party_issue === 'bank' && line.known">{{line.account_currency}} {{line.rightTc | number:2}}</span>
							<span ng-if="line.party_issue === 'bank' && !line.known">
								<input type="number" step="0.001" min="0" class="ct-input ct-num" ng-model="line.correctAmount"
									placeholder="{{line.account_currency}} amount" aria-label="{{line.account_currency}} amount for {{line.voucher_no}}">
							</span>
						</td>
						<td class="ct-actions">
							<button type="button" class="ct-btn ct-btn--sm" ng-click="showLines(line.voucher_no)" title="View lines" aria-label="View lines of {{line.voucher_no}}"><i class="fa fa-list"></i></button>
							<button type="button" class="ct-btn ct-btn--sm ct-btn--fix" ng-if="canFix" ng-click="saveParty([line])" ng-disabled="busy"><i class="fa fa-save"></i>Save</button>
						</td>
					</tr>
				</tbody>
			</table>
		</div>

		<div class="ct-foot" ng-if="visible().length > limit">
			Showing {{limit}} of {{visible().length | number}}
			<button type="button" class="ct-btn ct-btn--sm" ng-click="more()">Show more</button>
		</div>
	</section>

	<!-- ledger lines of the chosen voucher -->
	<div class="ct-backdrop" ng-if="shown" ng-click="closeLines()"></div>
	<aside class="ct-drawer" ng-if="shown" role="dialog" aria-label="Ledger lines">
		<div class="ct-drawer-head">
			<div>
				<h2>{{shown.voucherNo}}</h2>
				<span class="ct-state" ng-class="shown.difference ? 'ct-state--bad' : 'ct-state--ok'" ng-if="shown.lines.length">
					{{shown.difference ? 'USD difference ' + (shown.difference | number:3) : 'Balanced in USD'}}
				</span>
			</div>
			<div>
				<button type="button" class="ct-btn" ng-click="openVoucher(shown.voucherNo)"><i class="fa fa-external-link"></i>Open voucher</button>
				<button type="button" class="ct-btn" ng-click="closeLines()"><i class="fa fa-times"></i>Close</button>
			</div>
		</div>
		<div class="ct-drawer-body">
			<table class="ct-table">
				<thead>
					<tr>
						<th>Account<small>name, code, currency and narration</small></th>
						<th class="ct-num">TC Amount<small>transaction currency, Dr / Cr</small></th>
						<th class="ct-num">Local Amount (AED)<small>Dr / Cr</small></th>
						<th class="ct-num">BC (USD) Debit<small>base currency</small></th>
						<th class="ct-num">BC (USD) Credit<small>base currency</small></th>
					</tr>
				</thead>
				<tbody>
					<tr ng-repeat="line in shown.lines">
						<td>{{line.account_name}}<span class="ct-meta">{{line.account_head}} &middot; {{line.currency}}</span>
							<span class="ct-clip ct-note" title="{{line.narration}}">{{line.narration}}</span></td>
						<td class="ct-num">{{line.tcText}}</td>
						<td class="ct-num" ng-class="{ 'ct-bad-text': line.aed_wrong }">{{line.aedText}}</td>
						<td class="ct-num">{{line.bc_dr | number:3}}</td>
						<td class="ct-num">{{line.bc_cr | number:3}}</td>
					</tr>
					<tr ng-if="!shown.lines.length">
						<td colspan="5">No ledger lines for this voucher in your company.</td>
					</tr>
				</tbody>
				<tfoot ng-if="shown.lines.length">
					<tr>
						<td colspan="3" class="ct-num">BC (USD) total</td>
						<td class="ct-num">{{shown.debit | number:3}}</td>
						<td class="ct-num">{{shown.credit | number:3}}</td>
					</tr>
				</tfoot>
			</table>
		</div>
	</aside>
</div>
