<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%> 
 <script src="js/vendor/calendar/fullcalendar.min.js"></script> 
<script src="js/vendor/calendar/moment_v2_18.min.js"></script>
<script src="js/vendor/calendar/scheduler.min.js"></script> 
<head>
    <meta charset="UTF-8">
    <title>Emoji Example</title>
</head>
 <style>
.panel-default-list {
	overflow: auto;
}
.custom-color-1 .table-striped>thead>tr>th {
    color: #fff;
    border-bottom: 1px solid rgba(255, 255, 225, .15);
    border-left: 1px solid rgba(255, 255, 225, .15);
    border-top: 1px solid rgba(255, 255, 225, .15);
    background: #0f766e !important;
}
.app-content-body {
	background: #fff;
}

.font-set {
	font-family: Source Sans Pro, Helvetica Neue, Helvetica, Arial,
		sans-serif;
	font-size: 16px;
}	

.filter-align {
	float: left;
	height: 30px;
}

.chart-sima {
	text-align: center;
}

.align-text {
	padding-left: 0px !important;
	line-height: 30px !important;
	white-space: pre-wrap;
	overflow: hidden;
	text-overflow: ellipsis;
}

.align-text-th {
	padding: 0px !important;
	line-height: 35px !important;
}

.ui-select-bootstrap .ui-select-choices-row>a, .pt-lr-0 {
	padding: 0px !important;
	text-indent: 5px;
	overflow: auto;
}

.ui-select-bootstrap  .pull-left {
	overflow: hidden;
	display: inline-block;
	border-right: 1px solid #333;
}

.ui-select-bootstrap  .pt-lr-1 {
	padding-left: 0px !important;
	padding-right: 0px !important;
	line-height: 30px;
}

.wrap {
	width: 100%;
}

.wrap table {
	table-layout: fixed;
	width: 95%;
}

table tr td {
	padding: 5px;
	border: 1px solid #eee;
	width: 100px;
	word-wrap: break-word;
}

.cm_align_text {
	white-space: nowrap !important;
	display: block;
}

.bnk-bl .panel-footer .col-md-6 {
	width: 210px;
	padding: 0;
}

.min-ht {
	height: 280px !important;
	overflow: auto;
}

.w-no {
	white-space: nowrap;
}

.header-bg-color {
	background: #42a5f5 !important;
}

.color-white {
	color: white;
}

.pagination-bottom {
	left: 60px;
	position: relative;
}

.width_60p {
	width: 60px;
}

.multiselect {
	width: 244px !important
}
#myDIV {
  width: 40%;
  padding: 15px 0;
  text-align: center;
  background-color: yellow;
  margin-top: 20px;
  color: red;
  font-size: large;
  
  
  
}

.buttcls{
    background: #f8f9fa;
    border-radius: 12px;
    color: #3367d6;
    }
div.orgtable select {
	width: 140px;
}

.panel-default>.panel-heading {
	border-color: #eff2f7;
	background: #fff;
	background: #ddd;
	color: #767676;
}

.container-button{
	color: #767676;
	border-radius:6px;
	position: absolute;
    top: 25px;
    left: 143px;
    border: none;
    background-color: #ffffff;
    font-family: revert;
    font-weight: bold;
}
.container-button1{
	color: #767676;
	border-radius:6px;
	position: absolute;
    top: 39px;
    left: 143px;
    border: none;
    background-color: #ffffff;
    font-family: revert;
    font-weight: bold;
}
.container-button1a{
	color: #767676;
	border-radius:6px;
	position: absolute;
    top: 52px;
    left: 143px;
    border: none;
    background-color: #ffffff;
    font-family: revert;
    font-weight: bold;
}
.container-button11{
	color: #767676;
	border-radius:6px;
	position: absolute;
    top: 25px;
    left: 143px;
    border: none;
    background-color: #ffffff;
    font-family: revert;
    font-weight: bold;
}
a:hover {
  color: blue;
 }
.container-button_1{
	color: #767676;
	border-radius:6px;
	position: absolute;
    top: 39px;
    left: 222px;
    border: none;
    background-color: #ffffff;
    font-family: revert;
    font-weight: bold;
}
.container-button_1a{
	color: #767676;
	border-radius:6px;
	position: absolute;
    top: 52px;
    left: 222px;
    border: none;
    background-color: #ffffff;
    font-family: revert;
    font-weight: bold;
}
 .container-button_11{
	color: #767676;
	border-radius:6px;
	position: absolute;
    top: 25px;
    left: 222px;
    border: none;
    background-color: #ffffff;
    font-family: revert;
    font-weight: bold;
}

.container-button_2{
	color: #767676;
	border-radius:6px;
	position: absolute;
    top: 39px;
    left: 298px;
    border: none;
    background-color: #ffffff;
    font-family: revert;
    font-weight: bold;
}
.container-button_2a{
	color: #767676;
	border-radius:6px;
	position: absolute;
    top: 52px;
    left: 298px;
    border: none;
    background-color: #ffffff;
    font-family: revert;
    font-weight: bold;
}
.container-button_21{
	color: #767676;
	border-radius:6px;
	position: absolute;
    top: 25px;
    left: 298px;
    border: none;
    background-color: #ffffff;
    font-family: revert;
    font-weight: bold;
}
.container-button2{
	color: #767676;
	border-radius:6px;
	position: absolute;
    top: 25px;
    left: 298px;
    border: none;
    background-color: #ffffff;
    font-family: revert;
    font-weight: bold;
}
.container-button_3{
	color: #767676;
	border-radius:6px;
	position: absolute;
    top: 39px;
    left: 374px;
    border: none;
    background-color: #ffffff;
    font-family: revert;
    font-weight: bold;
}
.container-button_3a{
	color: #767676;
	border-radius:6px;
	position: absolute;
    top: 52px;
    left: 374px;
    border: none;
    background-color: #ffffff;
    font-family: revert;
    font-weight: bold;
}
.container-button3{
	color: #767676;
	border-radius:6px;
	position: absolute;
    top: 25px;
    left: 374px;
    border: none;
    background-color: #ffffff;
    font-family: revert;
    font-weight: bold;
}
.container-button_4{
	color: #767676;
	border-radius:6px;
	position: absolute;
    top: 39px;
    left: 457px;
    border: none;
    background-color: #ffffff;
    font-family: revert;
    font-weight: bold;
}
.container-button_4a{
	color: #767676;
	border-radius:6px;
	position: absolute;
    top: 52px;
    left: 457px;
    border: none;
    background-color: #ffffff;
    font-family: revert;
    font-weight: bold;
}
.container-button_41{
	color: #767676;
	border-radius:6px;
	position: absolute;
    top: 25px;
    left: 457px;
    border: none;
    background-color: #ffffff;
    font-family: revert;
    font-weight: bold;
}
.container-button_5{
	color: #767676;
	border-radius:6px;
	position: absolute;
    top: 39px;
    left: 500px;
    border: none;
    background-color: #ffffff;
    font-family: revert;
    font-weight: bold;
}
.container-button_5a{
	color: #767676;
	border-radius:6px;
	position: absolute;
    top: 52px;
    left: 500px;
    border: none;
    background-color: #ffffff;
    font-family: revert;
    font-weight: bold;
}
{
	color: #767676;
	border-radius:6px;
	position: absolute;
    top: 52px;
    left: 500px;
    border: none;
    background-color: #ffffff;
    font-family: revert;
    font-weight: bold;
}

.container-button_5{
	color: #767676;
	border-radius:6px;
	position: absolute;
    top: 39px;
    left: 500px;
    border: none;
    background-color: #ffffff;
    font-family: revert;
    font-weight: bold;
}
.container-button_51{
	color: #767676;
	border-radius:6px;
	position: absolute;
    top: 25px;
    left: 500px;
    border: none;
    background-color: #ffffff;
    font-family: revert;
    font-weight: bold;
}
.barchart_container {
	box-shadow: 0 4px 8px 0 rgba(0, 0, 0, 0.2);
	transition: 0.3s;
	width: 100%;
	border-radius: 9px;
}
.barchart_container:hover {
	box-shadow: 0 10px 16px 0 rgba(0, 0, 0, 0.2);
}

/* From / To (and Top N) bar across the top of a dashboard chart card */
.dashboard-chart-filter {
	display: flex;
	flex-wrap: wrap;
	align-items: center;
	gap: 6px;
	padding: 10px 12px 0;
	font-size: 12px;
	font-weight: 600;
	color: #555;
}

.dashboard-chart-filter label {
	margin: 0;
}

.dashboard-chart-filter .input-group.date {
	width: 140px;
}

.dashboard-top-n {
	display: flex;
	align-items: center;
	gap: 6px;
	margin-left: auto;
}

.dashboard-top-n select {
	height: 28px;
	min-width: 78px;
	border: 1px solid #d6d6d6;
	border-radius: 4px;
	background: #fff;
}
 
.WC {
	background-color: #7cb5ec
}

.OB {
	background-color: #f7a35c
}

.WD {
	background-color: #90ed7d
}

.OW {
	background-color: #434348
}

.TP {
	background-color: #8085e9
}

.SM {
	background-color: #f15c80
}
 #container {
    height: 150%;
}
 #containerVolume {
    height: 424%;
}
#containerbub {
    height: 600px;
}
 #bankBalance {
    height: 400px;
}
#weeklyBilling {
    height: 400px;
}
#cashFlow {
    height: 440px;
}
#receivablePayable {
    height: 439px;
}
#revExpense {
    height: 600px;
}
#customerRevenue {
    height: 400px;
}
 .calbody {
    margin: 20px 10px;
    padding: 0;
}
.DrvTruckClass > .fc-toolbar {
    padding: 1%;
    background: #ddd;
    border-radius: 3px 3px 3px 3px;
}
.fc button, .fc table, body .fc {
	font-size: 1em
}

.fc-bg, .fc-row .fc-bgevent-skeleton, .fc-row .fc-highlight-skeleton {
	bottom: 0
}

.fc-icon, .fc-unselectable {
	-webkit-touch-callout: none;
	-khtml-user-select: none
}

.fc {
	direction: ltr;
	text-align: left
}

.fc-rtl {
	text-align: right
}

.fc th, .fc-basic-view td.fc-week-number, .fc-icon, .fc-toolbar {
	text-align: center
}

.fc-highlight {
	background: #bce8f1;
	opacity: .3
}

.fc-bgevent {
	background: #8fdf82;
	opacity: .3
}

.fc-nonbusiness {
	background: #d7d7d7
}

.fc button {
	-moz-box-sizing: border-box;
	-webkit-box-sizing: border-box;
	box-sizing: border-box;
	margin: 0;
	height: 2.1em;
	padding: 0 .6em;
	white-space: nowrap;
	cursor: pointer
}

.fc button::-moz-focus-inner {
	margin: 0;
	padding: 0
}

.fc-state-default {
	border: 1px solid;
	background-color: #f5f5f5;
	background-image: -moz-linear-gradient(top, #fff, #e6e6e6);
	background-image: -webkit-gradient(linear, 0 0, 0 100%, from(#fff),
		to(#e6e6e6));
	background-image: -webkit-linear-gradient(top, #fff, #e6e6e6);
	background-image: -o-linear-gradient(top, #fff, #e6e6e6);
	background-image: linear-gradient(to bottom, #fff, #e6e6e6);
	background-repeat: repeat-x;
	border-color: #e6e6e6 #e6e6e6 #bfbfbf;
	border-color: rgba(0, 0, 0, .1) rgba(0, 0, 0, .1) rgba(0, 0, 0, .25);
	color: #333;
	text-shadow: 0 1px 1px rgba(255, 255, 255, .75);
	box-shadow: inset 0 1px 0 rgba(255, 255, 255, .2), 0 1px 2px
		rgba(0, 0, 0, .05)
}

.fc-state-default.fc-corner-left {
	border-top-left-radius: 4px;
	border-bottom-left-radius: 4px
}

.fc-state-default.fc-corner-right {
	border-top-right-radius: 4px;
	border-bottom-right-radius: 4px
}

.fc button .fc-icon {
	position: relative;
	top: -.05em;
	margin: 0 .2em;
	vertical-align: middle
}

.fc-state-active, .fc-state-disabled, .fc-state-down, .fc-state-hover {
	color: #333;
	background-color: #e6e6e6
}

.fc-state-hover {
	color: #333;
	text-decoration: none;
	background-position: 0 -15px;
	-webkit-transition: background-position .1s linear;
	-moz-transition: background-position .1s linear;
	-o-transition: background-position .1s linear;
	transition: background-position .1s linear
}

.fc-state-active, .fc-state-down {
	background-color: #ccc;
	background-image: none;
	box-shadow: inset 0 2px 4px rgba(0, 0, 0, .15), 0 1px 2px
		rgba(0, 0, 0, .05)
}

.fc-state-disabled {
	cursor: default;
	background-image: none;
	opacity: .65;
	box-shadow: none
}

.fc-event.fc-draggable, .fc-event[href], .fc-popover .fc-header .fc-close,
	a[data-goto] {
	cursor: pointer
}

.fc-button-group {
	display: inline-block
}

.fc .fc-button-group>* {
	float: left;
	margin: 0 0 0 -1px
}

.fc .fc-button-group>:first-child {
	margin-left: 0
}

.fc-popover {
	position: absolute;
	box-shadow: 0 2px 6px rgba(0, 0, 0, .15)
}

.fc-popover .fc-header {
	padding: 2px 4px
}

.fc-popover .fc-header .fc-title {
	margin: 0 2px
}

.fc-ltr .fc-popover .fc-header .fc-title, .fc-rtl .fc-popover .fc-header .fc-close
	{
	float: left
}

.fc-ltr .fc-popover .fc-header .fc-close, .fc-rtl .fc-popover .fc-header .fc-title
	{
	float: right
}

.fc-divider {
	border-style: solid;
	border-width: 1px
}

hr.fc-divider {
	height: 0;
	margin: 0;
	padding: 0 0 2px;
	border-width: 1px 0
}

.fc-bg table, .fc-row .fc-bgevent-skeleton table, .fc-row .fc-highlight-skeleton table
	{
	height: 100%
}

.fc-clear {
	clear: both
}

.fc-bg, .fc-bgevent-skeleton, .fc-helper-skeleton,
	.fc-highlight-skeleton {
	position: absolute;
	top: 0;
	left: 0;
	right: 0
}

.fc table {
	width: 100%;
	box-sizing: border-box;
	table-layout: fixed;
	border-collapse: collapse;
	border-spacing: 0
}

.fc td, .fc th {
	border-style: solid;
	border-width: 1px;
	padding: 0;
	vertical-align: top
}

.fc td.fc-today {
	border-style: double
}

a[data-goto]:hover {
	text-decoration: underline
}

.fc .fc-row {
	border-style: solid;
	border-width: 0
}

.fc-row table {
	border-left: 0 hidden transparent;
	border-right: 0 hidden transparent;
	border-bottom: 0 hidden transparent
}

.fc-row:first-child table {
	border-top: 0 hidden transparent
}

.fc-row {
	position: relative
}

.fc-row .fc-bg {
	z-index: 1
}

.fc-row .fc-bgevent-skeleton td, .fc-row .fc-highlight-skeleton td {
	border-color: transparent
}

.fc-row .fc-bgevent-skeleton {
	z-index: 2
}

.fc-row .fc-highlight-skeleton {
	z-index: 3
}

.fc-row .fc-content-skeleton {
	position: relative;
	z-index: 4;
	padding-bottom: 2px
}

.fc-row .fc-helper-skeleton {
	z-index: 5
}

.fc .fc-row .fc-content-skeleton table, .fc .fc-row .fc-content-skeleton td,
	.fc .fc-row .fc-helper-skeleton td {
	background: 0 0;
	border-color: transparent
}

.fc-row .fc-content-skeleton td, .fc-row .fc-helper-skeleton td {
	border-bottom: 0
}

.fc-row .fc-content-skeleton tbody td, .fc-row .fc-helper-skeleton tbody td
	{
	border-top: 0
}

.fc-scroller {
	-webkit-overflow-scrolling: touch
}

.fc-icon, .fc-row.fc-rigid, .fc-time-grid-event {
	overflow: hidden
}

.fc-scroller>.fc-day-grid, .fc-scroller>.fc-time-grid {
	position: relative;
	width: 100%
}

.fc-event {
	position: relative;
	display: block;
	font-size: .85em;
	line-height: 1.3;
	border-radius: 3px;
	/* border: 1px solid #3a87ad */
	border: 1px solid #5a4583;
	
}

.fc-event, .fc-event-dot {
	/* background-color: #3a87ad */
	background-color: #5a4583;
	
}

.fc-event, .fc-event:hover {
	color: #fff;
	text-decoration: none
}

.fc-not-allowed, .fc-not-allowed .fc-event {
	cursor: not-allowed
}

.fc-event .fc-bg {
	z-index: 1;
	background: #fff;
	opacity: .25
}

.fc-event .fc-content {
	position: relative;
	z-index: 2
}

.fc-event .fc-resizer {
	position: absolute;
	z-index: 4;
	display: none
}

.fc-event.fc-allow-mouse-resize .fc-resizer, .fc-event.fc-selected .fc-resizer
	{
	display: block
}

.fc-event.fc-selected .fc-resizer:before {
	content: "";
	position: absolute;
	z-index: 9999;
	top: 50%;
	left: 50%;
	width: 40px;
	height: 40px;
	margin-left: -20px;
	margin-top: -20px
}

.fc-event.fc-selected {
	z-index: 9999 !important;
	box-shadow: 0 2px 5px rgba(0, 0, 0, .2)
}

.fc-event.fc-selected.fc-dragging {
	box-shadow: 0 2px 7px rgba(0, 0, 0, .3)
}

.fc-h-event.fc-selected:before {
	content: "";
	position: absolute;
	z-index: 3;
	top: -10px;
	bottom: -10px;
	left: 0;
	right: 0
}

.fc-ltr .fc-h-event.fc-not-start, .fc-rtl .fc-h-event.fc-not-end {
	margin-left: 0;
	border-left-width: 0;
	padding-left: 1px;
	border-top-left-radius: 0;
	border-bottom-left-radius: 0
}

.fc-ltr .fc-h-event.fc-not-end, .fc-rtl .fc-h-event.fc-not-start {
	margin-right: 0;
	border-right-width: 0;
	padding-right: 1px;
	border-top-right-radius: 0;
	border-bottom-right-radius: 0
}

.fc-ltr .fc-h-event .fc-start-resizer, .fc-rtl .fc-h-event .fc-end-resizer
	{
	cursor: w-resize;
	left: -1px
}

.fc-ltr .fc-h-event .fc-end-resizer, .fc-rtl .fc-h-event .fc-start-resizer
	{
	cursor: e-resize;
	right: -1px
}

.fc-h-event.fc-allow-mouse-resize .fc-resizer {
	width: 7px;
	top: -1px;
	bottom: -1px
}

.fc-h-event.fc-selected .fc-resizer {
	border-radius: 4px;
	border-width: 1px;
	width: 6px;
	height: 6px;
	border-style: solid;
	border-color: inherit;
	background: #fff;
	top: 50%;
	margin-top: -4px
}

.fc-ltr .fc-h-event.fc-selected .fc-start-resizer, .fc-rtl .fc-h-event.fc-selected .fc-end-resizer
	{
	margin-left: -4px
}

.fc-ltr .fc-h-event.fc-selected .fc-end-resizer, .fc-rtl .fc-h-event.fc-selected .fc-start-resizer
	{
	margin-right: -4px
}

.fc-day-grid-event {
	margin: 1px 2px 0;
	padding: 0 1px
}

tr:first-child>td>.fc-day-grid-event {
	margin-top: 2px
}

.fc-day-grid-event.fc-selected:after {
	content: "";
	position: absolute;
	z-index: 1;
	top: -1px;
	right: -1px;
	bottom: -1px;
	left: -1px;
	background: #000;
	opacity: .25
}

.fc-day-grid-event .fc-content {
	white-space: nowrap;
	overflow: hidden
}

.fc-day-grid-event .fc-time {
	font-weight: 700
}

.fc-ltr .fc-day-grid-event.fc-allow-mouse-resize .fc-start-resizer,
	.fc-rtl .fc-day-grid-event.fc-allow-mouse-resize .fc-end-resizer {
	margin-left: -2px
}

.fc-ltr .fc-day-grid-event.fc-allow-mouse-resize .fc-end-resizer,
	.fc-rtl .fc-day-grid-event.fc-allow-mouse-resize .fc-start-resizer {
	margin-right: -2px
}

a.fc-more {
	margin: 1px 3px;
	font-size: .85em;
	cursor: pointer;
	text-decoration: none
}

a.fc-more:hover {
	text-decoration: underline
}

.fc.fc-bootstrap3 a, .ui-widget .fc-event {
	text-decoration: none
}

.fc-limited {
	display: none
}

.fc-icon, .fc-toolbar .fc-center {
	display: inline-block
}

.fc-day-grid .fc-row {
	z-index: 1
}

.fc-more-popover {
	z-index: 2;
	width: 220px
}

.fc-more-popover .fc-event-container {
	padding: 10px
}

.fc-now-indicator {
	position: absolute;
	border: 0 solid red
}

.fc-icon:after, .fc-toolbar button {
	position: relative
}

.fc-unselectable {
	-webkit-user-select: none;
	-moz-user-select: none;
	-ms-user-select: none;
	user-select: none;
	-webkit-tap-highlight-color: transparent
}

.fc-unthemed .fc-content, .fc-unthemed .fc-divider, .fc-unthemed .fc-list-heading td,
	.fc-unthemed .fc-list-view, .fc-unthemed .fc-popover, .fc-unthemed .fc-row,
	.fc-unthemed tbody, .fc-unthemed td, .fc-unthemed th, .fc-unthemed thead
	{
	/* border-color: #ddd */
	border-color: #97567a;
}

.fc-unthemed .fc-popover {
	background-color: #fff;
	border-width: 1px;
	border-style: solid
}

.fc-unthemed .fc-divider, .fc-unthemed .fc-list-heading td, .fc-unthemed .fc-popover .fc-header
	{
	background: #eee
}

.fc-unthemed td.fc-today {
	background: #fcf8e3
}

.fc-unthemed .fc-disabled-day {
	background: #d7d7d7;
	opacity: .3
}

.fc-icon {
	height: 1em;
	line-height: 1em;
	font-size: 1em;
	font-family: "Courier New", Courier, monospace;
	-webkit-user-select: none;
	-moz-user-select: none;
	-ms-user-select: none;
	user-select: none
}

.fc-icon-left-single-arrow:after {
	content: "\02039";
	font-weight: 700;
	font-size: 200%;
	top: -7%
}

.fc-icon-right-single-arrow:after {
	content: "\0203A";
	font-weight: 700;
	font-size: 200%;
	top: -7%
}

.fc-icon-left-double-arrow:after {
	content: "\000AB";
	font-size: 160%;
	top: -7%
}

.fc-icon-right-double-arrow:after {
	content: "\000BB";
	font-size: 160%;
	top: -7%
}

.fc-icon-left-triangle:after {
	content: "\25C4";
	font-size: 125%;
	top: 3%
}

.fc-icon-right-triangle:after {
	content: "\25BA";
	font-size: 125%;
	top: 3%
}

.fc-icon-down-triangle:after {
	content: "\25BC";
	font-size: 125%;
	top: 2%
}

.fc-icon-x:after {
	content: "\000D7";
	font-size: 200%;
	top: 6%
}

.fc-unthemed .fc-popover .fc-header .fc-close {
	color: #666;
	font-size: .9em;
	margin-top: 2px
}

.fc-unthemed .fc-list-item:hover td {
	background-color: #f5f5f5
}

.ui-widget .fc-disabled-day {
	background-image: none
}

.fc-bootstrap3 .fc-time-grid .fc-slats table, .fc-time-grid .fc-slats .ui-widget-content
	{
	background: 0 0
}

.fc-popover>.ui-widget-header+.ui-widget-content {
	border-top: 0
}

.ui-widget .fc-event {
	color: #fff;
	font-weight: 400
}

.ui-widget td.fc-axis {
	font-weight: 400
}

.fc.fc-bootstrap3 a[data-goto]:hover {
	text-decoration: underline
}

.fc-bootstrap3 hr.fc-divider {
	border-color: inherit
}

.fc-bootstrap3 .fc-today.alert {
	border-radius: 0
}

.fc-bootstrap3 .fc-popover .panel-body {
	padding: 0
}

.fc-toolbar.fc-header-toolbar {
	margin-bottom: 1em
}

.fc-toolbar.fc-footer-toolbar {
	margin-top: 1em
}

.fc-toolbar .fc-left {
	float: left
}

.fc-toolbar .fc-right {
	float: right
}

.fc .fc-toolbar>*>* {
	float: left;
	margin-left: .75em
}

.fc .fc-toolbar>*>:first-child {
	margin-left: 0
}

.fc-toolbar h2 {
	margin: 0
}

.fc-toolbar .fc-state-hover, .fc-toolbar .ui-state-hover {
	z-index: 2
}

.fc-toolbar .fc-state-down {
	z-index: 3
}

.fc-toolbar .fc-state-active, .fc-toolbar .ui-state-active {
	z-index: 4
}

.fc-toolbar button:focus {
	z-index: 5
}

.fc-view-container *, .fc-view-container :after, .fc-view-container :before
	{
	-webkit-box-sizing: content-box;
	-moz-box-sizing: content-box;
	box-sizing: content-box
}

.fc-view, .fc-view>table {
	position: relative;
	z-index: 1
}

.fc-basicDay-view .fc-content-skeleton, .fc-basicWeek-view .fc-content-skeleton
	{
	padding-bottom: 1em
}

.fc-basic-view .fc-body .fc-row {
	min-height: 4em
}

.fc-row.fc-rigid .fc-content-skeleton {
	position: absolute;
	top: 0;
	left: 0;
	right: 0
}

.fc-day-top.fc-other-month {
	opacity: .3
}

.fc-basic-view .fc-day-number, .fc-basic-view .fc-week-number {
	padding: 2px
}

.fc-basic-view th.fc-day-number, .fc-basic-view th.fc-week-number {
	padding: 0 2px
}

.fc-ltr .fc-basic-view .fc-day-top .fc-day-number {
	float: right
}

.fc-rtl .fc-basic-view .fc-day-top .fc-day-number {
	float: left
}

.fc-ltr .fc-basic-view .fc-day-top .fc-week-number {
	float: left;
	border-radius: 0 0 3px
}

.fc-rtl .fc-basic-view .fc-day-top .fc-week-number {
	float: right;
	border-radius: 0 0 0 3px
}

.fc-basic-view .fc-day-top .fc-week-number {
	min-width: 1.5em;
	text-align: center;
	background-color: #f2f2f2;
	color: grey
}

.fc-basic-view td.fc-week-number>* {
	display: inline-block;
	min-width: 1.25em
}

.fc-agenda-view .fc-day-grid {
	position: relative;
	z-index: 2
}

.fc-agenda-view .fc-day-grid .fc-row {
	min-height: 3em
}

.fc-agenda-view .fc-day-grid .fc-row .fc-content-skeleton {
	padding-bottom: 1em
}

.fc .fc-axis {
	vertical-align: middle;
	padding: 0 4px;
	white-space: nowrap
}

.fc-ltr .fc-axis {
	text-align: right
}

.fc-rtl .fc-axis {
	text-align: left
}

.fc-time-grid, .fc-time-grid-container {
	position: relative;
	z-index: 1
}

.fc-time-grid {
	min-height: 100%
}

.fc-time-grid table {
	border: 0 hidden transparent
}

.fc-time-grid>.fc-bg {
	z-index: 1
}

.fc-time-grid .fc-slats, .fc-time-grid>hr {
	position: relative;
	z-index: 2
}

.fc-time-grid .fc-content-col {
	position: relative
}

.fc-time-grid .fc-content-skeleton {
	position: absolute;
	z-index: 3;
	top: 0;
	left: 0;
	right: 0
}

.fc-time-grid .fc-business-container {
	position: relative;
	z-index: 1
}

.fc-time-grid .fc-bgevent-container {
	position: relative;
	z-index: 2
}

.fc-time-grid .fc-highlight-container {
	z-index: 3;
	position: relative
}

.fc-time-grid .fc-event-container {
	position: relative;
	z-index: 4
}

.fc-time-grid .fc-now-indicator-line {
	z-index: 5
}

.fc-time-grid .fc-helper-container {
	position: relative;
	z-index: 6
}

.fc-time-grid .fc-slats td {
	height: 1.5em;
	border-bottom: 0
}

.fc-time-grid .fc-slats .fc-minor td {
	border-top-style: dotted
}

.fc-time-grid .fc-highlight {
	position: absolute;
	left: 0;
	right: 0
}

.fc-ltr .fc-time-grid .fc-event-container {
	margin: 0 2.5% 0 2px
}

.fc-rtl .fc-time-grid .fc-event-container {
	margin: 0 2px 0 2.5%
}

.fc-time-grid .fc-bgevent, .fc-time-grid .fc-event {
	position: absolute;
	z-index: 1
}

.fc-time-grid .fc-bgevent {
	left: 0;
	right: 0
}

.fc-v-event.fc-not-start {
	border-top-width: 0;
	padding-top: 1px;
	border-top-left-radius: 0;
	border-top-right-radius: 0
}

.fc-v-event.fc-not-end {
	border-bottom-width: 0;
	padding-bottom: 1px;
	border-bottom-left-radius: 0;
	border-bottom-right-radius: 0
}

.fc-time-grid-event.fc-selected {
	overflow: visible
}

.fc-time-grid-event.fc-selected .fc-bg {
	display: none
}

.fc-time-grid-event .fc-content {
	overflow: hidden
}

.fc-time-grid-event .fc-time, .fc-time-grid-event .fc-title {
	padding: 0 1px
}

.fc-time-grid-event .fc-time {
	font-size: .85em;
	white-space: nowrap
}

.fc-time-grid-event.fc-short .fc-content {
	white-space: nowrap
}

.fc-time-grid-event.fc-short .fc-time, .fc-time-grid-event.fc-short .fc-title
	{
	display: inline-block;
	vertical-align: top
}

.fc-time-grid-event.fc-short .fc-time span {
	display: none
}

.fc-time-grid-event.fc-short .fc-time:before {
	content: attr(data-start)
}

.fc-time-grid-event.fc-short .fc-time:after {
	content: "\000A0-\000A0"
}

.fc-time-grid-event.fc-short .fc-title {
	font-size: .85em;
	padding: 0
}

.fc-time-grid-event.fc-allow-mouse-resize .fc-resizer {
	left: 0;
	right: 0;
	bottom: 0;
	height: 8px;
	overflow: hidden;
	line-height: 8px;
	font-size: 11px;
	font-family: monospace;
	text-align: center;
	cursor: s-resize
}

.fc-time-grid-event.fc-allow-mouse-resize .fc-resizer:after {
	content: "="
}

.fc-time-grid-event.fc-selected .fc-resizer {
	border-radius: 5px;
	border-width: 1px;
	width: 8px;
	height: 8px;
	border-style: solid;
	border-color: inherit;
	background: #fff;
	left: 50%;
	margin-left: -5px;
	bottom: -5px
}

.fc-time-grid .fc-now-indicator-line {
	border-top-width: 1px;
	left: 0;
	right: 0
}

.fc-time-grid .fc-now-indicator-arrow {
	margin-top: -5px
}

.fc-ltr .fc-time-grid .fc-now-indicator-arrow {
	left: 0;
	border-width: 5px 0 5px 6px;
	border-top-color: transparent;
	border-bottom-color: transparent
}

.fc-rtl .fc-time-grid .fc-now-indicator-arrow {
	right: 0;
	border-width: 5px 6px 5px 0;
	border-top-color: transparent;
	border-bottom-color: transparent
}

.fc-event-dot {
	display: inline-block;
	width: 10px;
	height: 10px;
	border-radius: 5px
}

.fc-rtl .fc-list-view {
	direction: rtl
}

.fc-list-view {
	border-width: 1px;
	border-style: solid
}

.fc .fc-list-table {
	table-layout: auto
}

.fc-list-table td {
	border-width: 1px 0 0;
	padding: 8px 14px
}

.fc-list-table tr:first-child td {
	border-top-width: 0
}

.fc-list-heading {
	border-bottom-width: 1px
}

.fc-list-heading td {
	font-weight: 700
}

.fc-ltr .fc-list-heading-main {
	float: left
}

.fc-ltr .fc-list-heading-alt, .fc-rtl .fc-list-heading-main {
	float: right
}

.fc-rtl .fc-list-heading-alt {
	float: left
}

.fc-list-item.fc-has-url {
	cursor: pointer
}

.fc-list-item-marker, .fc-list-item-time {
	white-space: nowrap;
	width: 1px
}

.fc-ltr .fc-list-item-marker {
	padding-right: 0
}

.fc-rtl .fc-list-item-marker {
	padding-left: 0
}

.fc-list-item-title a {
	text-decoration: none;
	color: inherit
}

.fc-list-item-title a[href]:hover {
	text-decoration: underline
}

.fc-list-empty-wrap2 {
	position: absolute;
	top: 0;
	left: 0;
	right: 0;
	bottom: 0
}

.fc-list-empty-wrap1 {
	width: 100%;
	height: 100%;
	display: table
}

.fc-list-empty {
	display: table-cell;
	vertical-align: middle;
	text-align: center
}

.fc-unthemed .fc-list-empty {
	background-color: #eee
}

 .box-container {
            display: flex;
            justify-content: space-around;
    		align-items: center;
    		margin-top: 10px;
        }

        .color-box {
            width: 20px;
            height: 20px;
            margin: 10px; 
            border-radius:50%;
        }

        .color-box.red {
            background-color: red;
        }

        .color-box.blue {
            background-color: #2a63bf;
        }

        .color-box.green {
            background-color: #42f560;
        }

        .color-box.yellow {
            background-color: #FFAA33;
        }
        
         .color-box.purple {
            background-color: #5a4583;
        }

        .box-name {
            margin-left: -3px;
            font-size: 15px;
        }

        /* agent-home-2.png is a wide banner (1519x338): never stretch it. It fills the width at a fixed
           height, cropping a little of the sky and sea at the sides; the ship stays fully in view. */
        .agent-home-banner {
            display: block; width: 100%; height: clamp(280px, 50vh, 600px);
            object-fit: cover; object-position: 50% 50%;
        }
        @media (max-width: 767px) {
            .agent-home-banner { height: auto; }
        }
</style>

<input type="hidden" value="F0140" id="form_code_id">
<div class="panel-body padder-lg">
	<!-- <div class="row" ng-if="dashboardAccessCanManage">
		<div class="col-md-12 text-right m-b-sm">
			<button type="button" class="btn btn-sm btn-primary" ng-click="openDashboardAccess()">
				<i class="fa fa-lock"></i> Dashboard Access Setup
			</button>
		</div>
	</div> -->
	<!-- <div class="row" ng-if="dashboardAccessReady && canViewWidget('AGENT_HOME')">
	<div style="padding: 0; width: 100%;">
		<img alt="" src="img/agent-home-1.jpg"
			style="width: 100%; height: 78vh; object-fit: cover; object-position: center 55%; display: block;">
	</div>
</div> -->

<!-- <div class="row" ng-if="dashboardAccessReady && canViewWidget('AGENT_HOME')">
	<div style="padding: 0; width: 100%; text-align: center;">
		<img alt="" src="img/agent-home-2.png" class="agent-home-banner">
	</div>
</div> -->

</div>
<%-- Dashboard shows only the Holiday Calendar. The other widgets are commented out, not deleted. --%>
<%--	<div class="row" ng-if="dashboardAccessReady && canViewWidget('PRICING_QUOTE_NOT_READY')" ng-controller="PricingCtrl">
	
			<div class="col-md-12 col-lg-12 col-sm-12">
			<div class="form-group ">
				<h4 class="control-label font-set chart-sima font-bold">FLS
					Approved - Quote Not Ready - PRICING</h4>
				<div class="form-group chart-sima">
					<div class="wrapper-md">
						<div class="panel panel-default panel-default-list"
							st-table="displayedCollectionBl" st-safe-src="rowCollectionBl">
							<div
								class="panel-heading panel-heading-list padding-right-0 padding-left-0">
								<div class="row  m-n">
									<div
										class="col-md-6 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">
										<ol class="breadcrumb inline-block padding-left-0 ng-hide"
											ng-hide="hideBreadcrumb">
											<li><a>Master</a></li>
											<li><a href="#/home/dashboard">Details</a></li>
										</ol>

									</div>
									<div class="col-md-6 text-right padding-right-0">
										<div class="row">
											<div class="col-md-6 p-r-3">
												<div class="btn btn-sm btn-info">
													<span ng-click="changeFont(3)"
														class="inline-block padding-both-side-2"> <i
														class="fa fa-font"></i>
													</span> <span ng-click="changeFont(1)"
														class="inline-block padding-both-side-2"> <i
														class="fa fa-plus"></i>
													</span> <span ng-click="changeFont(2)"
														class="inline-block padding-both-side-2"> <i
														class="fa fa-minus"></i>
													</span>
												</div>

											</div>
											<div class="col-md-6  p-l-0">
												<input type="text" st-search=""
													class="form-control input-sm p-tb-14 bg-white rounded padder"
													placeholder="Search">
											</div>
										</div>
									</div>
								</div>
							</div>
							<div>
								<a ng-click="colHide(true)" style="float: right;"
									ng-if="showHide"> <span tooltip="Hide Details"
									class="tool-tip-span font-blue">Hide Details</span>
								</a> <a ng-click="colShow(true);hDetail=false;"
									style="float: right;" ng-if="!showHide"> <span
									tooltip="Show Details" class="tool-tip-span font-blue">Show
										Details</span>
								</a>
							</div>
							<div class="panel-body float-left padding-0">
								<div class="table-responsive ">
									<table
										class="table table-striped table-hover dataTable no-footer">
										<thead class="dataTables-Main-Head">
											<tr>
												<th class="width_5 text-center" st-sort="blNO">BL NO</th>
												<th class="width_10 text-center" st-sort="voyage">VOYAGE</th>
												<th class="width_5 text-center" st-sort="pol">POL</th>
												<th class="width_5 text-center" st-sort="pod">POD</th>
												<th class="width_5 text-center" st-sort="fpod">FPOD</th>
												<th class="width_5 text-center" st-sort="sailingDate">SAILING
													DT</th>
												<th class="width_5 text-center" st-sort="teus">TEUS</th>
												<!-- 	<th class="width_10 text-center" st-sort="slotAc">SLOT</th> -->
												<th class="width_5 text-center" st-sort="customerName">CUSTOMER</th>

												<th class="width_5 text-center" st-sort="special">SPECIAL</th>
												<th class="width_5 text-center" st-sort="remarks">QUOTATION</th>
												<th class="width_5 text-center" st-sort="remarks">QUOTATION
													TYPE</th>
												<th class="width_5 text-center" st-sort="delayed">NO OF
													DAYS DELAY</th>
												<th class="width_5 text-center" st-sort="misssur">MISSING
													SUR</th>
												<th class="width_5 text-center" st-sort="quotpayer"
													ng-if="showHide">QUOT PAYER</th>
												<th class="width_5 text-center" st-sort="invoiceto"
													ng-if="showHide">INVOICE TO</th>
												<th class="width_5 text-center" st-sort="validfrom"
													ng-if="showHide">VALID FROM</th>
												<th class="width_5 text-center" st-sort="validtill"
													ng-if="showHide">VALID TILL</th>
												<th class="width_5 text-center" st-sort="remarks"
													ng-if="showHide">REMARKS</th>
												<th class="width_5 text-center" st-sort="shipment"
													ng-if="showHide">FLS SHIPMENT</th>
												<th class="width_5 text-center" st-sort="quotshipment"
													ng-if="showHide">QUOT SHIPMENT</th>
											</tr>
										</thead>
										<tbody class="dataTables-Main-Body">
											<tr ng-repeat="pendingBl in displayedCollectionBl">
												<td class="text-left">{{pendingBl.blNO}}</td>
												<td class="text-left">{{pendingBl.voyage}}</td>
												<td class="text-left">{{pendingBl.pol}}</td>
												<td class="text-left">{{pendingBl.pod}}</td>
												<td class="text-left">{{pendingBl.fpod}}</td>
												<td class="text-left">{{pendingBl.sailingDate}}</td>
												<td class="text-center"><a
													ng-click="showTeus(pendingBl)">{{pendingBl.teus}}</a></td>
												<!-- 	<td class="text-left">{{pendingBl.slotAc}}</td> -->
												<td class="text-left">{{pendingBl.customerName}}</td>

												<td class="text-left">{{pendingBl.special}}</td>
												<td class="text-left">{{pendingBl.quotation}}</td>
												<td class="text-left">{{pendingBl.quotationType}}</td>
												<td class="text-center">{{pendingBl.delayed}}</td>
												<td class="text-left" ng-if="showHide">{{pendingBl.misssur}}</td>
												<td class="text-left" ng-if="showHide">{{pendingBl.quotpayer}}</td>
												<td class="text-left" ng-if="showHide">{{pendingBl.invoiceto}}</td>
												<td class="text-left" ng-if="showHide">{{pendingBl.validfrom}}</td>
												<td class="text-left" ng-if="showHide">{{pendingBl.validtill}}</td>
												<td class="text-left" ng-if="showHide">{{pendingBl.remarks}}</td>
												<td class="text-left" ng-if="showHide">{{pendingBl.shipment}}</td>
												<td class="text-center" ng-if="showHide">{{pendingBl.quotshipment}}</td>
											</tr>
										</tbody>
									</table>
									<footer class="panel-footer panel-footer-list">
										<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
									</footer>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
	
	
	<div>
		<marquee width="100%" direction="left"> <label> {{marqueelist}}</label> </marquee> 
	</div>


<!-- 	<div class="panel-headingNew" id="Sail-list" class="Sail-list panel panel-default" align="right" ng-controller="SailCtrl">
		<h5 ng-if="versionflag" id="myDIV" style="font-weight: bold;">
			Latest Sailing Schedule available version is {{version}}<a class="pull-right padding-right-10"></a>
		</h5>		
	</div> -->
--%>
 <div class="panel-body padding-0" ng-if="dashboardAccessReady && canViewWidget('HOLIDAY_CALENDAR')"> 
 		<div class="col-md-12" style="padding: 0px;display: flex;flex-direction: column; align-items: center;">
								<div class="col-md-12">  
								</div> 
						    <div class="col-md-8" style="padding: 0px">
						    <h3 style="text-align: center; margin-left: 3%;">Holiday Calendar</h3>
						<marquee direction="left" style="background: red; color: white;"> <label>{{holidayMessage}}</label> </marquee>
						    
						    <div class="box-container">
						        <div class="color-box red"></div>
						        <div class="box-name">Holiday for Port and Office</div>
						     
						        <div class="color-box blue"></div>
						        <div class="box-name">Holiday for Port only</div>
						    
						        <div class="color-box green"></div>
						        <div class="box-name">Holiday for Office only</div>
						        
						        <div class="color-box purple"></div>
						        <div class="box-name">Port & Office fully Working</div>
						    
						        <div class="color-box yellow"></div>
						        <div class="box-name">Commercial</div>
						    </div>
						   <div class="calbody">
						 <div class="DrvTruckClass" id='allDrvTruckCalendar'></div>
					 </div>
				 </div>
			 </div> 
  </div>
<%--<div class="col-md-12 col-lg-12 col-sm-12" ng-if="dashboardAccessReady && hasFinancialDashboardAccess()">

<div class="col-md-12" >
		<div   class="col-md-6"    ng-if="canViewWidget('TOP_CUSTOMERS_REVENUE')">
<figure class="highcharts-figurelollipop">
    <div class="barchart_container">
    <div class="dashboard-chart-filter">
        <label>From</label>
        <ng-bs3-datepicker data-ng-model="chartDates.revenue.fromDate" id="revenueFromDate" name="revenueFromDate"></ng-bs3-datepicker>
        <label>To</label>
        <ng-bs3-datepicker data-ng-model="chartDates.revenue.toDate" id="revenueToDate" name="revenueToDate"></ng-bs3-datepicker>
        <button type="button" class="btn btn-default btn-xs" ng-click="clearChartDates('revenue')">Clear</button>
        <span class="dashboard-top-n">
            <label for="revenueTopLimit">Show</label>
            <select id="revenueTopLimit" ng-model="topCustomerLimit.revenue"
                    ng-options="limit as ('Top ' + limit) for limit in topCustomerLimitOptions"
                    ng-change="revenueTopLimitChanged()"></select>
        </span>
    </div>
    <div id="customerRevenue"></div></div>
    </figure>
    </div>
 
 <div   class="col-md-6"    ng-if="canViewWidget('TOP_CUSTOMERS_VOLUME')">
<figure class="highcharts-figurePie">
    <div class="barchart_container">
    <div class="dashboard-chart-filter">
        <label>From</label>
        <ng-bs3-datepicker data-ng-model="chartDates.volume.fromDate" id="volumeFromDate" name="volumeFromDate"></ng-bs3-datepicker>
        <label>To</label>
        <ng-bs3-datepicker data-ng-model="chartDates.volume.toDate" id="volumeToDate" name="volumeToDate"></ng-bs3-datepicker>
        <button type="button" class="btn btn-default btn-xs" ng-click="clearChartDates('volume')">Clear</button>
        <span class="dashboard-top-n">
            <label for="volumeTopLimit">Show</label>
            <select id="volumeTopLimit" ng-model="topCustomerLimit.volume"
                    ng-options="limit as ('Top ' + limit) for limit in topCustomerLimitOptions"
                    ng-change="volumeTopLimitChanged()"></select>
        </span>
    </div>
       <div id="containerVolume"></div></div>
    </figure>
    </div>   
 </div>
 


   <div class="col-md-12" >
    <br>
   	 <div   class="col-md-6"   ng-if="canViewWidget('ACCOUNTS_RECEIVABLE')">
<figure class="highcharts-figurePier">
    <div class="barchart_container"> 
    <div id="receivables"></div></div>
 </figure>
    </div>
    <div   class="col-md-6"  ng-if="canViewWidget('ACCOUNTS_PAYABLE')">
<figure class="highcharts-figurePier">
    <div class="barchart_container">
    <div id="payables"></div></div>
 </figure>
    </div>  
  </div>
  
  <div class="col-md-12" >
<div class="col-md-6"  style="padding-top:13px;"  ng-if="canViewWidget('RECEIVABLES_PAYABLES')">
<figure class="highcharts-figurereceivablePayable">
     <div class="barchart_container"  > 
    <div class="dashboard-chart-filter">
        <label>From</label>
        <ng-bs3-datepicker data-ng-model="chartDates.receivablePayable.fromDate" id="rpFromDate" name="rpFromDate"></ng-bs3-datepicker>
        <label>To</label>
        <ng-bs3-datepicker data-ng-model="chartDates.receivablePayable.toDate" id="rpToDate" name="rpToDate"></ng-bs3-datepicker>
        <button type="button" class="btn btn-default btn-xs" ng-click="clearChartDates('receivablePayable')">Clear</button>
    </div>
    <div id="receivablePayable"></div>
    </div>
    </figure>
 
 </div>
 <div class="col-md-6" style="padding-top:13px;"  ng-if="canViewWidget('BILLING_REMITTANCE')">
 <figure class="highcharts-figure">
     <div class="barchart_container">
    <div class="dashboard-chart-filter">
        <label>From</label>
        <ng-bs3-datepicker data-ng-model="chartDates.billing.fromDate" id="billingFromDate" name="billingFromDate"></ng-bs3-datepicker>
        <label>To</label>
        <ng-bs3-datepicker data-ng-model="chartDates.billing.toDate" id="billingToDate" name="billingToDate"></ng-bs3-datepicker>
        <button type="button" class="btn btn-default btn-xs" ng-click="clearChartDates('billing')">Clear</button>
    </div>
     <div  id="weeklyBilling"></div>
     </div>
 </figure> 
 </div>
 </div>
 
 <div class="col-md-12" >
 	
 <div  class="col-md-6" style="padding-top:13px;"  ng-if="canViewWidget('REVENUE_EXPENSES')">
<figure class="highcharts-figurecashFlow">
     <div class="barchart_container" "> 
    <div class="dashboard-chart-filter">
        <label>From</label>
        <ng-bs3-datepicker data-ng-model="chartDates.revenueExpense.fromDate" id="revExpFromDate" name="revExpFromDate"></ng-bs3-datepicker>
        <label>To</label>
        <ng-bs3-datepicker data-ng-model="chartDates.revenueExpense.toDate" id="revExpToDate" name="revExpToDate"></ng-bs3-datepicker>
        <button type="button" class="btn btn-default btn-xs" ng-click="clearChartDates('revenueExpense')">Clear</button>
    </div>
    <div id="revExpense"></div>
    </div>
    </figure>
    </div> 
    
      	 <div  class="col-md-6" style="padding-top:13px;"  ng-if="canViewWidget('NEW_CUSTOMERS')">
<figure class="highcharts-figureb">
     <div class="barchart_container" "> 
    <div class="dashboard-chart-filter">
        <label>From</label>
        <ng-bs3-datepicker data-ng-model="chartDates.newCustomers.fromDate" id="newCustFromDate" name="newCustFromDate"></ng-bs3-datepicker>
        <label>To</label>
        <ng-bs3-datepicker data-ng-model="chartDates.newCustomers.toDate" id="newCustToDate" name="newCustToDate"></ng-bs3-datepicker>
        <button type="button" class="btn btn-default btn-xs" ng-click="clearChartDates('newCustomers')">Clear</button>
    </div>
    <div id="containerbub"></div>
    </div>
    </figure>
    </div>  
</div>
	 <div class="col-md-12">
		
		 <div  class="col-md-6" style="padding-top:13px;"  ng-if="canViewWidget('BANK_BALANCE')">
		 <div class="col-md-2">
		  <selectivity list="banklist" placeholder=" Bank "   class="select" property="dashBoardBean.banklist"
			   name="banklist" 
             friendly-name="Banklist"></selectivity></div>
<figure class="highcharts-figurePieb"  >
     <div class="barchart_container">
    <div class="dashboard-chart-filter">
        <label>As on</label>
        <ng-bs3-datepicker data-ng-model="bankBalanceDate.asOn" id="bankBalanceAsOn" name="bankBalanceAsOn"></ng-bs3-datepicker>
    </div>
     <div  id="bankBalance">

     </div>
 </div>
 </figure> 
    </div> 
		--%>
<%--
Weekly Billing panel commented out 17-Sep-2026 — the figures come from the other system (weekly_billing_data_new: LOCAL / INDIA / PERMA AND MERLION / SINGAPORE / FREESEAS / UNICON / IWS-SSF-IWCS), so it has no meaning on the Marsa dashboard. Controller weeklybillingCtrl and endpoint app/dashboard/getWeeklyBillingData are left in place to make this reversible.
<div class="col-md-6" ng-if="canViewWidget('WEEKLY_BILLING')" ng-controller="weeklybillingCtrl">
				<div class="form-group">
					
<h4 class="font-set chart-sima font-bold"
						style="text-align: center;">Weekly Billing</h4>
					<div class="col-sm-4 col-md-4 col-lg-4 padding-both-side-2">
						<div class="form-group">
							<label class="col-md-4"> Year </label>
							<div class="col-md-8">
								<selectivity list="yearList" property="weeklybill.yearId"></selectivity>
							</div>
						</div>
					</div>
					<div class="col-sm-4 col-md-4 col-lg-4">
						<div class="form-group">
							<label class="col-md-6"> From Week </label>
							<div class="col-md-6">
								<selectivity list="weekList" property="weeklybill.fromweek"></selectivity>
							</div>
						</div>
					</div>
					
					<div class="col-sm-4 col-md-4 col-lg-4 ">
						<div class="form-group">
							<label class="col-md-6"> To Week </label>
							<div class="col-md-6">
								<selectivity list="weekList" property="weeklybill.toweek"></selectivity>
							</div>
							<button class="btn btn-success filter-align" type="submit"
								ng-click="onFilter(weeklybill);" style="margin-left: 200px;margin-top: -30px;">
								<i class="fa fa-filter"></i>
							</button>
						</div>
					</div>
					
					<div class="row book-widget-row">
							<div class="col-sm-12 col-md-12 col-lg-12">
								<div id="container"></div>
							</div>
						</div> 	
				</div>
				</div>
--%><%--
			</div>
	
	</div>
	</div>

   <div class="col-md-12 col-lg-12 col-sm-12" ng-if="dashboardAccessReady && (canViewWidget('ADHOC_PIE_CHARTS') || canViewWidget('SCHEDULER_LOG'))"
		ng-controller="piechartCtrl">
		<div class="col-md-6 col-lg-6 col-sm-6"
			style="border: thin solid #42a5f5; height: 400px;" ng-if="canViewWidget('ADHOC_PIE_CHARTS')">
			<div class="form-group" style="padding-top: 3%;">
				<!-- <h4 class="font-set chart-sima font-bold">Pie Chart 1</h4> -->
				<div class="col-sm-3 col-md-3 col-lg-3 padding-both-side-2">
					<div class="form-group">
						<label class="col-md-2 control-label"> Type </label>
						<div class="col-md-8">
							<selectivity list="typeList" property="piechart.typeId"></selectivity>
						</div>
					</div>
				</div>
				<div class="col-sm-4 col-md-4 col-lg-4 padding-both-side-2"
					ng-if="pieDate">
					<div class="form-group">
						<label class="control-label col-md-4">Date</label>
						<div class="col-md-8">
							<ng-bs3-datepicker data-ng-model="piechart.Date" id="invoiceDate"
								name="Date" />
						</div>
					</div>
				</div>
				<div class="col-sm-3 col-md-3 col-lg-3 padding-both-side-2"
					ng-if="pieYear">
					<div class="form-group">
						<label class="col-md-2 control-label"> Year </label>
						<div class="col-md-8">
							<selectivity list="yearList" name="yearName"
								ng-model="piechart.yearName" property="piechart.yearName"></selectivity>
						</div>
					</div>
				</div>
				<div class="col-sm-3 col-md-3 col-lg-3 padding-both-side-2"
					ng-if="pieWeek">
					<div class="form-group">
						<label class="col-md-3 control-label"> Week </label>
						<div class="col-md-8">
							<selectivity list="weekList" property="piechart.weekName"
								name="weekName" ng-model="piechart.weekName"></selectivity>
						</div>
					</div>
				</div>
				<div class="col-sm-3 col-md-3 col-lg-3 padding-both-side-2"
					ng-if="pieMonth">
					<div class="form-group">
						<label class="col-md-3 control-label"> Month </label>
						<div class="col-md-8">
							<selectivity list="monthList" property="piechart.monthName"
								name="monthName" ng-model="piechart.monthName"></selectivity>
						</div>
					</div>
				</div>
				<div class="col-sm-3 col-md-3 col-lg-3 padding-both-side-2"
					ng-if="pieMonth || pieWeek|| pieYear || pieDate">
					<fieldset>

						<button class="btn btn-success" type="button" tooltip="Assign"
							ng-click="viewChart(piechart)">Show</button>

					</fieldset>
				</div>
				<div id="piechart1" ng-if="show1"
					style="min-width: 310px; height: 300px; max-width: 600px; margin: 0 auto">
				</div>
			</div>

		</div>
		<div class="col-md-6 col-lg-6 col-sm-6"
			style="border: thin solid #42a5f5; height: 400px;" ng-if="canViewWidget('ADHOC_PIE_CHARTS')">
			<div class="form-group" style="padding-top: 3%;">

				<div class="col-sm-3 col-md-3 col-lg-3 padding-both-side-2">
					<div class="form-group">
						<label class="col-md-2 control-label"> Type </label>
						<div class="col-md-8">
							<selectivity list="typeList" property="piechart.typeamId"></selectivity>
						</div>
					</div>
				</div>
				<div class="col-sm-4 col-md-4 col-lg-4 padding-both-side-2"
					ng-if="pieamDate">
					<div class="form-group">
						<label class="control-label col-md-4">Date</label>
						<div class="col-md-8">
							<ng-bs3-datepicker data-ng-model="piechart.Dateam"
								id="invoiceDate" name="Dateam" />
						</div>
					</div>
				</div>
				<div class="col-sm-3 col-md-3 col-lg-3 padding-both-side-2"
					ng-if="pieamYear">
					<div class="form-group">
						<label class="col-md-2 control-label"> Year </label>
						<div class="col-md-8">
							<selectivity list="yearList" name="yearamName"
								ng-model="piechart.yearamName" property="piechart.yearamName"></selectivity>
						</div>
					</div>
				</div>
				<div class="col-sm-3 col-md-3 col-lg-3 padding-both-side-2"
					ng-if="pieamWeek">
					<div class="form-group">
						<label class="col-md-3 control-label"> Week </label>
						<div class="col-md-8">
							<selectivity list="weekList" property="piechart.weekamName"
								name="weekamName" ng-model="piechart.weekamName"></selectivity>
						</div>
					</div>
				</div>
				<div class="col-sm-3 col-md-3 col-lg-3 padding-both-side-2"
					ng-if="pieamMonth">
					<div class="form-group">
						<label class="col-md-3 control-label"> Month </label>
						<div class="col-md-8">
							<selectivity list="monthList" property="piechart.monthamName"
								name="monthamName" ng-model="piechart.monthamName"></selectivity>
						</div>
					</div>
				</div>
				<div class="col-sm-3 col-md-3 col-lg-3 padding-both-side-2"
					ng-if="pieamMonth || pieamWeek|| pieamYear || pieamDate">
					<fieldset>

						<button class="btn btn-success" type="button" tooltip="Assign"
							ng-click="viewamChart(piechart)">Show</button>

					</fieldset>
				</div>
				<div id="piechart2" ng-if="show2"
					style="min-width: 310px; height: 300px; max-width: 600px; margin: 0 auto">
				</div>
			</div>
		</div>
		<div class="col-md-12 col-lg-12 col-sm-12">
		<div ng-if="canViewWidget('SCHEDULER_LOG')">
			<h4 class="font-set chart-sima font-bold">Scheduler Log Details</h4>
			<div class="wrapper-md">
				<div class="panel panel-default panel-default-list"
					st-table="displayedCollectionPendingList1"
					st-safe-src="rowestimatependingloginList">
<!-- 					<div class="panel-body float-left padding-0"> -->
						<div class="table-responsive ">
							<table
								class="table table-striped table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head" style="background-color:red;">
									<tr>
										<th class="width_10 text-center">S.No</th>
										<th class="width_30 text-center">Subject</th>
										<th class="width_10 text-center">IP Address</th>
										<th class="width_10 text-center">Scheduled Time</th>
										<th class="width_10 text-center">Executed time</th>
										<th class="width_10 text-center">Status</th>
										<th class="width_10 text-center">Mode</th>
										<!-- <th class="width_30 text-center">Voyage Status</th> -->

									</tr>
								</thead>
								<tbody class="dataTables-Main-Body">
									<tr ng-repeat="getloginScheduler in displayedCollectionPendingList1">
										<td class="width_10 text-center">{{$index+1}}</td>
										<td class="width_15 ">{{getloginScheduler.subject}}</td>
										<td class="width_15 text-center">{{getloginScheduler.ip_address}}</td>
										<td class="width_15 text-center">{{getloginScheduler.scheduletime}}</td>
										<td class="width_10 text-center">{{getloginScheduler.acheive}}</td>
										<td class="width_20 text-center">{{getloginScheduler.status}}</td>
										<td class="width_30 text-center">{{getloginScheduler.mode}}</td>
										<!-- <td class="width_30 text-center">{{estimate.voyagestatus}}</td> -->

									</tr>


								</tbody>
							</table>
						</div>
						<footer class="panel-footer panel-footer-list">
							<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						</footer>
<!-- 					</div> -->
				</div>
			</div>
		</div>
	</div>
	</div>

	<div class="row" ng-if="dashboardAccessReady && hasCustomerServiceDashboardAccess()" ng-controller="CsrCtrl">


		<div class="col-md-12 col-lg-12 col-sm-12" ng-if="canViewWidget('CSR_BILLING_PENDING') && !(canViewWidget('FINANCE_OVERVIEW') && canViewWidget('FINANCE_REVERSALS') && canViewWidget('FINANCE_BILLING_PENDING'))">
			<div class="form-group ">
				<h4 class="control-label font-set chart-sima font-bold">Pending
					To Be Invoiced - BILLING</h4>
				<div class="form-group chart-sima">
					<div class="wrapper-md">
						<div class="panel panel-default panel-default-list"
							st-table="displayedCollectionBl" st-safe-src="rowCollectionBl">
							<div
								class="panel-heading panel-heading-list padding-right-0 padding-left-0">
								<div class="row  m-n">
									<div
										class="col-md-6 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">

										<!-- <p>
   <button type="button" class="btn btn-success" data-ng-hide="started" data-ng-click="start()">Start Demo</button>
   <button type="button" class="btn btn-danger" data-ng-show="started" data-ng-click="stop()">Stop Demo</button>
  </p> -->
									</div>
									<div class="col-md-6 text-right padding-right-0">
										<div class="row">
											<div class="col-md-6 p-r-3">
												<div class="btn btn-sm btn-info">
													<span ng-click="changeFont(3)"
														class="inline-block padding-both-side-2"> <i
														class="fa fa-font"></i>
													</span> <span ng-click="changeFont(1)"
														class="inline-block padding-both-side-2"> <i
														class="fa fa-plus"></i>
													</span> <span ng-click="changeFont(2)"
														class="inline-block padding-both-side-2"> <i
														class="fa fa-minus"></i>
													</span>
												</div>

											</div>

											<div class="col-md-6  p-l-0">
												<input type="text" st-search=""
													class="form-control input-sm p-tb-14 bg-white rounded padder"
													placeholder="Search">
											</div>
										</div>
									</div>
								</div>
							</div>
							<div>
								<a ng-click="colHide(true)" style="float: right;"
									ng-if="showHide"> <span tooltip="Hide Details"
									class="tool-tip-span font-blue">Hide Details</span>
								</a> <a ng-click="colShow(true);hDetail=false;"
									style="float: right;" ng-if="!showHide"> <span
									tooltip="Show Details" class="tool-tip-span font-blue">Show
										Details</span>
								</a>
							</div>
							<div class="panel-body float-left padding-0">
								<div class="table-responsive ">
									<table
										class="table table-striped table-hover dataTable no-footer">
										<thead class="dataTables-Main-Head">
											<tr>
												<th class="width_5 text-center" st-sort="blNO">BL NO</th>
												<th class="width_5 text-center" st-sort="voyage">VOYAGE</th>
												<th class="width_5 text-center" st-sort="pol">POL</th>
												<th class="width_5 text-center" st-sort="pod">POD</th>
												<th class="width_5 text-center" st-sort="fpod">FPOD</th>
												<th class="width_5 text-center" st-sort="sailingDate">SAILING
													DT</th>
												<th class="width_5 text-center" st-sort="teus">TEUS</th>
												<!-- 	<th class="width_10 text-center" st-sort="slotAc">SLOT</th> -->
												<th class="width_5 text-center" st-sort="customerName">CUSTOMER</th>

												<th class="width_5 text-center" st-sort="special">SPECIAL</th>
												<th class="width_5 text-center" st-sort="remarks">QUOTATION</th>
												<th class="width_5 text-center" st-sort="remarks">QUOTATION
													TYPE</th>
												<th class="width_5 text-center" st-sort="delayed">NO OF
													DAYS DELAY</th>
												<th class="width_5 text-center" st-sort="quotpayer"
													ng-if="showHide">QUOT PAYER</th>
												<th class="width_5 text-center" st-sort="invoiceto"
													ng-if="showHide">INVOICE TO</th>
												<th class="width_5 text-center" st-sort="validfrom"
													ng-if="showHide">VALID FROM</th>
												<th class="width_5 text-center" st-sort="validtill"
													ng-if="showHide">VALID TILL</th>
												<th class="width_5 text-center" st-sort="remarks"
													ng-if="showHide">REMARKS</th>
												<th class="width_5 text-center" st-sort="shipment"
													ng-if="showHide">FLS SHIPMENT</th>
												<th class="width_5 text-center" st-sort="quotshipment"
													ng-if="showHide">QUOT SHIPMENT</th>
											</tr>
										</thead>
										<tbody class="dataTables-Main-Body">
											<tr ng-repeat="pendingBl in displayedCollectionBl">
												<td class="text-left">{{pendingBl.blNO}}</td>
												<td class="text-left">{{pendingBl.voyage}}</td>
												<td class="text-left">{{pendingBl.pol}}</td>
												<td class="text-left">{{pendingBl.pod}}</td>
												<td class="text-left">{{pendingBl.fpod}}</td>
												<td class="text-left">{{pendingBl.sailingDate}}</td>
												<td class="text-center"><a
													ng-click="showTeus(pendingBl)">{{pendingBl.teus}}</a></td>
												<!-- 	<td class="text-left">{{pendingBl.slotAc}}</td> -->
												<td class="text-left">{{pendingBl.customerName}}</td>

												<td class="text-left">{{pendingBl.special}}</td>
												<td class="text-left">{{pendingBl.quotation}}</td>
												<td class="text-left">{{pendingBl.quotationType}}</td>
												<td class="text-center">{{pendingBl.delayed}}</td>
												<td class="text-left" ng-if="showHide">{{pendingBl.quotpayer}}</td>
												<td class="text-left" ng-if="showHide">{{pendingBl.invoiceto}}</td>
												<td class="text-left" ng-if="showHide">{{pendingBl.validfrom}}</td>
												<td class="text-left" ng-if="showHide">{{pendingBl.validtill}}</td>
												<td class="text-left" ng-if="showHide">{{pendingBl.remarks}}</td>
												<td class="text-left" ng-if="showHide">{{pendingBl.shipment}}</td>
												<td class="text-center" ng-if="showHide">{{pendingBl.quotshipment}}</td>
											</tr>
										</tbody>
									</table>
									<footer class="panel-footer panel-footer-list">
										<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
									</footer>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
		
		<div class="row" ng-if="canViewWidget('CSR_PRICING_QUOTE_NOT_READY') && !canViewWidget('PRICING_QUOTE_NOT_READY')"
			ng-controller="PricingAdminCtrl">

			<div class="col-md-12 col-lg-12 col-sm-12">
				<div class="form-group ">
					<h4 class="control-label font-set chart-sima font-bold">FLS
						Approved - Quote Not Ready - PRICING</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list"
								st-table="displayedCollectionBl" st-safe-src="rowCollectionBl">
								<div
									class="panel-heading panel-heading-list padding-right-0 padding-left-0">
									<div class="row  m-n">
										<div
											class="col-md-6 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">
											<ol class="breadcrumb inline-block padding-left-0 ng-hide"
												ng-hide="hideBreadcrumb">
												<li><a>Master</a></li>
												<li><a href="#/home/dashboard">Details</a></li>
											</ol>

										</div>
										<div class="col-md-6 text-right padding-right-0">
											<div class="row">
												<div class="col-md-6 p-r-3">
													<div class="btn btn-sm btn-info">
														<span ng-click="changeFont(3)"
															class="inline-block padding-both-side-2"> <i
															class="fa fa-font"></i>
														</span> <span ng-click="changeFont(1)"
															class="inline-block padding-both-side-2"> <i
															class="fa fa-plus"></i>
														</span> <span ng-click="changeFont(2)"
															class="inline-block padding-both-side-2"> <i
															class="fa fa-minus"></i>
														</span>
													</div>

												</div>
												<div class="col-md-6  p-l-0">
													<input type="text" st-search=""
														class="form-control input-sm p-tb-14 bg-white rounded padder"
														placeholder="Search">
												</div>
											</div>
										</div>
									</div>
								</div>
								<div>
									<a ng-click="colHide(true)" style="float: right;"
										ng-if="showHide"> <span tooltip="Hide Details"
										class="tool-tip-span font-blue">Hide Details</span>
									</a> <a ng-click="colShow(true);hDetail=false;"
										style="float: right;" ng-if="!showHide"> <span
										tooltip="Show Details" class="tool-tip-span font-blue">Show
											Details</span>
									</a>
								</div>
								<div class="panel-body float-left padding-0">
									<div class="table-responsive ">
										<table
											class="table table-striped table-hover dataTable no-footer">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_5 text-center" st-sort="blNO">BL NO</th>
													<th class="width_10 text-center" st-sort="voyage">VOYAGE</th>
													<th class="width_5 text-center" st-sort="pol">POL</th>
													<th class="width_5 text-center" st-sort="pod">POD</th>
													<th class="width_5 text-center" st-sort="fpod">FPOD</th>
													<th class="width_5 text-center" st-sort="sailingDate">SAILING
														DT</th>
													<th class="width_5 text-center" st-sort="teus">TEUS</th>
													<!-- 	<th class="width_10 text-center" st-sort="slotAc">SLOT</th> -->
													<th class="width_5 text-center" st-sort="customerName">CUSTOMER</th>

													<th class="width_5 text-center" st-sort="special">SPECIAL</th>
													<th class="width_5 text-center" st-sort="remarks">QUOTATION</th>
													<th class="width_5 text-center" st-sort="remarks">QUOTATION
														TYPE</th>
													<th class="width_5 text-center" st-sort="delayed">NO
														OF DAYS DELAY</th>
													<th class="width_5 text-center" st-sort="misssur"
														ng-if="showHide">MISSING SUR</th>
													<th class="width_5 text-center" st-sort="quotpayer"
														ng-if="showHide">QUOT PAYER</th>
													<th class="width_5 text-center" st-sort="invoiceto"
														ng-if="showHide">INVOICE TO</th>
													<th class="width_5 text-center" st-sort="validfrom"
														ng-if="showHide">VALID FROM</th>
													<th class="width_5 text-center" st-sort="validtill"
														ng-if="showHide">VALID TILL</th>
													<th class="width_5 text-center" st-sort="remarks"
														ng-if="showHide">REMARKS</th>
													<th class="width_5 text-center" st-sort="shipment"
														ng-if="showHide">FLS SHIPMENT</th>
													<th class="width_5 text-center" st-sort="quotshipment"
														ng-if="showHide">QUOT SHIPMENT</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr ng-repeat="pendingBl in displayedCollectionBl">
													<td class="text-left">{{pendingBl.blNO}}</td>
													<td class="text-left">{{pendingBl.voyage}}</td>
													<td class="text-left">{{pendingBl.pol}}</td>
													<td class="text-left">{{pendingBl.pod}}</td>
													<td class="text-left">{{pendingBl.fpod}}</td>
													<td class="text-left">{{pendingBl.sailingDate}}</td>
													<td class="text-center"><a
														ng-click="showTeus(pendingBl)">{{pendingBl.teus}}</a></td>
													<!-- 	<td class="text-left">{{pendingBl.slotAc}}</td> -->
													<td class="text-left">{{pendingBl.customerName}}</td>

													<td class="text-left">{{pendingBl.special}}</td>
													<td class="text-left">{{pendingBl.quotation}}</td>
													<td class="text-left">{{pendingBl.quotationType}}</td>
													<td class="text-center">{{pendingBl.delayed}}</td>
													<td class="text-left" ng-if="showHide">{{pendingBl.misssur}}</td>
													<td class="text-left" ng-if="showHide">{{pendingBl.quotpayer}}</td>
													<td class="text-left" ng-if="showHide">{{pendingBl.invoiceto}}</td>
													<td class="text-left" ng-if="showHide">{{pendingBl.validfrom}}</td>
													<td class="text-left" ng-if="showHide">{{pendingBl.validtill}}</td>
													<td class="text-left" ng-if="showHide">{{pendingBl.remarks}}</td>
													<td class="text-left" ng-if="showHide">{{pendingBl.shipment}}</td>
													<td class="text-center" ng-if="showHide">{{pendingBl.quotshipment}}</td>
												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
		
		
		<div class="col-md-12 col-lg-12 col-sm-12" ng-if="dashboardAccessReady && canViewWidget('TS_PENDING_ALLOCATION')">
			<div class="col-md-12 col-lg-12 col-sm-12">

				<div class="form-group ">
					<h4 class="font-set chart-sima font-bold">T/S Pending
						Allocation</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<form class="form-horizontal" name="cyfoform">

								<div class="row book-widget-row">

									<div class="col-sm-12 col-md-4 col-lg-4">
										<fieldset>
											<div class="form-group">
												<label class="col-md-5 control-label">POT</label>
												<div class="col-md-7">
													<select ng-model="pendingpol" multiple="multiple"
														id="pendingpol_id" name="pendingpol_id"
														ng-options="option for option in multiselectList">
													</select>

												</div>
											</div>
										</fieldset>
									</div>

									<div class="col-sm-12 col-md-4 col-lg-4">
										<fieldset>
											<div class="form-group">
												<label class="col-md-5 control-label">POD</label>
												<div class="col-md-7">

													<select ng-model="pendingpod" multiple="multiple"
														id="pendingpod_id" name="pendingpod_id"
														ng-options="option for option in multiselectList">
													</select>

												</div>
											</div>
										</fieldset>
									</div>

									<div class="col-sm-12 col-md-3 col-lg-3 text-right">
										<fieldset>
											<button ng-if="canViewWidget('CSR_TS_PENDING_EXPORT')" class="btn btn-success" type="button"
												tooltip="Export"
												ng-click="pendingPortExport('pendingpol','pendingpod')">Export<a
												id="tsPendingExport" stype="display:none"
												href="filePath/Ts_pending.xls"
												download="Ts_pending.xls"></a></button>
											<button class="btn btn-success" type="button"
												tooltip="Assign"
												ng-click="pendingPort('pendingpol','pendingpod')">Show</button>

										</fieldset>
									</div>
								</div>
							</form>
							<div class="panel panel-default panel-default-list"
								st-table="displayedPendingPost" st-safe-src="pendingPortList">
								<div class="panel-body float-left padding-0">
									<div class="table-responsive ">
										<table
											class="table table-striped table-hover dataTable no-footer">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_2"></th>
													<th class="width_10 text-center" st-sort="exvoyage">EX
														Voyage</th>
													<!-- <th class="width_10 text-center">Customer</th> -->
													<th class="width_10 text-center" st-sort="eta">ETA</th>
													<th class="width_10 text-center" st-sort="etd">ETD</th>
													<th class="width_8 text-center" st-sort="pol">POT</th>
													<th class="width_8 text-center" st-sort="pod">POD</th>
													<th class="width_8 text-center" st-sort="fpod">FPOD</th>
													<th class="width_8 text-center" st-sort="weight">Weight</th>
													<th class="width_8 text-center" st-sort="totalTeus">Tot. Teus</th>
													<th class="width_10 text-center">Action</th>


												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr ng-repeat="voyageDetail in displayedPendingPost">
													<td></td>
													<td ng-if="voyageDetail.colorFlag==1" class="align-text " style="background-color: #E3969B !important;"><a href>{{voyageDetail.exvoyage}}</a></td>
													<td ng-if="voyageDetail.colorFlag!=1" class="align-text "><a href>{{voyageDetail.exvoyage}}</a></td>
													
													<td ng-if="voyageDetail.colorFlag==1" class="align-text" style="background-color: #E3969B !important;"><a href>{{voyageDetail.eta}}</a></td>
													<td ng-if="voyageDetail.colorFlag!=1" class="align-text"><a href>{{voyageDetail.eta}}</a></td>
													
													<td ng-if="voyageDetail.colorFlag==1" class="align-text" style="background-color: #E3969B !important;"><a href>{{voyageDetail.etd}}</a></td>
													<td ng-if="voyageDetail.colorFlag!=1" class="align-text"><a href>{{voyageDetail.etd}}</a></td>
													
													<td ng-if="voyageDetail.colorFlag==1" class="align-text" style="background-color: #E3969B !important;"><a href>{{voyageDetail.pol}}</a></td>
													<td ng-if="voyageDetail.colorFlag!=1" class="align-text"><a href>{{voyageDetail.pol}}</a></td>
													
													<td ng-if="voyageDetail.colorFlag==1" class="align-text" style="background-color: #E3969B !important;"><a href>{{voyageDetail.pod}}</a></td>
													<td ng-if="voyageDetail.colorFlag!=1" class="align-text"><a href>{{voyageDetail.pod}}</a></td>
													
													<td ng-if="voyageDetail.colorFlag==1" class="align-text" style="background-color: #E3969B !important;"><a href>{{voyageDetail.fpod}}</a></td>
													<td ng-if="voyageDetail.colorFlag!=1" class="align-text"><a href>{{voyageDetail.fpod}}</a></td>
													
													<td ng-if="voyageDetail.colorFlag==1" class="align-text" style="background-color: #E3969B !important;"><a href>{{voyageDetail.weight}}</a></td>
													<td ng-if="voyageDetail.colorFlag!=1" class="align-text"><a href>{{voyageDetail.weight}}</a></td>
													
													<td ng-if="voyageDetail.colorFlag==1" class="align-text" style="background-color: #E3969B !important;"><a href>{{voyageDetail.totalTeus}}</a></td>
													<td ng-if="voyageDetail.colorFlag!=1" class="align-text"><a href>{{voyageDetail.totalTeus}}</a></td>
													
													<td ng-if="voyageDetail.colorFlag==1" class="align-text" style="background-color: #E3969B !important;"><a
														href="#/operations/loading/transLoadingSearch/reqview/{{voyageDetail.pol}}/{{voyageDetail.pod}}//{{voyageDetail.exvoyage}}"><button
																class="btn btn-success" type="button"
																ng-hide="voyageDetail.holdbut || !canViewWidget('CSR_PENDING_ASSIGN')">
																<i class="icon-circle-arrow-right"></i> Assign
															</button></a>
														<button class="btn btn-danger" type="button"
															ng-click="holdbutton(voyageDetail)"
															ng-hide="voyageDetail.holdbut"
															ng-if="canViewWidget('CSR_TS_PENDING_HOLD')">
															<i class="fa fa-hold"></i> Hold
														</button>
														<button class="btn btn-danger" type="button"
															ng-click="retrivebutton(voyageDetail)"
															ng-show="voyageDetail.holdbut && canViewWidget('CSR_TS_PENDING_HOLD')">
															<i class="fa fa-hold"></i> Release
														</button></td>
														
														<td ng-if="voyageDetail.colorFlag!=1" class="align-text"><a
														href="#/operations/loading/transLoadingSearch/reqview/{{voyageDetail.pol}}/{{voyageDetail.pod}}//{{voyageDetail.exvoyage}}"><button
																class="btn btn-success" type="button"
																ng-hide="voyageDetail.holdbut || !canViewWidget('CSR_PENDING_ASSIGN')">
																<i class="icon-circle-arrow-right"></i> Assign
															</button></a>
														<button class="btn btn-danger" type="button"
															ng-click="holdbutton(voyageDetail)"
															ng-hide="voyageDetail.holdbut"
															ng-if="canViewWidget('CSR_TS_PENDING_HOLD')">
															<i class="fa fa-hold"></i> Hold
														</button>
														<button class="btn btn-danger" type="button"
															ng-click="retrivebutton(voyageDetail)"
															ng-show="voyageDetail.holdbut && canViewWidget('CSR_TS_PENDING_HOLD')">
															<i class="fa fa-hold"></i> Release
														</button></td>
												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>


						</div>
					</div>
				</div>
			</div>

		</div>
		
		<div class="col-md-12 col-lg-12 col-sm-12"
			ng-if="canViewWidget('CSR_BOOKING_TDR_NOT_APPROVED')">
			<div class="col-md-12 col-lg-12 col-sm-12">

				<div class="form-group ">
					<h4 class="font-set chart-sima font-bold">Booking Created But TDR Not Approved</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<form class="form-horizontal" name="bdform">

<!-- 								<div class="row book-widget-row"> -->

<!-- 									<div class="col-sm-12 col-md-4 col-lg-4"> -->
<!-- 										<fieldset> -->
<!-- 											<div class="form-group"> -->
<!-- 												<label class="col-md-5 control-label">POT</label> -->
<!-- 												<div class="col-md-7"> -->
<!-- 													<select ng-model="pendingpol" multiple="multiple" -->
<!-- 														id="pendingpol_id" name="pendingpol_id" -->
<!-- 														ng-options="option for option in multiselectList"> -->
<!-- 													</select> -->

<!-- 												</div> -->
<!-- 											</div> -->
<!-- 										</fieldset> -->
<!-- 									</div> -->

<!-- 									<div class="col-sm-12 col-md-4 col-lg-4"> -->
<!-- 										<fieldset> -->
<!-- 											<div class="form-group"> -->
<!-- 												<label class="col-md-5 control-label">FPOD</label> -->
<!-- 												<div class="col-md-7"> -->

<!-- 													<select ng-model="pendingpod" multiple="multiple" -->
<!-- 														id="pendingpod_id" name="pendingpod_id" -->
<!-- 														ng-options="option for option in multiselectList"> -->
<!-- 													</select> -->

<!-- 												</div> -->
<!-- 											</div> -->
<!-- 										</fieldset> -->
<!-- 									</div> -->

<!-- 									<div class="col-sm-12 col-md-3 col-lg-3 text-right"> -->
<!-- 										<fieldset> -->

<!-- 											<button class="btn btn-success" type="button" -->
<!-- 												tooltip="Assign" -->
<!-- 												ng-click="pendingPort('pendingpol','pendingpod')">Show</button> -->

<!-- 										</fieldset> -->
<!-- 									</div> -->
<!-- 								</div> -->
							</form>
							<div class="panel panel-default panel-default-list"
								st-table="bkObj" st-safe-src="bookTdrNotApprList">
								<div class="col-md-6 text-right padding-right-0">
										<div class="row">
											 
											<div class="col-md-6  p-l-0">
												<input type="text" st-search=""
													class="form-control input-sm p-tb-14 bg-white rounded padder"
													placeholder="Search">
											</div>
										</div>
									</div>
								<div class="panel-body float-left padding-0" style="width: 100%;">
									<div class="table-responsive ">
										<table
											class="table table-striped table-hover dataTable no-footer">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_10 text-center" st-sort="bookSector">Sector</th>
													<th class="width_10 text-center" st-sort="voyage">Voyage No.</th>
													<th class="width_10 text-center" st-sort="pol">POL</th>
													<th class="width_10 text-center" st-sort="polSequence">POL Seq.</th>
													<th class="width_10 text-center" st-sort="bokStatus">Booking Status</th>
													<th class="width_10 text-center" st-sort="bokCreatedDate">Created Date</th>
													<th class="width_10 text-center" st-sort="bokVoyageStatus">Voyage Status</th>
													<th class="width_10 text-center" st-sort="bokTdrStatus">TDR Status</th>
													<th class="width_10 text-center" st-sort="bokSchEndDate">Schedule End Date</th>
													<th class="width_10 text-center">Action</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr ng-repeat="bkObjj in bkObj">
													<td class="align-text"> {{bkObjj.bookSector}}</td>
													<td class="align-text"> {{bkObjj.voyage}}</td>
													<td class="align-text"> {{bkObjj.pol}}</td>
													<td class="align-text"> {{bkObjj.polSequence}}</td>
													<td class="align-text"> {{bkObjj.bokStatus}}</td>
													<td class="align-text"> {{bkObjj.bokCreatedDate}}</td>
													<td class="align-text"> {{bkObjj.bokVoyageStatus}}</td>
													<td class="align-text"> {{bkObjj.bokTdrStatus}}</td>
													<td class="align-text"> {{bkObjj.bokSchEndDate}}</td>
													<td class="align-text" ><select  ng-model="bkObjj.remarks"
								id="printSelect{{$index}}">
									<option value="shutOut">ShutOut</option>
									<option value="rollOver">RollOver</option>
<!-- 									<option value="closeVoyage">Close Voyage</option> -->
							</select> &nbsp;&nbsp;  <button ng-click="removeBookingCreatedTdrNotAppr(bkObjj)"
																class="btn btn-success" type="button">
																<i class="icon-circle-arrow-right"></i> Close Voyage
															</button></a>
														</td>
												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>


						</div>
					</div>
				</div>
			</div>

		</div>


		<div class="col-md-12 col-lg-12 col-sm-12"
			ng-if="canViewWidget('CSR_PORT_PENDING_ALLOCATION')">
			<div class="col-md-12 col-lg-12 col-sm-12">

				<div class="form-group ">
					<h4 class="font-set chart-sima font-bold">CYFO Pending
						Allocation</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<form class="form-horizontal" name="cyfoform">

								<div class="row book-widget-row">

									<div class="col-sm-12 col-md-4 col-lg-4">
										<fieldset>
											<div class="form-group">
												<label class="col-md-5 control-label">POT</label>
												<div class="col-md-7">
													<select ng-model="cyfopendingpol" multiple="multiple"
														id="cyfopendingpol_id" name="cyfopendingpol_id"
														ng-options="option for option in multiselectList">
													</select>

												</div>
											</div>
										</fieldset>
									</div>

									<div class="col-sm-12 col-md-4 col-lg-4">
										<fieldset>
											<div class="form-group">
												<label class="col-md-5 control-label">FPOD</label>
												<div class="col-md-7">

													<select ng-model="cyfopendingpod" multiple="multiple"
														id="cyfopendingpod_id" name="cyfopendingpod_id"
														ng-options="option for option in multiselectList">
													</select>

												</div>
											</div>
										</fieldset>
									</div>

									<div class="col-sm-12 col-md-3 col-lg-3 text-right">
										<fieldset>

											<button class="btn btn-success" type="button"
												tooltip="Assign"
												ng-click="pendingCyfoPort('cyfopendingpol','cyfopendingpod')">Show</button>

										</fieldset>
									</div>
								</div>
							</form>
							<div class="panel panel-default panel-default-list"
								st-table="displayedcyfoPendingPort"
								st-safe-src="pendingCyfoPortList">
								<div class="panel-body float-left padding-0">
									<div class="table-responsive ">
										<table
											class="table table-striped table-hover dataTable no-footer">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_2"></th>
													<th class="width_10 text-center" st-sort="exvoyage">EX
														Voyage</th>
													<th class="width_10 text-center" st-sort="eta">ETA</th>
													<th class="width_10 text-center" st-sort="etd">ETD</th>
													<th class="width_10 text-center" st-sort="pol">POT</th>
													<th class="width_10 text-center" st-sort="pod">FPOD</th>
													<th class="width_10 text-center" st-sort="weight">Weight</th>
													<th class="width_10 text-center" st-sort="totalTeus">Tot. Teus</th>
													<th class="width_10 text-center">Action</th>


												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">

												<tr ng-repeat="voyageDetail in displayedcyfoPendingPort">
													<td></td>
													<td class="align-text "><a href>{{voyageDetail.exvoyage}}</a></td>

													<td class="align-text"><a href>{{voyageDetail.eta}}</a></td>
													<td class="align-text"><a href>{{voyageDetail.etd}}</a></td>

													<td class="align-text"><a href>{{voyageDetail.pol}}</a></td>
													<td class="align-text"><a href>{{voyageDetail.pod}}</a></td>
													<td class="align-text"><a href>{{voyageDetail.weight}}</a></td>
													<td class="align-text"><a href>{{voyageDetail.totalTeus}}</a></td>
													<td class="align-text"><a
														href="#/operations/loading/transCyfo/{{voyageDetail.pol}}/{{voyageDetail.pod}}/{{voyageDetail.fpod}}/{{voyageDetail.exvoyage}}/cyfo"><button
																class="btn btn-success" type="button"
																ng-hide="voyageDetail.holdbut || !canViewWidget('CSR_PENDING_ASSIGN')">
																<i class="icon-circle-arrow-right"></i> Assign
															</button></a>
														<button class="btn btn-danger" type="button"
															ng-click="holdbutton(voyageDetail)"
															ng-hide="voyageDetail.holdbut"
															ng-if="canViewWidget('CSR_PORT_PENDING_HOLD')">
															<i class="fa fa-hold"></i> Hold
														</button>
														<button class="btn btn-danger" type="button"
															ng-click="retrivebutton(voyageDetail)"
															ng-show="voyageDetail.holdbut && canViewWidget('CSR_PORT_PENDING_HOLD')">
															<i class="fa fa-hold"></i> Release
														</button></td>
												</tr>
											</tbody>

										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>


						</div>
					</div>
				</div>
			</div>
			
			<div class="col-md-12 col-lg-12 col-sm-12">

				<div class="form-group ">
					<h4 class="font-set chart-sima font-bold">CYTK Pending
						Allocation</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<form class="form-horizontal" name="cytkform">

								<div class="row book-widget-row">

									<div class="col-sm-12 col-md-4 col-lg-4">
										<fieldset>
											<div class="form-group">
												<label class="col-md-5 control-label">POT</label>
												<div class="col-md-7">
													<select ng-model="cytkpendingpol" multiple="multiple"
														id="cytkpendingpol_id" name="cytkpendingpol_id"
														ng-options="option for option in multiselectList">
													</select>

												</div>
											</div>
										</fieldset>
									</div>

									<div class="col-sm-12 col-md-4 col-lg-4">
										<fieldset>
											<div class="form-group">
												<label class="col-md-5 control-label">FPOD</label>
												<div class="col-md-7">

													<select ng-model="cytkpendingpod" multiple="multiple"
														id="cytkpendingpod_id" name="cytkpendingpod_id"
														ng-options="option for option in multiselectList">
													</select>

												</div>
											</div>
										</fieldset>
									</div>

									<div class="col-sm-12 col-md-3 col-lg-3 text-right">
										<fieldset>

											<button class="btn btn-success" type="button"
												tooltip="Assign"
												ng-click="pendingCytkPort('cytkpendingpol','cytkpendingpod')">Show</button>

										</fieldset>
									</div>
								</div>
							</form>
							<div class="panel panel-default panel-default-list"
								st-table="displayedcytkPendingPort"
								st-safe-src="pendingCytkPortList">
								<div class="panel-body float-left padding-0">
									<div class="table-responsive ">
										<table
											class="table table-striped table-hover dataTable no-footer">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_2"></th>
													<th class="width_10 text-center" st-sort="exvoyage">EX
														Voyage</th>
													<th class="width_10 text-center" st-sort="eta">ETA</th>
													<th class="width_10 text-center" st-sort="etd">ETD</th>
													<th class="width_10 text-center" st-sort="pol">POT</th>
													<th class="width_10 text-center" st-sort="pod">FPOD</th>
													<th class="width_10 text-center">Action</th>


												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">

												<tr ng-repeat="voyageDetail in displayedcytkPendingPort">
													<td></td>
													<td class="align-text "><a href>{{voyageDetail.exvoyage}}</a></td>

													<td class="align-text"><a href>{{voyageDetail.eta}}</a></td>
													<td class="align-text"><a href>{{voyageDetail.etd}}</a></td>

													<td class="align-text"><a href>{{voyageDetail.pol}}</a></td>
													<td class="align-text"><a href>{{voyageDetail.pod}}</a></td>

													<td class="align-text"><a
														href="#/operations/loading/transCytk/{{voyageDetail.pol}}/{{voyageDetail.pod}}/{{voyageDetail.fpod}}/{{voyageDetail.exvoyage}}/cytk"><button
																class="btn btn-success" type="button"
																ng-hide="voyageDetail.holdbut || !canViewWidget('CSR_PENDING_ASSIGN')">
																<i class="icon-circle-arrow-right"></i> Assign
															</button></a>
														<button class="btn btn-danger" type="button"
															ng-click="holdbutton(voyageDetail)"
															ng-hide="voyageDetail.holdbut"
															ng-if="canViewWidget('CSR_PORT_PENDING_HOLD')">
															<i class="fa fa-hold"></i> Hold
														</button>
														<button class="btn btn-danger" type="button"
															ng-click="retrivebutton(voyageDetail)"
															ng-show="voyageDetail.holdbut && canViewWidget('CSR_PORT_PENDING_HOLD')">
															<i class="fa fa-hold"></i> Release
														</button></td>
												</tr>
											</tbody>

										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>


						</div>
					</div>
				</div>
			</div>
			
			<div class="col-md-12 col-lg-12 col-sm-12">

				<div class="form-group ">
					<h4 class="font-set chart-sima font-bold">CYCY Pending
						Allocation</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<form class="form-horizontal" name="cycyform">

								<div class="row book-widget-row">

									<div class="col-sm-12 col-md-4 col-lg-4">
										<fieldset>
											<div class="form-group">
												<label class="col-md-5 control-label">POT</label>
												<div class="col-md-7">
													<select ng-model="cycypendingpol" multiple="multiple"
														id="cycypendingpol_id" name="cycypendingpol_id"
														ng-options="option for option in multiselectList">
													</select>

												</div>
											</div>
										</fieldset>
									</div>

									<div class="col-sm-12 col-md-4 col-lg-4">
										<fieldset>
											<div class="form-group">
												<label class="col-md-5 control-label">FPOD</label>
												<div class="col-md-7">

													<select ng-model="cycypendingpod" multiple="multiple"
														id="cycypendingpod_id" name="cycypendingpod_id"
														ng-options="option for option in multiselectList">
													</select>

												</div>
											</div>
										</fieldset>
									</div>

									<div class="col-sm-12 col-md-3 col-lg-3 text-right">
										<fieldset>

											<button class="btn btn-success" type="button"
												tooltip="Assign"
												ng-click="pendingCycyPort('cycypendingpol','cycypendingpod')">Show</button>

										</fieldset>
									</div>
								</div>
							</form>
							<div class="panel panel-default panel-default-list"
								st-table="displayedcycyPendingPort"
								st-safe-src="pendingCycyPortList">
								<div class="panel-body float-left padding-0">
									<div class="table-responsive ">
										<table
											class="table table-striped table-hover dataTable no-footer">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_2"></th>
													<th class="width_10 text-center" st-sort="exvoyage">EX
														Voyage</th>
													<th class="width_10 text-center" st-sort="eta">ETA</th>
													<th class="width_10 text-center" st-sort="etd">ETD</th>
													<th class="width_10 text-center" st-sort="pol">POT</th>
													<th class="width_10 text-center" st-sort="pod">FPOD</th>
													<th class="width_10 text-center">Action</th>


												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">

												<tr ng-repeat="voyageDetail in displayedcycyPendingPort">
													<td></td>
													<td class="align-text "><a href>{{voyageDetail.exvoyage}}</a></td>

													<td class="align-text"><a href>{{voyageDetail.eta}}</a></td>
													<td class="align-text"><a href>{{voyageDetail.etd}}</a></td>

													<td class="align-text"><a href>{{voyageDetail.pol}}</a></td>
													<td class="align-text"><a href>{{voyageDetail.pod}}</a></td>

													<td class="align-text"><a
														href="#/operations/loading/transCycy/{{voyageDetail.pol}}/{{voyageDetail.pod}}/{{voyageDetail.fpod}}/{{voyageDetail.exvoyage}}/cycy"><button
																class="btn btn-success" type="button"
																ng-hide="voyageDetail.holdbut || !canViewWidget('CSR_PENDING_ASSIGN')">
																<i class="icon-circle-arrow-right"></i> Assign
															</button></a>
														<button class="btn btn-danger" type="button"
															ng-click="holdbutton(voyageDetail)"
															ng-hide="voyageDetail.holdbut"
															ng-if="canViewWidget('CSR_PORT_PENDING_HOLD')">
															<i class="fa fa-hold"></i> Hold
														</button>
														<button class="btn btn-danger" type="button"
															ng-click="retrivebutton(voyageDetail)"
															ng-show="voyageDetail.holdbut && canViewWidget('CSR_PORT_PENDING_HOLD')">
															<i class="fa fa-hold"></i> Release
														</button></td>
												</tr>
											</tbody>

										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>


						</div>
					</div>
				</div>
			</div>

		</div>

		<div class="col-md-12 col-lg-12 col-sm-12" ng-if="canViewWidget('CSR_BOOKING_ASSIGN_TDR')">
			<div class="col-md-12 col-lg-12 col-sm-12">

				<div class="form-group ">
					<h4 class="font-set chart-sima font-bold">Booking Assign TDR
						Pending</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">

							<div class="panel panel-default panel-default-list"
								st-table="displayedpendingTblapproval"
								st-safe-src="pendingTblapprovalList">
								<div class="panel-body float-left padding-0">
									<div class="table-responsive ">
										<table
											class="table table-striped table-hover dataTable no-footer">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_2"></th>
													<th class="width_10 text-center" st-sort="voyage">Voyage</th>
													<th class="width_10 text-center" st-sort="exvoyage">EX-Voyage</th>
													<th class="width_10 text-center" st-sort="pol">POL</th>
													<th class="width_10 text-center" st-sort="pol">POD</th>
													<th class="width_10 text-center" st-sort="pod">FPOD</th>
													<!-- <th class="width_10 text-center">Weight</th> -->
													<th class="width_10 text-center">Action</th>


												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">

												<tr ng-repeat="voyageDetail in displayedpendingTblapproval">
													<td></td>
													<td class="align-text "><a href>{{voyageDetail.voyageNo}}</a></td>
													<td class="align-text "><a href>{{voyageDetail.exvoyage}}</a></td>

													<td class="align-text"><a href>{{voyageDetail.pol}}</a></td>
													<td class="align-text"><a href>{{voyageDetail.pod}}</a></td>
													<td class="align-text"><a href>{{voyageDetail.fpod}}</a></td>
													<td class="align-text">
														<button class="btn btn-danger" type="button"
															ng-click="holdTdrApproval(voyageDetail)"
															ng-hide="voyageDetail.holdbut"
															ng-if="canViewWidget('CSR_BOOKING_ASSIGN_TDR_HOLD')">
															<i class="fa fa-hold"></i> Hold
														</button>
													</td>
												</tr>
											</tbody>

										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>


						</div>
					</div>
				</div>
			</div>

		</div>

		<div class="col-md-12 col-lg-12 col-sm-12 " ng-if="canViewWidget('CSR_WORK_QUEUE')">
			<div class="col-md-6 col-lg-6 col-sm-6">
				<div class="form-group">
					<h4 class="font-set chart-sima font-bold">Vessels - Allocation
						Vs Capacity</h4>
					<div class="col-sm-4 col-md-4 col-lg-4 padding-both-side-2">
						<div class="form-group">
							<label class="col-md-2 control-label"> Year </label>
							<div class="col-md-10">
								<selectivity list="yearList" property="vesselAlloc.yearId"></selectivity>
							</div>
						</div>
					</div>
					<div class="col-sm-8 col-md-8 col-lg-8 padding-both-side-2">
						<div class="form-group ">
							<label class="col-md-2 control-label"> Vessel </label>
							<div class="col-md-8">
								<selectivity list="vesselList" property="vesselAlloc.vessel"></selectivity>
							</div>
							<button class="btn btn-success filter-align" type="submit"
								ng-click="onFilter(vesselAlloc);">
								<i class="fa fa-filter"></i>
							</button>
						</div>
					</div>
					<div class="chart-with-y"><span class="chart-y-label">% of service capacity</span><canvas id="surveryInProgressBar" height="150"></canvas></div>
				</div>
				<!-- </div> -->

				<div class="form-group">
					<h4 class="font-set chart-sima font-bold">Voyages Without
						Booking</h4>
					<div class="wrapper-md">
						<div class="panel panel-default panel-default-list"
							st-table="displayedCollection" st-safe-src="rowCollection">
							<div class="panel-body float-left padding-0" style="width: 100%;">
								<div class="table-responsive ">
									<table
										class="table table-striped table-hover dataTable no-footer">
										<thead class="dataTables-Main-Head">
											<tr>
												<th class="width_20">Voyage</th>
												<th class="width_20">Start Date</th>
												<th class="width_20">End Date</th>
												<th class="width_20">Service</th>
											</tr>
										</thead>
										<tbody class="dataTables-Main-Body">
											<tr ng-repeat="voyageDetail in displayedCollection">
												<td class="align-text">{{voyageDetail.voyageId}}</td>
												<td class="align-text">{{voyageDetail.schStartDate}}</td>
												<td class="align-text">{{voyageDetail.schEndDate}}</td>
												<td class="align-text">{{voyageDetail.sectorName}}</td>
											</tr>
										</tbody>
									</table>
								</div>
								<footer class="panel-footer panel-footer-list">
									<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
								</footer>
							</div>
						</div>
					</div>
				</div>

			</div>
			<div class="col-md-6 col-lg-6 col-sm-6">
				<div class="form-group ">

					<div class="col-sm-10 col-md-10 col-lg-10">
						<div class="col-md-3"></div>
						<div class="col-md-9">
							<h4 class="font-set chart-sima font-bold">Bookings
								Vs Loadings</h4>
						</div>
						<div class="col-md-3"></div>
					</div>
					<div class="col-sm-10 col-md-10 col-lg-10">
						<div class="col-md-5"></div>
						<div class="col-md-5">
							<selectivity list="yearList" property="bookingLoad.yearId"></selectivity>
						</div>
					</div>
					<div class="chart-with-y"><span class="chart-y-label">Bookings / loadings (count)</span><canvas id="surveryInProgressBar2" height="150"></canvas></div>
				</div>
				<div class="form-group ">
					<h4 class="font-set chart-sima font-bold">Schedules</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list"
								st-table="displayedCollectionSchedule"
								st-safe-src="rowCollectionSchedules">
								<div class="panel-body float-left padding-0"
									style="width: 100%;">
									<div class="table-responsive ">
										<table
											class="table table-striped table-hover dataTable no-footer">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_20">Voyage</th>
													<th class="width_20">Start Date</th>
													<th class="width_20">End Date</th>
													<th class="width_20">Service</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr ng-repeat="voyageDetail in displayedCollectionSchedule">
													<td class="text-left">{{voyageDetail.voyageId}}</td>
													<td class="align-text">{{voyageDetail.schStartDate}}</td>
													<td class="align-text">{{voyageDetail.schEndDate}}</td>
													<td class="text-left">{{voyageDetail.sectorId}}</td>
												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
		<!-- <div class="col-md-12" ng-controller="speedometerCtrl" 
		ng-if="userId=='M001' || userId=='E046' || userId=='E868' || userId=='E403' || userId=='E1134'">
		 
		<h4 class="font-set chart-sima font-bold" style="text-align: center;">TDR On Time Completion</h4>
				<div class="form-group"  style="display: flex;justify-content: center;">
					 
                 <div class="col-md-3 ">
						<div class="form-group">
							<label class="control-label col-md-4">Filter Option</label>
							<div class="col-md-8">
								<selectivity list="optionList" property="weeklybill.option"></selectivity>
							</div>
						</div>
					</div>
					<div ng-if="portflag" class="col-md-3">
						<div class="form-group">
							<label class="control-label col-md-4">Port</label>
							<div class="col-md-8">
								<selectivity list="polList" property="weeklybill.port"
												id="portCode" name="portCode" ng-model="weeklybill.port"></selectivity>
							</div>
						</div>
					</div>
					<div ng-if="sectorflag" class="col-md-3">
						<div class="form-group">
							<label class="control-label col-md-4">Sector</label>
							<div class="col-md-8">
							<selectivity list="serviceList" property="weeklybill.sector"
												id="portCode" name="portCode" ng-model="weeklybill.sector"></selectivity>
 							</div>
						</div>
					</div>
					
					<div ng-if="datetflag" class="col-md-3">
					<div class="form-group">
						<label class="control-label col-md-4">From Date</label>
						<div class="col-md-8">
							<ng-bs3-datepicker data-ng-model="weeklybill.fromDate" id="txtfromDate"
								name="Date" />
						</div>
					</div>
						 
					</div>
					<div ng-if="datetflag" class="col-md-3">
					<div class="form-group">
						<label class="control-label col-md-4">From Date</label>
						<div class="col-md-8">
							<ng-bs3-datepicker data-ng-model="weeklybill.toDate" id="txttoDate"
								name="Date" />
						</div>
					</div> 
					</div>
					
					<div class="col-md-3">
					<button class="btn btn-success filter-align" type="submit"
								ng-click="onFilter(weeklybill);">
								<i class="fa fa-filter"></i>
							</button>
					</div> 
				</div>
				
				
				<div style="margin-left: 30%;margin-top:4%">
				<div class="col-md-8" >
				<div class="row book-widget-row col-md-10" > 
							 
							<div class="barchart_container"> 
								<div id="speedometer"></div>
						</div>
				</div>
				</div>
				
				</div> 
				
 	
	</div> -->
		
		
		<div class="col-md-12 col-lg-12 col-sm-12" ng-if="canViewWidget('CSR_TOP_10_NVO_MLO')">
			<div class="row">
				<h4 class="control-label font-set chart-sima font-bold">TOP 10
					NVO AND MLO</h4>
				<div align="center" class="col-md-15">
					<div class="form-group">
						<label class="control-label"
							style="float: left; width: 47%; text-align: right; padding-top: 4px;">
						</label>
						<div style="float: left; text-align: left; padding-left: 10px;">
							<select class="form-control input-sm" name="year"
								data-ng-model="year"
								ng-options="year.id as year.text for year in yearList"
								data-ng-change="get10List();">
								<option></option>
							</select>
						</div>
					</div>
				</div>
			</div>

			<section widget-grid id="widget-grid" style="padding-top: 15px;">
				<div class="row" align="center">
					<div class="col-md-6">
						<div class="panel panel-default">
							<div class="table-responsive ">
								<table
									class="table table-striped b-t b-light table-hover dataTable no-footer">
									<thead class="dataTables-Main-Head">
										<tr>
											<th class="width_20">S.No</th>
											<th class="width_20">NVO</th>
											<th class="width_20">Teus</th>
											<th class="width_20 text-center">Weight</th>
											<th class="width_20 text-center">Weight/Teus</th>
										</tr>
									</thead>
									<tbody class="dataTables-Main-Body">
										<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
											ng-repeat="nvo in nvoCollection">
											<td class="width_20">{{$index+1}}</td>
											<td class="width_20">{{nvo.nvo}}</td>
											<td class="width_20">{{nvo.value}}</td>
											<td class="width_20 text-center">{{nvo.weight}}</td>
											<td class="width_20 text-center">{{nvo.avg}}</td>
										</tr>
									</tbody>
								</table>
							</div>
						</div>

					</div>
					<div class="col-md-6">
						<div class="panel panel-default">
							<div class="table-responsive ">
								<table
									class="table table-striped b-t b-light table-hover dataTable no-footer">
									<thead class="dataTables-Main-Head">
										<tr>
											<th class="width_20">S.No</th>
											<th class="width_20">MLO</th>
											<th class="width_20">Teus</th>
											<th class="width_20 text-center">Weight</th>
											<th class="width_20 text-center">Weight/Teus</th>
										</tr>
									</thead>
									<tbody class="dataTables-Main-Body">
										<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
											ng-repeat="mlo in mloCollection">
											<td class="width_20">{{$index+1}}</td>
											<td class="width_20">{{mlo.mlo}}</td>
											<td class="width_20">{{mlo.value}}</td>
											<td class="width_20 text-center">{{mlo.weight}}</td>
											<td class="width_20 text-center">{{mlo.avg}}</td>
										</tr>
									</tbody>
								</table>
							</div>
						</div>

					</div>
			</section>
		</div>
		<section widget-grid id="widget-grid" style="padding-top: 15px;">
			<div class="col-md-12 col-lg-12 col-sm-12">
				<div class="col-md-6 col-lg-6 col-sm-6">
					<div class="form-group " ng-if="canViewWidget('CSR_ACTIVITY_REPORT')">
						<h4 class="font-set chart-sima font-bold">Activity Report</h4>
						<div class="form-group chart-sima">
							<div class="wrapper-md">
								<form class="form-horizontal" name="bookingCountForm">
									<div class="row book-widget-row">
										<div class="col-sm-12 col-md-12 col-lg-12">
											<fieldset>
												<div class="form-group">
													<label class="col-md-3 control-label">Time Period</label>
													<div class="col-md-9">
														<selectivity list="timePeriodList"
															property="details.timePeriod"></selectivity>
													</div>
												</div>
											</fieldset>
										</div>
									</div>
								</form>
								<div class="panel panel-default panel-default-list"
									st-table="descCountList" st-safe-src="descriptionCountList">
									<div class="panel-body float-left padding-0">
										<div class="table-responsive ">
											<table
												class="table table-striped table-hover dataTable no-footer">
												<thead class="dataTables-Main-Head">
													<tr>
														<!-- 													<th class="width_2"></th> -->
														<th class="width_10 text-left" st-sort="description">Description</th>
														<th class="width_10 text-center" st-sort="count">Count</th>
													</tr>
												</thead>
												<tbody class="dataTables-Main-Body">
													<tr ng-repeat="dcobj in descCountList">
														<!-- 													<td></td> -->
														<td class="text-left ">{{dcobj.description}}</a></td>
														<td class="align-text">{{dcobj.countActivity}}</a></td>
													</tr>
												</tbody>
											</table>
											<!-- 										<footer class="panel-footer panel-footer-list"> -->
											--%>
<%-- 											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%> --%><%--
											<!-- 										</footer> -->
										</div>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
				<!-- Suresh Area Starts-->

				<div class="col-md-6 col-lg-6 col-sm-6" ng-if="canViewWidget('CSR_COMPLETED_VOYAGE')">
					<h4 class="font-set chart-sima font-bold">Completed Voyage</h4>
					<div class="wrapper-md">
						<div class="panel panel-default panel-default-list"
							st-table="displayedCollectionactualvoyageList"
							st-safe-src="rowactualvoyageList">
							<div class="panel-body float-left padding-0" style="width: 100%;">
								<div class="table-responsive ">
									<table
										class="table table-striped table-hover dataTable no-footer">
										<thead class="dataTables-Main-Head">
											<tr>
												<th class="width_20">S.No</th>
												<th class="width_20">Vessel</th>
												<th class="width_20">Voyage</th>
												<th class="width_20">Service</th>
												<th class="width_20 text-center">Start date</th>
												<th class="width_20 text-center">End date</th>
												<th class="width_20 text-center">Actual Completion Date</th>
												<th class="width_20 text-center">Is Manual</th>
											</tr>
										</thead>
										<tbody class="dataTables-Main-Body">
											<tr
												ng-repeat="voyageDetail in displayedCollectionactualvoyageList">
												<td class="width_20 text-center">{{$index+1}}</td>
												<td class="width_20 text-left">{{voyageDetail.vesselName}}</td>
												<td class="width_20 text-left">{{voyageDetail.voyageId}}</td>
												<td class="width_20 text-left">{{voyageDetail.sectorName}}</td>
												<td class="width_20 text-left">{{voyageDetail.actualStartDate}}</td>
												<td class="width_20 text-left">{{voyageDetail.actualEndDate}}</td>
												<td class="width_20 text-left">{{voyageDetail.completionDate}}</td>
												<td class="width_20 text-left">{{voyageDetail.completionStatus}}</td>
											</tr>
										</tbody>
									</table>
								</div>
								<footer class="panel-footer panel-footer-list">
									<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
								</footer>
							</div>
						</div>
					</div>
				</div>


				<!-- Suresh Area Ends-->
			</div>

		</section>
		--%>
<%-- <%@include file="/views/layout/completedvoyage.jsp"%>
 --%><%--
	</div>
	<div class="form-group  margin-top-3" ng-controller="actualvoyageCtrl"
		ng-if="dashboardAccessReady && canViewWidget('ACTUAL_VOYAGE_ASSIGNMENT')">
		<h4 class="font-set chart-sima font-bold">Actual Voyage</h4>
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-list"
				st-table="voyageDetails" st-safe-src="rowvoyageDetails">
				<div
					class="panel-heading panel-heading-list padding-right-0 padding-left-0">
					<div class="row  m-n">
						<div
							class="col-md-6 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">
							<div class="col-sm-3 col-md-3 col-lg-3 padding-both-side-2">
									<fieldset>
										<button class="btn btn-success" type="button" tooltip="Assign"
											ng-click="saveMultiple(rowvoyageDetails)">Assign Multiple</button>
									</fieldset>
								</div>
						</div>
						
						<div class="col-md-6 text-right padding-right-0">
							<div class="row">
								<div class="col-md-6 p-r-3">
									<div class="btn btn-sm btn-info">
										<span ng-click="changeFont(3)"
											class="inline-block padding-both-side-2"> <i
											class="fa fa-font"></i>
										</span> <span ng-click="changeFont(1)"
											class="inline-block padding-both-side-2"> <i
											class="fa fa-plus"></i>
										</span> <span ng-click="changeFont(2)"
											class="inline-block padding-both-side-2"> <i
											class="fa fa-minus"></i>
										</span>
									</div>

								</div>

								<div class="col-md-6  p-l-0">
									<input type="text" st-search=""
										class="form-control input-sm p-tb-14 bg-white rounded padder"
										placeholder="Search">
								</div>
							</div>
						</div>
					</div>
				</div>
				<div class="panel-body float-left padding-0">
					<div class="table-responsive ">
						<table class="table table-striped table-hover dataTable no-footer">
							<thead class="dataTables-Main-Head">
								<tr>
									<th class="width_1">Select</th>
									<th class="width_5">S.No</th>
									<th class="width_10  text-center">Wk Nos</th>
									<th class="width_15 text-center">Voyage</th>
									<th class="width_15 text-center">Commencment Date</th>
									<th class="width_15 text-center">Completion Date</th>
									<th class="width_15 text-center">Sector</th>
<!-- 									<th class="width_15 text-center">3rd party/MARSALINER</th>
 -->									<th class="width_15 text-center">3rd party</th>
									<th class="width_15 text-center">Activity</th>
									<th class="width_15 text-center">Vessel Operator</th>
									<th class="width_15 text-center">Voyage Created PIC Name</th>
									<th class="width_15">Action</th>
								</tr>
							</thead>
							<tbody class="dataTables-Main-Body">
								<tr ng-repeat="voyageDetail in voyageDetails"
									ng-if="voyageDetail.status == 'false'">
									<td class="width_1">
      										<label class="i-checks m-b-none"><input type="checkbox" ng-model="voyageDetail.select"><i></i></label>
										</td>
									<td class="width_5 text-center">{{$index+1}}</td>
									<td class="width_10 text-center">{{voyageDetail.weekdays}}</td>

									<td class="text-left">{{voyageDetail.voyageId}}</td>
									<td class="text-left">{{voyageDetail.actualStartDate}}</td>
									<td class="text-left">{{voyageDetail.actualEndDate}}</td>
									<td class="text-left">{{voyageDetail.sectorName}}</td>
									<td class="text-left">{{voyageDetail.thirdpartyName}}</td>
									<td class="text-left">{{voyageDetail.activityType}}</td>
									<td class="text-left">{{voyageDetail.vesselOptr}}</td>
									<td class="text-left">{{voyageDetail.createdBy}}</td>
									<td class="text-center" ng-if="voyageDetail.status == 'false'"><button
											class="btn btn-success" tooltip="Assign" type="button"
											data-ng-click="save(voyageDetail)">Assign</button></td>
									<!-- 									<td class="text-center" ng-if="voyageDetail.status == 'true'">Completed</td> -->
							</tbody>
						</table>
					</div>
					<footer class="panel-footer panel-footer-list">
						<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
					</footer>
				</div>
			</div>
		</div>
	</div>
	
	
	
--%>
<%--
Weekly Billing panel commented out 17-Sep-2026 — the figures come from the other system (weekly_billing_data_new: LOCAL / INDIA / PERMA AND MERLION / SINGAPORE / FREESEAS / UNICON / IWS-SSF-IWCS), so it has no meaning on the Marsa dashboard. Controller weeklybillingCtrl and endpoint app/dashboard/getWeeklyBillingData are left in place to make this reversible.
<div class="col-md-12 col-lg-12 col-sm-12 " ng-if="dashboardAccessReady && canViewWidget('WEEKLY_BILLING_STANDALONE') && !canViewWidget('WEEKLY_BILLING')" ng-controller="weeklybillingCtrl">
			<div class="col-md-6 col-lg-6 col-sm-6">
				<div class="form-group">
					<h4 class="font-set chart-sima font-bold">Weekly Billing</h4>
					<div class="col-sm-4 col-md-4 col-lg-4 padding-both-side-2">
						<div class="form-group">
							<label class="col-md-4"> Year </label>
							<div class="col-md-8">
								<selectivity list="yearList" property="weeklybill.yearId"></selectivity>
							</div>
						</div>
					</div>
					<div class="col-sm-4 col-md-4 col-lg-4">
						<div class="form-group">
							<label class="col-md-6"> From Week </label>
							<div class="col-md-6">
								<selectivity list="weekList" property="weeklybill.fromweek"></selectivity>
							</div>
						</div>
					</div>
					
					<div class="col-sm-4 col-md-4 col-lg-4 ">
						<div class="form-group">
							<label class="col-md-6"> To Week </label>
							<div class="col-md-6">
								<selectivity list="weekList" property="weeklybill.toweek"></selectivity>
							</div>
							<button class="btn btn-success filter-align" type="submit"
								ng-click="onFilter(weeklybill);" style="margin-left: 200px;margin-top: -30px;">
								<i class="fa fa-filter"></i>
							</button>
						</div>
					</div>
					
					<div class="row book-widget-row">
							<div class="col-sm-12 col-md-12 col-lg-12">
								<div id="container"></div>
							</div>
						</div>
				</div>
				<!-- </div> -->
			</div>
		</div>
--%><%--
	

	<!-- Loadings that sailed in the last 30 days and still have no TDR. The chart shows pending
	     against done; clicking it (or the link) lists the voyages and ports behind the figure. -->
	<div class="form-group margin-top-3" ng-controller="tdrPendingSailingsCtrl"
		ng-if="dashboardAccessReady && canViewWidget('TDR_PENDING_SAILINGS')">
		<h4 class="font-set chart-sima font-bold">TDR Pending - Past Sailings (30 days)</h4>
		<div class="wrapper-md">
			<div class="row book-widget-row">
				<div class="col-sm-7 col-md-7 col-lg-7">
					<div id="tdrPendingChart"></div>
				</div>
				<div class="col-sm-5 col-md-5 col-lg-5 tdr-pending-figures">
					<div class="tdr-pending-figure">
						<span class="tdr-pending-label">Loadings sailed</span> <span
							class="tdr-pending-value">{{tdrSailedTotal}}</span>
					</div>
					<div class="tdr-pending-figure">
						<span class="tdr-pending-label">TDR pending</span> <span
							class="tdr-pending-value" ng-class="{'tdr-pending-red': tdrPendingTotal > 0}">{{tdrPendingTotal}}</span>
					</div>
					<a href="javascript:void(0)" ng-if="tdrPendingRows.length > 0"
						ng-click="showTdrPendingDetail()">Voyage / port detail</a>
					<div class="tdr-pending-empty"
						ng-if="tdrPendingLoaded && tdrPendingRows.length == 0">No sailings
						in the last 30 days.</div>
				</div>
			</div>
		</div>
	</div>

	--%>
<%--
Manager Dash Board - Actual Voyage Status switched off 18-Sep-2026 at the user's request.
The heading is also set inactive in the dashboard script, so it no longer appears on the
Dashboard Access screen. Uncomment both to bring it back.
<div class="form-group  margin-top-3" ng-controller="actualvoyageCtrl"
		ng-if="dashboardAccessReady && canViewWidget('ACTUAL_VOYAGE_STATUS')">
		<h4 class="font-set chart-sima font-bold">Manager Dash Board -
			Actual Voyage Status</h4>
		<div class="wrapper-md">
			<form class="form-horizontal" name="ManageractualvoyageForm">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<fieldset>
							<div class="col-sm-6 col-md-6 col-lg-6">
								<div class="col-sm-3 col-md-3 col-lg-3 padding-both-side-2">
									<div class="form-group">
										<label class="col-md-2 control-label"> Year </label>
										<div class="col-md-8">
											<selectivity list="yearList" name="yearName"
												ng-model="manageractualvoyage.yearName"
												property="manageractualvoyage.yearName"></selectivity>
										</div>
									</div>
								</div>
								<div class="col-sm-3 col-md-3 col-lg-3 padding-both-side-2">
									<div class="form-group">
										<label class="col-md-3 control-label"> Week </label>
										<div class="col-md-8">
											<selectivity list="weekList"
												property="manageractualvoyage.weekName" name="weekName"
												ng-model="manageractualvoyage.weekName"></selectivity>
										</div>
									</div>
								</div>
								<div class="col-sm-3 col-md-3 col-lg-3 padding-both-side-2">
									<div class="form-group">
										<label class="col-md-3 control-label"> Type </label>
										<div class="col-md-8">
											<selectivity list="typeList"
												property="manageractualvoyage.listType" name="typel"
												ng-model="manageractualvoyage.listType"></selectivity>
										</div>
									</div>
								</div>
								<div class="col-sm-3 col-md-3 col-lg-3 padding-both-side-2">
									<fieldset>
										<button class="btn btn-success" type="button" tooltip="Assign"
											ng-click="showmanageractualvoyage(manageractualvoyage)">Show</button>
									</fieldset>
								</div>
							</div>
						</fieldset>
					</div>
				</div>
			</form>
			<div class="panel panel-default panel-default-list"
				st-table="voyageDetails" st-safe-src="rowvoyagecomDetails">
				<div
					class="panel-heading panel-heading-list padding-right-0 padding-left-0">
					<div class="row  m-n">
						<div
							class="col-md-6 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">
						</div>
						<div class="col-md-6 text-right padding-right-0">
							<div class="row">
								<div class="col-md-6 p-r-3">
									<div class="btn btn-sm btn-info">
										<span ng-click="changeFont(3)"
											class="inline-block padding-both-side-2"> <i
											class="fa fa-font"></i>
										</span> <span ng-click="changeFont(1)"
											class="inline-block padding-both-side-2"> <i
											class="fa fa-plus"></i>
										</span> <span ng-click="changeFont(2)"
											class="inline-block padding-both-side-2"> <i
											class="fa fa-minus"></i>
										</span>
									</div>

								</div>

								<div class="col-md-6  p-l-0">
									<input type="text" st-search=""
										class="form-control input-sm p-tb-14 bg-white rounded padder"
										placeholder="Search">
								</div>
							</div>
						</div>
					</div>
				</div>
				<div class="panel-body float-left padding-0">
					<div class="table-responsive ">
						<table class="table table-striped table-hover dataTable no-footer">
							<thead class="dataTables-Main-Head">
								<tr>
									<th class="width_5">S.No</th>
									<th class="width_10  text-center">Wk Nos</th>
									<th class="width_15 text-center">Voyage</th>
									<th class="width_15 text-center">Commencment Date</th>
									<th class="width_15 text-center">Completion Date</th>
									<th class="width_15 text-center">Sector</th>
<!-- 									<th class="width_15 text-center">3rd party/MARSALINER</th>
 -->									<th class="width_15 text-center">3rd party</th>		
									<th class="width_15 text-center">Activity</th>
									<th class="width_15 text-center">Vessel Operator</th>
									<th class="width_15 text-center">Voyage Created PIC Name</th>
									<th class="width_15 text-center">Assigned Accounting
										Person - GIREESH</th>
									<th class="width_15 text-center">Assigned Accounting
										Person - VANDHANA</th>
									<th class="width_15 text-center">Assigned Accounting
										Person - MRUDULA</th>
									<th class="width_15 text-center">Assigned Accounting
										Person - BILLING</th>

								</tr>
							</thead>
							<tbody class="dataTables-Main-Body">
								<tr ng-repeat="voyageDetail in voyageDetails">
									<td class="width_5 text-center">{{$index+1}}</td>
									<td class="width_10 text-center">{{voyageDetail.weekdays}}</td>

									<td class="text-left">{{voyageDetail.voyageId}}</td>
									<td class="text-left">{{voyageDetail.actualStartDate}}</td>
									<td class="text-left">{{voyageDetail.actualEndDate}}</td>
									<td class="text-left">{{voyageDetail.sectorName}}</td>
									<td class="text-left">{{voyageDetail.thirdpartyName}}</td>
									<td class="text-left">{{voyageDetail.activityType}}</td>
									<td class="text-left">{{voyageDetail.vesselOptr}}</td>
									<td class="text-left">{{voyageDetail.createdBy}}</td>
									<td class="text-left">{{voyageDetail.status1}}</td>
									<td class="text-left">{{voyageDetail.status2}}</td>
									<td class="text-left">{{voyageDetail.status3}}</td>
<!-- 									<td class="text-left">{{voyageDetail.status4}}</td> -->
									<td class="text-left">{{voyageDetail.status5}}</td>
							</tbody>
						</table>
					</div>
					<footer class="panel-footer panel-footer-list">
						<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
					</footer>
				</div>
			</div>
		</div>
	</div>
	
	--%><%--

<div class="form-group  margin-top-3" ng-controller="claimsUnbudgetedCtrl"
		ng-if="dashboardAccessReady && canViewWidget('CLAIMS_UNBUDGETED_COST')">
		<h4 class="font-set chart-sima font-bold">Claims Of Unbudgeted Cost</h4>
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-list"
				st-table="displayedCollection" st-safe-src="rowCollection">
				<div
					class="panel-heading panel-heading-list padding-right-0 padding-left-0">
					<div class="row  m-n">
						<div
							class="col-md-6 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">
						</div>
						<div class="col-md-6 text-right padding-right-0">
							<div class="row">
							 <div class="col-md-6 p-r-3">
									<div class="btn btn-sm btn-info">
										<span ng-click="changeFont(3)"
											class="inline-block padding-both-side-2"> <i
											class="fa fa-font"></i>
										</span> <span ng-click="changeFont(1)"
											class="inline-block padding-both-side-2"> <i
											class="fa fa-plus"></i>
										</span> <span ng-click="changeFont(2)"
											class="inline-block padding-both-side-2"> <i
											class="fa fa-minus"></i>
										</span>
									</div>

								</div> 

								<div class="col-md-6  p-l-0">
									<input type="text" st-search=""
										class="form-control input-sm p-tb-14 bg-white rounded padder"
										placeholder="Search">
								</div>
							</div>
						</div>
					</div>
				</div>
				<div class="panel-body float-left padding-0">
					<div class="table-responsive ">
						<table class="table table-striped table-hover dataTable no-footer">
							<thead class="dataTables-Main-Head">
								<tr>
									<th class="sorting" st-sort="agentclaim">Agent Claim</th>
								<th class="sorting" >Agent</th>
								<th class="sorting" >Nature/Type of Expenses</th>
								<th class="sorting">Vessel</th>
								<th class="sorting">Voyage</th>
								<th class="sorting">Department</th>								
								<th class="sorting">Level 1 Approver</th>
								<th ng-if="isAgent" class="sorting" st-sort="level2app">Level 2 Approver</th>
								<th ng-if="isAgent" class="sorting" st-sort="costto">Cost Under</th>
								<th class="sorting">Currency</th>
								<th class="sorting">Amount local</th>
								<th class="sorting">Amount USD</th>
								<th class="sorting">Status</th>
								<th class="sorting">MSA</th>
								<th class="width_8">Action</th>
								</tr>
							</thead>
							<tbody class="dataTables-Main-Body">
								<tr ng-repeat="objTranslationItem in displayedCollection">
								<td>
								<div ng-if="claimEmp.includes(userId)">
									<a
									ng-click="approveclaim(objTranslationItem.agentCorrectionId)"> <span
										tooltip="{{objTranslationItem.agentCorrectionId}}"
										class="tool-tip-span font-blue">{{objTranslationItem.agentclaim}}</span>
										</a>
									</div>
									<div ng-if="!(claimEmp.includes(userId))">
										<span
										tooltip="{{objTranslationItem.agentCorrectionId}}"
										class="tool-tip-span font-black">{{objTranslationItem.agentclaim}}</span>
									</div>	
									</td>
									
									<td class="text-left">{{objTranslationItem.agent}}</td>
                                    <td class="text-left">{{objTranslationItem.natureOfExpenses}}</td>
									<td class="text-left">{{objTranslationItem.vesselName}}</td>
									<td class="text-left">{{objTranslationItem.voyageName}}</td>
									<td class="text-left">{{objTranslationItem.department}}</td>
									<td class="text-left">{{objTranslationItem.level1app}}</td>
									<td ng-if="isAgent" class="text-left">{{objTranslationItem.level2app}}</td>
									<td ng-if="isAgent" class="text-left">{{objTranslationItem.costto}}</td>
									<td class="text-left">{{objTranslationItem.currencyCode}}</td>
									<td class="text-left">{{objTranslationItem.tcAmount}}</td>
									<td class="text-left">{{objTranslationItem.bcAmount}}</td>
									<td class="text-left">{{objTranslationItem.status}}</td>
									<td class="text-left">{{objTranslationItem.msa}}</td>
									<!-- <span><i class="fa fa-eye text-success text" tooltip="{{objTranslationItem.claimId}}"
											ng-click="view(objTranslationItem.agentCorrectionId)"></i>
										</span> -->
									<!-- <td class="text-center" ng-if="voyageDetail.status == 'false'"><button
											class="btn btn-success" tooltip="Assign" type="button"
											data-ng-click="save(voyageDetail)">Assign</button></td> -->
									<!-- 									<td class="text-center" ng-if="voyageDetail.status == 'true'">Completed</td> -->
									</tr>
							</tbody>
						</table>
					</div>
					<footer class="panel-footer panel-footer-list">
						<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
					</footer>
				</div>
			</div>
		</div>
	</div>
	
	
	<div class="form-group  margin-top-3" ng-controller="CHApprovalCtrl"
		ng-if="dashboardAccessReady && canViewWidget('CHARTER_HIRE_APPROVAL')">
		<div>
			<h4 class="font-set chart-sima font-bold">Pending Charter Hire
				Statements</h4>
			<div class="wrapper-md">
				<div class="panel panel-default panel-default-list"
					st-table="rowCollectionCHApprovaltb"
					st-safe-src="rowCollectionCHApproval">
					<div class="panel-body float-left padding-0">
						<div class="table-responsive ">
							<table
								class="table table-striped table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="width_10">Charter Hire Code</th>
										<th class="width_20">Charter Name</th>
										<th class="width_20">Statement Code</th>

										<th class="width_10">Vessel Name</th>
										<th class="width_10">Due Date</th>
										<th class="width_20">Amount</th>
										<th class="width_20">Invoice No</th>
										<th class="width_30">Action</th>

										<!-- 												<th class="width_10">Invoice No</th> -->

										<!-- 												<th class="width_25">MLO</th> -->
										<!-- 												<th class="width_35 align-text-th">Sailing Date</th> -->

									</tr>
								</thead>
								<tbody class="dataTables-Main-Body">
									<tr ng-repeat="voyageDetail in rowCollectionCHApprovaltb">
										<td class="align-text">{{voyageDetail.charterHire}}</td>
										<td class="align-text">{{voyageDetail.charterName}}</td>
										<td class="align-text">{{voyageDetail.statemnetCode}}</td>
										<td class="align-text">{{voyageDetail.vesselName}}</td>
										<td class="align-text">{{voyageDetail.dueDate}}</td>
										<td class="align-text">{{voyageDetail.bcTotal}}</td>
										<td class="align-text">{{voyageDetail.purchaseDraftNo}}</td>
										<td class="align-text"><a
											href="#/invoice/purchaseinvoice/PurchaseInvoiceEditTemp/{{voyageDetail.purchaseDraftNo}}"><button
													class="btn btn-success" type="button"
													ng-hide="voyageDetail.holdbut">
													<i class="icon-circle-arrow-right"></i> Edit
												</button></a></td>
								</tbody>
							</table>
						</div>
						<footer class="panel-footer panel-footer-list">
							<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						</footer>
					</div>
				</div>
			</div>
		</div>
		--%>
<%-- 		<%@include file="/views/layout/completedvoyage.jsp"%>
 --%><%--
	</div>
	
	<div class="form-group  margin-top-3" ng-controller="surveyorPOApprovalCtrl"
		ng-if="dashboardAccessReady && canViewWidget('SURVEYOR_PO_APPROVAL')">
		<div>
			<h4 class="font-set chart-sima font-bold">Pending Surveyor Purchase Order</h4>
			<div class="wrapper-md">
				<div class="panel panel-default panel-default-list"
					st-table="displayedCollection"
					st-safe-src="rowCollectionSPOApproval">
					
					
					 <div class="panel-heading panel-heading-list padding-right-0 padding-left-0">
 <div class="row  m-n">
  <div class="col-md-6 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">
  </div>
  <div class="col-md-6 text-right padding-right-0">
   <div class="row">
    <div class="col-md-6 p-r-3">
     <div class="btn btn-sm btn-info">
      <span ng-click="changeFont(3)" class="inline-block padding-both-side-2">
       <i class="fa fa-font"></i>
      </span>
      <span ng-click="changeFont(1)" class="inline-block padding-both-side-2">
       <i class="fa fa-plus"></i>
      </span>
      <span ng-click="changeFont(2)" class="inline-block padding-both-side-2">
       <i class="fa fa-minus"></i>
      </span>
     </div>
     <button class="btn btn-sm btn-info" ng-click="refresh()">
      <i class="icon-refresh"></i>
     </button>  
    </div>
    <div class="col-md-6  p-l-0">
     <c:choose>
       <input type="text" st-search="" class="form-control input-sm p-tb-14 bg-white rounded padder" placeholder="Search">
     </c:choose>
    </div>
   </div>
  </div>
 </div>
</div>		
<div class="panel-body float-left padding-0">
						<div class="table-responsive ">
							<table class="table table-striped table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="width_10">Purchase Order No</th>
										<th class="width_10">Party Invoice No</th>
										<th class="width_10">Vessel Name</th>
										<th class="width_10">Voyage</th>
										<th class="width_10">Due Date</th>
										<th class="width_10">Amount</th>
										<th class="width_10">Invoice No</th>
										<th class="width_10">Action</th>
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body">
									<tr ng-repeat="voyageDetail in displayedCollection">
										<td class="align-text">{{voyageDetail.purchaseOrderNo}}</td>
										<td class="align-text">{{voyageDetail.partyInvoiceNo}}</td>
										<td class="align-text">{{voyageDetail.vesselName}}</td>
										<td class="align-text">{{voyageDetail.voyageName}}</td>
										<td class="align-text">{{voyageDetail.dueDate}}</td>
										<td class="align-text">{{voyageDetail.bcTotal}}</td>
										<td class="align-text">{{voyageDetail.purchaseDraftNo}}</td>
										<td class="align-text"><a
											href="#/invoice/purchaseinvoice/PurchaseInvoiceEditSOP/{{voyageDetail.purchaseDraftNo}}"><button
													class="btn btn-success" type="button"
													ng-hide="voyageDetail.holdbut">
													<i class="icon-circle-arrow-right"></i> Edit
												</button></a></td>
								</tbody>
							</table>
						</div>
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
					</div>
				</div>
			</div>
		</div>
		--%>
<%-- 		<%@include file="/views/layout/completedvoyage.jsp"%>
 --%><%--
	</div>

	<div class="row" ng-if="userId=='M001' || userId=='E225'"
		ng-controller="topCtrl"></div>


	<div class="row" ng-if="dashboardAccessReady && canViewWidget('OPERATIONS_OVERVIEW')" ng-controller="OperationCtrl">
		<div class="col-md-12 col-lg-12 col-sm-12">
			<div class="col-md-12 col-lg-12 col-sm-12">
				<div class="form-group  margin-top-3">
					<h4 class="font-set chart-sima font-bold">Fls Approved</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list"
								st-table="displayedCollectionFls" st-safe-src="rowCollectionFls">
								<div class="panel-body float-left padding-0">
									<div class="table-responsive ">
										<table
											class="table table-striped table-hover dataTable no-footer">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_20">Loading Id</th>
													<th class="width_20">Vessel</th>
													<th class="width_20">Voyage</th>
													<th class="width_20">POL</th>
													<th class="width_20">POD</th>
													<th class="width_20">MLO</th>
													<th class="width_20 align-text-th">Sailing Date</th>

												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr ng-repeat="voyageDetail in displayedCollectionFls">
													<td class="align-text">{{voyageDetail.loadingId}}</td>
													<td class="align-text">{{voyageDetail.vesselName}}</td>
													<td class="align-text">{{voyageDetail.voyageId}}</td>
													<td class="align-text">{{voyageDetail.pol}}</td>
													<td class="align-text">{{voyageDetail.pod}}</td>
													<td class="align-text">{{voyageDetail.customerName}}</td>
													<td class="align-text">{{voyageDetail.sailingDate}}</td>
												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>




				<div class="form-group  margin-top-3">
					<h4 class="font-set chart-sima font-bold">Fls Unlocked</h4>
					<div class="wrapper-md">
						<div class="panel panel-default panel-default-list"
							st-table="displayedCollectionUnlocked"
							st-safe-src="rowCollectionUnlocked">
							<div class="panel-body float-left padding-0">
								<div class="table-responsive ">
									<table
										class="table table-striped table-hover dataTable no-footer">
										<thead class="dataTables-Main-Head">
											<tr>
												<th class="width_20">Loading Id</th>
												<th class="width_20">Vessel</th>
												<th class="width_10">Voyage</th>
												<th class="width_10">POL</th>
												<th class="width_10">POD</th>
												<th class="width_25">MLO</th>
												<th class="width_35 align-text-th">Sailing Date</th>

											</tr>
										</thead>
										<tbody class="dataTables-Main-Body">
											<tr ng-repeat="voyageDetail in displayedCollectionUnlocked">
												<td class="align-text">{{voyageDetail.loadingId}}</td>
												<td class="align-text">{{voyageDetail.vesselName}}</td>
												<td class="align-text">{{voyageDetail.voyageId}}</td>
												<td class="align-text">{{voyageDetail.pol}}</td>
												<td class="align-text">{{voyageDetail.pod}}</td>
												<td class="align-text">{{voyageDetail.customerName}}</td>
												<td class="align-text">{{voyageDetail.sailingDate}}</td>
											</tr>
										</tbody>
									</table>
								</div>
								<footer class="panel-footer panel-footer-list">
									<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
								</footer>
							</div>
						</div>
					</div>
				</div>
				<div class="form-group ">
					<h4 class="font-set chart-sima font-bold">FLS Slot Variance
						For Approved Loadings</h4>
					<div class="wrapper-md">
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">

										<div class="col-md-3">
											<label class="control-label">Voyage</label>
										</div>
										<div class="col-md-6">
											<selectivity list="approvedVoyageList"
												property="operationObj.voyageId"></selectivity>
										</div>
									</div>
								</fieldset>
							</div>
						</div>
						<div class="panel panel-default panel-default-list margin-top-1"
							st-table="displayedApprovedList"
							st-safe-src="approvedLoadingList">
							<div class="panel-body  padding-0">
								<div class="table-responsive ">
									<table
										class="table table-striped table-hover dataTable no-footer">
										<thead class="dataTables-Main-Head">
											<tr>
												<th class="width_20">Voyage</th>
												<th class="width_20">POL</th>
												<th class="width_20">POD</th>
												<th class="width_25">MLO</th>
												<th class="width_10">Variance</th>

											</tr>
										</thead>
										<tbody class="dataTables-Main-Body">

											<tr ng-repeat="loadingObj in displayedApprovedList">

												<td class="align-text">{{loadingObj.voyageId}}</td>
												<td class="align-text">{{loadingObj.pol}}</td>
												<td class="align-text">{{loadingObj.pod}}</td>
												<td class="align-text">{{loadingObj.customerName}}</td>
												<td class="align-text">Yes</td>
											</tr>
										</tbody>

									</table>
									<footer class="panel-footer panel-footer-list">
										<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
									</footer>
								</div>
							</div>
						</div>


					</div>

				</div>
			</div>
			<div class="col-md-6 col-lg-6 col-sm-6 hide">
				<div class="form-group  margin-top-3">
					<label class="font-set chart-sima font-bold">Pending
						Invoice</label>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list"
								st-table="displayedCollection" st-safe-src="rowCollection">
								<div class="panel-body float-left padding-0">
									<div class="table-responsive ">
										<table
											class="table table-striped table-hover dataTable no-footer">
											<thead class="dataTables-Main-Head">
												<tr>
													<th>Loading Id</th>
													<th>Sailing Date</th>
													<th>POL</th>
													<th>POD</th>
													<th>MLO Name</th>
													<th>SLOT Name</th>
													<th>Voyage</th>
													<th>Vessel</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr ng-repeat="voyageDetail in displayedCollection">
													<td>{{voyageDetail.loadingId}}</td>
													<td>{{voyageDetail.sailingDate}}</td>
													<td>{{voyageDetail.pol}}</td>
													<td>{{voyageDetail.pod}}</td>
													<td>{{voyageDetail.mloName}}</td>
													<td>{{voyageDetail.slotName}}</td>
													<td>{{voyageDetail.voyage}}</td>
													<td>{{voyageDetail.vessel}}</td>
												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
				<div class="form-group  margin-top-3">
					<label class="font-set chart-sima font-bold">Pending Bl</label>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list"
								st-table="displayedCollection" st-safe-src="rowCollection">
								<div class="panel-body float-left padding-0">
									<div class="table-responsive ">
										<table
											class="table table-striped table-hover dataTable no-footer">
											<thead class="dataTables-Main-Head">
												<tr>
													<th>Loading Id</th>
													<th>Sailing Date</th>
													<th>POL</th>
													<th>POD</th>
													<th>MLO Name</th>
													<th>SLOT Name</th>
													<th>Voyage</th>
													<th>Vessel</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr ng-repeat="pendingBl in displayedCollection">
													<td>{{pendingBl.loadingId}}</td>
													<td>{{pendingBl.sailingDate}}</td>
													<td>{{pendingBl.pol}}</td>
													<td>{{pendingBl.pod}}</td>
													<td>{{pendingBl.mloName}}</td>
													<td>{{pendingBl.slotName}}</td>
													<td>{{pendingBl.voyage}}</td>
													<td>{{pendingBl.vessel}}</td>
												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>

	<div class="row" ng-if="dashboardAccessReady && canViewWidget('FINANCE_OVERVIEW')" ng-controller="FinanceCtrl">
		<div class="col-md-12 col-lg-12 col-sm-12"
			ng-if="canViewWidget('FINANCE_REVERSALS')">
			<div class="col-md-6 col-lg-6 col-sm-6">
				<div id="{{id}}" calc-height class="form-group ">
					<h4 class="font-set chart-sima font-bold">No.of Reversals done</h4>
					<div class="chart-with-y"><span class="chart-y-label">Reversals (count)</span><canvas id="financeReversalsChart" height="150"></canvas></div>
				</div>

			</div>
			<div class="col-md-6 col-lg-6 col-sm-6">
				<div class="form-group" ng-style="style">
					<h4 class="control-label font-set chart-sima font-bold">Summary</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list"
								st-table="displayedSummary" st-safe-src="rowSummary">
								<div class="panel-body float-left padding-0">
									<div class="table-responsive ">
										<table
											class="table table-striped table-hover dataTable no-footer">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_100 text-center">Title</th>
													<th class="width_70 text-center">Count</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr ng-repeat="summary in displayedSummary">
													<td class="text-center"
														style="line-height: 15px !important; text-align: left;">
														<a
														data-ui-sref="app.finance.transaction.creditnotehdr.list"
														ng-if="summary.title == 'No of Credit Note'"> <u>{{summary.title}}</u>
													</a> <a data-ui-sref="app.finance.transaction.debitnote"
														ng-if="summary.title == 'No of Debit Note'"> <u>{{summary.title}}</u>
													</a>
													</td>
													<td class="text-right"
														style="line-height: 15px !important; text-align: left;">{{summary.count}}</td>
												</tr>
											</tbody>
										</table>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
			<div class="col-md-12 col-lg-12 col-sm-12"
				ng-if="canViewWidget('FINANCE_BILLING_PENDING')">
				<div class="form-group ">
					<h4 class="control-label font-set chart-sima font-bold">Pending
						To Be Invoiced - BILLING</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list"
								st-table="displayedCollectionBl" st-safe-src="rowCollectionBl">
								<div
									class="panel-heading panel-heading-list padding-right-0 padding-left-0">
									<div class="row  m-n">
										<div
											class="col-md-6 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">

											<!-- <p>
   <button type="button" class="btn btn-success" data-ng-hide="started" data-ng-click="start()">Start Demo</button>
   <button type="button" class="btn btn-danger" data-ng-show="started" data-ng-click="stop()">Stop Demo</button>
  </p> -->
										</div>
										<div class="col-md-6 text-right padding-right-0">
											<div class="row">
												<div class="col-md-6 p-r-3">
													<div class="btn btn-sm btn-info">
														<span ng-click="changeFont(3)"
															class="inline-block padding-both-side-2"> <i
															class="fa fa-font"></i>
														</span> <span ng-click="changeFont(1)"
															class="inline-block padding-both-side-2"> <i
															class="fa fa-plus"></i>
														</span> <span ng-click="changeFont(2)"
															class="inline-block padding-both-side-2"> <i
															class="fa fa-minus"></i>
														</span>
													</div>

												</div>

												<div class="col-md-6  p-l-0">
													<input type="text" st-search=""
														class="form-control input-sm p-tb-14 bg-white rounded padder"
														placeholder="Search">
												</div>
											</div>
										</div>
									</div>
								</div>
								<div>
									<a ng-click="colHide(true)" style="float: right;"
										ng-if="showHide"> <span tooltip="Hide Details"
										class="tool-tip-span font-blue">Hide Details</span>
									</a> <a ng-click="colShow(true);hDetail=false;"
										style="float: right;" ng-if="!showHide"> <span
										tooltip="Show Details" class="tool-tip-span font-blue">Show
											Details</span>
									</a>
								</div>
								<div class="panel-body float-left padding-0">
									<div class="table-responsive ">
										<table
											class="table table-striped table-hover dataTable no-footer">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_5 text-center" st-sort="blNO">BL NO</th>
													<th class="width_5 text-center" st-sort="voyage">VOYAGE</th>
													<th class="width_5 text-center" st-sort="pol">POL</th>
													<th class="width_5 text-center" st-sort="pod">POD</th>
													<th class="width_5 text-center" st-sort="fpod">FPOD</th>
													<th class="width_5 text-center" st-sort="sailingDate">SAILING
														DT</th>
													<th class="width_5 text-center" st-sort="teus">TEUS</th>
													<!-- 	<th class="width_10 text-center" st-sort="slotAc">SLOT</th> -->
													<th class="width_5 text-center" st-sort="customerName">CUSTOMER</th>

													<th class="width_5 text-center" st-sort="special">SPECIAL</th>
													<th class="width_5 text-center" st-sort="remarks">QUOTATION</th>
													<th class="width_5 text-center" st-sort="remarks">QUOTATION
														TYPE</th>
													<th class="width_5 text-center" st-sort="delayed">NO
														OF DAYS DELAY</th>
													<th class="width_5 text-center" st-sort="quotpayer"
														ng-if="showHide">QUOT PAYER</th>
													<th class="width_5 text-center" st-sort="invoiceto"
														ng-if="showHide">INVOICE TO</th>
													<th class="width_5 text-center" st-sort="validfrom"
														ng-if="showHide">VALID FROM</th>
													<th class="width_5 text-center" st-sort="validtill"
														ng-if="showHide">VALID TILL</th>
													<th class="width_5 text-center" st-sort="remarks"
														ng-if="showHide">REMARKS</th>
													<th class="width_5 text-center" st-sort="shipment"
														ng-if="showHide">FLS SHIPMENT</th>
													<th class="width_5 text-center" st-sort="quotshipment"
														ng-if="showHide">QUOT SHIPMENT</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr ng-repeat="pendingBl in displayedCollectionBl">
													<td class="text-left">{{pendingBl.blNO}}</td>
													<td class="text-left">{{pendingBl.voyage}}</td>
													<td class="text-left">{{pendingBl.pol}}</td>
													<td class="text-left">{{pendingBl.pod}}</td>
													<td class="text-left">{{pendingBl.fpod}}</td>
													<td class="text-left">{{pendingBl.sailingDate}}</td>
													<td class="text-center"><a
														ng-click="showTeus(pendingBl)">{{pendingBl.teus}}</a></td>
													<!-- 	<td class="text-left">{{pendingBl.slotAc}}</td> -->
													<td class="text-left">{{pendingBl.customerName}}</td>

													<td class="text-left">{{pendingBl.special}}</td>
													<td class="text-left">{{pendingBl.quotation}}</td>
													<td class="text-left">{{pendingBl.quotationType}}</td>
													<td class="text-center">{{pendingBl.delayed}}</td>
													<td class="text-left" ng-if="showHide">{{pendingBl.quotpayer}}</td>
													<td class="text-left" ng-if="showHide">{{pendingBl.invoiceto}}</td>
													<td class="text-left" ng-if="showHide">{{pendingBl.validfrom}}</td>
													<td class="text-left" ng-if="showHide">{{pendingBl.validtill}}</td>
													<td class="text-left" ng-if="showHide">{{pendingBl.remarks}}</td>
													<td class="text-left" ng-if="showHide">{{pendingBl.shipment}}</td>
													<td class="text-center" ng-if="showHide">{{pendingBl.quotshipment}}</td>
												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>

			--%>
<%-- <div class="col-md-12 col-lg-12 col-sm-12">
				<div class="form-group ">
					<h4 class="control-label font-set chart-sima">Pending Invoices</h4>
					<div class="wrapper-md">
						<div class="panel panel-default panel-default-list"
							st-table="displayedCollectionInvoice"
							st-safe-src="rowCollectionInvc">
							<div class="panel-body float-left padding-0">
								<div class="table-responsive ">
									<table
										class="table table-striped table-hover dataTable no-footer">
										<thead class="dataTables-Main-Head">
											<tr>
												<th class="width_15 align-center-th">Invoice No</th>
												<th class="width_20 align-center-th">Customer Name</th>
												<th class="width_15 align-center-th">Date</th>
												<th class="width_15 align-center-th">Invoice Amnt</th>
												<th class="width_15 align-center-th">Balance Amnt</th>
												<th class="width_20 align-center-th">Currency Code</th>
											</tr>
										</thead>
										<tbody class="dataTables-Main-Body">
											<tr ng-repeat="pendingInvoice in displayedCollectionInvoice">
												<td class="align-text">{{pendingInvoice.invoiceNo}}</td>
												<td class="align-text">{{pendingInvoice.customerName}}</td>
												<td class="align-text">{{pendingInvoice.invoiceDt}}</td>
												<td class="text-left">{{pendingInvoice.invoiceAmount}}</td>
												<td class="text-left">{{pendingInvoice.balanceAmnt}}</td>
												<td class="align-text">{{pendingInvoice.currencyCode}}</td>
											</tr>
										</tbody>
									</table>
								</div>
								<footer class="panel-footer panel-footer-list">
									<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
								</footer>
							</div>
						</div>
					</div>
				</div>
		</div> --%><%--
		</div>
		<div class="row" ng-if="canViewWidget('FINANCE_PAYABLES_AGEWISE')"
			ng-controller="FinanceDesignCtrl">
			<div class="col-md-12 col-lg-12 col-sm-12">
				<div class="form-group ">
					<h4 class="control-label font-set chart-sima font-bold">A/C
						Payables AgeWise</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list min-ht"
								st-table="displayedCollectionaccPayable"
								st-safe-src="accountAgeWisePayable">
								<div class="panel-body padding-0">
									<div class="table-responsive">
										<table
											class="table table-striped table-hover dataTable no-footer  head">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_20 align-text-th">Supplier</th>
													<th class="width_15 align-text-th">Below 15 Days</th>
													<th class="width_20 align-text-th">Days 30</th>
													<th class="width_10 align-text-th">Days 45</th>
													<th class="width_10 align-text-th">Days 90</th>
													<th class="width_15 align-text-th">Days 180</th>
													<th class="width_15 align-text-th">Above 180 Days</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr ng-repeat="accPayable in displayedCollectionaccPayable">
													<!--  <span>{{accPayable}}</span> -->
													<td class="align-text">{{accPayable.total}}</td>
													<td class="align-text">{{accPayable.below15days}}</td>
													<td class="align-text">{{accPayable.days30}}</td>
													<td class="align-text">{{accPayable.days45}}</td>
													<td class="align-text">{{accPayable.days90}}</td>
													<td class="align-text">{{accPayable.days180}}</td>
													<td class="align-text">{{accPayable.above180days}}</td>
												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
				<div class="form-group ">
					<h4 class="control-label font-set chart-sima font-bold">A/C
						Recievable AgeWise</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list min-ht"
								st-table="displayedCollectionaccRecievable"
								st-safe-src="accountAgeWiseRecievable">
								<div class="panel-body  padding-0">
									<div class="table-responsive ">

										<table
											class="table table-striped table-hover dataTable no-footer">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_20 align-text-th">Customer</th>
													<th class="width_15 align-text-th">Below 15 Days</th>
													<th class="width_20 align-text-th">Days 30</th>
													<th class="width_10 align-text-th">Days 45</th>
													<th class="width_10 align-text-th">Days 90</th>
													<th class="width_15 align-text-th">Days 180</th>
													<th class="width_15 align-text-th">Above 180 Days</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr
													ng-repeat="accRecievable in displayedCollectionaccRecievable">
													<td class="align-text">{{accRecievable.total}}</td>
													<td class="align-text">{{accRecievable.below15days}}</td>
													<td class="align-text">{{accRecievable.days30}}</td>
													<td class="align-text">{{accRecievable.days45}}</td>
													<td class="align-text">{{accRecievable.days90}}</td>
													<td class="align-text">{{accRecievable.days180}}</td>
													<td class="align-text">{{accRecievable.above180days}}</td>
												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
			<div class="col-md-6 col-lg-6 col-sm-6">

				<div class="form-group ">
					<h4 class="control-label font-set chart-sima font-bold">Bank
						Balance</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list min-ht"
								st-table="displayedCollectionbankBalance"
								st-safe-src="rowCollectionBankBalance">
								<div class="panel-body float-left padding-0">
									<div class="table-responsive bnk-bl">
										<table
											class="table table-striped table-hover dataTable no-footer  head">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_20 align-text-th">Bank Code</th>
													<th class="width_60 align-text-th">Bank Name</th>
													<th class="width_30 align-text-th">Bank Balance</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr
													ng-repeat="bankBalance in displayedCollectionbankBalance">
													<td class="align-text">{{bankBalance.bankCode}}</td>
													<td class="align-text">{{bankBalance.bankName}}</td>
													<td class="align-text">{{bankBalance.bankBalance}}</td>
												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
			<div class="col-md-6 col-lg-6 col-sm-6">
				<div class="form-group ">
					<h4 class="control-label font-set chart-sima font-bold">Cash
						Balance</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list min-ht"
								st-table="displayedCollectioncashBalance"
								st-safe-src="rowCollectionCashBalance">
								<div class="panel-body float-left padding-0">
									<div class="table-responsive bnk-bl">
										<table
											class="table table-striped table-hover dataTable no-footer  head">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_20 align-text-th">Bank Code</th>
													<th class="width_20 align-text-th">Bank Name</th>
													<!-- <td >Party Invoice No</th> -->
													<th class="width_20 align-text-th">Cash Balance</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr
													ng-repeat="cashBalance in displayedCollectioncashBalance">
													<td class="align-text">{{cashBalance.bankCode}}</td>
													<td class="align-text">{{cashBalance.bankName}}</td>
													<td class="align-text">{{cashBalance.bankBalance}}</td>
												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
		<div class="row" ng-if="canViewWidget('FINANCE_ACCOUNTANT_SUMMARY')"
			ng-controller="AccountantDesignCtrl">
			<div class="col-md-6 col-lg-6 col-sm-6">
				<div class="form-group ">
					<h4 class="control-label font-set chart-sima font-bold">A/C
						Payables</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list min-ht"
								st-table="displayedCollectionaccPayable"
								st-safe-src="rowCollectionaccPayable">
								<div class="panel-body float-left padding-0">
									<div class="table-responsive">
										<table
											class="table table-striped table-hover dataTable no-footer  head">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="5 align-text-th">Invoice No</th>
													<th class="20 align-text-th">Supplier Name</th>
													<th class="30 align-text-th">DueDate</th>
													<th class="20 align-text-th">Pending Amnt</th>
													<th class="20 align-text-th">Paid Amnt</th>

												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr ng-repeat="pendingBl in displayedCollectionaccPayable">
													<td class="align-text">{{pendingBl.invoiceNo}}</td>
													<td class="align-text cm_align_text">{{pendingBl.supplierName}}</td>
													<td class="align-text">{{pendingBl.dueDate}}</td>
													<td class="align-text">{{pendingBl.pendingAmount}}</td>
													<td class="align-text">{{pendingBl.paidAmount}}</td>
												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
				<div class="form-group ">
					<h4 class="control-label font-set chart-sima font-bold">Bank
						Balance</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list min-ht"
								st-table="displayedCollectionbankBalance"
								st-safe-src="rowCollectionBankBalance">
								<div class="panel-body float-left padding-0">
									<div class="table-responsive bnk-bl">
										<table
											class="table table-striped table-hover dataTable no-footer  head">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_20 align-text-th">Bank Code</th>
													<th class="width_60 align-text-th">Bank Name</th>
													<th class="width_30 align-text-th">Bank Balance</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr
													ng-repeat="bankBalance in displayedCollectionbankBalance">
													<td class="align-text">{{bankBalance.bankCode}}</td>
													<td class="align-text">{{bankBalance.bankName}}</td>
													<td class="align-text">{{bankBalance.bankBalance}}</td>
												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
				<div class="form-group" ng-style="style">
					<h4 class="control-label font-set chart-sima font-bold">Summary</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list"
								st-table="displayedSummary" st-safe-src="rowSummary">
								<div class="panel-body float-left padding-0">
									<div class="table-responsive ">
										<table
											class="table table-striped table-hover dataTable no-footer">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_100 align-text-th"
														style="text-align: center;">Title</th>
													<th class="width_50 align-text-th">Count</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr ng-repeat="summary in displayedSummary">
													<td class="align-text"
														style="line-height: 15px !important; text-align: left;">
														Pending Invoice Count</td>
													<td class="align-text"
														style="line-height: 2px !important; text-align: left; padding: 0">
														{{summary.pendingInvoiceCount}}</td>
												</tr>
												<tr ng-repeat="summary in displayedSummary">
													<td class="align-text"
														style="line-height: 15px !important; text-align: left;">
														Pending Bl Count</td>
													<td class="align-text"
														style="line-height: 4px !important; text-align: left; padding: 0">
														{{summary.pendingBlCount}}</td>
												</tr>
											</tbody>
										</table>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
			<div class="col-md-6 col-lg-6 col-sm-6">
				<div class="form-group ">
					<h4 class="control-label font-set chart-sima font-bold">A/C
						Recievable</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list min-ht"
								st-table="displayedCollectionaccRecievable"
								st-safe-src="rowCollectionaccRecievable">
								<div class="panel-body float-left padding-0">
									<div class="table-responsive ">
										<table
											class="table table-striped table-hover dataTable no-footer">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_20 align-text-th">Invoice No</th>
													<th class="width_20 align-text-th">Customer Name</th>
													<th class="width_20 align-text-th">Recpt No</th>
													<th class="width_20 align-text-th">Cheq No</th>
													<th class="width_20 align-text-th">Cheq Date</th>
													<th class="width_20 align-text-th">Local Amnt</th>

												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr
													ng-repeat="accRecievable in displayedCollectionaccRecievable">
													<td class="align-text">{{accRecievable.invoiceNo}}</td>
													<td class="align-text">{{accRecievable.custName}}</td>
													<td class="align-text">{{accRecievable.rcptNo}}</td>
													<td class="align-text">{{accRecievable.chqNo}}</td>
													<td class="align-text">{{accRecievable.chqDt}}</td>
													<td class="align-text">{{accRecievable.rcdAmntLocal}}</td>
												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
				<div class="form-group ">
					<h4 class="control-label font-set chart-sima font-bold">Cash
						Balance</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list min-ht"
								st-table="displayedCollectioncashBalance"
								st-safe-src="rowCollectionCashBalance">
								<div class="panel-body float-left padding-0">
									<div class="table-responsive bnk-bl">
										<table
											class="table table-striped table-hover dataTable no-footer  head">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="width_20 align-text-th">Bank Code</th>
													<th class="width_20 align-text-th">Bank Name</th>
													<!-- <td >Party Invoice No</th> -->
													<th class="width_20 align-text-th">Cash Balance</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr
													ng-repeat="cashBalance in displayedCollectioncashBalance">
													<td class="align-text">{{cashBalance.bankCode}}</td>
													<td class="align-text">{{cashBalance.bankName}}</td>
													<td class="align-text">{{cashBalance.bankBalance}}</td>
												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
	--%>
<%-- Commercial Overview used to sit inside the Finance Overview row, so it could never be shown on its own. --%><%--
	<div class="row" ng-if="dashboardAccessReady && canViewWidget('COMMERCIAL_OVERVIEW')" ng-controller="CommercialCtrl">
			<div class="col-md-12 col-lg-12 col-sm-12">
				<div class="col-md-8 col-lg-8 col-sm-8" style="min-height: 480px;">
					<div class="form-group">
						<h4 class="font-set chart-sima font-bold">Vessel Utilization</h4>
						<div class="col-sm-4 col-md-4 col-lg-4 padding-both-side-2">
							<div class="form-group">
								<label class="col-md-2 control-label"> Vessel </label>
								<div class="col-md-10">
									<selectivity list="vesselList" property="vesselUtil.vesselCode"></selectivity>
								</div>
							</div>
						</div>
						<div class="col-sm-8 col-md-8 col-lg-8 padding-both-side-2">
							<div class="form-group ">
								<label class="col-md-2 control-label"> Voyage </label>
								<div class="col-md-8">
									<selectivity list="voyageList" property="vesselUtil.voyage"></selectivity>
								</div>
								<button class="btn btn-success filter-align" type="submit"
									ng-click="onFilter(vesselUtil);">
									<i class="fa fa-filter"></i>
								</button>
							</div>
						</div>
						<div class="chart-with-y"><span class="chart-y-label">% of capacity / deadweight</span><canvas id="commercialVesselUtilChart" height="150"></canvas></div>
					</div>
				</div>
			</div>
			<div class="col-md-12 col-lg-12 col-sm-12">
				<div class="form-group ">
					<h4 class="control-label font-set chart-sima font-bold">Supplier
						Quantity</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list "
								st-table="displayedCollectionaQuantity"
								st-safe-src="supplierQuatityList">
								<div class="panel-body float-left padding-0">
									<div class="table-responsive">
										<table
											class="table table-striped table-hover dataTable no-footer  head">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="5 align-text-th text-center">Supplier</th>
													<th class="20 align-text-th text-center">Jan</th>
													<th class="30 align-text-th text-center">Feb</th>
													<th class="20 align-text-th text-center">Mar</th>
													<th class="20 align-text-th text-center">Apr</th>
													<th class="20 align-text-th text-center">May</th>
													<th class="20 align-text-th text-center">Jun</th>
													<th class="20 align-text-th text-center">Jul</th>
													<th class="20 align-text-th text-center">Aug</th>
													<th class="20 align-text-th text-center">Sep</th>
													<th class="20 align-text-th text-center">Oct</th>
													<th class="20 align-text-th text-center">Nov</th>
													<th class="20 align-text-th text-center">Dec</th>
													<th class="20 align-text-th text-center">Total</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr ng-repeat="pendingBl in displayedCollectionaQuantity">
													<td class="align-text">{{pendingBl.supplierName}}</td>
													<td class="align-text cm_align_text">{{pendingBl.jan}}</td>
													<td class="align-text">{{pendingBl.feb}}</td>
													<td class="align-text">{{pendingBl.mar}}</td>
													<td class="align-text">{{pendingBl.apr}}</td>
													<td class="align-text">{{pendingBl.may}}</td>
													<td class="align-text">{{pendingBl.jun}}</td>
													<td class="align-text">{{pendingBl.jul}}</td>
													<td class="align-text">{{pendingBl.aug}}</td>
													<td class="align-text">{{pendingBl.sep}}</td>
													<td class="align-text">{{pendingBl.oct}}</td>
													<td class="align-text">{{pendingBl.nov}}</td>
													<td class="align-text">{{pendingBl.dec}}</td>
													<td class="align-text">{{pendingBl.total}}</td>

												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
				<div class="form-group ">
					<h4 class="control-label font-set chart-sima font-bold">Supplier
						Amount (USD)</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list "
								st-table="displayedCollectionamount"
								st-safe-src="supplierAmountList">
								<div class="panel-body float-left padding-0">
									<div class="table-responsive bnk-bl">
										<table
											class="table table-striped table-hover dataTable no-footer  head">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="5 align-text-th text-center">Supplier</th>
													<th class="20 align-text-th text-center">Jan</th>
													<th class="30 align-text-th text-center">Feb</th>
													<th class="20 align-text-th text-center">Mar</th>
													<th class="20 align-text-th text-center">Apr</th>
													<th class="20 align-text-th text-center">May</th>
													<th class="20 align-text-th text-center">Jun</th>
													<th class="20 align-text-th text-center">Jul</th>
													<th class="20 align-text-th text-center">Aug</th>
													<th class="20 align-text-th text-center">Sep</th>
													<th class="20 align-text-th text-center">Oct</th>
													<th class="20 align-text-th text-center">Nov</th>
													<th class="20 align-text-th text-center">Dec</th>
													<th class="20 align-text-th text-center">Total</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr ng-repeat="pendingBl in displayedCollectionamount">
													<td class="align-text">{{pendingBl.supplierName}}</td>
													<td class="align-text cm_align_text text-right">{{pendingBl.jan
														| currency}}</td>
													<td class="align-text text-right">{{pendingBl.feb |
														currency}}</td>
													<td class="align-text text-right">{{pendingBl.mar |
														currency}}</td>
													<td class="align-text text-right">{{pendingBl.apr |
														currency}}</td>
													<td class="align-text text-right">{{pendingBl.may |
														currency}}</td>
													<td class="align-text text-right">{{pendingBl.jun |
														currency}}</td>
													<td class="align-text text-right">{{pendingBl.jul |
														currency}}</td>
													<td class="align-text text-right">{{pendingBl.aug |
														currency}}</td>
													<td class="align-text text-right">{{pendingBl.sep |
														currency}}</td>
													<td class="align-text text-right">{{pendingBl.oct |
														currency}}</td>
													<td class="align-text text-right">{{pendingBl.nov |
														currency}}</td>
													<td class="align-text text-right">{{pendingBl.dec |
														currency}}</td>
													<td class="align-text text-right">{{pendingBl.total|
														currency}}</td>

												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	<!-- /*OpertaionManager Starts*/ -->
	<div class="row" ng-if="dashboardAccessReady && canViewWidget('OPERATIONS_MANAGER_OVERVIEW')"
		ng-controller="OperationManagerCtrl">
		<div class="col-md-12 col-lg-12 col-sm-12">
			<div class="col-md-8 col-lg-8 col-sm-8" style="min-height: 480px;">
				<div class="form-group">
					<h4 class="font-set chart-sima font-bold">Vessel Utilization</h4>
					<div class="col-sm-4 col-md-4 col-lg-4 padding-both-side-2">
						<div class="form-group">
							<label class="col-md-2 control-label"> Vessel </label>
							<div class="col-md-10">
								<selectivity list="vesselList" property="vesselUtil.vesselCode"></selectivity>
							</div>
						</div>
					</div>
					<div class="col-sm-8 col-md-8 col-lg-8 padding-both-side-2">
						<div class="form-group ">
							<label class="col-md-2 control-label"> Voyage </label>
							<div class="col-md-8">
								<selectivity list="voyageList" property="vesselUtil.voyage"></selectivity>
							</div>
							<button class="btn btn-success filter-align" type="submit"
								ng-click="onFilter(vesselUtil);">
								<i class="fa fa-filter"></i>
							</button>
						</div>
					</div>
					<div class="chart-with-y"><span class="chart-y-label">% of capacity / deadweight</span><canvas id="opsMgrVesselUtilChart" height="150"></canvas></div>
				</div>
				<!-- </div> -->
			</div>
			<div class="col-md-12 col-lg-12 col-sm-12">
				<div class="form-group ">
					<h4 class="control-label font-set chart-sima font-bold">Departure
						Arrival Berthing Delays</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list min-ht"
								st-table="displayedCollectionaDelay" st-safe-src="arrrivalList">
								<div class="panel-body width_100 float-left padding-0">
									<div class="table-responsive">
										<table
											class="table table-striped table-hover dataTable no-footer  head">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="5 align-text-th">Vessel</th>
													<th class="20 align-text-th">Voyage</th>
													<th class="30 align-text-th">Port</th>
													<th class="20 align-text-th w-no">Berthing Delay Hour</th>
													<th class="20 align-text-th w-no">Berthing Delay Min</th>
													<th class="20 align-text-th w-no">Port Seq</th>
													<th class="20 align-text-th w-no">Sailing Delay</th>
													<th class="20 align-text-th w-no">Operational Delay</th>
													<th class="20 align-text-th w-no">Vessel Related Delay</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr ng-repeat="arrival in displayedCollectionaDelay">
													<td class="align-text">{{arrival.vesselCode}}</td>
													<td class="align-text cm_align_text">{{arrival.voyageId}}</td>
													<td class="align-text">{{arrival.port}}</td>
													<td class="align-text">{{arrival.berthingDelayHour}}</td>
													<td class="align-text">{{arrival.berthingDelayMin}}</td>
													<td class="align-text">{{arrival.portSeq}}</td>
													<td class="align-text">{{arrival.sailingDelay}}</td>
													<td class="align-text">{{arrival.operationalDelay}}</td>
													<td class="align-text">{{arrival.vesselRelatedDelay}}</td>
												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
				<div class="form-group ">
					<h4 class="control-label font-set chart-sima font-bold">Invoice
						Delays</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list min-ht"
								st-table="displayedInvoiceamount" st-safe-src="invoiceDelays">
								<div class="panel-body width_100 float-left padding-0">
									<div class="table-responsive bnk-bl">
										<table
											class="table table-striped table-hover dataTable no-footer  head">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="5 align-text-th">Vessel</th>
													<th class="20 align-text-th">Voyage</th>
													<th class="30 align-text-th">Pol</th>
													<th class="20 align-text-th">Pod</th>
													<th class="20 align-text-th w-no">Transaction Amount</th>
													<th class="20 align-text-th w-no">Balance Amount</th>
													<th class="20 align-text-th w-no">Agein Days</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr ng-repeat="pendingBl in displayedInvoiceamount">
													<td class="align-text">{{pendingBl.vessel}}</td>
													<td class="align-text cm_align_text">{{pendingBl.voyage}}</td>
													<td class="align-text">{{pendingBl.pol}}</td>
													<td class="align-text">{{pendingBl.pod}}</td>
													<td class="align-text">{{pendingBl.transactionAmount}}</td>
													<td class="align-text">{{pendingBl.balanceAmount}}</td>
													<td class="align-text">{{pendingBl.ageInDays}}</td>
												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
				<div class="form-group ">
					<h4 class="control-label font-set chart-sima font-bold">Pending
						Bunker Delays</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list min-ht"
								st-table="displayedPendingList" st-safe-src="bunkerPendingList">
								<div class="panel-body width_100 float-left padding-0">
									<div class="table-responsive bnk-bl">
										<table
											class="table table-striped table-hover dataTable no-footer  head">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="5 align-text-th">Request Id</th>
													<th class="5 align-text-th">Request Date</th>
													<th class="30 align-text-th">Voyage</th>
													<th class="20 align-text-th w-no">Required Date</th>
													<th class="20 align-text-th w-no">PlaceOf Supply</th>
													<th class="20 align-text-th w-no">Current Vessel
														Position</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr ng-repeat="pendingBl in displayedPendingList">
													<td class="align-text">{{pendingBl.requestId}}</td>
													<td class="align-text cm_align_text">{{pendingBl.requestDate}}</td>
													<td class="align-text">{{pendingBl.voyageId}}</td>
													<td class="align-text">{{pendingBl.requiredDate}}</td>
													<td class="align-text">{{pendingBl.placeOfSupply}}</td>
													<td class="align-text">{{pendingBl.vesselPosition}}</td>
												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
	<!-- Suresh Area Starts-->
	<div class="col-md-12 col-lg-12 col-sm-12" ng-if="canViewWidget('ESTIMATES_APPROVED_PENDING')">
		<div class="col-md-6 col-lg-6 col-sm-6">
			<h4 class="font-set chart-sima font-bold">Approved Auto Estimate
				- {{todaysDate}}</h4>
			<div class="wrapper-md">
				<div class="panel panel-default panel-default-list"
					st-table="displayedCollectionactualvoyageList"
					st-safe-src="rowestimateapproveVoyageList">
					<div class="panel-body float-left padding-0" style="width: 100%;">
						<div class="table-responsive ">
							<table
								class="table table-striped table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="width_10">S.No</th>
										<th class="width_15">Estimated Code</th>
										<th class="width_15">Vessel</th>
										<th class="width_15">Voyage</th>
										<th class="width_10">Service</th>
										<th class="width_20 text-center">Jv Number</th>
										<th class="width_30 text-center">Created By</th>
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body">

									<tr ng-if="check">

										<td class="width_5 text-left"></td>
										<td class="width_5 text-left"></td>
										<td class="width_5 text-left"></td>
										<td class="width_20 text-center">NO RECORD FOUND!!</td>
										<td class="width_5 text-center"></td>
										<td class="width_5 text-left"></td>
										<td class="width_5 text-left"></td>
									</tr>
									<tr
										ng-repeat="voyageDetail in displayedCollectionactualvoyageList"
										ng-if="!check">
										<td class="width_10 text-center">{{$index+1}}</td>
										<td class="width_15 text-left">{{voyageDetail.estimateCode}}</td>
										<td class="width_15 text-left">{{voyageDetail.vesselCode}}</td>
										<td class="width_15 text-left">{{voyageDetail.voyageId}}</td>
										<td class="width_10 text-left">{{voyageDetail.sectorCode}}</td>
										<td class="width_20 text-left">{{voyageDetail.jvNo}}</td>
										<td class="width_30 text-left">{{voyageDetail.userId}}</td>
									</tr>


								</tbody>
							</table>
						</div>
						<footer class="panel-footer panel-footer-list">
							<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						</footer>
					</div>
				</div>
			</div>
		</div>
		<div class="col-md-6 col-lg-6 col-sm-6" ng-if="canViewWidget('ESTIMATES_APPROVED_PENDING')">
		</div>

		--%>
<%-- <%-- <div class="col-md-6 col-lg-6 col-sm-6">
			<h4 class="font-set chart-sima font-bold">Pending Estimate
				</h4>
			<div class="wrapper-md">
				<div class="panel panel-default panel-default-list"
					st-table="displayedCollectionactualvoyageList"
					st-safe-src="rowestimateapproveVoyageList">
					<div class="panel-body float-left padding-0" style="width: 100%;">
						<div class="table-responsive ">
							<table
								class="table table-striped table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="width_10">S.No</th>
										<th class="width_15">Estimated Code</th>
										<th class="width_15">Vessel</th>
										<th class="width_15">Voyage</th>
										<th class="width_10">Service</th>
										<th class="width_20 text-center">Owners</th>
										<th class="width_30 text-center">Status</th>
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body">

									<tr ng-if="check">

										<td class="width_5 text-left"></td>
										<td class="width_5 text-left"></td>
										<td class="width_5 text-left"></td>
										<td class="width_20 text-center">NO RECORD FOUND!!</td>
										<td class="width_5 text-center"></td>
										<td class="width_5 text-left"></td>
										<td class="width_5 text-left"></td>
									</tr>
									<tr
										ng-repeat="estimate in rowestimatependingVoyageList"
										ng-if="!check">
										<td class="width_10 text-center">{{$index+1}}</td>
										<td class="width_15 text-left">{{estimate.estimateCode}}</td>
										<td class="width_15 text-left">{{estimate.vesselCode}}</td>
										<td class="width_15 text-left">{{estimate.voyageId}}</td>
										<td class="width_10 text-left">{{estimate.sectorName}}</td>
										<td class="width_20 text-left">{{estimate.vesselOwner}}</td>
										<td class="width_30 text-left">{{estimate.status}}</td>
									</tr>


								</tbody>
							</table>
						</div>
						<footer class="panel-footer panel-footer-list">
							<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						</footer>
					</div>
				</div>
			</div>
		</div> --%><%--



	</div>


	--%>
<%-- <div class="form-group  margin-top-3">
		<div ng-if="userId=='E108' || userId=='E578' || userId=='M001'">
			<h4 class="font-set chart-sima font-bold">Pending Estimate</h4>
			<div class="wrapper-md">
				<div class="panel panel-default panel-default-list"
					st-table="displayedCollectionPendingList"
					st-safe-src="rowestimatependingVoyageList">
					<div class="panel-body float-left padding-0">
						<div class="table-responsive ">
							<table
								class="table table-striped table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="width_10 text-center">S.No</th>
										<th class="width_15 text-center">Estimated Code</th>
										<th class="width_15 text-center">Vessel</th>
										<th class="width_15 text-center">Voyage</th>
										<th class="width_10 text-center">Service</th>
										<th class="width_20 text-center">Owners</th>
										<th class="width_30 text-center">Estimate Status</th>
										<th class="width_30 text-center">Voyage Status</th>

									</tr>
								</thead>
								<tbody class="dataTables-Main-Body">
									<tr ng-repeat="estimate in displayedCollectionPendingList">
										<td class="width_10 text-center">{{$index+1}}</td>
										<td class="width_15 text-center">{{estimate.estimateCode}}</td>
										<td class="width_15 text-center">{{estimate.vesselCode}}</td>
										<td class="width_15 text-center">{{estimate.voyageId}}</td>
										<td class="width_10 text-center">{{estimate.sectorName}}</td>
										<td class="width_20 text-center">{{estimate.vesselOwner}}</td>
										<td class="width_30 text-center">{{estimate.status}}</td>
										<td class="width_30 text-center">{{estimate.voyagestatus}}</td>

									</tr>


								</tbody>
							</table>
						</div>
						<footer class="panel-footer panel-footer-list">
							<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						</footer>
					</div>
				</div>
			</div>
		</div> --%>
		<%-- 		<%@include file="/views/layout/completedvoyage.jsp"%>
 --%><%--
	</div>

	<!-- Suresh Area Ends-->

	<!-- /*OpertaionManager Ends*/ -->
	<!-- 	<div class="row" ng-if="userId=='M001' || userId=='E225'" ng-controller="topCtrl"> -->
	<!-- 		<div class="col-md-12 col-lg-12 col-sm-12"> -->
	<!-- 			<div class="row"> -->
	<!-- 				<h4 class="control-label font-set chart-sima font-bold">TOP 10 NVO AND -->
	<!-- 					MLO</h4> -->
	<!-- 				<div align="center" class="col-md-15"> -->
	<!-- 					<div class="form-group"> -->
	<!-- 						<label class="control-label" -->
	<!-- 							style="float: left; width: 47%; text-align: right; padding-top: 4px;"> -->
	<!-- 							 </label> -->
	<!-- 						<div style="float: left; text-align: left; padding-left: 10px;"> -->
	<!-- 							<select class="form-control input-sm" name="year" -->
	<!-- 								data-ng-model="year" -->
	<!-- 								ng-options="year.id as year.text for year in yearList" -->
	<!-- 								data-ng-change="get10List();"> -->
	<!-- 								<option></option> -->
	<!-- 							</select> -->
	<!-- 						</div> -->
	<!-- 					</div> -->
	<!-- 				</div> -->
	<!-- 			</div> -->

	<!-- 			<section widget-grid id="widget-grid" style="padding-top: 15px;"> -->
	<!-- 				<div class="row" align="center"> -->
	<!-- 					<div class="col-md-6"> -->
	<!-- 						<div class="panel panel-default" > -->
	<!-- 							<div class="table-responsive "> -->
	<!-- 								<table -->
	<!-- 									class="table table-striped b-t b-light table-hover dataTable no-footer"> -->
	<!-- 									<thead class="dataTables-Main-Head"> -->
	<!-- 										<tr> -->
	<!-- 											<th class="width_20">S.No</th> -->
	<!-- 											<th class="width_20">NVO</th> -->
	<!-- 											<th class="width_20">Teus</th> -->
	<!-- 											<th class="width_20 text-center">Weight</th> -->
	<!-- 											<th class="width_20 text-center">Weight/Teus</th> -->
	<!-- 										</tr> -->
	<!-- 									</thead> -->
	<!-- 									<tbody class="dataTables-Main-Body"> -->
	<!-- 										<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" -->
	<!-- 											ng-repeat="nvo in nvoCollection"> -->
	<!-- 											<td class="width_20">{{$index+1}}</td> -->
	<!-- 											<td class="width_20">{{nvo.nvo}}</td> -->
	<!-- 											<td class="width_20">{{nvo.value}}</td> -->
	<!-- 											<td class="width_20 text-center">{{nvo.weight}}</td> -->
	<!-- 											<td class="width_20 text-center">{{nvo.avg}}</td> -->
	<!-- 										</tr> -->
	<!-- 									</tbody> -->
	<!-- 								</table> -->
	<!-- 							</div> -->
	<!-- 						</div> -->

	<!-- 					</div> -->
	<!-- 					<div class="col-md-6"> -->
	<!-- 						<div class="panel panel-default" > -->
	<!-- 							<div class="table-responsive "> -->
	<!-- 								<table -->
	<!-- 									class="table table-striped b-t b-light table-hover dataTable no-footer"> -->
	<!-- 									<thead class="dataTables-Main-Head"> -->
	<!-- 										<tr> -->
	<!-- 											<th class="width_20">S.No</th> -->
	<!-- 											<th class="width_20">MLO</th> -->
	<!-- 											<th class="width_20">Teus</th> -->
	<!-- 											<th class="width_20 text-center">Weight</th> -->
	<!-- 											<th class="width_20 text-center">Weight/Teus</th> -->
	<!-- 										</tr> -->
	<!-- 									</thead> -->
	<!-- 									<tbody class="dataTables-Main-Body"> -->
	<!-- 										<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" -->
	<!-- 											ng-repeat="mlo in mloCollection"> -->
	<!-- 											<td class="width_20">{{$index+1}}</td> -->
	<!-- 											<td class="width_20">{{mlo.mlo}}</td> -->
	<!-- 											<td class="width_20">{{mlo.value}}</td> -->
	<!-- 											<td class="width_20 text-center">{{mlo.weight}}</td> -->
	<!-- 											<td class="width_20 text-center">{{mlo.avg}}</td> -->
	<!-- 										</tr> -->
	<!-- 									</tbody> -->
	<!-- 								</table> -->
	<!-- 							</div> -->
	<!-- 						</div> -->

	<!-- 					</div> -->
	<!-- 			</section> -->
	<!-- 		</div> -->
	<!-- 	</div> -->
	<!-- 	<div class="row" ng-if="userId=='M001'|| userId=='E225'" ng-controller="topCtrl"> -->
	<!-- 		<div class="col-md-12 col-lg-12 col-sm-12"> -->
	<!-- 			<div class="row"> -->
	<!-- 				<div class="col-sm-12"> -->
	<!-- 					<h4 class="control-label font-set chart-sima" >TOP 15 CUSTOMERS -->
	<!-- 						SSF/XCL/OEL:{{years}}</h4> -->
	<!-- 				</div> -->
	<!-- 			</div> -->
	<!-- 			<div class="col-sm-12 m-b-sm"> -->
	<!-- 				<div class="form-group"> -->
	<!-- 					<div class="col-md-4 col-sm-offset-4"> -->
	<!-- 						<div class="col-md-3"> -->
	<!-- 							<label class="control-label"> Select Year </label> -->
	<!-- 						</div> -->
	<!-- 						<div class="col-sm-5"> -->
	<!-- 							<select class="form-control input-sm" name="year" -->
	<!-- 								data-ng-model="years" -->
	<!-- 								ng-options="year.id as year.text for year in yearList" -->
	<!-- 								data-ng-change="get15List();"> -->
	<!-- 								<option"></option> -->
	<!-- 							</select> -->
	<!-- 						</div> -->
	<!-- 					</div> -->
	<!-- 				</div> -->
	<!-- 			</div> -->
	<!-- 			<div class="row"> -->
	<!-- 				<div class="col-sm-12 col-md-4"> -->
	<!-- 					<div class="table-responsive "> -->
	<!-- 						<table -->
	<!-- 							class="table table-striped b-t b-light table-hover dataTable no-footer"> -->
	<!-- 							<thead class="dataTables-Main-Head"> -->
	<!-- 								<tr> -->
	<!-- 									<th class="text-center">SSF</th> -->
	<!-- 								</tr> -->
	<!-- 							</thead> -->
	<!-- 						</table> -->
	<!-- 						<table -->
	<!-- 							class="table table-striped b-t b-light table-hover dataTable no-footer"> -->
	<!-- 							<thead class="dataTables-Main-Head"> -->
	<!-- 								<tr> -->
	<!-- 									<th>S.No</th> -->
	<!-- 									<th>MLO</th> -->
	<!-- 									<th>SSF</th> -->
	<!-- 								</tr> -->
	<!-- 							</thead> -->
	<!-- 							<tbody class="dataTables-Main-Body"> -->
	<!-- 								<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" -->
	<!-- 									ng-repeat="ssfObj in ssfList"> -->
	<!-- 									<td class="width_20">{{$index+1}}</td> -->
	<!-- 									<td class="width_20">{{ssfObj.ssf}}</td> -->
	<!-- 									<td class="width_20">{{ssfObj.value}}</td> -->
	<!-- 								</tr> -->
	<!-- 							</tbody> -->
	<!-- 						</table> -->
	<!-- 					</div> -->
	<!-- 				</div> -->
	<!-- 				<div class="col-sm-12 col-md-4"> -->
	<!-- 					<table -->
	<!-- 						class="table table-striped b-t b-light table-hover dataTable no-footer"> -->
	<!-- 						<thead class="dataTables-Main-Head"> -->
	<!-- 							<tr> -->
	<!-- 								<th class="text-center">XCL</th> -->
	<!-- 							</tr> -->
	<!-- 						</thead> -->
	<!-- 					</table> -->
	<!-- 					<table -->
	<!-- 						class="table table-striped b-t b-light table-hover dataTable no-footer"> -->
	<!-- 						<thead class="dataTables-Main-Head"> -->
	<!-- 							<tr> -->
	<!-- 								<th>S.No</th> -->
	<!-- 								<th>MLO</th> -->
	<!-- 								<th>XCL</th> -->
	<!-- 							</tr> -->
	<!-- 						</thead> -->
	<!-- 						<tbody class="dataTables-Main-Body"> -->
	<!-- 							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" -->
	<!-- 								ng-repeat="xclObj in xclList"> -->
	<!-- 								<td class="width_20">{{$index+1}}</td> -->
	<!-- 								<td class="width_20">{{xclObj.xcl}}</td> -->
	<!-- 								<td class="width_20">{{xclObj.value}}</td> -->
	<!-- 							</tr> -->
	<!-- 						</tbody> -->
	<!-- 					</table> -->
	<!-- 				</div> -->
	<!-- 				<div class="col-sm-12 col-md-4"> -->
	<!-- 					<table -->
	<!-- 						class="table table-striped b-t b-light table-hover dataTable no-footer"> -->
	<!-- 						<thead class="dataTables-Main-Head"> -->
	<!-- 							<tr> -->
	<!-- 								<th class="text-center">OEL</th> -->
	<!-- 							</tr> -->
	<!-- 						</thead> -->
	<!-- 					</table> -->
	<!-- 					<table -->
	<!-- 						class="table table-striped b-t b-light table-hover dataTable no-footer"> -->
	<!-- 						<thead class="dataTables-Main-Head"> -->
	<!-- 							<tr> -->
	<!-- 								<th>S.No</th> -->
	<!-- 								<th>MLO</th> -->
	<!-- 								<th>OEL</th> -->
	<!-- 							</tr> -->
	<!-- 						</thead> -->
	<!-- 						<tbody class="dataTables-Main-Body"> -->
	<!-- 							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" -->
	<!-- 								ng-repeat="oelObj in oelList"> -->
	<!-- 								<td class="width_20">{{$index+1}}</td> -->
	<!-- 								<td class="width_20">{{oelObj.oel}}</td> -->
	<!-- 								<td class="width_20">{{oelObj.value}}</td> -->
	<!-- 							</tr> -->
	<!-- 						</tbody> -->
	<!-- 					</table> -->
	<!-- 				</div> -->
	<!-- 			</div> -->

	<!-- 		</div> -->
	<!-- 	</div> -->
	<div class="row" ng-if="dashboardAccessReady && canViewWidget('OPERATIONS_EXECUTIVE_OVERVIEW')"
		ng-controller="OperationExecutiveCtrl">
		<div class="col-md-12 col-lg-12 col-sm-12">
			<div class="col-md-6 col-lg-6 col-sm-6" style="min-height: 480px;">
				<div class="form-group">
					<h4 class="font-set chart-sima font-bold">Unlocked Count</h4>
					<div class="form-group ">
						<div class="chart-with-y"><span class="chart-y-label">Loadings (count)</span><canvas id="opsExecUnlockedChart" height="150"></canvas></div>
					</div>
				</div>
				<!-- </div> -->
			</div>
			<div class="col-md-6 col-lg-6 col-sm-6" style="min-height: 480px;">
				<div class="form-group">
					<h4 class="font-set chart-sima font-bold">Fls Delay count</h4>
					<div class="form-group ">
						<div class="chart-with-y"><span class="chart-y-label">Loadings (count)</span><canvas id="opsExecFlsChart" height="150"></canvas></div>
					</div>
				</div>
				<!-- </div> -->
			</div>
			<div class="col-md-6 col-lg-6 col-sm-6">
				<div class="form-group ">
					<h4 class="control-label font-set chart-sima font-bold">Correction
						Advise count</h4>
					<div class="form-group">
						<div class="chart-with-y"><span class="chart-y-label">Advices (count)</span><canvas id="opsExecCaChart" height="150"></canvas></div>
					</div>
				</div>
			</div>
			<div class="col-md-6 col-lg-6 col-sm-6">
				<div class="form-group">
					<h4 class="font-set chart-sima font-bold">Vessels -
						Punctuality</h4>
					<div class="col-sm-4 col-md-4 col-lg-4 padding-both-side-2">
						<div class="form-group">
							<label class="col-md-2 control-label"> Year </label>
							<div class="col-md-10">
								<selectivity list="yearList" property="vesselUtil.yearId"></selectivity>
							</div>
						</div>
					</div>
					<div class="col-sm-8 col-md-8 col-lg-8 padding-both-side-2">
						<div class="form-group ">
							<label class="col-md-2 control-label"> Vessel </label>
							<div class="col-md-8">
								<selectivity list="vesselList" property="vesselUtil.vesselCode"></selectivity>
							</div>
							<button class="btn btn-success filter-align" type="submit"
								ng-click="onFilter(vesselAlloc);">
								<i class="fa fa-filter"></i>
							</button>
						</div>
					</div>
					<div class="chart-with-y"><span class="chart-y-label">% punctual</span><canvas id="surveryInProgressBar4" height="150"></canvas></div>
				</div>
			</div>
		</div>
	</div>

	<div class="row" ng-if="dashboardAccessReady && (canViewWidget('ADMINISTRATION_OVERVIEW') || canViewWidget('CHAIRMAN_WPR_SUMMARY'))">
		<div class="col-md-12 col-lg-12 col-sm-12"
			ng-controller="administratorCtrl" ng-if="canViewWidget('ADMINISTRATION_OVERVIEW')">
			<div class="col-md-12 col-lg-12 col-sm-12">
				<div class="form-group ">
					<h4 class="control-label font-set chart-sima font-bold">Voyage
						Costing</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list "
								st-table="wrpSummaryList" st-safe-src="wrpList">
								<div class="panel-body width_100 float-left padding-0">
									<div class="table-responsive">
										<table
											class="table table-striped table-hover dataTable no-footer  head">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="5 text-center align-text-th">Vessel</th>
													<th class="5 text-center align-text-th">Voyage</th>
													<th class="5 text-center align-text-th">CharterHire
														Cost</th>
													<th class="5 text-center align-text-th w-no">Operational
														Cost</th>
													<th class="5 text-center align-text-th w-no">FuelOil
														Cost</th>
													<th class="5 text-center align-text-th w-no">GasOil
														Cost</th>
													<th class="5 text-center align-text-th w-no">Port Cost</th>
													<th class="5 text-center align-text-th w-no">Total
														Voyage Cost</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr ng-repeat="obj in voyageCosting">
													<td class="align-text text-left">{{obj.vesselName}}</td>
													<td class="align-text text-left">{{obj.voyage}}</td>
													<td class="align-text text-right">{{obj.charterHireCost
														| currency}}</td>
													<td class="align-text text-right">{{obj.operationalCost
														| currency}}</td>
													<td class="align-text text-right">{{obj.fuelOilCost |
														currency}}</td>
													<td class="align-text text-right">{{obj.gasOilCost |
														currency}}</td>
													<td class="align-text text-right">{{obj.portCost |
														currency}}</td>
													<td class="align-text text-right">{{obj.totalVoyageCost
														| currency}}</td>
												</tr>
											</tbody>
										</table>
										--%>
<%-- 		<footer class="panel-footer panel-footer-list">
											<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
										</footer> --%><%--
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
			<div class="col-md-12 col-lg-12 col-sm-12">
				<div class="col-md-6 col-lg-6 col-sm-6">
					<div class="form-group ">
						<h4 class="font-set chart-sima font-bold">No Of Teus
							(Transshipment) Break Up</h4>
						<div class="col-sm-12 col-md-12 col-lg-12">
							<label class="col-md-2 control-label"> Port </label>
							<div class="col-md-4">
								<selectivity list="portList" property="adminObj.pol" id="pol"
									name="Pol" ng-model="adminObj.pol"></selectivity>
							</div>
							<label class="col-md-2 control-label"> Year </label>
							<div class="col-md-4">
								<selectivity list="yearList" property="adminObj.year"
									id="year_id" ng-model="adminObj.year"></selectivity>
							</div>
						</div>
						<div class="chart-with-y"><span class="chart-y-label">TEUs</span><canvas id="adminTeusTsChart" height="150"></canvas></div>
					</div>
				</div>
				<div class="col-md-6 col-lg-6 col-sm-6">
					<div class="form-group">
						<h4 class="font-set chart-sima font-bold">Voyage Costing</h4>
						<div class="chart-with-y"><span class="chart-y-label">Voyage cost (USD)</span><canvas id="adminVoyageCostingChart" height="150"></canvas></div>
					</div>
				</div>
			</div>
			<div class="col-md-12 col-lg-12 col-sm-12">
				--%>
<%--
Sector Performance hidden 19-Sep-2026: it reads sector_performance_scheduler, and the only thing
that fills that table is app/dashboard/runSectorPerfScheduler, which nothing calls. Uncomment once
the scheduler runs.
<div class="col-md-6 col-lg-6 col-sm-6">
					<div class="form-group">
						<h4 class="font-set chart-sima font-bold">Sector Performance</h4>
						<canvas id="adminSectorPerfChart" height="150"></canvas>
					</div>
				</div>
--%><%--
				<div class="col-md-6 col-lg-6 col-sm-6">
					<div class="form-group">
						<h4 class="font-set chart-sima font-bold">Voyage Performance
							(Last 3 months)</h4>
						<div class="col-sm-12 col-md-12 col-lg-12">
							<div class="form-group">
								<label class="col-md-6 control-label" style="text-align: right;">Service</label>
								<div class="col-md-4">
									<selectivity list="serviceList" property="voyagePerf.serviceId"></selectivity>
								</div>
							</div>
						</div>

						<div class="chart-with-y"><span class="chart-y-label">% utilization</span><canvas id="sectorInProgressBar" height="150"></canvas></div>
					</div>
				</div>
				<div class="col-md-12 col-lg-12 col-sm-12">
					<div class="col-md-6 col-lg-6 col-sm-6">
						<div class="form-group">
							<h4 class="font-set chart-sima font-bold">Vessel Performance
								(Last 3 months)</h4>
							<div class="col-sm-12 col-md-12 col-lg-12">
								<div class="form-group">
									<label class="col-md-6 control-label"
										style="text-align: right;">Vessel</label>
									<div class="col-md-4">
										<selectivity list="lVesselList" property="vesselPerf.vesselId"></selectivity>
									</div>
								</div>
							</div>
							<div class="chart-with-y"><span class="chart-y-label">% utilization</span><canvas id="vesselInProgressBar" height="150"></canvas></div>
						</div>
					</div>
				</div>

			</div>
		</div>
		<div class="col-md-12 col-lg-12 col-sm-12"
			ng-controller="charimanCtrl" ng-if="canViewWidget('CHAIRMAN_WPR_SUMMARY')">
			<div class="col-md-12 col-lg-12 col-sm-12">
				<div class="form-group ">
					<h4 class="control-label font-set chart-sima font-bold">WPR
						SUMMARY</h4>
					<div class="form-group chart-sima">
						<div class="wrapper-md">
							<div class="panel panel-default panel-default-list"
								st-table="wrpSummaryList" st-safe-src="wrpList">
								<div class="panel-body width_100 float-left padding-0">
									<div class="table-responsive">
										<table
											class="table table-striped table-hover dataTable no-footer  head">
											<thead class="dataTables-Main-Head">
												<tr>
													<th class="5 text-center align-text-th">Vessel</th>
													<th class="5 text-center align-text-th">Voyage</th>
													<th class="5 text-center align-text-th">Sector</th>
													<th class="5 text-center align-text-th w-no">Teus</th>
													<th class="5 text-center align-text-th w-no">Revenue</th>
													<th class="5 text-center align-text-th w-no">Cost</th>
												</tr>
											</thead>
											<tbody class="dataTables-Main-Body">
												<tr ng-repeat="wrp in wrpSummaryList">
													<td class="align-text text-left">{{wrp.vesselName}}</td>
													<td class="align-text text-left">{{wrp.voyage}}</td>
													<td class="align-text">{{wrp.serviceId}}</td>
													<td class="align-text">{{wrp.teus}}</td>
													<td class="align-text text-right">{{wrp.revenue |
														currency}}</td>
													<td class="align-text text-right">{{wrp.cost |
														currency}}</td>
												</tr>
											</tbody>
										</table>
										<footer class="panel-footer panel-footer-list">
											--%>
<%-- <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%> --%><%--
											<div class="row">
												<div class="col-sm-12 col-md-12 col-lg-12">
													<!--  <div class="col-sm-1 col-md-1 col-lg-1">
  <select class="pagination-bottom-select input-sm form-control inline v-middle width_60p" ng-model="itemsByPage" convert-to-number>
   <option value="10">10</option>
  </select>
 </div> -->
													<div
														class="col-sm-11 col-md-11 col-lg-11 width_100 pull-right">
														<div st-items-by-page="itemsByPage" st-pagination=""
															st-template="pagination.custom"></div>
													</div>
												</div>
												<!-- /col-sm-12 -->
											</div>
										</footer>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
			<div class="form-group ">
				<div class="panel-body">
					<div class="col-md-6 col-lg-6 col-sm-6">
						<div class="table-responsive ">
							<table class="table table-bordered" width="100%" role="grid">
								<thead class="dataTables-Main-Head">
									<tr class="active ">
										<th colspan=2
											class="borderclass text-center header-bg-color color-white">Summary</th>
									</tr>
									<tr class=" ">
										<th colspan=1 class=" text-center borderclass">Description</th>
										<th colspan=1 class="text-center borderclass">Value</th>
									</tr>
								</thead>
								<tr>
									<td colspan=1 class="borderclass"><span
										class="tool-tip-span">Total Receivable</span></td>
									<td colspan=1 class=" text-right borderclass"><span
										class="tool-tip-span">{{summaryObj.accountReceivable |
											currency}}</span></td>
								</tr>
								<tr>
									<td colspan=1 class="borderclass"><span
										class="tool-tip-span">Total Payable</span></td>
									<td colspan=1 class="text-right borderclass"><span
										class="tool-tip-span">{{summaryObj.accountPayable |
											currency}}</span></td>
								</tr>
								<tr>
									<td colspan=1 class="borderclass"><span
										class="tool-tip-span">No. Of Invoices Generated (last 7
											days)</span></td>
									<td colspan=1 class="text-right borderclass"><span
										class="tool-tip-span">{{summaryObj.weeklyInvoice}}</span></td>
								</tr>
								<tr>
									<td colspan=1 class="borderclass"><span
										class="tool-tip-span">No. Of Invoices Generated
											(current month)</span></td>
									<td colspan=1 class="text-right borderclass"><span
										class="tool-tip-span">{{summaryObj.monthlyInvoice}}</span></td>
								</tr>
								<tr>
									<td colspan=1 class="borderclass"><span
										class="tool-tip-span">Weekly Average Of Invoice (last 3
											months)</span></td>
									<td colspan=1 class="text-right borderclass"><span
										class="tool-tip-span">{{summaryObj.weeklyInvoiceAvg}}</span></td>
								</tr>
								<tr>
									<td colspan=1 class="borderclass"><span
										class="tool-tip-span">Monthly Average Of Invoice (last
											3 months)</span></td>
									<td colspan=1 class="text-right borderclass"><span
										class="tool-tip-span">{{summaryObj.monthlyInvoiceAvg}}</span>
									</td>
								</tr>

							</table>
						</div>
					</div>

					<div class="col-md-6 col-lg-6 col-sm-6">
						<div class="table-responsive ">
							<table class="table table-bordered" width="100%" role="grid">
								<thead class="dataTables-Main-Head">
									<tr class="active ">
										<th colspan=2
											class="borderclass text-center header-bg-color color-white">New
											Customers (Last 30 days)</th>
									</tr>
									<tr class=" ">
										<th colspan=1 class=" text-center borderclass">Customer</th>
										<th colspan=1 class="text-center borderclass">Teus</th>
									</tr>
								</thead>
								<tr ng-repeat="cusObj in customerDtl">
									<td colspan=1 class=" borderclass"><span
										class="tool-tip-span">{{cusObj.customer}}</span></td>
									<td colspan=1 class=" text-center borderclass"><span
										class="tool-tip-span">{{cusObj.count}}</span></td>
								</tr>
							</table>
						</div>
					</div>
					<div class="col-md-12 col-lg-12 col-sm-12">
						<div class="col-md-6 col-lg-6 col-sm-6">
							<div class="form-group">
								<h4 class="font-set chart-sima font-bold">Voyage
									Performance (Last 3 months)</h4>
								<div class="col-sm-12 col-md-12 col-lg-12">
									<div class="form-group">
										<label class="col-md-5 control-label"
											style="text-align: right;">Vessel</label>
										<div class="col-md-4">
											<selectivity list="lVesselList"
												property="voyagePerf.vesselId"></selectivity>
										</div>
									</div>
								</div>
								<div class="chart-with-y"><span class="chart-y-label">Port cost (USD)</span><canvas id="voyageInProgressBar" height="150"></canvas></div>
							</div>
						</div>
						<div class="col-md-6 col-lg-6 col-sm-6">
							<div class="form-group">
								<h4 class="font-set chart-sima font-bold">Vessel
									Utilization (Last 3 months)</h4>
								<div class="col-sm-12 col-md-12 col-lg-12">
									<div class="form-group">
										<label class="col-md-6 control-label"
											style="text-align: right;">Vessel</label>
										<div class="col-md-4">
											<selectivity list="lVesselList"
												property="vesselUtil.vesselId"></selectivity>
										</div>
									</div>
								</div>
								<div class="chart-with-y"><span class="chart-y-label">% utilization</span><canvas id="vesselUtilInProgressBar" height="150"></canvas></div>
							</div>
						</div>
					</div>
				</div>

			</div>
			
		</div>
		
	</div>



</div>

--%>
<script type="text/ng-template" id="findcontainer">

<div class="modal-header">Container Details</div>
<div class="row">
	<div class="col-lg-12">
		<div class="col-lg-12">
			<div class="table-responsive tr-fixed">
				<table border=1 cellspacing=0 cellpadding=0 bordercolor="#808080"
					class="table table-striped table-hover dataTable no-footer booksfixed">
					<thead class="tr-thead dataTables-Main-Head">
						<tr>
							<th class="text-center">TYPE</th>
							<th class="text-center">QTY</th>
						</tr>
					</thead>
					<tbody class="tr-tbody">
						<tr ng-if="pendingBl.d20!=0">
							<td>D20</td>
							<td class="text-right">{{pendingBl.d20}}</td>
						</tr>
						<tr ng-if="pendingBl.d40!=0">
							<td>D40</td>
							<td class="text-right">{{pendingBl.d40}}</td>
						</tr>
						<tr ng-if="pendingBl.d45!=0">
							<td>D45</td>
							<td class="text-right">{{pendingBl.d45}}</td>
						</tr>
						<tr ng-if="pendingBl.m20!=0">
							<td>M20</td>
							<td class="text-right">{{pendingBl.m20}}</td>
						</tr>
						<tr ng-if="pendingBl.m40!=0">
							<td>M40</td>
							<td class="text-right">{{pendingBl.m40}}</td>
						</tr>
						<tr ng-if="pendingBl.m45!=0">
							<td>M45</td>
							<td class="text-right">{{pendingBl.m45}}</td>
						</tr>
						<tr ng-if="pendingBl.r20!=0">
							<td>R20</td>
							<td class="text-right">{{pendingBl.r20}}</td>
						</tr>
						<tr ng-if="pendingBl.r40!=0">
							<td>R40</td>
							<td class="text-right">{{pendingBl.r40}}</td>
						</tr>
						<tr ng-if="pendingBl.ri20!=0">
							<td>RI20</td>
							<td class="text-right">{{pendingBl.ri20}}</td>
						</tr>
						<tr ng-if="pendingBl.ri40!=0">
							<td>RI40</td>
							<td class="text-right">{{pendingBl.ri40}}</td>
						</tr>
						<tr ng-if="pendingBl.oog20!=0">
							<td>OOG20</td>
							<td class="text-right">{{pendingBl.oog20}}</td>
						</tr>
						<tr ng-if="pendingBl.oog40!=0">
							<td>OOG40</td>
							<td class="text-right">{{pendingBl.oog40}}</td>
						</tr>



						<tr ng-if="pendingBl.mh40!=0">
							<td>MH40</td>
							<td class="text-right">{{pendingBl.mh40}}</td>
						</tr>
						<tr ng-if="pendingBl.dh40!=0">
							<td>DH40</td>
							<td class="text-right">{{pendingBl.dh40}}</td>
						</tr>
						<tr ng-if="pendingBl.rh40!=0">
							<td>RH40</td>
							<td class="text-right">{{pendingBl.rh40}}</td>
						</tr>
						<tr ng-if="pendingBl.di20!=0">
							<td>DI20</td>
							<td class="text-right">{{pendingBl.di20}}</td>
						</tr>
						<tr ng-if="pendingBl.di40!=0">
							<td>DI40</td>
							<td class="text-right">{{pendingBl.di40}}</td>
						</tr>
						<tr ng-if="pendingBl.di45!=0">
							<td>DI45</td>
							<td class="text-right">{{pendingBl.di45}}</td>
						</tr>
						<tr ng-if="pendingBl.mi20!=0">
							<td>MI20</td>
							<td class="text-right">{{pendingBl.mi20}}</td>
						</tr>
						<tr ng-if="pendingBl.mi40!=0">
							<td>MI40</td>
							<td class="text-right">{{pendingBl.mi40}}</td>
						</tr>
						<tr ng-if="pendingBl.odo20!=0">
							<td>ODO20</td>
							<td class="text-right">{{pendingBl.odo20}}</td>
						</tr>
						<tr ng-if="pendingBl.odo40!=0">
							<td>ODO40</td>
							<td class="text-right">{{pendingBl.odo40}}</td>
						</tr>
						<tr ng-if="pendingBl.oogi20!=0">
							<td>OOGI20</td>
							<td class="text-right">{{pendingBl.oogi20}}</td>
						</tr>
						<tr ng-if="pendingBl.oogi40!=0">
							<td>OOGI40</td>
							<td class="text-right">{{pendingBl.oogi40}}</td>
						</tr>
						<tr ng-if="pendingBl.flexi_20!=0">
							<td>FLEXI20</td>
							<td class="text-right">{{pendingBl.flexi_20}}</td>
						</tr>
						<tr ng-if="pendingBl.flexi_40!=0">
							<td>FLEXI40</td>
							<td class="text-right">{{pendingBl.flexi_40}}</td>
						</tr>
						<tr ng-if="pendingBl.oog_sl!=0">
							<td>OOG SL</td>
							<td class="text-right">{{pendingBl.oog_sl}}</td>
						</tr>


						<tr ng-if="pendingBl.imco_20!=0">
							<td> IMCO 5.1 / 5.2 20</td>
							<td class="text-right">{{pendingBl.imco_20}}</td>
						</tr>
						<tr ng-if="pendingBl.imco_40!=0">
							<td> IMCO 5.1 / 5.2 40</td>
							<td class="text-right">{{pendingBl.imco_40}}</td>
						</tr>
					</tbody>
				</table>
			</div>
		</div>
	</div>
</div>
<div class="modal-footer">


	<button class="btn btn-danger" type="button" ng-click="closeDialog()">Cancel</button>
</div>
  </script>



<script type="text/ng-template" id="findQuotWithCont"> 

<div class="modal-header">Details</div>
<div class="row">
	<div class="col-lg-12">
		<div class="col-lg-12">
			<div class="table-responsive tr-fixed">
				<table border=1 cellspacing=0 cellpadding=0 bordercolor="#808080"
					class="table table-striped table-hover dataTable no-footer booksfixed">
					<thead class="tr-thead dataTables-Main-Head">
						<tr>
							<th class="text-center">TYPE</th>
							<th class="text-center">QTY</th>
						</tr>
					</thead>
					<tbody class="tr-tbody">
						<tr ng-if="pendingBl.d20!=0">
							<td>D20</td>
							<td class="text-right">{{pendingBl.d20}}</td>
						</tr>
						<tr ng-if="pendingBl.d40!=0">
							<td>D40</td>
							<td class="text-right">{{pendingBl.d40}}</td>
						</tr>
						<tr ng-if="pendingBl.d45!=0">
							<td>D45</td>
							<td class="text-right">{{pendingBl.d45}}</td>
						</tr>
						<tr ng-if="pendingBl.m20!=0">
							<td>M20</td>
							<td class="text-right">{{pendingBl.m20}}</td>
						</tr>
						<tr ng-if="pendingBl.m40!=0">
							<td>M40</td>
							<td class="text-right">{{pendingBl.m40}}</td>
						</tr>
						<tr ng-if="pendingBl.m45!=0">
							<td>M45</td>
							<td class="text-right">{{pendingBl.m45}}</td>
						</tr>
						<tr ng-if="pendingBl.r20!=0">
							<td>R20</td>
							<td class="text-right">{{pendingBl.r20}}</td>
						</tr>
						<tr ng-if="pendingBl.r40!=0">
							<td>R40</td>
							<td class="text-right">{{pendingBl.r40}}</td>
						</tr>
						<tr ng-if="pendingBl.ri20!=0">
							<td>RI20</td>
							<td class="text-right">{{pendingBl.ri20}}</td>
						</tr>
						<tr ng-if="pendingBl.ri40!=0">
							<td>RI40</td>
							<td class="text-right">{{pendingBl.ri40}}</td>
						</tr>
						<tr ng-if="pendingBl.oog20!=0">
							<td>OOG20</td>
							<td class="text-right">{{pendingBl.oog20}}</td>
						</tr>
						<tr ng-if="pendingBl.oog40!=0">
							<td>OOG40</td>
							<td class="text-right">{{pendingBl.oog40}}</td>
						</tr>



						<tr ng-if="pendingBl.mh40!=0">
							<td>MH40</td>
							<td class="text-right">{{pendingBl.mh40}}</td>
						</tr>
						<tr ng-if="pendingBl.dh40!=0">
							<td>DH40</td>
							<td class="text-right">{{pendingBl.dh40}}</td>
						</tr>
						<tr ng-if="pendingBl.rh40!=0">
							<td>RH40</td>
							<td class="text-right">{{pendingBl.rh40}}</td>
						</tr>
						<tr ng-if="pendingBl.di20!=0">
							<td>DI20</td>
							<td class="text-right">{{pendingBl.di20}}</td>
						</tr>
						<tr ng-if="pendingBl.di40!=0">
							<td>DI40</td>
							<td class="text-right">{{pendingBl.di40}}</td>
						</tr>
						<tr ng-if="pendingBl.di45!=0">
							<td>DI45</td>
							<td class="text-right">{{pendingBl.di45}}</td>
						</tr>
						<tr ng-if="pendingBl.mi20!=0">
							<td>MI20</td>
							<td class="text-right">{{pendingBl.mi20}}</td>
						</tr>
						<tr ng-if="pendingBl.mi40!=0">
							<td>MI40</td>
							<td class="text-right">{{pendingBl.mi40}}</td>
						</tr>
						<tr ng-if="pendingBl.odo20!=0">
							<td>ODO20</td>
							<td class="text-right">{{pendingBl.odo20}}</td>
						</tr>
						<tr ng-if="pendingBl.odo40!=0">
							<td>ODO40</td>
							<td class="text-right">{{pendingBl.odo40}}</td>
						</tr>
						<tr ng-if="pendingBl.oogi20!=0">
							<td>OOGI20</td>
							<td class="text-right">{{pendingBl.oogi20}}</td>
						</tr>
						<tr ng-if="pendingBl.oogi40!=0">
							<td>OOGI40</td>
							<td class="text-right">{{pendingBl.oogi40}}</td>
						</tr>
						<tr ng-if="pendingBl.flexi_20!=0">
							<td>FLEXI20</td>
							<td class="text-right">{{pendingBl.flexi_20}}</td>
						</tr>
						<tr ng-if="pendingBl.flexi_40!=0">
							<td>FLEXI40</td>
							<td class="text-right">{{pendingBl.flexi_40}}</td>
						</tr>
						<tr ng-if="pendingBl.oog_sl!=0">
							<td>OOG SL</td>
							<td class="text-right">{{pendingBl.oog_sl}}</td>
						</tr>


						<tr ng-if="pendingBl.imco_20!=0">
							<td> IMCO 5.1 / 5.2 20</td>
							<td class="text-right">{{pendingBl.imco_20}}</td>
						</tr>
						<tr ng-if="pendingBl.imco_40!=0">
							<td> IMCO 5.1 / 5.2 40</td>
							<td class="text-right">{{pendingBl.imco_40}}</td>
						</tr>
					</tbody>
				</table>
			</div>
		</div>
	</div>
</div>

<div class="row">
	<div class="col-lg-12">
		<div class="col-lg-12">
			<div class="table-responsive tr-fixed">
				<table border=1 cellspacing=0 cellpadding=0 bordercolor="#808080"
					class="table table-striped table-hover dataTable no-footer booksfixed">
					<thead class="tr-thead dataTables-Main-Head">
						<tr>
							<th class="text-center">SURCHRAGE</th>
								<th class="text-center">M20</th>
							<th class="text-center">M40</th>
							<th class="text-center">M45</th>
							<th class="text-center">D20</th>
							<th class="text-center">D40</th>
							<th class="text-center">D45</th>
						
						</tr>
					</thead>
					<tbody class="tr-tbody">
						<tr ng-repeat="quotation in pendingBl.quotation">
							<td>{{quotation.type}}</td>
							<td>{{quotation.m20}}</td>
							 <td>{{quotation.m40}}</td>
							 <td>{{quotation.m45}}</td>
							<td>{{quotation.d20}}</td>
							<td>{{quotation.d40}}</td>
							<td>{{quotation.d45}}</td>
							
						</tr>
					 
					</tbody>
				</table>
			</div>
		</div>
	</div>
</div>
<div class="modal-footer">


	<button class="btn btn-danger" type="button" ng-click="closeDialog()">Cancel</button>
</div>
 </script>

<script type="text/ng-template" id="tdrPendingDetailModal">
<div class="tdr-pending-head">TDR pending &mdash; past sailings (30 days)</div>
<div class="tdr-pending-body">
	<table class="table table-condensed tdr-pending-table">
		<thead>
			<tr>
				<th>Vessel</th>
				<th>Voyage</th>
				<th>Port</th>
				<th>Sailed</th>
				<th class="text-right">Loadings</th>
				<th class="text-right">TDR pending</th>
			</tr>
		</thead>
		<tbody>
			<tr ng-repeat="row in tdrPendingRows">
				<td>{{row.vesselName}}</td>
				<td>{{row.voyageId}}</td>
				<td>{{row.pol}}</td>
				<td>{{row.sailingDate}}</td>
				<td class="text-right">{{row.totalCount}}</td>
				<td class="text-right" ng-class="{'tdr-pending-red': row.pendingCount > 0}">{{row.pendingCount}}</td>
			</tr>
		</tbody>
		<tfoot>
			<tr>
				<td colspan="4" class="text-right">Total</td>
				<td class="text-right">{{tdrSailedTotal}}</td>
				<td class="text-right" ng-class="{'tdr-pending-red': tdrPendingTotal > 0}">{{tdrPendingTotal}}</td>
			</tr>
		</tfoot>
	</table>
</div>
</script>
