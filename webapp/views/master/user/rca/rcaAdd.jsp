<style type="text/css">
	.tab {
		display: flex;
		border-bottom: 1px solid #ddd;
		/* Adds a line below the tabs */
	}

	.tab button {
		padding: 10px 20px;
		margin-right: 5px;
		background-color: #f7f7f7;
		border: 1px solid #ddd;
		border-radius: 4px;
		color: #4e4e4e;
		cursor: pointer;
		transition: background-color 0.3s ease, color 0.3s ease, border-color 0.3s ease;
	}

	.tab button:hover {
		background-color: #5bc0de;
		color: white;
		border-color: #46b8da;
	}

	.tab button.active {
		background-color: #428bca;
		color: white;
		border-color: #357ebd;
	}

	/* Optional: Ensure the active tab is visually distinguished */
	.tab button.active:hover {
		background-color: #357ebd;
		/* Darker shade for active tab on hover */
	}
</style>
<div class="wrapper-md">

	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp" %>
		<br>
			<div class="tab" style="place-content: center;">
				<button class="tablinks active" ng-click="switchTab('tab1')" ng-disabled = "!allowedTabs.includes('tab1')">Issue Details</button>
				<button class="tablinks" ng-click="switchTab('tab2')" ng-disabled = "!allowedTabs.includes('tab2')">Reason</button>
				<button class="tablinks" ng-click="switchTab('tab3')" ng-disabled = "!allowedTabs.includes('tab3')">Root Cause Analysis</button>
				<button class="tablinks" ng-click="switchTab('tab4')" ng-disabled = "!allowedTabs.includes('tab4')">Corrective Actions</button>
				<button class="tablinks" ng-click="switchTab('tab5')" ng-disabled = "!allowedTabs.includes('tab5')">Testing and Validation</button>
				<button class="tablinks" ng-click="switchTab('tab6')" ng-disabled = "!allowedTabs.includes('tab6')">Impact of the Fix</button>
			</div>
			<br>
			<div id="tab1" class="tabcontent">
				<%@include file="rcaTabs/tab1.jsp" %>
			</div>

			<div id="tab2" class="tabcontent" style="display: none;">
				<%@include file="rcaTabs/tab2.jsp" %>
			</div>

			<div id="tab3" class="tabcontent" style="display: none;">
				<%@include file="rcaTabs/tab3.jsp" %>
			</div>

			<div id="tab4" class="tabcontent" style="display: none;">
				<%@include file="rcaTabs/tab4.jsp" %>
			</div>

			<div id="tab5" class="tabcontent" style="display: none;">
				<%@include file="rcaTabs/tab5.jsp" %>
			</div>

			<div id="tab6" class="tabcontent" style="display: none;">
				<%@include file="rcaTabs/tab6.jsp" %>
			</div>
	</div>

</div>